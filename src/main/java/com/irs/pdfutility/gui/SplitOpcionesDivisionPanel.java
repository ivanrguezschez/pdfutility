package com.irs.pdfutility.gui;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import com.irs.pdfutility.gui.action.DividirNFocus;
import com.irs.pdfutility.gui.action.DividirPaginasFocus;
import com.irs.pdfutility.gui.action.SplitOpcionesDivisionAction;
import com.irs.pdfutility.i18n.I18n;

/**
 * Panel de opciones de división de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class SplitOpcionesDivisionPanel extends JPanel {

    private final I18n i18n;
     
    private final SplitPanel parent;
     
    private ButtonGroup bgDivision;
    private JRadioButton rbDividirIndividuales;
    private JRadioButton rbDividirParesImpares;
    private JRadioButton rbDividirN;
    private JRadioButton rbDividirPaginas;
    private JTextField tfDividirN;
    private JTextField tfDividirPaginas;
    
    public SplitOpcionesDivisionPanel(SplitPanel parent) {
    	super();
    	
        this.i18n = I18n.getInstance();
        this.parent = parent;
        initComponents();
    }
       
    private void initComponents() {
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(i18n.getMessage("opcionesDivision.panel.title")), 
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
               
        JPanel panelContenedor = new JPanel();
        panelContenedor.setLayout(new GridBagLayout());
        
        SplitOpcionesDivisionAction opcionesDivisionAction = new SplitOpcionesDivisionAction(parent);
        
        rbDividirIndividuales = new JRadioButton();
        rbDividirIndividuales.setText(i18n.getMessage("radioButton.dividir.individuales"));
        rbDividirIndividuales.setSelected(true);
        rbDividirIndividuales.setActionCommand(SplitOpcionesDivisionAction.ACTION_COMMAND_DIVIDIR_INDIVIDUALES);
        rbDividirIndividuales.addActionListener(opcionesDivisionAction);
        
        rbDividirParesImpares = new JRadioButton();
        rbDividirParesImpares.setText(i18n.getMessage("radioButton.dividir.paresImpares"));
        rbDividirParesImpares.setActionCommand(SplitOpcionesDivisionAction.ACTION_COMMAND_DIVIDIR_PARES_IMPARES);
        rbDividirParesImpares.addActionListener(opcionesDivisionAction);
        
        rbDividirN = new JRadioButton();
        rbDividirN.setText(i18n.getMessage("radioButton.dividir.n"));
        rbDividirN.setActionCommand(SplitOpcionesDivisionAction.ACTION_COMMAND_DIVIDIR_N);
        rbDividirN.addActionListener(opcionesDivisionAction);
        
        rbDividirPaginas = new JRadioButton();
        rbDividirPaginas.setText(i18n.getMessage("radioButton.dividir.paginas"));
        rbDividirPaginas.setActionCommand(SplitOpcionesDivisionAction.ACTION_COMMAND_DIVIDIR_PAGINAS);
        rbDividirPaginas.addActionListener(opcionesDivisionAction);
        
        bgDivision = new ButtonGroup();
        bgDivision.add(rbDividirIndividuales);
        bgDivision.add(rbDividirParesImpares);
        bgDivision.add(rbDividirN);
        bgDivision.add(rbDividirPaginas);
        
        tfDividirN = new JTextField(10);
        tfDividirN.addFocusListener(new DividirNFocus(parent));
        tfDividirPaginas = new JTextField(10);
        tfDividirPaginas.addFocusListener(new DividirPaginasFocus(parent));
        
        refresh();
                        
        GridBagConstraints gridBagConstraints;
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        panelContenedor.add(rbDividirIndividuales, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 5);        
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        panelContenedor.add(rbDividirN, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        panelContenedor.add(tfDividirN, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);        
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;        
        panelContenedor.add(rbDividirParesImpares, gridBagConstraints);
                
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 5);        
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;        
        panelContenedor.add(rbDividirPaginas, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;            
        panelContenedor.add(tfDividirPaginas, gridBagConstraints);
        
        setLayout(new BorderLayout());
        add(panelContenedor, BorderLayout.LINE_START);
    }
 
    public JRadioButton getRbDividirN() {
        return rbDividirN;
    }

    public JTextField getTfDividirN() {
        return tfDividirN;
    }
        
    public JRadioButton getRbDividirPaginas() {
        return rbDividirPaginas;
    }

    public JTextField getTfDividirPaginas() {
        return tfDividirPaginas;
    }
        
    public void refresh() {
        parent.getSplitModel().resetOpcionesDivision();
        if (rbDividirIndividuales.isSelected()) {
            parent.getSplitModel().setDividirIndividuales(true);
            tfDividirN.setText(null);
            tfDividirN.setEditable(false);
            tfDividirPaginas.setText(null);
            tfDividirPaginas.setEditable(false);
        } else if (rbDividirParesImpares.isSelected()) {
            parent.getSplitModel().setDividirParesImpares(true);
            tfDividirN.setText(null);
            tfDividirN.setEditable(false);
            tfDividirPaginas.setText(null);
            tfDividirPaginas.setEditable(false);
        } else if (rbDividirN.isSelected()) {
            parent.getSplitModel().setDividirN(true);
            tfDividirPaginas.setText(null);
            tfDividirPaginas.setEditable(false);
            tfDividirN.setEditable(true);
            tfDividirN.requestFocus();
        } else if (rbDividirPaginas.isSelected()) {
            parent.getSplitModel().setDividirPaginas(true);
            tfDividirN.setText(null);
            tfDividirN.setEditable(false);
            tfDividirPaginas.setEditable(true);
            tfDividirPaginas.requestFocus();
        } else {
            // Valores por defecto
            parent.getSplitModel().setDividirIndividuales(true);
            tfDividirN.setText(null);
            tfDividirN.setEditable(false);
            tfDividirPaginas.setText(null);
            tfDividirPaginas.setEditable(false);
        }
    }
}
