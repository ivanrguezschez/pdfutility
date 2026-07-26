package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JCheckBox;
import javax.swing.JRadioButton;

import com.irs.pdfutility.Const;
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
        parent.getMergeModel().resetOpcionesSalida();
                                  
        if (Const.ACTION_COMMAND_CARPETA_ORIGINAL.equalsIgnoreCase(event.getActionCommand())) {
            parent.getMergeModel().setCarpetaOriginal(((JRadioButton) event.getSource()).isSelected());
        } else if (Const.ACTION_COMMAND_CARPETA_DESTINO.equalsIgnoreCase(event.getActionCommand())) {
            parent.getMergeModel().setCarpetaDestino(((JRadioButton) event.getSource()).isSelected());
        } else if (Const.ACTION_COMMAND_SOBREESCRIBIR.equalsIgnoreCase(event.getActionCommand())) {
            parent.getMergeModel().setSobreescribir(((JCheckBox) event.getSource()).isSelected());
        }
        
        parent.getMergeOpcionesSalidaPanel().refresh();
    }
}
