package ui;

import dao.PengaduanDAO;
import model.Pengaduan;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class PengaduanPanel extends JPanel {

    private final User currentUser;
    private final PengaduanDAO pengaduanDAO = new PengaduanDAO();

    private JTextField txtJudul;
    private JTextArea txtDeskripsi;
    private JTextField txtCari;

    private JComboBox<String> cmbKategori;
    private JComboBox<String> cmbFaskes;
    private JComboBox<String> cmbStatus;

    private JTable table;
    private DefaultTableModel tableModel;

    private Map<Integer, String> kategoriMap;
    private Map<Integer, String> faskesMap;

    public PengaduanPanel(User user) {
        this.currentUser = user;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblJudul = new JLabel("Manajemen Data Pengaduan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));

        // Form input
        JPanel panelForm = new JPanel(new GridLayout(0, 2, 8, 8));

        txtJudul = new JTextField();

        txtDeskripsi = new JTextArea(3, 20);
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);

        cmbKategori = new JComboBox<>();
        cmbFaskes = new JComboBox<>();

        cmbStatus = new JComboBox<>(new String[]{
            "MENUNGGU", "DIPROSES", "SELESAI"
        });

        panelForm.add(new JLabel("Judul Laporan:"));
        panelForm.add(txtJudul);

        panelForm.add(new JLabel("Kategori:"));
        panelForm.add(cmbKategori);

        panelForm.add(new JLabel("Fasilitas Kesehatan:"));
        panelForm.add(cmbFaskes);

        panelForm.add(new JLabel("Deskripsi:"));
        panelForm.add(new JScrollPane(txtDeskripsi));

        panelForm.add(new JLabel("Status:"));
        panelForm.add(cmbStatus);

        // Tombol
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        // Pencarian
        txtCari = new JTextField(20);
        JButton btnCari = new JButton("Cari");

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCari.add(new JLabel("Cari Pengaduan:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);

        JPanel panelAtas = new JPanel(new BorderLayout(5, 10));
        panelAtas.add(lblJudul, BorderLayout.NORTH);

        JPanel panelIsiAtas = new JPanel(new BorderLayout(5, 5));
        panelIsiAtas.add(panelForm, BorderLayout.CENTER);
        panelIsiAtas.add(panelTombol, BorderLayout.SOUTH);

        panelAtas.add(panelIsiAtas, BorderLayout.CENTER);
        panelAtas.add(panelCari, BorderLayout.SOUTH);

        // Tabel
        String[] kolom = {
            "ID", "Pelapor", "Kategori", "Faskes",
            "Judul", "Deskripsi", "Tanggal", "Status"
        };

        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);

        add(panelAtas, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Event tombol
        btnTambah.addActionListener(e -> tambahPengaduan());
        btnUbah.addActionListener(e -> ubahPengaduan());
        btnHapus.addActionListener(e -> hapusPengaduan());

        btnReset.addActionListener(e -> resetForm());

        btnCari.addActionListener(e -> cariPengaduan());

        // Klik tabel untuk memilih data
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });

        muatDropdown();
        muatData();
    }

    private void muatDropdown() {
        try {
            kategoriMap = pengaduanDAO.getKategoriMap();
            faskesMap = pengaduanDAO.getFaskesMap();

            cmbKategori.removeAllItems();
            for (String nama : kategoriMap.values()) {
                cmbKategori.addItem(nama);
            }

            cmbFaskes.removeAllItems();
            for (String nama : faskesMap.values()) {
                cmbFaskes.addItem(nama);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Gagal memuat kategori dan faskes: " + e.getMessage());
        }
    }

    private int getSelectedId(JComboBox<String> combo, Map<Integer, String> map) {
        String nama = (String) combo.getSelectedItem();

        if (nama == null || map == null) {
            return -1;
        }

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getValue().equals(nama)) {
                return entry.getKey();
            }
        }

        return -1;
    }

    private void tambahPengaduan() {
        try {
            String judul = txtJudul.getText().trim();
            String deskripsi = txtDeskripsi.getText().trim();

            if (judul.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Judul dan deskripsi wajib diisi.");
                return;
            }

            int idKategori = getSelectedId(cmbKategori, kategoriMap);
            int idFaskes = getSelectedId(cmbFaskes, faskesMap);

            if (idKategori == -1 || idFaskes == -1) {
                JOptionPane.showMessageDialog(this,
                    "Kategori atau fasilitas kesehatan belum tersedia.");
                return;
            }

            Pengaduan p = new Pengaduan(
                currentUser.getIdUser(),
                idKategori,
                idFaskes,
                judul,
                deskripsi,
                "MENUNGGU"
            );

            if (pengaduanDAO.insert(p)) {
                JOptionPane.showMessageDialog(this,
                    "Pengaduan berhasil ditambahkan.");
                resetForm();
                muatData();
            }

        } catch (SQLException e) {
            tampilkanError(e);
        }
    }

    private void ubahPengaduan() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "Pilih data pengaduan terlebih dahulu.");
            return;
        }

        int idPengaduan = (int) tableModel.getValueAt(row, 0);

        try {
            String judul = txtJudul.getText().trim();
            String deskripsi = txtDeskripsi.getText().trim();

            if (judul.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Judul dan deskripsi wajib diisi.");
                return;
            }

            Pengaduan p = new Pengaduan(
                currentUser.getIdUser(),
                getSelectedId(cmbKategori, kategoriMap),
                getSelectedId(cmbFaskes, faskesMap),
                judul,
                deskripsi,
                (String) cmbStatus.getSelectedItem()
            );

            p.setIdPengaduan(idPengaduan);

            if (pengaduanDAO.update(p)) {
                JOptionPane.showMessageDialog(this,
                    "Pengaduan berhasil diubah.");
                resetForm();
                muatData();
            }

        } catch (SQLException e) {
            tampilkanError(e);
        }
    }

    private void hapusPengaduan() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                "Pilih data pengaduan terlebih dahulu.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Yakin ingin menghapus pengaduan ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                int id = (int) tableModel.getValueAt(row, 0);

                if (pengaduanDAO.delete(id)) {
                    JOptionPane.showMessageDialog(this,
                        "Pengaduan berhasil dihapus.");
                    resetForm();
                    muatData();
                }

            } catch (SQLException e) {
                tampilkanError(e);
            }
        }
    }

    private void cariPengaduan() {
        try {
            tableModel.setRowCount(0);

            List<Pengaduan> daftar =
                pengaduanDAO.search(txtCari.getText().trim());

            for (Pengaduan p : daftar) {
                tableModel.addRow(new Object[]{
                    p.getIdPengaduan(),
                    p.getNamaPelapor(),
                    p.getNamaKategori(),
                    p.getNamaFaskes(),
                    p.getJudulLaporan(),
                    p.getDeskripsi(),
                    p.getTanggalLapor(),
                    p.getStatus()
                });
            }

        } catch (SQLException e) {
            tampilkanError(e);
        }
    }

    private void muatData() {
        try {
            tableModel.setRowCount(0);

            List<Pengaduan> daftar = pengaduanDAO.getAll();

            for (Pengaduan p : daftar) {
                tableModel.addRow(new Object[]{
                    p.getIdPengaduan(),
                    p.getNamaPelapor(),
                    p.getNamaKategori(),
                    p.getNamaFaskes(),
                    p.getJudulLaporan(),
                    p.getDeskripsi(),
                    p.getTanggalLapor(),
                    p.getStatus()
                });
            }

        } catch (SQLException e) {
            tampilkanError(e);
        }
    }

    private void isiFormDariTabel() {
        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        txtJudul.setText(String.valueOf(tableModel.getValueAt(row, 4)));
        txtDeskripsi.setText(String.valueOf(tableModel.getValueAt(row, 5)));

        cmbKategori.setSelectedItem(tableModel.getValueAt(row, 2));
        cmbFaskes.setSelectedItem(tableModel.getValueAt(row, 3));
        cmbStatus.setSelectedItem(tableModel.getValueAt(row, 7));
    }

    private void resetForm() {
        txtJudul.setText("");
        txtDeskripsi.setText("");
        txtCari.setText("");

        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }

        if (cmbFaskes.getItemCount() > 0) {
            cmbFaskes.setSelectedIndex(0);
        }

        cmbStatus.setSelectedItem("MENUNGGU");
        table.clearSelection();
    }

    private void tampilkanError(SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Terjadi kesalahan database: " + e.getMessage(),
            "Kesalahan",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
