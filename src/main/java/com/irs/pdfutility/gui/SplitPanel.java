package com.irs.pdfutility.gui;

import java.awt.*;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.model.SplitModel;

/**
 * Panel de Split.
 * 
 * @author IRS
 * @version 1.0.0
 */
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
        setLayout(new GridBagLayout());

        GridBagConstraints gridBagConstraints;

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(0, 0, 5, 0);
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(splitArchivoPanel, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new Insets(0, 0, 5, 0);
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(splitOpcionesDivisionPanel, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new Insets(0, 0, 10, 0);
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(splitOpcionesSalidaPanel, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = GridBagConstraints.PAGE_END;
        add(executeButtonPanel, gridBagConstraints);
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
