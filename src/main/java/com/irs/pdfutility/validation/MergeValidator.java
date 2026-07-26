package com.irs.pdfutility.validation;

import javax.swing.JOptionPane;

import com.irs.pdfutility.gui.MergePanel;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.model.MergeModel;
import com.irs.pdfutility.util.Utils;

/**
 * Validador de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeValidator {
    
    private final I18n i18n;
    
    private final MergePanel parent;
    
    public MergeValidator(MergePanel parent) {
    	super();
    	
        i18n = I18n.getInstance();
        this.parent = parent;
    }
    
    public boolean validate() {
        boolean result = true;
        MergeModel model = parent.getMergeModel();
        
        if (model.isCarpetaDestino() && Utils.isEmpty(model.getCarpetaSalida())) {
             JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("info.carpetaDestino.required.message"),
                        i18n.getMessage("info.carpetaDestino.required.title"),
                        JOptionPane.INFORMATION_MESSAGE);
            parent.getMergeOpcionesSalidaPanel().getBtnExaminar().requestFocus();
            result = false;
        }
        
        return result;
    }
}
