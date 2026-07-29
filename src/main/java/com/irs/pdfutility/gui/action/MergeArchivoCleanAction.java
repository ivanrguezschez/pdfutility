package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.gui.MergeTableArchivosModel;

/**
 * Acción de Limpiar los archivos en Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeArchivoCleanAction extends MergeArchivoBaseAction {
		    
	public MergeArchivoCleanAction(MergePanel parent) {
		super(parent);
	}
	
	@Override
    public void actionPerformed(ActionEvent event) {
		// Se eliminan todos los archivos del modelo de la pantalla
		parent.getMergeModel().cleanArchivos();
		
		// Se eliminan todos los archivos del modelo de la table
		((MergeTableArchivosModel) parent.getMergeArchivoPanel().getTableArchivos().getModel()).cleanArchivos();
		
		parent.getMergeArchivoPanel().update();
        parent.getMergeArchivoPanel().refresh();

		parent.getMergeOpcionesSalidaPanel().refresh();
    }
}
