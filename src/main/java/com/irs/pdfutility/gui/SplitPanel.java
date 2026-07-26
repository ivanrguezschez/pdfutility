package com.irs.pdfutility.gui;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.model.SplitModel;

/**
 * Panel de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class SplitPanel extends JPanel {
    
    private SplitModel splitModel;
    
    private SplitArchivoPanel splitArchivoPanel;
    
    private SplitOpcionesDivisionPanel splitOpcionesDivisionPanel;
    
    private SplitOpcionesSalidaPanel splitOpcionesSalidaPanel;
     
    private ExecuteButtonPanel executeButtonPanel;
            
    public SplitPanel() {
        super();
        
        splitModel = new SplitModel();

        splitArchivoPanel = new SplitArchivoPanel(this);
        splitOpcionesDivisionPanel = new SplitOpcionesDivisionPanel(this);
        splitOpcionesSalidaPanel = new SplitOpcionesSalidaPanel(this); 
        executeButtonPanel = new ExecuteButtonPanel(this, Const.OPTION_SPLIT);
            
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        add(splitArchivoPanel);
        add(Box.createRigidArea(new Dimension(0, 5)));
        add(splitOpcionesDivisionPanel);
        add(Box.createRigidArea(new Dimension(0, 5)));
        add(splitOpcionesSalidaPanel);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(executeButtonPanel);
    }

    public SplitModel getSplitModel() {
        return splitModel;
    }

    public void setSplitModel(SplitModel splitModel) {
        this.splitModel = splitModel;
    }

    public SplitArchivoPanel getSplitArchivoPanel() {
        return splitArchivoPanel;
    }

    public void setSplitArchivoPanel(SplitArchivoPanel splitArchivoPanel) {
        this.splitArchivoPanel = splitArchivoPanel;
    }

    public SplitOpcionesDivisionPanel getSplitOpcionesDivisionPanel() {
        return splitOpcionesDivisionPanel;
    }

    public void setSplitOpcionesDivisionPanel(SplitOpcionesDivisionPanel splitOpcionesDivisionPanel) {
        this.splitOpcionesDivisionPanel = splitOpcionesDivisionPanel;
    }

    public SplitOpcionesSalidaPanel getSplitOpcionesSalidaPanel() {
        return splitOpcionesSalidaPanel;
    }

    public void setSplitOpcionesSalidaPanel(SplitOpcionesSalidaPanel splitOpcionesSalidaPanel) {
        this.splitOpcionesSalidaPanel = splitOpcionesSalidaPanel;
    }
        
    public ExecuteButtonPanel getExecuteButtonPanel() {
        return executeButtonPanel;
    }

    public void setExecuteButtonPanel(ExecuteButtonPanel executeButtonPanel) {
        this.executeButtonPanel = executeButtonPanel;
    }
}
