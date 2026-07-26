package com.irs.pdfutility.model;

import java.io.File;
import java.io.FileOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.model.exceptions.MergeArchivoSalidaExistsException;
import com.irs.pdfutility.model.exceptions.MergeException;
import com.lowagie.text.Document;
import com.lowagie.text.pdf.PdfCopy;

/**
 * Implementación de MergeStrategy por defecto para mezclar todos los archivos 
 * en uno solo.
 *
 * @author IRS
 * @version 1.0.0
 */
public class DefaultMergeStrategy extends AbstractMergeStrategy implements MergeStrategy {

    private static final Logger logger = Logger.getLogger(DefaultMergeStrategy.class.getName());
     
    public DefaultMergeStrategy() {
    	super();
    }
          
    @Override
    public void merge(MergeModel mergeModel) throws MergeException {
        try {
            File f = new File(buildFileName(mergeModel));
            
            if (!mergeModel.isSobreescribir()) {
                if (f.exists()) {
                    throw new MergeArchivoSalidaExistsException(f.getName());
                }
            }
            
            Document document = new Document();
            PdfCopy copy = new PdfCopy(document, new FileOutputStream(f));
            document.open();
            for (PdfFileInfo pdfFileInfo : mergeModel.getArchivos()) {
            	for (int page = 1; page <= pdfFileInfo.getNumberOfPages(); page++) {
            		copy.addPage(copy.getImportedPage(pdfFileInfo.getPdfReader(), page));
            	}
            }
        	document.close();
            copy.close();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error mezclando los archivos mediante la estrategia por defecto", e);
            throw new MergeException("Error mezclando los archivos mediante la estrategia por defecto", e);
        }
        
    }

    @Override
    public String buildFileName(MergeModel mergeModel) {
        StringBuilder fileName = new StringBuilder();
        
        fileName.append(buildPath(mergeModel));
                
        fileName.append(Const.PATH_SEPARATOR);
        fileName.append("merge");
        fileName.append(Const.EXTENSION_PDF);
        
        return fileName.toString();
    }
}
