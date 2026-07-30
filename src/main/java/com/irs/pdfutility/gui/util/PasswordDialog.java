package com.irs.pdfutility.gui.util;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.i18n.I18n;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PasswordDialog extends JDialog {

    private final I18n i18n;

    private String fileName;
    private String password;

    private JLabel lblFileName;
    private JLabel lblPassword;
    private JPasswordField tfPassword;
    private JButton btnAceptar;
    private JButton btnCancelar;

    public PasswordDialog(JFrame parent, boolean modal, String fileName) {
        super(parent, modal);

        this.i18n = I18n.getInstance();
        this.fileName = fileName;
        this.password = null;

        initComponents();
    }

    private void initComponents() {
        // Oculta el diálogo pero no cierra el JFrame que lo contiene
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(i18n.getMessage("password.dialog.title"));
        //setLocationRelativeTo(this.getParent());

        JPanel panelContenedor = new JPanel();
        panelContenedor.setBorder(BorderFactory.createEmptyBorder(11, 11, 10, 10));
        panelContenedor.setLayout(new GridBagLayout());

        lblFileName = new JLabel(i18n.getMessage("password.dialog.message", new Object[] { this.fileName }));
        lblPassword = new JLabel(i18n.getMessage("label.password"));
        tfPassword = new JPasswordField(20);

        btnAceptar = new JButton();
        btnAceptar.setText(i18n.getMessage("button.aceptar"));
        btnAceptar.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tfPassword.getPassword() != null && tfPassword.getPassword().length > 0) {
                    //splitModel.setPassword(new String(tfPassword.getPassword()));
                    setPassword(new String(tfPassword.getPassword()));
                }
                dispose();
            }
        });

        btnCancelar = new JButton();
        btnCancelar.setText(i18n.getMessage("button.cancelar"));
        btnCancelar.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //splitModel.setPassword(null);
                setPassword(null);
                dispose();
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new java.awt.Insets(0, 0, 15, 0);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        panelContenedor.add(lblFileName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new java.awt.Insets(0, 0, 0, 5);
        gbc.anchor = java.awt.GridBagConstraints.WEST;
        panelContenedor.add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.insets = new java.awt.Insets(0, 0, 0, 0);
        panelContenedor.add(tfPassword, gbc);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new BoxLayout(buttonPane, BoxLayout.LINE_AXIS));
        buttonPane.add(Box.createHorizontalGlue());
        buttonPane.add(btnAceptar);
        buttonPane.add(Box.createRigidArea(new Dimension(10, 0)));
        buttonPane.add(btnCancelar);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.insets = new java.awt.Insets(15, 0, 0, 0);
        gbc.anchor = java.awt.GridBagConstraints.EAST;
        panelContenedor.add(buttonPane, gbc);

        getContentPane().add(panelContenedor);

        pack();
        // Centra el diálogo en la pantalla
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
