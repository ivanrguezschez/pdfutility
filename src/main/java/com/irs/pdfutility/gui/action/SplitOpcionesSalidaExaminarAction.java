package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFileChooser;

import com.irs.pdfutility.gui.SplitPanel;

/**
 * Acción de examinar archivo de las opciones de salida de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitOpcionesSalidaExaminarAction implements ActionListener {
    
    private final SplitPanel parent;
         
    public SplitOpcionesSalidaExaminarAction(SplitPanel parent) {
    	super();

    	this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);

        int returnVal = chooser.showOpenDialog(parent);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            parent.getSplitModel().setCarpetaSalida(chooser.getSelectedFile().getPath());
        }
        parent.getSplitOpcionesSalidaPanel().refresh();
    }
}
