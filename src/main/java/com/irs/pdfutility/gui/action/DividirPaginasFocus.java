package com.irs.pdfutility.gui.action;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.gui.SplitPanel;
import com.irs.pdfutility.i18n.I18n;
import com.irs.pdfutility.util.DividirPaginasUtil;
import com.irs.pdfutility.util.Utils;

/**
 * Acción de foco de la caja de texto de dividir en páginas.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class DividirPaginasFocus implements FocusListener {

    private static final Logger logger = Logger.getLogger(DividirPaginasFocus.class.getName());
     
    private final I18n i18n;
    
    private final SplitPanel parent;
    
    public DividirPaginasFocus(SplitPanel parent) {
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
        int[] pages = null;
        
        JRadioButton rbDividirPaginas = this.parent.getSplitOpcionesDivisionPanel().getRbDividirPaginas();
        System.out.println(rbDividirPaginas.isSelected());

        if (Utils.isNotEmpty(source)) {
            boolean ok = true;
            if (!source.getText().matches(Const.DIVIDIR_PAGINAS_PATTERN)) {
                ok = false;
                logger.log(Level.WARNING, "El patrón de número de páginas no es correcto");
                JOptionPane.showMessageDialog(parent, 
                        i18n.getMessage("error.dividirPaginas.pattern.message"),
                        i18n.getMessage("error.dividirPaginas.pattern.title"),
                        JOptionPane.ERROR_MESSAGE);
                source.requestFocus();
            } else {
                try {
                    pages = DividirPaginasUtil.numbers(
                            source.getText().split(Const.DIVIDIR_PAGINAS_SEPARADOR));
                    boolean lessThanTotalPage = DividirPaginasUtil.lessThanTotalPage(
                            pages, parent.getSplitModel().getPaginas());
                    if (!lessThanTotalPage) {
                        ok = false;
                        logger.log(Level.WARNING, "El número de una página introducido es mayor que el número de páginas del documento");
                        JOptionPane.showMessageDialog(parent, 
                                i18n.getMessage("error.number.great.message"),
                                i18n.getMessage("error.number.great.title"),
                                JOptionPane.ERROR_MESSAGE);
                        source.requestFocus();
                    } else {
                        boolean duplicates = DividirPaginasUtil.duplicates(pages);
                        if (duplicates) {
                            ok = false;
                            logger.log(Level.WARNING, "Hay números de página duplicados");
                            JOptionPane.showMessageDialog(parent, 
                                    i18n.getMessage("error.dividirPaginas.duplicate.message"),
                                    i18n.getMessage("error.dividirPaginas.duplicate.title"),
                                    JOptionPane.ERROR_MESSAGE);
                            source.requestFocus();
                        }
                    }
                } catch (NumberFormatException nfe) {
                    ok = false;
                    logger.log(Level.WARNING, "Error convirtiendo un valor de página a número", nfe);
                    JOptionPane.showMessageDialog(parent, 
                            i18n.getMessage("error.number.parse.message"),
                            i18n.getMessage("error.number.parse.title"),
                            JOptionPane.ERROR_MESSAGE);
                    source.requestFocus();
                }
            }
            if (ok) {
                parent.getSplitModel().setPages(source.getText());
                parent.getSplitModel().setPagesArray(pages);
            }
        } else {
            parent.getSplitModel().setPages(null);
        }
    }
}
