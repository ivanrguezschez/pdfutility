package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JCheckBox;
import javax.swing.JRadioButton;

import com.irs.pdfutility.Const;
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
        parent.getSplitModel().resetOpcionesSalida();
                                  
        if (Const.ACTION_COMMAND_CARPETA_ORIGINAL.equalsIgnoreCase(event.getActionCommand())) {
            parent.getSplitModel().setCarpetaOriginal(((JRadioButton) event.getSource()).isSelected());
        } else if (Const.ACTION_COMMAND_CARPETA_DESTINO.equalsIgnoreCase(event.getActionCommand())) {
            parent.getSplitModel().setCarpetaDestino(((JRadioButton) event.getSource()).isSelected());
        } else if (Const.ACTION_COMMAND_SOBREESCRIBIR.equalsIgnoreCase(event.getActionCommand())) {
            parent.getSplitModel().setSobreescribir(((JCheckBox) event.getSource()).isSelected());
        }
        
        parent.getSplitOpcionesSalidaPanel().refresh();
    }
}
