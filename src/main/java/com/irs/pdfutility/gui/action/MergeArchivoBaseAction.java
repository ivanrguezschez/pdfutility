package com.irs.pdfutility.gui.action;

import java.awt.event.ActionListener;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.i18n.I18n;

/**
 * Acción base de los botones de añadir, eliminar, subir, bajar y limpiar de archivo en Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public abstract class MergeArchivoBaseAction implements ActionListener {
 
	protected final I18n i18n;
	    
	protected final MergePanel parent;
	    
	public MergeArchivoBaseAction(MergePanel parent) {
		super();
    	
        this.i18n = I18n.getInstance();
        this.parent = parent;
	}
}
