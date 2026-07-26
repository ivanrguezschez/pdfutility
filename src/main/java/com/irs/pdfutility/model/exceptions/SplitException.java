package com.irs.pdfutility.model.exceptions;

/**
 * Excepcion general de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class SplitException extends Exception {

    public SplitException() {
        super();
    }
    
    public SplitException(String message) {
        super(message);
    }
    
    public SplitException(Throwable cause) {
        super(cause);
    }
    
    public SplitException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
