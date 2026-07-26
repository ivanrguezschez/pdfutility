package com.irs.pdfutility.validation;

import javax.swing.JOptionPane;

import com.irs.pdfutility.gui.SplitPanel;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.model.SplitModel;
import com.irs.pdfutility.util.Utils;

/**
 * Validador de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitValidator {
    
    private final I18n i18n;
    
    private final SplitPanel parent;
    
    public SplitValidator(SplitPanel parent) {
    	super();
    	
        i18n = I18n.getInstance();
        this.parent = parent;
    }
    
    public boolean validate() {
        boolean result = true;
        SplitModel model = parent.getSplitModel();
        
        if (model.isDividirN() && model.getPagesPerDocument() == 0) {
            JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("info.dividirN.required.message"),
                        i18n.getMessage("info.dividirN.required.title"),
                        JOptionPane.INFORMATION_MESSAGE);
            parent.getSplitOpcionesDivisionPanel().getTfDividirN().requestFocus();
            result = false;
        }
        
        if (model.isDividirPaginas() && Utils.isEmpty(model.getPages())) {
            JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("info.dividirPaginas.required.message"),
                        i18n.getMessage("info.dividirPaginas.required.title"),
                        JOptionPane.INFORMATION_MESSAGE);
            parent.getSplitOpcionesDivisionPanel().getTfDividirPaginas().requestFocus();
            result = false;
        }
        
        if (model.isCarpetaDestino() && Utils.isEmpty(model.getCarpetaSalida())) {
             JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("info.carpetaDestino.required.message"),
                        i18n.getMessage("info.carpetaDestino.required.title"),
                        JOptionPane.INFORMATION_MESSAGE);
            parent.getSplitOpcionesSalidaPanel().getBtnExaminar().requestFocus();
            result = false;
        }
        
        return result;
    }
}
