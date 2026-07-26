package com.irs.pdfutility;

import com.irs.pdfutility.gui.PdfUtilityFrame;

/**
 * Clase principal de la aplicación.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class PdfUtility {

	public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PdfUtilityFrame().setVisible(true);
            }
        });
    }
}
