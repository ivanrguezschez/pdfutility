package com.irs.pdfutility.gui;

import java.awt.*;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.model.MergeModel;

/**
 * Panel de Merge (fusión).
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergePanel extends JPanel {
        
    private MergeModel mergeModel;
    
    private MergeArchivoPanel mergeArchivoPanel;
        
    private MergeOpcionesSalidaPanel mergeOpcionesSalidaPanel;
     
    private ExecuteButtonPanel executeButtonPanel;
            
    public MergePanel() {
        super();
    
        mergeModel = new MergeModel();
        
        mergeArchivoPanel = new MergeArchivoPanel(this);
        mergeOpcionesSalidaPanel = new MergeOpcionesSalidaPanel(this); 
        executeButtonPanel = new ExecuteButtonPanel(this, Const.OPTION_MERGE);
            
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new GridBagLayout());

        GridBagConstraints gridBagConstraints;

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = GridBagConstraints.BOTH;
        gridBagConstraints.insets = new Insets(0, 0, 5, 0);
        add(mergeArchivoPanel, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new Insets(0, 0, 10, 0);
        add(mergeOpcionesSalidaPanel, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = GridBagConstraints.PAGE_END;
        add(executeButtonPanel, gridBagConstraints);
    }

    public MergeModel getMergeModel() {
        return mergeModel;
    }

    public void setMergeModel(MergeModel mergeModel) {
        this.mergeModel = mergeModel;
    }

    public MergeArchivoPanel getMergeArchivoPanel() {
        return mergeArchivoPanel;
    }

    public void setMergeArchivoPanel(MergeArchivoPanel mergeArchivoPanel) {
        this.mergeArchivoPanel = mergeArchivoPanel;
    }

    public MergeOpcionesSalidaPanel getMergeOpcionesSalidaPanel() {
        return mergeOpcionesSalidaPanel;
    }

    public void setMergeOpcionesSalidaPanel(MergeOpcionesSalidaPanel mergeOpcionesSalidaPanel) {
        this.mergeOpcionesSalidaPanel = mergeOpcionesSalidaPanel;
    }
        
    public ExecuteButtonPanel getExecuteButtonPanel() {
        return executeButtonPanel;
    }

    public void setExecuteButtonPanel(ExecuteButtonPanel executeButtonPanel) {
        this.executeButtonPanel = executeButtonPanel;
    }
}
