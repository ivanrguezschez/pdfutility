package com.irs.pdfutility.gui;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import com.irs.pdfutility.gui.action.SalirAction;
import com.irs.pdfutility.i18n.I18n;

/**
 * Barra de menú de la aplicación.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class PdfUtilityMenuBar extends JMenuBar {

    private final I18n i18n;
       
    private PdfUtilityFrame parent;
            
    private JMenu menuFile;
    private JMenu menuHelp;

    private JMenuItem menuExit;
    
    private JMenuItem menuContents;
    private JMenuItem menuAbout;
    
    public PdfUtilityMenuBar(PdfUtilityFrame parent) {
        super();
        
        i18n = I18n.getInstance();
        this.parent = parent;
        
        initComponents();
    }
    
    private void initComponents() {
        menuFile = new JMenu(i18n.getMessage("menu.archivo"));
        
        menuExit = new JMenuItem(i18n.getMessage("menuitem.salir"));
        menuExit.addActionListener(new SalirAction(parent));

        menuFile.add(menuExit);
                
        menuHelp = new JMenu(i18n.getMessage("menu.ayuda"));
        
        menuContents = new JMenuItem(i18n.getMessage("menuitem.contenido"));
        menuAbout = new JMenuItem(i18n.getMessage("menuitem.acerca"));
        
        menuHelp.add(menuContents);
        menuHelp.add(menuAbout);
        
        add(menuFile);
        add(menuHelp);
    }
}
