
package ui;

import dao.FaskesDAO;
import model.FasilitasKesehatan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MasterFaskesPanel extends JPanel {

    private final FaskesDAO faskesDAO = new FaskesDAO();

    private JTextField txtNama;
    private JTextField txtJenis;
    private JTextArea txtAlamat;
    private JTable table;
    private DefaultTableModel tableModel;

    public MasterFaskesPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblJudul = new JLabel("Master Fasilitas Kesehatan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblJudul, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridLayout(3, 2, 10, 10));

        txtNama = new JTextField();
        txtJenis = new JTextField();
        txtAlamat = new JTextArea(3, 20);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);

        panelForm.add(new JLabel("Nama Fasilitas:"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Jenis Fasilitas:"));
        panelForm.add(txtJenis);
        panelForm.add(new JLabel("Alamat:"));
        panelForm.add(new JScrollPane(txtAlamat));

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Nama Fasilitas", "Jenis", "Alamat"}, 0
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

        btnTambah.addActionListener(e -> tambahFaskes());
        btnUbah.addActionListener(e -> ubahFaskes());
        btnHapus.addActionListener(e -> hapusFaskes());
        btnReset.addActionListener(e -> resetForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pilihFaskes();
            }
        });

        muatData();
    }

    private void tambahFaskes() {
        String nama = txtNama.getText().trim();
        String jenis = txtJenis.getText().trim();
        String alamat = txtAlamat.getText().trim();

        if (nama.isEmpty() || jenis.isEmpty() || alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi.");
            return;
        }

        FasilitasKesehatan faskes =
            new FasilitasKesehatan(nama, jenis, alamat);

        if (faskesDAO.insert(faskes)) {
            JOptionPane.showMessageDialog(this, "Fasilitas kesehatan berhasil ditambahkan.");
            resetForm();
            muatData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan fasilitas kesehatan.");
        }
    }

    private void ubahFaskes() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diubah.");
            return;
        }

        String nama = txtNama.getText().trim();
        String jenis = txtJenis.getText().trim();
        String alamat = txtAlamat.getText().trim();

        if (nama.isEmpty() || jenis.isEmpty() || alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua data harus diisi.");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);

        FasilitasKesehatan faskes =
            new FasilitasKesehatan(nama, jenis, alamat);
        faskes.setIdFaskes(id);

        if (faskesDAO.update(faskes)) {
            JOptionPane.showMessageDialog(this, "Data fasilitas kesehatan berhasil diubah.");
            resetForm();
            muatData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data fasilitas kesehatan.");
        }
    }

    private void hapusFaskes() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus fasilitas kesehatan ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(row, 0);

            if (faskesDAO.delete(id)) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
                resetForm();
                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data.");
            }
        }
    }

    private void pilihFaskes() {
        int row = table.getSelectedRow();

        if (row != -1) {
            txtNama.setText(tableModel.getValueAt(row, 1).toString());
            txtJenis.setText(tableModel.getValueAt(row, 2).toString());
            txtAlamat.setText(tableModel.getValueAt(row, 3).toString());
        }
    }

    private void resetForm() {
        txtNama.setText("");
        txtJenis.setText("");
        txtAlamat.setText("");
        table.clearSelection();
    }

    private void muatData() {
        tableModel.setRowCount(0);

        List<FasilitasKesehatan> daftar = faskesDAO.getAll();

        for (FasilitasKesehatan faskes : daftar) {
            tableModel.addRow(new Object[]{
                faskes.getIdFaskes(),
                faskes.getNamaFaskes(),
                faskes.getJenisFaskes(),
                faskes.getAlamat()
            });
        }
    }
}
