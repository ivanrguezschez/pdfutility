package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
        parent.getSplitOpcionesDivisionPanel().refresh();
    }
}
