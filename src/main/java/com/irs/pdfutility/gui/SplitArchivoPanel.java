package com.irs.pdfutility.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.gui.action.SplitArchivoExaminarAction;
import com.irs.pdfutility.i18n.I18n;

/**
 * Panel de archivo de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitArchivoPanel extends JPanel {

    private static final Dimension DIMENSION_VALUE = new Dimension(400, 20);
    
    private static final CompoundBorder BORDER_VALUE = 
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0)), 
                BorderFactory.createEmptyBorder(2, 2, 2, 2));
    
    private final I18n i18n;
    
    private final SplitPanel parent;
    
    private JLabel lblNombre;
    private JLabel lblRuta;
    private JLabel lblPaginas;
    private JLabel lblNombreValor;
    private JLabel lblRutaValor;
    private JLabel lblPaginasValor;
    private JButton btnExaminar;
    
    public SplitArchivoPanel(SplitPanel parent) {
    	super();
    	
        this.i18n = I18n.getInstance();
        this.parent = parent;
        
        initComponents();
    }
    
    private void initComponents() {
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(i18n.getMessage("archivo.panel.title")), 
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        setLayout(new GridBagLayout());
                
        lblNombre = new JLabel(i18n.getMessage("label.nombre"));
        
        lblRuta = new JLabel(i18n.getMessage("label.ruta"));
        
        lblPaginas = new JLabel(i18n.getMessage("label.paginas"));
        
        lblNombreValor = new JLabel();
        lblNombreValor.setBorder(BORDER_VALUE);
        lblNombreValor.setPreferredSize(DIMENSION_VALUE);
                
        lblRutaValor = new JLabel();
        lblRutaValor.setBorder(BORDER_VALUE);
        lblRutaValor.setPreferredSize(DIMENSION_VALUE);
        
        lblPaginasValor = new JLabel();
        lblPaginasValor.setBorder(BORDER_VALUE);
        lblPaginasValor.setPreferredSize(DIMENSION_VALUE);
        
        btnExaminar = new JButton();
        btnExaminar.setIcon(new ImageIcon(i18n.getResource("icon.open.16")));
        btnExaminar.setText(i18n.getMessage("button.examinar"));
        btnExaminar.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnExaminar.addActionListener(new SplitArchivoExaminarAction(parent));
          
        GridBagConstraints gridBagConstraints;

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.insets = new Insets(0, 0, 5, 5);
        add(lblNombre, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.insets = new Insets(0, 0, 5, 5);
        add(lblRuta, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.insets = new Insets(0, 0, 0, 5);
        add(lblPaginas, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(0, 0, 5, 10);
        add(lblNombreValor, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(0, 0, 5, 10);
        add(lblRutaValor, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(0, 0, 0, 10);
        add(lblPaginasValor, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 3;
        gridBagConstraints.anchor = GridBagConstraints.NORTH;
        add(btnExaminar, gridBagConstraints);
    }
       
    public void update() {
        lblNombreValor.setText(parent.getSplitModel().getNombre());
        lblRutaValor.setText(parent.getSplitModel().getRuta());
        lblPaginasValor.setText(String.valueOf(parent.getSplitModel().getPaginas()));
        if (lblNombreValor.getText() != null && lblRutaValor.getText() != null && lblPaginasValor.getText() != null) {
            parent.getExecuteButtonPanel().enabledButtonExecute();
        }
    }
}
