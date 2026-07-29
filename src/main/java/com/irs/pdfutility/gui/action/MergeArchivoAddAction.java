package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.gui.MergeTableArchivosModel;
import com.irs.pdfutility.gui.util.PdfFilter;
import com.irs.pdfutility.model.MergeModel;
import com.irs.pdfutility.model.PdfFileInfo;
import com.lowagie.text.pdf.PdfReader;

/**
 * Acción de Añadir un archivo en Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeArchivoAddAction extends MergeArchivoBaseAction {

	private static final Logger logger = Logger.getLogger(MergeArchivoAddAction.class.getName());
		    
	public MergeArchivoAddAction(MergePanel parent) {
		super(parent);
	}
	
	@Override
    public void actionPerformed(ActionEvent event) {
		MergeModel mergeModel = parent.getMergeModel();

        // Crea un selector de archivo usando la última ruta (carpeta salida) seleccionada,
        // si es null la ruta por defecto es el directorio por defecto del usuario (Documentos en Windows y user.home en unix)
        JFileChooser chooser = new JFileChooser(mergeModel.getCarpetaSalida());
        chooser.setDialogTitle(i18n.getMessage("filechooser.merge.add"));
        chooser.setMultiSelectionEnabled(Boolean.TRUE);
        chooser.setFileFilter(new PdfFilter());

        int returnVal = chooser.showOpenDialog(parent);
        
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            try {
                File[] selectedFiles = chooser.getSelectedFiles();
                for (File selectedFile : selectedFiles) {
                    PdfReader pdfReader = new PdfReader(Files.newInputStream(selectedFile.toPath()));

                    PdfFileInfo pdfFileInfo = new PdfFileInfo();
                    pdfFileInfo.setFile(selectedFile);
                    pdfFileInfo.setPdfReader(pdfReader);
                    pdfFileInfo.setName(selectedFile.getName());
                    pdfFileInfo.setPath(selectedFile.getParent());
                    pdfFileInfo.setNumberOfPages(pdfReader.getNumberOfPages());

                    // Se añade al modelo de la pantalla
                    mergeModel.addArchivo(pdfFileInfo);

                    // Se añade al modelo de la tabla
                    MergeTableArchivosModel tableModel = (MergeTableArchivosModel) parent.getMergeArchivoPanel().getTableArchivos().getModel();
                    tableModel.addArchivo(pdfFileInfo);
                }
                if (mergeModel.isCarpetaOriginal()) {
                    // Establezco como carpeta salida la ruta del último archivo añadido.
                    mergeModel.setCarpetaSalida(selectedFiles[selectedFiles.length - 1].getParent());
                }
            } catch (IOException ex) {
                logger.log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("error.file.open.message"),
                        i18n.getMessage("error.file.open.title"),
                        JOptionPane.ERROR_MESSAGE);
                mergeModel.resetArchivo();
            }
            
            parent.getMergeArchivoPanel().update();
            parent.getMergeArchivoPanel().refresh();

            parent.getMergeOpcionesSalidaPanel().refresh();
        }
    }
}
