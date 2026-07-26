package com.irs.pdfutility.gui;

import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.gui.action.MergeExecuteAction;
import com.irs.pdfutility.gui.action.SplitExecuteAction;
import com.irs.pdfutility.i18n.I18n;

/**
 * Panel de botones de ejecución de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class ExecuteButtonPanel extends JPanel {

    private I18n i18n;
     
    private JPanel parent;
    
    private int type;
    
    private JButton buttonExecute;
    
    public ExecuteButtonPanel(JPanel parent, int type) {
        super();
        
        this.parent = parent;
        this.type = type;
        this.i18n = I18n.getInstance();
        initComponents();
    }
    
    private void initComponents() {
    	buttonExecute = new JButton(i18n.getMessage("button.execute"));
        buttonExecute.setIcon(new ImageIcon(i18n.getResource("icon.execute.16")));
        buttonExecute.setMargin(Const.INSERTS_MARGIN_BUTTON);
        buttonExecute.setEnabled(false);
        
        switch (type) {
            case Const.OPTION_SPLIT:
                buttonExecute.addActionListener(new SplitExecuteAction((SplitPanel) parent));
                break;
            case Const.OPTION_MERGE:
                buttonExecute.addActionListener(new MergeExecuteAction((MergePanel) parent));
                break;
            default:
                break;
        }
        
        setLayout(new BorderLayout());
        add(buttonExecute, BorderLayout.EAST);
    }
    
    public void enabledButtonExecute() {
         buttonExecute.setEnabled(true);
    }
    
    public void disabledButtonExecute() {
         buttonExecute.setEnabled(false);
    }
}
