package com.irs.pdfutility.model;

import com.irs.pdfutility.model.exceptions.MergeException;

/**
 * Interfaz de la estrategia de mezcla (fusión) de unos archivos pdf.
 * 
 * @author IRS
 * @version 1.0.0
 */
public interface MergeStrategy {

	/**
	 * Método que realiza la mezcla de los archivos pdf.
	 * 
	 * @param mergeModel Objeto que almacena las opciones de la mezcla de 
	 * 					 los archivos pdf.
	 */
	void merge(MergeModel mergeModel) throws MergeException;

	String buildFileName(MergeModel mergeModel);
}
