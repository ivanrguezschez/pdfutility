package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JRadioButton;

import com.irs.pdfutility.gui.SplitPanel;

/**
 * Acción de opciones de división de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitOpcionesDivisionAction implements ActionListener {

    public static final String ACTION_COMMAND_DIVIDIR_INDIVIDUALES = "dividirIndividuales";
    public static final String ACTION_COMMAND_DIVIDIR_PARES_IMPARES = "dividirParesImpares";
    public static final String ACTION_COMMAND_DIVIDIR_N = "dividirN";
    public static final String ACTION_COMMAND_DIVIDIR_PAGINAS = "dividirPaginas";
    
    private final SplitPanel parent;
      
    public SplitOpcionesDivisionAction(SplitPanel parent) {
    	super();
    	
    	this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        parent.getSplitModel().resetOpcionesDivision();
        
        boolean isSelected = ((JRadioButton) event.getSource()).isSelected();
        
        if (ACTION_COMMAND_DIVIDIR_INDIVIDUALES.equalsIgnoreCase(event.getActionCommand())) {
            parent.getSplitModel().setDividirIndividuales(isSelected);
        } else if (ACTION_COMMAND_DIVIDIR_PARES_IMPARES.equalsIgnoreCase(event.getActionCommand())) {
            parent.getSplitModel().setDividirParesImpares(isSelected);
        } else if (ACTION_COMMAND_DIVIDIR_N.equalsIgnoreCase(event.getActionCommand())) {
            parent.getSplitModel().setDividirN(isSelected);
        } else if (ACTION_COMMAND_DIVIDIR_PAGINAS.equalsIgnoreCase(event.getActionCommand())) {
            parent.getSplitModel().setDividirPaginas(isSelected);
        }
        
        parent.getSplitOpcionesDivisionPanel().refresh();
    }
}
