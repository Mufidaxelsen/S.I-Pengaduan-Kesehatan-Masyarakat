package ui;

import dao.LaporanDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class LaporanPanel extends JPanel {

    private JComboBox<String> cmbStatus;
    private JComboBox<String> cmbUrgensi;
    private JTextField txtKeyword;
    private JTable table;
    private DefaultTableModel tableModel;

    private final LaporanDAO laporanDAO = new LaporanDAO();

    public LaporanPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel filter
        JPanel panelFilter = new JPanel(new FlowLayout(FlowLayout.LEFT));

        cmbStatus = new JComboBox<>(new String[]{
            "SEMUA", "MENUNGGU", "DIPROSES", "SELESAI"
        });

        cmbUrgensi = new JComboBox<>(new String[]{
            "SEMUA", "RENDAH", "SEDANG", "TINGGI"
        });

        txtKeyword = new JTextField(18);

        JButton btnCari = new JButton("Cari");
        JButton btnReset = new JButton("Reset");

        panelFilter.add(new JLabel("Status:"));
        panelFilter.add(cmbStatus);
        panelFilter.add(new JLabel("Urgensi:"));
        panelFilter.add(cmbUrgensi);
        panelFilter.add(new JLabel("Pencarian:"));
        panelFilter.add(txtKeyword);
        panelFilter.add(btnCari);
        panelFilter.add(btnReset);

        // Tabel laporan
        String[] kolom = {
            "ID", "Tanggal", "Pelapor", "Kategori",
            "Urgensi", "Fasilitas Kesehatan", "Judul",
            "Status", "Petugas", "Catatan Penanganan"
        };

        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        // Judul panel
        JLabel lblJudul = new JLabel("Laporan Pengaduan Kesehatan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(lblJudul, BorderLayout.NORTH);
        panelAtas.add(panelFilter, BorderLayout.CENTER);

        add(panelAtas, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Aksi tombol
        btnCari.addActionListener(e -> muatLaporan());

        btnReset.addActionListener(e -> {
            cmbStatus.setSelectedItem("SEMUA");
            cmbUrgensi.setSelectedItem("SEMUA");
            txtKeyword.setText("");
            muatLaporan();
        });

        // Muat data pertama kali
        muatLaporan();
    }

    private void muatLaporan() {
        tableModel.setRowCount(0);

        String status = (String) cmbStatus.getSelectedItem();
        String urgensi = (String) cmbUrgensi.getSelectedItem();
        String keyword = txtKeyword.getText();

        try {
            List<Object[]> daftar = laporanDAO.getLaporanJoin(
                status, urgensi, keyword
            );

            for (Object[] row : daftar) {
                tableModel.addRow(row);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this,
                "Gagal memuat laporan: " + e.getMessage(),
                "Kesalahan Database",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
