package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFileChooser;

import com.irs.pdfutility.gui.MergePanel;

/**
 * Acción de examinar archivo de las opciones de salida de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeOpcionesSalidaExaminarAction implements ActionListener {
         
    private final MergePanel parent;
         
    public MergeOpcionesSalidaExaminarAction(MergePanel parent) {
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
            parent.getMergeModel().setCarpetaSalida(chooser.getSelectedFile().getPath());
        }
        parent.getMergeOpcionesSalidaPanel().refresh();
    }
}
