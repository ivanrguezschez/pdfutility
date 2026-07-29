package com.irs.pdfutility.gui;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.gui.action.MergeArchivoAddAction;
import com.irs.pdfutility.gui.action.MergeArchivoCleanAction;
import com.irs.pdfutility.gui.action.MergeArchivoDeleteAction;
import com.irs.pdfutility.gui.action.MergeArchivoDownAction;
import com.irs.pdfutility.gui.action.MergeArchivoUpAction;
import com.irs.pdfutility.gui.action.MergeTableArchivosListSelection;
import com.irs.pdfutility.i18n.I18n;

/**
 * Panel de archivo de Merge.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeArchivoPanel extends JPanel {
    
    private final I18n i18n;
    
    private final MergePanel parent;
    
    private JTable tableArchivos;
    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnUp;
    private JButton btnDown;
    private JButton btnClean;
    
    public MergeArchivoPanel(MergePanel parent) {
    	super();
    	
        this.i18n = I18n.getInstance();
        this.parent = parent;
        initComponents();
    }
    
    private void initComponents() {
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(i18n.getMessage("archivos.panel.title")), 
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        setLayout(new GridBagLayout());

        String[] columns = new String [] {
				i18n.getMessage("table.head.numero"),
                i18n.getMessage("table.head.nombreArchivo"),
                i18n.getMessage("table.head.ruta"),
                i18n.getMessage("table.head.paginas")
		};
        tableArchivos = new JTable(new MergeTableArchivosModel(columns));
        tableArchivos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tableArchivos.getColumnModel().getColumn(0).setPreferredWidth(50);
        tableArchivos.getColumnModel().getColumn(1).setPreferredWidth(264);
        tableArchivos.getColumnModel().getColumn(2).setPreferredWidth(550);
        tableArchivos.getColumnModel().getColumn(3).setPreferredWidth(100);
        tableArchivos.setPreferredScrollableViewportSize(new Dimension(tableArchivos.getWidth(), 130));
        tableArchivos.setFillsViewportHeight(true);
        tableArchivos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableArchivos.getSelectionModel().addListSelectionListener(new MergeTableArchivosListSelection(parent));
        
        JScrollPane scrollPane = new JScrollPane(tableArchivos);
        
        btnAdd = new JButton();
        btnAdd.setIcon(new ImageIcon(i18n.getResource("icon.add.16")));
        btnAdd.setText(i18n.getMessage("button.add"));
        btnAdd.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnAdd.addActionListener(new MergeArchivoAddAction(parent));
          
        btnDelete = new JButton();
        btnDelete.setIcon(new ImageIcon(i18n.getResource("icon.delete.16")));
        btnDelete.setText(i18n.getMessage("button.delete"));
        btnDelete.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnDelete.addActionListener(new MergeArchivoDeleteAction(parent));
          
        btnUp = new JButton();
        btnUp.setIcon(new ImageIcon(i18n.getResource("icon.up.16")));
        btnUp.setText(i18n.getMessage("button.up"));
        btnUp.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnUp.addActionListener(new MergeArchivoUpAction(parent));
          
        btnDown = new JButton();
        btnDown.setIcon(new ImageIcon(i18n.getResource("icon.down.16")));
        btnDown.setText(i18n.getMessage("button.down"));
        btnDown.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnDown.addActionListener(new MergeArchivoDownAction(parent));
          
        btnClean = new JButton();
        btnClean.setIcon(new ImageIcon(i18n.getResource("icon.clean.16")));
        btnClean.setText(i18n.getMessage("button.clean"));
        btnClean.setMargin(Const.INSERTS_MARGIN_BUTTON);
        btnClean.addActionListener(new MergeArchivoCleanAction(parent));
          
        refresh();
        
        GridBagConstraints gridBagConstraints;

        Insets insets = new Insets(0, 0, 5, 0);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 5;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = GridBagConstraints.BOTH;
        gridBagConstraints.insets = new Insets(0, 0, 0, 10);
        add(scrollPane, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = insets;
        add(btnAdd, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = insets;
        add(btnDelete, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = insets;
        add(btnUp, gridBagConstraints);

        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = insets;
        add(btnDown, gridBagConstraints);
        
        gridBagConstraints = new GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = GridBagConstraints.NORTH;
        gridBagConstraints.insets = insets;
        add(btnClean, gridBagConstraints);
    }
      
    public JTable getTableArchivos() {
  		return tableArchivos;
  	}
    
    public void update() {
   		parent.getExecuteButtonPanel().disabledButtonExecute();
   		if (tableArchivos.getRowCount() > 0) {
    		parent.getExecuteButtonPanel().enabledButtonExecute();
    	} 
    }
    
    public void refresh() {
    	int rowCount = tableArchivos.getRowCount();
    	int selectedRow = tableArchivos.getSelectedRow();
    	
   		btnDelete.setEnabled(Boolean.FALSE);
   		btnUp.setEnabled(Boolean.FALSE);
   		btnDown.setEnabled(Boolean.FALSE);
   		btnClean.setEnabled(Boolean.FALSE);
   		
   		if (rowCount > 0) {
    		btnClean.setEnabled(Boolean.TRUE);
    	} 
    	if (selectedRow != -1) {
    		btnDelete.setEnabled(Boolean.TRUE);
    	}
    	if (selectedRow >= 0 && selectedRow < (rowCount - 1)) {
			btnDown.setEnabled(Boolean.TRUE);
		}
    	if (selectedRow > 0 && selectedRow < rowCount ) {
			btnUp.setEnabled(Boolean.TRUE);
		}
    }
}
