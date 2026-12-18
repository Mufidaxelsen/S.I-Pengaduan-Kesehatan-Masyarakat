
package ui;

import dao.KategoriDAO;
import model.KategoriPengaduan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MasterKategori extends JPanel {

    private final KategoriDAO kategoriDAO = new KategoriDAO();

    private JTextField txtNama;
    private JComboBox<String> cmbUrgensi;
    private JTable table;
    private DefaultTableModel tableModel;

    public MasterKategori() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblJudul = new JLabel("Master Kategori Pengaduan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblJudul, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 10));

        txtNama = new JTextField();
        cmbUrgensi = new JComboBox<>(new String[]{
            "RENDAH", "SEDANG", "TINGGI"
        });

        panelForm.add(new JLabel("Nama Kategori:"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Tingkat Urgensi:"));
        panelForm.add(cmbUrgensi);

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Nama Kategori", "Tingkat Urgensi"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        add(panelAtas, BorderLayout.CENTER);
        add(new JScrollPane(table), BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahKategori());
        btnUbah.addActionListener(e -> ubahKategori());
        btnHapus.addActionListener(e -> hapusKategori());
        btnReset.addActionListener(e -> resetForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pilihKategori();
            }
        });

        muatData();
    }

    private void tambahKategori() {
        String nama = txtNama.getText().trim();
        String urgensi = (String) cmbUrgensi.getSelectedItem();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori harus diisi.");
            return;
        }

        KategoriPengaduan kategori = new KategoriPengaduan(nama, urgensi);

        if (kategoriDAO.insert(kategori)) {
            JOptionPane.showMessageDialog(this, "Kategori berhasil ditambahkan.");
            resetForm();
            muatData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan kategori.");
        }
    }

    private void ubahKategori() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih kategori yang ingin diubah.");
            return;
        }

        String nama = txtNama.getText().trim();
        String urgensi = (String) cmbUrgensi.getSelectedItem();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori harus diisi.");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);

        KategoriPengaduan kategori = new KategoriPengaduan(nama, urgensi);
        kategori.setIdKategori(id);

        if (kategoriDAO.update(kategori)) {
            JOptionPane.showMessageDialog(this, "Kategori berhasil diubah.");
            resetForm();
            muatData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah kategori.");
        }
    }

    private void hapusKategori() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih kategori yang ingin dihapus.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus kategori ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(row, 0);

            if (kategoriDAO.delete(id)) {
                JOptionPane.showMessageDialog(this, "Kategori berhasil dihapus.");
                resetForm();
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus kategori.");
            }
        }
    }

    private void pilihKategori() {
        int row = table.getSelectedRow();

        if (row != -1) {
            txtNama.setText(tableModel.getValueAt(row, 1).toString());
            cmbUrgensi.setSelectedItem(tableModel.getValueAt(row, 2).toString());
        }
    }

    private void resetForm() {
        txtNama.setText("");
        cmbUrgensi.setSelectedIndex(0);
        table.clearSelection();
    }

    private void muatData() {
        tableModel.setRowCount(0);

        List<KategoriPengaduan> daftar = kategoriDAO.getAll();

        for (KategoriPengaduan kategori : daftar) {
            tableModel.addRow(new Object[]{
                kategori.getIdKategori(),
                kategori.getNamaKategori(),
                kategori.getTingkatUrgensi()
            });
        }
    }
}
