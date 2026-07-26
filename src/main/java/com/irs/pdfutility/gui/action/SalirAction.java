package com.irs.pdfutility.gui.action;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.irs.pdfutility.gui.PdfUtilityFrame;

/**
 * Clase de la acción de Salir.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SalirAction extends BaseAction implements ActionListener {

	/**
	 * Constructor.
	 * 
	 * @param parent Frame padre.
	 */
    public SalirAction(PdfUtilityFrame parent) {
        super(parent);
    }

    public void actionPerformed(ActionEvent e) {
        System.exit(0);
    }
}