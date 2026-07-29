package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFileChooser;

import com.irs.pdfutility.gui.SplitPanel;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.model.SplitModel;

/**
 * Acción de examinar archivo de las opciones de salida de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitOpcionesSalidaExaminarAction implements ActionListener {

    private final I18n i18n;

    private final SplitPanel parent;
         
    public SplitOpcionesSalidaExaminarAction(SplitPanel parent) {
    	super();

        this.i18n = I18n.getInstance();
    	this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        SplitModel splitModel = parent.getSplitModel();

        // Crea un selector de archivo usando la última ruta (carpeta salida) seleccionada,
        // si es null la ruta por defecto es el directorio por defecto del usuario (Documentos en Windows y user.home en unix)
        JFileChooser chooser = new JFileChooser(splitModel.getCarpetaSalida());
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setDialogTitle(i18n.getMessage("filechooser.split.examinar"));

        int returnVal = chooser.showOpenDialog(parent);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            splitModel.setCarpetaSalida(chooser.getSelectedFile().getPath());
        }
        parent.getSplitOpcionesSalidaPanel().refresh();
    }
}
