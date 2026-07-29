package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;

import javax.swing.JTable;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.gui.MergeTableArchivosModel;
import com.irs.pdfutility.model.MergeModel;

/**
 * Acción de Bajar un archivo en Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeArchivoDownAction extends MergeArchivoBaseAction {
		    
	public MergeArchivoDownAction(MergePanel parent) {
		super(parent);
	}
	
	@Override
    public void actionPerformed(ActionEvent event) {
		MergeModel mergeModel = parent.getMergeModel();
		JTable tableArchivos = parent.getMergeArchivoPanel().getTableArchivos();
		int selectedRow = tableArchivos.getSelectedRow();
		
		if (selectedRow < (tableArchivos.getRowCount() - 1)) {
			// Bajo el archivo en el modelo de la pantalla
			mergeModel.downArchivo(selectedRow);

			// Bajo el archivo en el modelo de la tabla
			((MergeTableArchivosModel) tableArchivos.getModel()).downArchivo(selectedRow);
			
			// Actualizo el elemento seleccionado de la tabla
			tableArchivos.setRowSelectionInterval(selectedRow + 1, selectedRow + 1);

			parent.getMergeOpcionesSalidaPanel().refresh();
		}
    }
}
