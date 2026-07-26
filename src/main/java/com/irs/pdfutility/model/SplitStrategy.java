package com.irs.pdfutility.model;

import com.irs.pdfutility.model.exceptions.SplitException;

/**
 * Interfaz de la estrategia de division de un archivo pdf.
 * 
 * @author IRS
 * @version 1.0.0
 */
public interface SplitStrategy {

	/**
	 * Método que realiza la división del archivo pdf.
	 * 
	 * @param splitModel Objeto que almacena las opciones de la división del archivo
	 *                   pdf.
	 */
	void split(SplitModel splitModel) throws SplitException;

	String buildFileName(SplitModel splitModel, int page);
}
