package com.irs.pdfutility.gui.action;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import com.irs.pdfutility.gui.MergePanel;

/**
 * Acción de seleccionar un archivo de la tabla de archivos de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeTableArchivosListSelection implements ListSelectionListener {

	private final MergePanel parent;
	
	public MergeTableArchivosListSelection(MergePanel parent) {
		super();
		
		this.parent = parent;
	}
	
	@Override
	public void valueChanged(ListSelectionEvent e) {
		if (e.getValueIsAdjusting()) {
            return;
        }
		parent.getMergeArchivoPanel().refresh();
	}
}
