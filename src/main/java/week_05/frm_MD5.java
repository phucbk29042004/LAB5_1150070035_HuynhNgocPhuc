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
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frm_MD5 extends JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_md5;
    private JTextField txt_hash;
    private JLabel lbl_status;

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("MD5 Hash");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        JLabel lblTitle = new JLabel("HÀM BĂM MD5");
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

        txt_plaintext = new JTextArea(3, 42);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        JScrollPane scrollPlain = new JScrollPane(txt_plaintext);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        mainPanel.add(scrollPlain, gbc);

        gbc.gridy = 2;
        gbc.gridx = 1;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_md5 = new JButton("MD5 Hash");
        actionPanel.add(btn_md5);
        JLabel lblNote = new JLabel("   (kết quả: 128 bit = 32 ký tự HEX)");
        actionPanel.add(lblNote);
        mainPanel.add(actionPanel, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("MD5:"), gbc);

        txt_hash = new JTextField(42);
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        mainPanel.add(txt_hash, gbc);

        lbl_status = new JLabel("Nhập văn bản rồi bấm MD5 Hash.");
        gbc.gridy = 4;
        gbc.gridx = 1;
        mainPanel.add(lbl_status, gbc);

        btn_md5.addActionListener(e -> btn_md5ActionPerformed());

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainPanel, BorderLayout.CENTER);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_md5ActionPerformed() {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. "
                    + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_MD5().setVisible(true));
    }
}