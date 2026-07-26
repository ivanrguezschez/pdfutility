package com.irs.pdfutility.gui;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import com.irs.pdfutility.i18n.I18n;

/**
 * Frame principal de la aplicación.
 * 
 * @author IRS
 * @version 1.0.0
 */
@SuppressWarnings("serial")
public class PdfUtilityFrame extends JFrame {

	private final I18n i18n;

	private SplitPanel splitPanel;
	
	private MergePanel mergePanel;
	
	private PdfUtilityStatusBar statusBar;

	public PdfUtilityFrame() {
		i18n = I18n.getInstance();
		initComponents();
	}

	private void initComponents() {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				exitForm();
			}
		});

		splitPanel = new SplitPanel();
		mergePanel = new MergePanel();
		
		final JTabbedPane tabbedPane = new JTabbedPane();
		tabbedPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		
		tabbedPane.addTab(i18n.getMessage("split.panel.title"), 
				new ImageIcon(i18n.getResource("icon.cut.24")),
				splitPanel);
		tabbedPane.addTab(i18n.getMessage("merge.panel.title"), 
				new ImageIcon(i18n.getResource("icon.copy.24")),
				mergePanel);

		statusBar = new PdfUtilityStatusBar(i18n.getMessage("split.panel.title"));

		tabbedPane.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent evt) {
				statusBar.setStatus(tabbedPane.getTitleAt(tabbedPane.getSelectedIndex()), false);
			}
		});

		setTitle(i18n.getMessage("pdfutility.title"));
		setJMenuBar(new PdfUtilityMenuBar(this));

		getContentPane().add(tabbedPane, BorderLayout.CENTER);
		getContentPane().add(statusBar, BorderLayout.SOUTH);

		pack();
		setVisible(true);
	}

	private void exitForm() {
		System.exit(0);
	}
}
