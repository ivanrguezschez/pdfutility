package com.irs.pdfutility.gui.action;

import com.irs.pdfutility.gui.PdfUtilityFrame;

/**
 * Clase base de acción.
 * 
 * @author IRS
 * @version 1.0.0
 */
public abstract class BaseAction {
    
    protected PdfUtilityFrame parent;
    
    /**
     * Constructor.
     * 
     * @param parent Frame padre.
     */
    public BaseAction(PdfUtilityFrame parent) {
    	super();
    	
        this.parent = parent;
    }

    /**
     * Método que devuelve el frame padre.
     * 
     * @return El frame padre.
     */
    public PdfUtilityFrame getParent() {
        return parent;
    }

    /**
     * Método que estable del frame padre.
     * 
     * @param parent El frame padre.
     */
    public void setParent(PdfUtilityFrame parent) {
        this.parent = parent;
    }
}
