package week_05;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.security.cert.X509Certificate;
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

public class frm_SSL extends JFrame {

    private X509Certificate certificate;
    private JTextField txt_cn;
    private JTextField txt_o;
    private JTextField txt_ou;
    private JTextField txt_l;
    private JTextField txt_st;
    private JTextField txt_c;
    private JButton btn_generate;
    private JButton btn_save;
    private JTextArea txt_info;
    private JTextArea txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("X.509 Certificate");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        JLabel lblTitle = new JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1.0;
        mainPanel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("CN (tên miền):"), gbc);

        txt_cn = new JTextField("lab5.local", 18);
        gbc.gridx = 1;
        gbc.weightx = 0.5;
        mainPanel.add(txt_cn, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("O (tổ chức):"), gbc);

        txt_o = new JTextField("Truong Dai hoc", 20);
        gbc.gridx = 3;
        gbc.weightx = 0.5;
        mainPanel.add(txt_o, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("OU (đơn vị):"), gbc);

        txt_ou = new JTextField("Khoa CNTT", 18);
        gbc.gridx = 1;
        gbc.weightx = 0.5;
        mainPanel.add(txt_ou, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("L (thành phố):"), gbc);

        txt_l = new JTextField("Ho Chi Minh", 20);
        gbc.gridx = 3;
        gbc.weightx = 0.5;
        mainPanel.add(txt_l, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("ST (tỉnh):"), gbc);

        txt_st = new JTextField("Ho Chi Minh", 18);
        gbc.gridx = 1;
        gbc.weightx = 0.5;
        mainPanel.add(txt_st, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("C (quốc gia):"), gbc);

        txt_c = new JTextField("VN", 6);
        gbc.gridx = 3;
        gbc.weightx = 0.5;
        mainPanel.add(txt_c, gbc);

        gbc.gridy = 4;
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_generate = new JButton("Generate Certificate");
        btn_save = new JButton("Save Certificate");
        btnPanel.add(btn_generate);
        btnPanel.add(btn_save);
        mainPanel.add(btnPanel, gbc);

        Font monoFont = new Font("Monospaced", Font.PLAIN, 12);

        gbc.gridwidth = 1;
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        mainPanel.add(new JLabel("Thông tin:"), gbc);

        txt_info = new JTextArea(6, 48);
        txt_info.setLineWrap(true);
        txt_info.setWrapStyleWord(true);
        txt_info.setEditable(false);
        txt_info.setFont(monoFont);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        gbc.weighty = 0.4;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(txt_info), gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(new JLabel("PEM:"), gbc);

        txt_certificate = new JTextArea(8, 48);
        txt_certificate.setLineWrap(false);
        txt_certificate.setEditable(false);
        txt_certificate.setFont(monoFont);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        gbc.weighty = 0.6;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(new JScrollPane(txt_certificate), gbc);

        lbl_status = new JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        gbc.gridy = 7;
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(lbl_status, gbc);

        btn_generate.addActionListener(e -> btn_generateActionPerformed());
        btn_save.addActionListener(e -> btn_saveActionPerformed());

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainPanel, BorderLayout.CENTER);
        pack();
        setMinimumSize(getSize());
    }

    private void btn_generateActionPerformed() {
        try {
            certificate = SSLUtil.generate(
                    txt_cn.getText(),
                    txt_o.getText(),
                    txt_ou.getText(),
                    txt_l.getText(),
                    txt_st.getText(),
                    txt_c.getText()
            );
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed() {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}