package com.irs.pdfutility.util;

import java.io.File;
import javax.swing.JTextField;

/**
 * Clase con diversos métodos de utilidad.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class Utils {

	private Utils() {
	}

	public static boolean isEmpty(String str) {
		return str == null || str.trim().length() == 0;
	}

	public static boolean isNotEmpty(String str) {
		return !Utils.isEmpty(str);
	}

	public static boolean isEmpty(JTextField tf) {
		return tf == null || Utils.isEmpty(tf.getText());
	}

	public static boolean isNotEmpty(JTextField tf) {
		return !isEmpty(tf);
	}

	/**
	 * Metodo que devuelve la extension del nombre de un archivo.
	 * 
	 * @param f Fichero del cual se extraera la extension.
	 * @return La extension del nombre del archivo, null en caso de que el archivo
	 *         sea nulo o no tenga extension.
	 */
	public static String getExtension(File f) {
		if (f == null) {
			return null;
		}
		String ext = null;
		String s = f.getName().trim();
		int i = s.lastIndexOf('.');

		if (i > 0 && i < s.length() - 1) {
			ext = s.substring(i + 1).toLowerCase();
		}

		return ext;
	}

	/**
	 * Método que devuelve el nombre de un archivo sin la extension.
	 * 
	 * @param fileName Nombre del archivo.
	 * @return El nombre del archivo sin la extension. Null si el nombre del archivo
	 *         es null.
	 */
	public static String getFileName(String fileName) {
		if (Utils.isEmpty(fileName)) {
			return null;
		}

		return fileName.substring(0, fileName.lastIndexOf('.'));
	}
}
