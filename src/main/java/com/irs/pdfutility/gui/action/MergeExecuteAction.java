package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.model.DefaultMergeStrategy;
import com.irs.pdfutility.model.MergeModel;
import com.irs.pdfutility.model.MergeStrategy;
import com.irs.pdfutility.model.exceptions.MergeException;
import com.irs.pdfutility.validation.MergeValidator;

/**
 * Acción de ejecucion de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeExecuteAction implements ActionListener {

	private static final Logger logger = Logger.getLogger(MergeExecuteAction.class.getName());
	
	private final I18n i18n;
	
    private MergePanel parent;
      
    private MergeStrategy mergeStrategy;
    
    public MergeExecuteAction(MergePanel parent) {
    	super();
    	
    	this.i18n = I18n.getInstance();
        this.parent = parent;
        // Estrategia por defecto (fusiona todos los archivos de la tabla en el mismo orden)
        this.mergeStrategy = new DefaultMergeStrategy();
    }

    @Override
    public void actionPerformed(ActionEvent event) {
    	 MergeModel mergeModel = parent.getMergeModel();
         MergeValidator validator = new MergeValidator(parent);
         
         if (validator.validate()) {
             try {
            	 mergeStrategy.merge(mergeModel);
             } catch (MergeException ex) {
                 logger.log(Level.SEVERE, ex.getMessage());
                 JOptionPane.showMessageDialog(parent, 
                		 ex.getCause().getMessage(),
                		 i18n.getMessage("MergeArchivoSalidaExistsException.title"),
                         JOptionPane.ERROR_MESSAGE);
                 return;
             }

             // Mezcla realizada correctamente
             JOptionPane.showMessageDialog(parent, 
            		 i18n.getMessage("merge.success.message"),
            		 i18n.getMessage("merge.success.title"),
                     JOptionPane.INFORMATION_MESSAGE);
         }
    }
}
