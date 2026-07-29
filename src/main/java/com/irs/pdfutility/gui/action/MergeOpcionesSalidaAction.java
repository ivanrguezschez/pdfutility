package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.irs.pdfutility.gui.MergePanel;

/**
 * Acción de opciones de salida de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeOpcionesSalidaAction implements ActionListener {
        
    private final MergePanel parent;
      
    public MergeOpcionesSalidaAction(MergePanel parent) {
    	super();
    	
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        parent.getMergeOpcionesSalidaPanel().refresh();
    }
}
