package ui;

import model.PetugasKesehatan;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import ui.TindakLanjutPanel;
import ui.LaporanPanel;

public class DashboardFrame extends JFrame {
    private final User currentUser;
    private JPanel contentPanel;

    public DashboardFrame(User user) {
        this.currentUser = user;
        initComponents();
    }

    private void initComponents() {
        setTitle("Dashboard Utama - Sistem Informasi Pengaduan Kesehatan Masyarakat");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // ==========================================
        // 1. TOP BAR (Info User & Polymorphism Output)
        // ==========================================
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(0, 102, 102));
        topBar.setBorder(new EmptyBorder(12, 20, 12, 20));

        // Memanggil method yang di-override pada subclass (Polymorphism)
        JLabel lblIdentitas = new JLabel(currentUser.getLabelIdentitas());
        lblIdentitas.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblIdentitas.setForeground(Color.WHITE);

        JLabel lblHakAkses = new JLabel(currentUser.getHakAkses());
        lblHakAkses.setFont(new Font("SansSerif", Font.ITALIC, 11));
        lblHakAkses.setForeground(new Color(204, 255, 255));

        JPanel userInfoPanel = new JPanel(new GridLayout(2, 1));
        userInfoPanel.setOpaque(false);
        userInfoPanel.add(lblIdentitas);
        userInfoPanel.add(lblHakAkses);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(204, 51, 51));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            this.dispose();
        });

        topBar.add(userInfoPanel, BorderLayout.WEST);
        topBar.add(btnLogout, BorderLayout.EAST);

        // ==========================================
        // 2. SIDEBAR MENU (Dibedakan berdasarkan Role)
        // ==========================================
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(240, 245, 245));
        sidebar.setPreferredSize(new Dimension(230, getHeight()));
        sidebar.setBorder(new EmptyBorder(15, 10, 15, 10));

        JLabel lblMenu = new JLabel("MENU NAVIGASI");
        lblMenu.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblMenu.setForeground(Color.DARK_GRAY);
        lblMenu.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(lblMenu);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));

        // --- MENU UMUM (Tampil untuk Masyarakat & Petugas) ---
        JButton btnBeranda = createMenuButton("Beranda");
        JButton btnPengaduan = createMenuButton("Data Pengaduan (CRUD)");
        JButton btnLaporan = createMenuButton("Laporan Rekap (JOIN)");

        sidebar.add(btnBeranda);
        sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
        sidebar.add(btnPengaduan);
        sidebar.add(Box.createRigidArea(new Dimension(0, 8)));

        // --- MENU KHUSUS PETUGAS KESEHATAN ---
        // Menggunakan instanceof untuk mengecek tipe objek aktual
        if (currentUser instanceof PetugasKesehatan) {
            JButton btnMasterKategori = createMenuButton("Master Kategori");
            JButton btnMasterFaskes = createMenuButton("Master Fasilitas Kesehatan");
            JButton btnTindakLanjut = createMenuButton("Tindak Lanjut Laporan");

            sidebar.add(btnMasterKategori);
            sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
            sidebar.add(btnMasterFaskes);
            sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
            sidebar.add(btnTindakLanjut);
            sidebar.add(Box.createRigidArea(new Dimension(0, 8)));

            // Event Listener Khusus Petugas (Integrasi ke Panel Teman Satu Tim)
            btnMasterKategori.addActionListener(e -> gantiHalaman("Form CRUD Master Kategori (Tugas Anggota 3)"));
            btnMasterFaskes.addActionListener(e -> gantiHalaman("Form CRUD Master Fasilitas Kesehatan (Tugas Anggota 3)"));
            btnTindakLanjut.addActionListener(e ->
                setContent(new TindakLanjutPanel())
            );

        sidebar.add(btnLaporan);

        // ==========================================
        // 3. CONTENT PANEL (Area Kerja Utama)
        // ==========================================
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        tampilkanBeranda();

        // Event Listener Menu Umum
        btnBeranda.addActionListener(e -> tampilkanBeranda());
        btnPengaduan.addActionListener(e -> {
            // Nanti diganti dengan: setContent(new PengaduanPanel(currentUser));
            gantiHalaman("Form CRUD & Pencarian Pengaduan (Tugas Anggota 2)");
        });
        btnLaporan.addActionListener(e -> {
            // Nanti diganti dengan: setContent(new LaporanPanel());
            gantiHalaman("Form Laporan JOIN 5 Tabel & Filter (Tugas Anggota 4)");
        });

        add(topBar, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void tampilkanBeranda() {
        contentPanel.removeAll();

        JPanel card = new JPanel(new GridLayout(3, 1, 10, 10));
        card.setBackground(new Color(248, 252, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 128, 128), 1),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblWelcome = new JLabel("Selamat Datang di Sistem Informasi Pengaduan Kesehatan Masyarakat");
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel lblRoleInfo = new JLabel("Anda login sebagai: " + currentUser.getRole() + " (" + currentUser.getNamaLengkap() + ")");
        lblRoleInfo.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JLabel lblHint = new JLabel("Gunakan menu navigasi di sebelah kiri untuk mengelola data sesuai hak akses Anda.");
        lblHint.setForeground(Color.GRAY);

        card.add(lblWelcome);
        card.add(lblRoleInfo);
        card.add(lblHint);

        contentPanel.add(card, BorderLayout.NORTH);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Method helper untuk menukar JPanel modul teman satu tim
    public void setContent(JPanel panelBaru) {
        contentPanel.removeAll();
        contentPanel.add(panelBaru, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Placeholder sementara sebelum panel modul teman selesai digabungkan
    private void gantiHalaman(String judulModul) {
        JPanel placeholder = new JPanel(new GridBagLayout());
        placeholder.setBackground(Color.WHITE);
        JLabel lbl = new JLabel(judulModul);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 16));
        lbl.setForeground(new Color(0, 102, 102));
        placeholder.add(lbl);
        setContent(placeholder);
    }
}
