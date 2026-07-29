package com.irs.pdfutility.gui;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.gui.action.MergeExecuteAction;
import com.irs.pdfutility.gui.action.SplitExecuteAction;
import com.irs.pdfutility.i18n.I18n;

import javax.swing.*;
import java.awt.*;

/**
 * Panel de botones de ejecución de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class ExecuteButtonPanel extends JPanel {

    private final I18n i18n;
     
    private final JPanel parent;
    
    private final int type;
    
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
