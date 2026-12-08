package week_05;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class frm_Menu extends JFrame {

    private JButton btn_md5;
    private JButton btn_sha;
    private JButton btn_file;
    private JButton btn_ssl;
    private JButton btn_bcrypt;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 5 - Hàm băm");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        mainPanel.add(lblTitle, gbc);

        JLabel lblSub = new JLabel("Chọn bài để mở form tương ứng:");
        gbc.gridy = 1;
        mainPanel.add(lblSub, gbc);

        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        btn_md5 = new JButton("5.1 MD5");
        btn_sha = new JButton("5.2 SHA");
        btn_file = new JButton("5.3 File Hash");
        btn_ssl = new JButton("5.4 Chứng chỉ X.509");
        btn_bcrypt = new JButton("5.5 BCrypt");
        btn_sql = new JButton("Kết nối SQL Server");
        btn_history = new JButton("Xem lịch sử băm");

        gridPanel.add(btn_md5);
        gridPanel.add(btn_sha);
        gridPanel.add(btn_file);
        gridPanel.add(btn_ssl);
        gridPanel.add(btn_bcrypt);
        gridPanel.add(btn_sql);
        gridPanel.add(btn_history);
        gridPanel.add(new JLabel());
        gridPanel.add(new JLabel());

        gbc.gridy = 2;
        gbc.insets = new Insets(10, 6, 6, 6);
        mainPanel.add(gridPanel, gbc);

        btn_md5.addActionListener(e -> new frm_MD5().setVisible(true));
        btn_sha.addActionListener(e -> new frm_SHA().setVisible(true));
        btn_file.addActionListener(e -> new frm_FileHash().setVisible(true));
        btn_ssl.addActionListener(e -> new frm_SSL().setVisible(true));
        btn_bcrypt.addActionListener(e -> new frm_BCrypt().setVisible(true));
        btn_sql.addActionListener(e -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainPanel, BorderLayout.CENTER);
        pack();
        setMinimumSize(getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}