package com.irs.pdfutility.gui;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.gui.action.SplitOpcionesSalidaAction;
import com.irs.pdfutility.gui.action.SplitOpcionesSalidaExaminarAction;
import com.irs.pdfutility.i18n.I18n;

/**
 * Panel de opciones de salida  de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class SplitOpcionesSalidaPanel extends JPanel {

    private final I18n i18n;
     
    private final SplitPanel parent;
    
    private ButtonGroup bgCarpeta;
    private JRadioButton rbCarpetaOriginal;
    private JRadioButton rbCarpetaDestino;
    private JTextField tfCarpetaDestino;
    private JButton btnExaminar;
    private JCheckBox cbSobreescribir;
        
    public SplitOpcionesSalidaPanel(SplitPanel parent) {
    	super();
    	
        this.i18n = I18n.getInstance();
        this.parent = parent;
        initComponents();
    }
       
    private void initComponents() {
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(i18n.getMessage("opcionesSalida.panel.title")), 
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
               
        JPanel panelContenedor = new JPanel();
        panelContenedor.setLayout(new GridBagLayout());
                
        SplitOpcionesSalidaAction opcionesSalidaAction = new SplitOpcionesSalidaAction(parent);
        
        JLabel lblCarpeta = new JLabel(i18n.getMessage("label.salida.carpeta"));
        
        rbCarpetaOriginal = new JRadioButton();
        rbCarpetaOriginal.setSelected(true);
        rbCarpetaOriginal.setText(i18n.getMessage("radioButton.salida.carpeta.original"));
        rbCarpetaOriginal.setActionCommand(Const.ACTION_COMMAND_CARPETA_ORIGINAL);
        rbCarpetaOriginal.addActionListener(opcionesSalidaAction);
                        
        rbCarpetaDestino = new JRadioButton();
        rbCarpetaDestino.setText(i18n.getMessage("radioButton.salida.carpeta.destino"));
        rbCarpetaDestino.setActionCommand(Const.ACTION_COMMAND_CARPETA_DESTINO);
        rbCarpetaDestino.addActionListener(opcionesSalidaAction);
        
        bgCarpeta = new ButtonGroup();
        bgCarpeta.add(rbCarpetaOriginal);
        bgCarpeta.add(rbCarpetaDestino);
        
        tfCarpetaDestino = new JTextField(75);
        tfCarpetaDestino.setEditable(false);
        //tfCarpetaDestino.setEnabled(false);
                
        btnExaminar = new JButton();
        btnExaminar.setIcon(new ImageIcon(i18n.getResource("icon.open.16")));
        btnExaminar.setText(i18n.getMessage("button.examinar"));
        btnExaminar.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnExaminar.addActionListener(new SplitOpcionesSalidaExaminarAction(parent));
        
        cbSobreescribir = new JCheckBox();
        cbSobreescribir.setText(i18n.getMessage("checkBox.salida.sobreescribir"));
        cbSobreescribir.setSelected(true);
        cbSobreescribir.setActionCommand(Const.ACTION_COMMAND_SOBREESCRIBIR);
        cbSobreescribir.addActionListener(opcionesSalidaAction);
        
        refresh();
         
        GridBagConstraints gridBagConstraints;
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.gridheight = 3;
        panelContenedor.add(lblCarpeta, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 0);        
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.gridwidth = 2;
        panelContenedor.add(rbCarpetaOriginal, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 0);        
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.gridwidth = 2;
        panelContenedor.add(rbCarpetaDestino, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);        
        panelContenedor.add(tfCarpetaDestino, gridBagConstraints);
                
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 0);        
        panelContenedor.add(btnExaminar, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;            
        gridBagConstraints.gridwidth = 3;
        panelContenedor.add(cbSobreescribir, gridBagConstraints);

        setLayout(new BorderLayout());
        add(panelContenedor, BorderLayout.LINE_START);
    }

    public JButton getBtnExaminar() {
        return btnExaminar;
    }
    
    public void refresh() {
        parent.getSplitModel().resetOpcionesSalida();
        
        if (rbCarpetaOriginal.isSelected()) {
            parent.getSplitModel().setCarpetaOriginal(true);
            parent.getSplitModel().setCarpetaSalida(parent.getSplitModel().getRuta());
            btnExaminar.setEnabled(false);
            tfCarpetaDestino.setText(null);
        } else if (rbCarpetaDestino.isSelected()) {
            parent.getSplitModel().setCarpetaDestino(true);
            parent.getSplitModel().setCarpetaSalida(parent.getSplitModel().getCarpetaSalida());
            btnExaminar.setEnabled(true);
            tfCarpetaDestino.setText(parent.getSplitModel().getCarpetaSalida());
        } else {
            // Valores por defecto
            parent.getSplitModel().setCarpetaOriginal(true);
            parent.getSplitModel().setCarpetaSalida(parent.getSplitModel().getRuta());
            btnExaminar.setEnabled(false);
            tfCarpetaDestino.setText(null);
        }
        parent.getSplitModel().setSobreescribir(cbSobreescribir.isSelected());
    }
}
