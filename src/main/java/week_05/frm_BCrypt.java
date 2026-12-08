package week_05;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frm_BCrypt extends JFrame {

    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_hash;
    private JButton btn_verify;
    private JTextArea txt_hash;
    private JButton btn_register;
    private JButton btn_login;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("BCrypt Password");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("BĂM MẬT KHẨU BẰNG BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("Username:"), gbc);

        txt_user = new JTextField("sinhvien01", 24);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(txt_user, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("Password:"), gbc);

        txt_password = new JPasswordField(24);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(txt_password, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("(ít nhất 8 ký tự)"), gbc);

        gbc.gridy = 3;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        JPanel hashBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_hash = new JButton("Hash Password");
        btn_verify = new JButton("Verify Password");
        hashBtnPanel.add(btn_hash);
        hashBtnPanel.add(btn_verify);
        mainPanel.add(hashBtnPanel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        mainPanel.add(new JLabel("BCrypt hash:"), gbc);

        txt_hash = new JTextArea(2, 46);
        txt_hash.setLineWrap(true);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(txt_hash), gbc);

        gbc.gridy = 5;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        JPanel sqlBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_register = new JButton("Register SQL");
        btn_login = new JButton("Login SQL");
        sqlBtnPanel.add(btn_register);
        sqlBtnPanel.add(btn_login);
        mainPanel.add(sqlBtnPanel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("Kết quả:"), gbc);

        lbl_result = new JLabel(" ");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        mainPanel.add(lbl_result, gbc);

        lbl_status = new JLabel("Nhập mật khẩu rồi bấm Hash Password.");
        gbc.gridy = 7;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        mainPanel.add(lbl_status, gbc);

        btn_hash.addActionListener(e -> btn_hashActionPerformed());
        btn_verify.addActionListener(e -> btn_verifyActionPerformed());
        btn_register.addActionListener(e -> btn_registerActionPerformed());
        btn_login.addActionListener(e -> btn_loginActionPerformed());

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainPanel, BorderLayout.CENTER);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_hashActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText(" ");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText(" ");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(), "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(), "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}