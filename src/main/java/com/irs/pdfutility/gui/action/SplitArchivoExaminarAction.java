package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import com.irs.pdfutility.gui.SplitPanel;
import com.irs.pdfutility.gui.util.PdfFilter;
import com.irs.pdfutility.i18n.I18n;
import com.lowagie.text.pdf.PdfReader;

/**
 * Acción de examinar archivo de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitArchivoExaminarAction implements ActionListener {

    private static final Logger logger = Logger.getLogger(SplitArchivoExaminarAction.class.getName());
     
    private final I18n i18n;
    
    private final SplitPanel parent;
     
    public SplitArchivoExaminarAction(SplitPanel parent) {
    	super();
    	
        this.i18n = I18n.getInstance();
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new PdfFilter());
        
        int returnVal = chooser.showOpenDialog(parent);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            try {
                File selectedFile = chooser.getSelectedFile();
                PdfReader pdfReader = new PdfReader(new FileInputStream(selectedFile));
                        
                parent.getSplitModel().setSplitFile(selectedFile);
                parent.getSplitModel().setSplitReader(pdfReader);
                parent.getSplitModel().setNombre(selectedFile.getName());
                parent.getSplitModel().setRuta(selectedFile.getParent());
                parent.getSplitModel().setPaginas(pdfReader.getNumberOfPages());
                
                if (parent.getSplitModel().isCarpetaOriginal()) {
                    parent.getSplitModel().setCarpetaSalida(parent.getSplitModel().getRuta());
                }
            } catch (IOException ex) {
                logger.log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("error.file.open.message"),
                        i18n.getMessage("error.file.open.title"),
                        JOptionPane.ERROR_MESSAGE);
                parent.getSplitModel().resetArchivo();
            }
            parent.getSplitArchivoPanel().update();
        }
    }
}
