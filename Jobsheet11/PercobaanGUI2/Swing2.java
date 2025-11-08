package Jobsheet11.PercobaanGUI2;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;

public class Swing2 extends javax.swing.JFrame {

    private JTabbedPane jTabbedPane1;
    private JPanel jPanel1, jPanel2, jPanel3;
    private JTable jTable1;
    private JScrollPane jScrollPane1;
    private JTree jTree1;
    private JScrollPane jScrollPane2;
    private JLabel jLabel2;
    private JTextField txtturunan;
    private JButton cmdtambah;
    // Modifikasi 1
    private JTable jTableH1;
    private JScrollPane jScrollPaneH1;

    private DefaultTreeModel dt;
    private DefaultMutableTreeNode root;

    public Swing2() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Percobaan 5 - JTabPane, JTree, JTable");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        jTabbedPane1 = new JTabbedPane();

        // Modifikasi 2
        jPanel1 = new JPanel();
        jPanel1.setLayout(new BorderLayout()); 
        String[] columnNamesH1 = {"No", "Prodi", "Jenjang"};
        Object[][] dataH1 = {
            {"1", "D4 Teknik Informatika", "D4"},
            {"2", "D3 Manajemen Informatika", "D3"},
            {"3", "D4 Teknik Telekomunikasi", "D4"}
        };
        
        jTableH1 = new JTable(dataH1, columnNamesH1);
        jScrollPaneH1 = new JScrollPane(jTableH1);
        jPanel1.add(jScrollPaneH1, BorderLayout.CENTER);
        jTabbedPane1.addTab("Halaman 1", jPanel1);

        // Modifikasi 3
        jPanel2 = new JPanel();
        jPanel2.setLayout(new BorderLayout());
        String[] columnNames = {"ID", "Nama", "Status"};
        Object[][] data = {
            {"01", "Root", "A"},
            {"02", "Bapak", "B"},
            {"03", "Anak 1", "C"}
        };
        jTable1 = new JTable(data, columnNames);
        jScrollPane1 = new JScrollPane(jTable1);
        jPanel2.add(jScrollPane1, BorderLayout.CENTER);
        jTabbedPane1.addTab("Halaman 2", jPanel2);

        jPanel3 = new JPanel();
        jPanel3.setLayout(new BorderLayout());

        root = new DefaultMutableTreeNode("root");
        dt = new DefaultTreeModel(root);
        jTree1 = new JTree(dt);
        jScrollPane2 = new JScrollPane(jTree1);
        jPanel3.add(jScrollPane2, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();
        jLabel2 = new JLabel("Masukan Pewaris/Turunan:");
        inputPanel.add(jLabel2);

        txtturunan = new JTextField(15);
        inputPanel.add(txtturunan);

        cmdtambah = new JButton("Tambah");
        inputPanel.add(cmdtambah);

        jPanel3.add(inputPanel, BorderLayout.SOUTH);
        jTabbedPane1.addTab("Halaman 3", jPanel3);

        add(jTabbedPane1);

        cmdtambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                cmdtambahActionPerformed(evt);
            }
        });
    }

    private void cmdtambahActionPerformed(java.awt.event.ActionEvent evt) {
        DefaultMutableTreeNode admin = new DefaultMutableTreeNode(txtturunan.getText());
        DefaultMutableTreeNode set = (DefaultMutableTreeNode) jTree1.getLastSelectedPathComponent();
        
        if (set == null) {
            set = root;
        }

        DefaultTreeModel dt;
        dt = (DefaultTreeModel) jTree1.getModel();
        dt.insertNodeInto(admin, set, set.getChildCount());
    }
}