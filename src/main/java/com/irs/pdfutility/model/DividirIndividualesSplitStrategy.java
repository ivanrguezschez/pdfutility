package com.irs.pdfutility.model;

import java.io.File;
import java.io.FileOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.model.exceptions.SplitArchivoSalidaExistsException;
import com.irs.pdfutility.model.exceptions.SplitException;
import com.irs.pdfutility.util.Utils;
import com.lowagie.text.Document;
import com.lowagie.text.pdf.PdfCopy;

/**
 * Implementación de SplitStrategy para dividir en páginas individuales.
 *
 * @author IRS
 * @version 1.0.0
 */
public class DividirIndividualesSplitStrategy extends AbstractSplitStrategy implements SplitStrategy {

    private static final Logger logger = Logger.getLogger(DividirIndividualesSplitStrategy.class.getName());
     
    public DividirIndividualesSplitStrategy() {
    	super();
    }
          
    @Override
    public void split(SplitModel splitModel) throws SplitException {
        try {
            Document document = null;
            PdfCopy copy = null;
            File f = null;
            
            for (int page = 1; page <= splitModel.getPaginas(); page++) {
                f = new File(buildFileName(splitModel, page));
                if (!splitModel.isSobreescribir()) {
                    if (f.exists()) {
                        throw new SplitArchivoSalidaExistsException(f.getName());
                    }
                }
                
                document = new Document(splitModel.getSplitReader().getPageSizeWithRotation(1));
                copy = new PdfCopy(document, new FileOutputStream(f));
                
                document.open();
                copy.addPage(copy.getImportedPage(splitModel.getSplitReader(), page));
                document.close();
                copy.close();
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error dividiendo el archivo mediante la estrategia individual", e);
            throw new SplitException("Error dividiendo el archivo mediante la estrategia individuales", e);
        }
    }

    @Override
    public String buildFileName(SplitModel splitModel, int page) {
        StringBuilder fileName = new StringBuilder();
        
        fileName.append(buildPath(splitModel));
        
        int lengthOfNumberOfPages = String.valueOf(splitModel.getPaginas()).length();
        String pattern = "%s-%0" + lengthOfNumberOfPages + "d" + Const.EXTENSION_PDF;
        
        fileName.append(Const.PATH_SEPARATOR);
        fileName.append(String.format(pattern, Utils.getFileName(splitModel.getNombre()), page));
        
        return fileName.toString();
    }
}
