package com.irs.pdfutility.gui;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Barra de estado de la aplicación.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class PdfUtilityStatusBar extends JPanel {

    private JLabel status;
    
    public PdfUtilityStatusBar(String msg) {
        super();
        
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.DARK_GRAY));
         
        status = new JLabel(msg);
        
        add(status);
    }

    public void setStatus(String msg, boolean isError) {
        status.setText(msg);
        if (isError) {
            status.setForeground(Color.RED);
        } else {
            status.setForeground(Color.DARK_GRAY);
        }
    }
}
