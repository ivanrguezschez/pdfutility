package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;

import javax.swing.JTable;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.gui.MergeTableArchivosModel;
import com.irs.pdfutility.model.MergeModel;

/**
 * Acción de Subir un archivo en Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeArchivoUpAction extends MergeArchivoBaseAction {
		    
	public MergeArchivoUpAction(MergePanel parent) {
		super(parent);
	}
	
	@Override
    public void actionPerformed(ActionEvent event) {
		MergeModel mergeModel = parent.getMergeModel();
		JTable tableArchivos = parent.getMergeArchivoPanel().getTableArchivos();
		int selectedRow = tableArchivos.getSelectedRow();

		if (selectedRow > 0) {
			// Subo el archivo en el modelo de la pantalla
			mergeModel.upArchivo(selectedRow);
			
			// Subo el archivo en el modelo de la tabla
			((MergeTableArchivosModel) tableArchivos.getModel()).upArchivo(selectedRow);

			// Actualizo el elemento seleccionado de la tabla
			tableArchivos.setRowSelectionInterval(selectedRow - 1, selectedRow - 1);

			parent.getMergeOpcionesSalidaPanel().refresh();
		}
    }
}
