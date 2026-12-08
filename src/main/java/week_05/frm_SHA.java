package week_05;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class frm_SHA extends JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_sha;
    private JTextArea txt_sha1;
    private JTextArea txt_sha256;
    private JTextArea txt_sha512;
    private JLabel lbl_status;

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("SHA Hash");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        JLabel lblTitle = new JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("Plaintext:"), gbc);

        txt_plaintext = new JTextArea(2, 46);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(txt_plaintext), gbc);

        gbc.gridy = 2;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_sha = new JButton("SHA Hash");
        btnPanel.add(btn_sha);
        mainPanel.add(btnPanel, gbc);

        Font monoFont = new Font("Monospaced", Font.PLAIN, 12);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("SHA-1:"), gbc);

        txt_sha1 = new JTextArea(2, 46);
        txt_sha1.setLineWrap(true);
        txt_sha1.setEditable(false);
        txt_sha1.setFont(monoFont);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(txt_sha1), gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(new JLabel("SHA-256:"), gbc);

        txt_sha256 = new JTextArea(2, 46);
        txt_sha256.setLineWrap(true);
        txt_sha256.setEditable(false);
        txt_sha256.setFont(monoFont);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(txt_sha256), gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(new JLabel("SHA-512:"), gbc);

        txt_sha512 = new JTextArea(3, 46);
        txt_sha512.setLineWrap(true);
        txt_sha512.setEditable(false);
        txt_sha512.setFont(monoFont);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(txt_sha512), gbc);

        lbl_status = new JLabel("Nhập văn bản rồi bấm SHA Hash.");
        gbc.gridy = 6;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(lbl_status, gbc);

        btn_sha.addActionListener(e -> btn_shaActionPerformed());

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainPanel, BorderLayout.CENTER);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_shaActionPerformed() {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}