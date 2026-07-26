package com.irs.pdfutility.model;

import java.io.FileOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.irs.pdfutility.Const;
import com.irs.pdfutility.model.exceptions.SplitException;
import com.irs.pdfutility.util.Utils;
import com.lowagie.text.Document;
import com.lowagie.text.pdf.PdfCopy;

/**
 * Implementación de SplitStrategy para dividir en N páginas.
 *
 * @author IRS
 * @version 1.0.0
 */
public class DividirNSplitStrategy extends AbstractSplitStrategy implements SplitStrategy {

	private static final Logger logger = Logger.getLogger(DividirNSplitStrategy.class.getName());

	/**
	 * Constructor por defecto.
	 */
	public DividirNSplitStrategy() {
		super();
	}

	@Override
	public void split(SplitModel splitModel) throws SplitException {
		try {
			int numberOfFiles = getNumberOfFiles(splitModel);
			Document document = new Document(splitModel.getSplitReader().getPageSizeWithRotation(1));
			PdfCopy[] copys = new PdfCopy[numberOfFiles];
			for (int i = 0; i < copys.length; i++) {
				copys[i] = new PdfCopy(document,
						new FileOutputStream(buildSplitFileName(splitModel.getNombre(), numberOfFiles, i + 1)));
			}
			int countPagesPerDocument = 0;
			int copyIndex = 0;

			document.open();
			for (int page = 1; page <= splitModel.getPaginas(); page++) {
				copys[copyIndex].addPage(copys[copyIndex].getImportedPage(splitModel.getSplitReader(), page));
				countPagesPerDocument++;
				if (countPagesPerDocument >= splitModel.getPagesPerDocument()) {
					countPagesPerDocument = 0;
					copyIndex++;
				}
			}
			document.close();
			for (PdfCopy copy : copys) {
				copy.close();
			}
		} catch (Exception e) {
			logger.log(Level.SEVERE, "Error dividiendo el archivo mediante la estrategia dividir n", e);
			throw new SplitException("Error dividiendo el archivo mediante la estrategia dividir n", e);
		}
	}

	private int getNumberOfFiles(SplitModel splitModel) {
		int numberOfFiles = splitModel.getPaginas() / splitModel.getPagesPerDocument();

		if ((splitModel.getPaginas() % splitModel.getPagesPerDocument()) != 0) {
			numberOfFiles++;
		}

		return numberOfFiles;
	}

	@Override
	public String buildFileName(SplitModel splitModel, int page) {
		StringBuilder fileName = new StringBuilder();

		fileName.append(buildPath(splitModel));

		int lengthOfNumberOfPages = String.valueOf(splitModel.getPaginas()).length();
		String pattern = "%s-%0" + lengthOfNumberOfPages + "d" + Const.EXTENSION_PDF;

		fileName.append(Const.PATH_SEPARATOR);
		fileName.append(String.format(pattern, Utils.getFileName(splitModel.getNombre()), page));

		return fileName.toString();
	}

	private String buildSplitFileName(String splitFileName, int numberOfFiles, int fileNumber) {
		int lengthOfNumberOfFiles = String.valueOf(numberOfFiles).length();
		String pattern = "%s-%0" + lengthOfNumberOfFiles + "d" + Const.EXTENSION_PDF;

		return String.format(pattern, Utils.getFileName(splitFileName), fileNumber);
	}
}
