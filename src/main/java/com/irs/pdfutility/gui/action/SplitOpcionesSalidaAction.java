package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.irs.pdfutility.gui.SplitPanel;

/**
 * Acción de opciones de salida de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitOpcionesSalidaAction implements ActionListener {
         
    private final SplitPanel parent;
      
    public SplitOpcionesSalidaAction(SplitPanel parent) {
    	super();
    	
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        parent.getSplitOpcionesSalidaPanel().refresh();
    }
}
