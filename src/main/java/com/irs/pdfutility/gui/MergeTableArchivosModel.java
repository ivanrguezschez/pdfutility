package com.irs.pdfutility.gui;

import javax.swing.table.DefaultTableModel;

import com.irs.pdfutility.model.PdfFileInfo;

public class MergeTableArchivosModel extends DefaultTableModel {
	 
	private static final long serialVersionUID = 1L;

	public MergeTableArchivosModel(String[] columns) {
		super(null, columns);
	}
		
	public void addArchivo(PdfFileInfo pdfFileInfo) {
		Object[] row = new Object[] {
				pdfFileInfo.getIndex(),
				pdfFileInfo.getName(),
				pdfFileInfo.getPath(),
				pdfFileInfo.getNumberOfPages()
		};
		addRow(row);
	}
	
	public void removeArchivo(int row) {
		removeRow(row);
	}
	
	public void upArchivo(int selectedRow) {
		int upRow = selectedRow - 1;
		
		// Cambio el valor de los indices de la tabla
		setValueAt(((Integer) getValueAt(selectedRow, 0)) - 1, selectedRow, 0);
		setValueAt(((Integer) getValueAt(upRow, 0)) + 1, upRow, 0);
			
		// Muevo las filas
		moveRow(selectedRow, selectedRow, upRow);
	}
	
	public void downArchivo(int selectedRow) {
		int downRow = selectedRow + 1;
		
		// Cambio el valor de los indices de la tabla
		setValueAt(((Integer) getValueAt(selectedRow, 0)) + 1, selectedRow, 0);
		setValueAt(((Integer) getValueAt(downRow, 0)) - 1, downRow, 0);
		
		// Muevo las filas
		moveRow(selectedRow, selectedRow, downRow);
	}
	
	public void cleanArchivos() {
		for (int row = getRowCount() - 1; row >= 0; row--) {
			removeRow(row);
		}
	}
}
