package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;

import javax.swing.JFileChooser;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.model.MergeModel;

/**
 * Acción de examinar archivo de las opciones de salida de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeOpcionesSalidaExaminarAction extends MergeArchivoBaseAction {

    public MergeOpcionesSalidaExaminarAction(MergePanel parent) {
        super(parent);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        MergeModel mergeModel = parent.getMergeModel();

        // Crea un selector de archivo usando la última ruta (carpeta salida) seleccionada,
        // si es null la ruta por defecto es el directorio por defecto del usuario (Documentos en Windows y user.home en unix)
        JFileChooser chooser = new JFileChooser(mergeModel.getCarpetaSalida());
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.setDialogTitle(i18n.getMessage("filechooser.merge.examinar"));

        int returnVal = chooser.showOpenDialog(parent);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            mergeModel.setCarpetaSalida(chooser.getSelectedFile().getPath());
        }
        parent.getMergeOpcionesSalidaPanel().refresh();
    }
}
