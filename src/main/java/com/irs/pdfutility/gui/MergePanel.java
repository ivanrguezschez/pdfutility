package com.irs.pdfutility.gui;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.model.MergeModel;

/**
 * Panel de Merge (fusión).
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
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
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        add(mergeArchivoPanel);
        add(Box.createRigidArea(new Dimension(0, 5)));
        add(mergeOpcionesSalidaPanel);
        add(Box.createRigidArea(new Dimension(0, 10)));
        add(executeButtonPanel);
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
