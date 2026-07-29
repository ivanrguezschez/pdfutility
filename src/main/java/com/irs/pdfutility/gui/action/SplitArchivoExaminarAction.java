package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import com.irs.pdfutility.gui.SplitPanel;
import com.irs.pdfutility.gui.util.PdfFilter;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.model.SplitModel;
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
        SplitModel splitModel = parent.getSplitModel();

        // Crea un selector de archivo usando la última ruta seleccionada,
        // si es null la ruta por defecto es el directorio por defecto del usuario (Documentos en Windows y user.home en unix)
        JFileChooser chooser = new JFileChooser(splitModel.getRuta());
        chooser.setDialogTitle(i18n.getMessage("filechooser.split.add"));
        chooser.setFileFilter(new PdfFilter());
        
        int returnVal = chooser.showOpenDialog(parent);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            try {
                File selectedFile = chooser.getSelectedFile();
                PdfReader pdfReader = new PdfReader(Files.newInputStream(selectedFile.toPath()));

                splitModel.setSplitFile(selectedFile);
                splitModel.setSplitReader(pdfReader);
                splitModel.setNombre(selectedFile.getName());
                splitModel.setRuta(selectedFile.getParent());
                splitModel.setPaginas(pdfReader.getNumberOfPages());
                
                if (splitModel.isCarpetaOriginal()) {
                    splitModel.setCarpetaSalida(splitModel.getRuta());
                }
            } catch (IOException ex) {
                logger.log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("error.file.open.message"),
                        i18n.getMessage("error.file.open.title"),
                        JOptionPane.ERROR_MESSAGE);
                splitModel.resetArchivo();
            }
            parent.getSplitArchivoPanel().update();

            parent.getSplitOpcionesSalidaPanel().refresh();
        }
    }
}
