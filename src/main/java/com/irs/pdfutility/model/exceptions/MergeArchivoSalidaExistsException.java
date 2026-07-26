package com.irs.pdfutility.model.exceptions;

import com.irs.pdfutility.i18n.I18n;

/**
 * Excepcion de Archivo de Salida Existe para Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class MergeArchivoSalidaExistsException extends MergeException {

	private String fileName;

	private final I18n i18n;

	public MergeArchivoSalidaExistsException(String fileName) {
		super();

		this.fileName = fileName;
		i18n = I18n.getInstance();
	}

	public String getFileName() {
		return fileName;
	}

	@Override
	public String getMessage() {
		return i18n.getMessage("MergeArchivoSalidaExistsException.message", new Object[] { fileName });
	}
}
