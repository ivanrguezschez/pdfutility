package com.irs.pdfutility.model;

/**
 * Clase base abstracta de las estrategias de mezcla.
 * 
 * @author IRS
 * @version 1.0.0
 */
public abstract class AbstractMergeStrategy implements MergeStrategy {

	/**
	 * Constructor por defecto.
	 */
    public AbstractMergeStrategy() {
    	super();
    }
    
    protected String buildPath(MergeModel mergeModel) {
        return mergeModel.getCarpetaSalida();
    }
}
