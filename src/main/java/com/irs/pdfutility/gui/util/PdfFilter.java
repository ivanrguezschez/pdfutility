package com.irs.pdfutility.gui.util;

import java.io.File;

import javax.swing.filechooser.FileFilter;

import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.util.Utils;

/**
 * Clase de utilidad para la GUI que filtar los archivos por la extexión de PDF.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class PdfFilter extends FileFilter {

    public static final String PDF_EXTENSION = "pdf";
   
    private I18n i18n;
    
    public PdfFilter() {
    	super();
    	
        this.i18n = I18n.getInstance();
    }
    
    public boolean accept(File f) {
        if (f.isDirectory()) {
            return true;
        }
        
        String extension = Utils.getExtension(f);
        if (extension != null) {
            return extension.equals(PdfFilter.PDF_EXTENSION);
        }
        
        return false;
    }
    
    public String getDescription() {
        return i18n.getMessage("pdf.filter.description");
    }
}

