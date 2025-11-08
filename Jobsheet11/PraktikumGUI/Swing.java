package Jobsheet11.PraktikumGUI;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Swing extends javax.swing.JFrame {

    // Modifikasi 1
    private String nama, nim, jeniskelamin, info, jurusan, matakuliah, semester, alamat;

    private JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabelData;
    private JTextField txtname, txtnim;
    private JRadioButton rdjeniskelamin1, rdjeniskelamin2;
    private ButtonGroup bgJenisKelamin;
    private JCheckBox cbMK1, cbMK2;
    private JList<String> listjurusan;
    private JComboBox<String> comboxsemester;
    private JTextArea hasil;
    private JButton cmdclear, cmdtampil;
    private JScrollPane jScrollPane1, jScrollPane2;

    // Modifikasi 2
    private JLabel jLabelAlamat;
    private JTextArea txtAlamat; 
    private JScrollPane jScrollPaneAlamat;

    public Swing() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Data Mahasiswa");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setLayout(null);

        jLabelData = new JLabel("Data Mahasiswa");
        jLabelData.setBounds(200, 10, 150, 25);
        getContentPane().add(jLabelData);

        jLabel1 = new JLabel("Nama");
        jLabel1.setBounds(20, 50, 100, 25);
        getContentPane().add(jLabel1);
        txtname = new JTextField();
        txtname.setBounds(130, 50, 200, 25);
        getContentPane().add(txtname);

        jLabel2 = new JLabel("NIM");
        jLabel2.setBounds(20, 80, 100, 25);
        getContentPane().add(jLabel2);
        txtnim = new JTextField();
        txtnim.setBounds(130, 80, 200, 25);
        getContentPane().add(txtnim);

        jLabel3 = new JLabel("Jenis Kelamin");
        jLabel3.setBounds(20, 110, 100, 25);
        getContentPane().add(jLabel3);
        rdjeniskelamin1 = new JRadioButton("Laki-laki");
        rdjeniskelamin1.setBounds(130, 110, 80, 25);
        rdjeniskelamin2 = new JRadioButton("Perempuan");
        rdjeniskelamin2.setBounds(220, 110, 100, 25);
        bgJenisKelamin = new ButtonGroup();
        bgJenisKelamin.add(rdjeniskelamin1);
        bgJenisKelamin.add(rdjeniskelamin2);
        getContentPane().add(rdjeniskelamin1);
        getContentPane().add(rdjeniskelamin2);

        jLabel4 = new JLabel("Mata Kuliah");
        jLabel4.setBounds(20, 140, 100, 25);
        getContentPane().add(jLabel4);
        cbMK1 = new JCheckBox("Sistem Terdistribusi");
        cbMK1.setBounds(130, 140, 150, 25);
        cbMK2 = new JCheckBox("PBO");

        cbMK2.setBounds(290, 140, 80, 25);

        getContentPane().add(cbMK1);
        getContentPane().add(cbMK2);

        jLabel5 = new JLabel("Jurusan");
        jLabel5.setBounds(20, 170, 100, 25);
        getContentPane().add(jLabel5);
        String[] dataJurusan = { "DIV Teknik Informatika", "DIII Manajemen Informatika", "DIV Telekomunikasi",
                "DIII Teknik Elektronika", "DIV Teknik Mesin" };
        listjurusan = new JList<>(dataJurusan);
        jScrollPane1 = new JScrollPane(listjurusan);
        jScrollPane1.setBounds(130, 170, 210, 70);
        getContentPane().add(jScrollPane1);

        jLabel6 = new JLabel("Semester");
        jLabel6.setBounds(20, 250, 100, 25);
        getContentPane().add(jLabel6);
        String[] dataSemester = { "Semester 1", "Semester 2", "Semester 3", "Semester 4", "Semester 5", "Semester 6",
                "Semester 7", "Semester 8" };
        comboxsemester = new JComboBox<>(dataSemester);
        comboxsemester.setBounds(130, 250, 210, 25);
        getContentPane().add(comboxsemester);

        // Modifikasi 3
        jLabelAlamat = new JLabel("Alamat");
        jLabelAlamat.setBounds(20, 290, 100, 25);
        getContentPane().add(jLabelAlamat);
        txtAlamat = new JTextArea();
        jScrollPaneAlamat = new JScrollPane(txtAlamat);
        jScrollPaneAlamat.setBounds(130, 290, 210, 70); // 
        getContentPane().add(jScrollPaneAlamat);

        cmdclear = new JButton("Clear");
        cmdclear.setBounds(130, 370, 80, 25);
        getContentPane().add(cmdclear);

        cmdtampil = new JButton("Tampil");
        cmdtampil.setBounds(220, 370, 80, 25);
        getContentPane().add(cmdtampil);

        hasil = new JTextArea();
        jScrollPane2 = new JScrollPane(hasil);
        jScrollPane2.setBounds(370, 50, 300, 265);
        getContentPane().add(jScrollPane2);

        cmdtampil.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                cmdtampilActionPerformed(evt);
            }
        });

        cmdclear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                cmdclearActionPerformed(evt);
            }
        });
    }

    private void cmdtampilActionPerformed(java.awt.event.ActionEvent evt) {
        nama = txtname.getText();
        nim = txtnim.getText();

        // Modifikasi 4
        alamat = txtAlamat.getText();
        if (alamat.trim().isEmpty()) {  
            alamat = ""; 
        }

        matakuliah = "";
        if (cbMK1.isSelected()) {
            matakuliah = "Sistem Terdistribusi";
        }
        if (cbMK2.isSelected()) {
            if (!matakuliah.isEmpty()) {
                matakuliah += ", ";
            }
            matakuliah += "PBO";
        }

        jeniskelamin = "";
        if (rdjeniskelamin1.isSelected()) {
            jeniskelamin = "Laki-Laki";
        }
        if (rdjeniskelamin2.isSelected()) {
            jeniskelamin = "Perempuan";
        }

        if (listjurusan.getSelectedValue() != null) {
            jurusan = listjurusan.getSelectedValue().toString();
        } else {
            jurusan = "Belum Dipilih";
        }

        semester = comboxsemester.getSelectedItem().toString();

        // Modifikasi 5
        info = "Nama                : " + nama + "\n";
        info += "NIM                   : " + nim + "\n";
        info += "Jenis Kelamin  : " + jeniskelamin + "\n";
        info += "Jurusan            : " + jurusan + "\n";
        info += "Semester         : " + semester + "\n";
        info += "Mata Kuliah      : " + matakuliah + "\n"; 
        info += "Alamat              : " + alamat + ""; 

        hasil.setText(info);
        JOptionPane.showMessageDialog(null, info);
    }

    private void cmdclearActionPerformed(java.awt.event.ActionEvent evt) {
        txtname.setText("");
        txtnim.setText("");
        cbMK1.setSelected(false);
        cbMK2.setSelected(false);
        hasil.setText("");
        bgJenisKelamin.clearSelection();
        listjurusan.clearSelection();
        comboxsemester.setSelectedIndex(0);
        txtAlamat.setText("");
    }
}