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
 * Implementación de SplitStrategy para páginas pares e impares.
 *
 * @author IRS
 * @version 1.0.0
 */
public class DividirParesImparesSplitStrategy extends AbstractSplitStrategy implements SplitStrategy {

	private static final Logger logger = Logger.getLogger(DividirParesImparesSplitStrategy.class.getName());

	/**
	 * Constructor por defecto.
	 */
	public DividirParesImparesSplitStrategy() {
		super();
	}

	@Override
	public void split(SplitModel splitModel) throws SplitException {
		try {
			Document document = new Document(splitModel.getSplitReader().getPageSizeWithRotation(1));
			PdfCopy copyImpar = new PdfCopy(document,
					new FileOutputStream(buildSplitFileName(splitModel.getNombre(), 1)));
			PdfCopy copyPar = new PdfCopy(document,
					new FileOutputStream(buildSplitFileName(splitModel.getNombre(), 2)));

			document.open();
			for (int page = 1; page <= splitModel.getPaginas(); page++) {
				if (page % 2 == 0) {
					copyPar.addPage(copyPar.getImportedPage(splitModel.getSplitReader(), page));
				} else {
					copyImpar.addPage(copyImpar.getImportedPage(splitModel.getSplitReader(), page));
				}
			}
			document.close();
			copyImpar.close();
			copyPar.close();
		} catch (Exception e) {
			logger.log(Level.SEVERE, "Error dividiendo el archivo mediante la estrategia pares impares", e);
			throw new SplitException("Error dividiendo el archivo mediante la estrategia pares impares", e);
		}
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

	private String buildSplitFileName(String splitFileName, int page) {
		String pattern = "%s-" + (page % 2 == 0 ? Const.SUFIX_PAR : Const.SUFIX_IMPAR) + Const.EXTENSION_PDF;

		return String.format(pattern, Utils.getFileName(splitFileName));
	}
}
