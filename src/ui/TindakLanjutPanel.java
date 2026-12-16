package ui;

import dao.PengaduanDAO;
import dao.TindakLanjutDAO;
import model.TindakLanjut;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TindakLanjutPanel extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtIdPengaduan;
    private JTextField txtIdPetugas;
    private JTextArea txtCatatan;

    private final PengaduanDAO pengaduanDAO = new PengaduanDAO();
    private final TindakLanjutDAO tindakLanjutDAO = new TindakLanjutDAO();

    public TindakLanjutPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblJudul = new JLabel("Tindak Lanjut Pengaduan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));

        // Form tindak lanjut
        JPanel panelForm = new JPanel(new GridLayout(0, 2, 8, 8));

        txtIdPengaduan = new JTextField();
        txtIdPetugas = new JTextField();
        txtCatatan = new JTextArea(3, 20);
        txtCatatan.setLineWrap(true);
        txtCatatan.setWrapStyleWord(true);

        panelForm.add(new JLabel("ID Pengaduan:"));
        panelForm.add(txtIdPengaduan);

        panelForm.add(new JLabel("ID Petugas:"));
        panelForm.add(txtIdPetugas);

        panelForm.add(new JLabel("Catatan Penanganan:"));
        panelForm.add(new JScrollPane(txtCatatan));

        JButton btnSimpan = new JButton("Simpan Tindak Lanjut");
        JButton btnMuat = new JButton("Muat Data");

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTombol.add(btnSimpan);
        panelTombol.add(btnMuat);

        JPanel panelAtas = new JPanel(new BorderLayout(5, 10));
        panelAtas.add(lblJudul, BorderLayout.NORTH);
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // Tabel
        String[] kolom = {
            "ID Tindak Lanjut",
            "ID Pengaduan",
            "ID Petugas",
            "Catatan Penanganan",
            "Tanggal"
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

        btnSimpan.addActionListener(e -> simpanTindakLanjut());
        btnMuat.addActionListener(e -> muatData());

        muatData();
    }

    private void simpanTindakLanjut() {
        try {
            int idPengaduan = Integer.parseInt(txtIdPengaduan.getText().trim());
            int idPetugas = Integer.parseInt(txtIdPetugas.getText().trim());
            String catatan = txtCatatan.getText().trim();

            if (catatan.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Catatan penanganan wajib diisi.");
                return;
            }

            TindakLanjut tindak = new TindakLanjut();
            tindak.setIdPengaduan(idPengaduan);
            tindak.setIdPetugas(idPetugas);
            tindak.setCatatanPenanganan(catatan);

            if (tindakLanjutDAO.insert(tindak)) {
                JOptionPane.showMessageDialog(this, "Tindak lanjut berhasil disimpan.");

                txtIdPengaduan.setText("");
                txtIdPetugas.setText("");
                txtCatatan.setText("");

                muatData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan tindak lanjut.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "ID Pengaduan dan ID Petugas harus berupa angka.");
        }
    }

    private void muatData() {
        tableModel.setRowCount(0);

        List<TindakLanjut> daftar = tindakLanjutDAO.getAll();

        for (TindakLanjut tindak : daftar) {
            tableModel.addRow(new Object[]{
                tindak.getIdTindakLanjut(),
                tindak.getIdPengaduan(),
                tindak.getIdPetugas(),
                tindak.getCatatanPenanganan(),
                tindak.getTanggalTindakLanjut()
            });
        }
    }
}
