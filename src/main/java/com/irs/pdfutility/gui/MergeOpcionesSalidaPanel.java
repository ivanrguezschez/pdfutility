package com.irs.pdfutility.gui;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.List;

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
import com.irs.pdfutility.gui.action.MergeOpcionesSalidaAction;
import com.irs.pdfutility.gui.action.MergeOpcionesSalidaExaminarAction;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.model.MergeModel;
import com.irs.pdfutility.model.PdfFileInfo;

/**
 * Panel de opciones de salida  de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeOpcionesSalidaPanel extends JPanel {

    private final I18n i18n;
     
    private final MergePanel parent;
    
    private ButtonGroup bgCarpeta;
    private JRadioButton rbCarpetaOriginal;
    private JRadioButton rbCarpetaDestino;
    private JTextField tfCarpetaDestino;
    private JButton btnExaminar;
    private JCheckBox cbSobreescribir;
        
    public MergeOpcionesSalidaPanel(MergePanel parent) {
    	super();
    	
        this.i18n = I18n.getInstance();
        this.parent = parent;
        initComponents();
    }
       
    private void initComponents() {
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(i18n.getMessage("opcionesSalida.panel.title")), 
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        setLayout(new GridBagLayout());
                
        MergeOpcionesSalidaAction opcionesSalidaAction = new MergeOpcionesSalidaAction(parent);
        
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

        btnExaminar = new JButton();
        btnExaminar.setIcon(new ImageIcon(i18n.getResource("icon.open.16")));
        btnExaminar.setText(i18n.getMessage("button.examinar"));
        btnExaminar.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnExaminar.addActionListener(new MergeOpcionesSalidaExaminarAction(parent));
        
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
        gridBagConstraints.gridheight = 3;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        add(lblCarpeta, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 0);
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        add(rbCarpetaOriginal, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        add(rbCarpetaDestino, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        add(tfCarpetaDestino, gridBagConstraints);
                
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 0);
        add(btnExaminar, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(cbSobreescribir, gridBagConstraints);
    }

    public JButton getBtnExaminar() {
        return btnExaminar;
    }

    public void refresh() {
        MergeModel mergeModel = parent.getMergeModel();
        List<PdfFileInfo> archivos = mergeModel.getArchivos();

        if (rbCarpetaOriginal.isSelected()) {
            mergeModel.setCarpetaOriginal(Boolean.TRUE);
            mergeModel.setCarpetaSalida(null);
            rbCarpetaOriginal.setText(i18n.getMessage("radioButton.salida.carpeta.original"));

            if (archivos != null && !archivos.isEmpty()) {
                // Establezco como carpeta de salida la del último archivo de la tabla
                mergeModel.setCarpetaSalida(archivos.get(archivos.size() - 1).getPath());
                rbCarpetaOriginal.setText(i18n.getMessage("radioButton.salida.carpeta.original") + " (" + mergeModel.getCarpetaSalida() + ")");
            }

            mergeModel.setCarpetaDestino(Boolean.FALSE);
            btnExaminar.setEnabled(Boolean.FALSE);
            tfCarpetaDestino.setText(null);
        } else if (rbCarpetaDestino.isSelected()) {
            mergeModel.setCarpetaDestino(Boolean.TRUE);
            if (mergeModel.getCarpetaSalida() == null && archivos != null && !archivos.isEmpty()) {
                // Establezco como carpeta de salida la del último archivo de la tabla si previamente no se seleccionó una carpeta de salida
                mergeModel.setCarpetaSalida(archivos.get(archivos.size() - 1).getPath());
            }
            btnExaminar.setEnabled(Boolean.TRUE);
            tfCarpetaDestino.setText(mergeModel.getCarpetaSalida());

            mergeModel.setCarpetaOriginal(Boolean.FALSE);
            rbCarpetaOriginal.setText(i18n.getMessage("radioButton.salida.carpeta.original"));
        }

        mergeModel.setSobreescribir(cbSobreescribir.isSelected());
    }
}
