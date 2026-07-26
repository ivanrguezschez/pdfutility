package com.irs.pdfutility.model;

/**
 * Clase base abstracta de las estrategias de división.
 * 
 * @author IRS
 * @version 1.0.0
 */
public abstract class AbstractSplitStrategy implements SplitStrategy {

	/**
	 * Constructor por defecto.
	 */
    public AbstractSplitStrategy() {
    	super();
    }
    
    protected String buildPath(SplitModel splitModel) {
        return splitModel.getCarpetaSalida();
    }
}
