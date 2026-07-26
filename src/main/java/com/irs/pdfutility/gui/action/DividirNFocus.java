package com.irs.pdfutility.gui.action;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.irs.pdfutility.gui.SplitPanel;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.util.Utils;

/**
 * Acción de foco de la caja de texto de dividir en n páginas.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class DividirNFocus implements FocusListener {

    private static final Logger logger = Logger.getLogger(DividirNFocus.class.getName());
     
    private final I18n i18n;
    
    private final SplitPanel parent;
    
    public DividirNFocus(SplitPanel parent) {
    	super();
    	
        i18n = I18n.getInstance();
        this.parent = parent;
    }

    @Override
    public void focusGained(FocusEvent e) {
    }

    @Override
    public void focusLost(FocusEvent e) {
        JTextField source = (JTextField) e.getSource();
        
        if (Utils.isNotEmpty(source)) {
            try {
                int pagesPerDocument = Integer.parseInt(source.getText());
                
                if (parent.getSplitModel().getPaginas() > 0 && 
                        pagesPerDocument > parent.getSplitModel().getPaginas()) {
                    logger.log(Level.WARNING, "El número introducido es mayor que el número de páginas del documento");
                    JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("error.number.great.message"),
                        i18n.getMessage("error.number.great.title"),
                        JOptionPane.ERROR_MESSAGE);
                    source.requestFocus();
                } else {
                    parent.getSplitModel().setPagesPerDocument(pagesPerDocument);
                }
            } catch (NumberFormatException nfe) {
                logger.log(Level.WARNING, "Error convirtiendo valor a número", nfe);
                JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("error.number.parse.message"),
                        i18n.getMessage("error.number.parse.title"),
                        JOptionPane.ERROR_MESSAGE);
                source.requestFocus();
            }
        } else {
            parent.getSplitModel().setPagesPerDocument(0);
        }
    }
}
