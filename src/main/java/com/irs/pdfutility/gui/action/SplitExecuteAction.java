package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;

import com.irs.pdfutility.gui.SplitPanel;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.model.DividirIndividualesSplitStrategy;
import com.irs.pdfutility.model.DividirNSplitStrategy;
import com.irs.pdfutility.model.DividirPaginasSplitStrategy;
import com.irs.pdfutility.model.DividirParesImparesSplitStrategy;
import com.irs.pdfutility.model.SplitModel;
import com.irs.pdfutility.model.SplitStrategy;
import com.irs.pdfutility.model.exceptions.SplitException;
import com.irs.pdfutility.validation.SplitValidator;

/**
 * Acción de ejecucion de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitExecuteAction implements ActionListener {

	private static final Logger logger = Logger.getLogger(SplitExecuteAction.class.getName());
	 
	private final I18n i18n;
	
    private final SplitPanel parent;
    
    private SplitStrategy splitStrategy;
      
    public SplitExecuteAction(SplitPanel parent) {
    	super();
    	
    	this.i18n = I18n.getInstance();
        this.parent = parent;
        // Estrategia por defecto
        this.splitStrategy = new DividirIndividualesSplitStrategy();
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        SplitModel splitModel = parent.getSplitModel();
        SplitValidator validator = new SplitValidator(parent);
        
        if (validator.validate()) {
            if (splitModel.isDividirParesImpares()) {
                splitStrategy = new DividirParesImparesSplitStrategy();
            } else if (splitModel.isDividirN()) {
                splitStrategy = new DividirNSplitStrategy();
            } else if (splitModel.isDividirPaginas()) {
                splitStrategy = new DividirPaginasSplitStrategy();
            }
            
            try {
                splitStrategy.split(splitModel);
            } catch (SplitException ex) {
                logger.log(Level.SEVERE, ex.getMessage());
                JOptionPane.showMessageDialog(parent,
                		ex.getCause().getMessage(),
                		i18n.getMessage("SplitArchivoSalidaExistsException.title"),
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // División realizada correctamente
            JOptionPane.showMessageDialog(parent, 
           		 i18n.getMessage("split.success.message"),
           		 i18n.getMessage("split.success.title"),
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
