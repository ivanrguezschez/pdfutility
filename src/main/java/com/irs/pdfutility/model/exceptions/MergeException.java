package com.irs.pdfutility.model.exceptions;

/**
 * Excepcion general de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class MergeException extends Exception {

    public MergeException() {
        super();
    }
    
    public MergeException(String message) {
        super(message);
    }
    
    public MergeException(Throwable cause) {
        super(cause);
    }
    
    public MergeException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
