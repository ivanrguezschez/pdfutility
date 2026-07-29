package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;

import javax.swing.JTable;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.gui.MergeTableArchivosModel;
import com.irs.pdfutility.model.MergeModel;

/**
 * Acción de Eliminar un archivo en Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeArchivoDeleteAction extends MergeArchivoBaseAction {
		    
	public MergeArchivoDeleteAction(MergePanel parent) {
		super(parent);
	}
	
	@Override
    public void actionPerformed(ActionEvent event) {
		MergeModel mergeModel = parent.getMergeModel();
		JTable tableArchivos = parent.getMergeArchivoPanel().getTableArchivos();
		int selectedRow = tableArchivos.getSelectedRow();
		
		if (selectedRow >= 0) {
			// Se elimina del modelo de la pantalla
			mergeModel.removeArchivo(selectedRow);
									
			// Se elimina del modelo de la tabla
			MergeTableArchivosModel tableModel = (MergeTableArchivosModel) tableArchivos.getModel();
            tableModel.removeArchivo(selectedRow);

			parent.getMergeOpcionesSalidaPanel().refresh();
		}
    }
}
