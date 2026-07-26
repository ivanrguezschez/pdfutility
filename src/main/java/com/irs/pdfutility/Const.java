package com.irs.pdfutility;

import java.awt.Insets;

/**
 * Clase de constantes.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class Const {
    
    private Const() {}
     
    public static final int OPTION_SPLIT = 1;
    public static final int OPTION_MERGE = 2;
    
    public static final String EXTENSION_PDF = ".pdf";
    
    public static final String SUFIX_PAR = "pares";
    public static final String SUFIX_IMPAR = "impares";

    public static final String RESOURCE_PATH = "resources/";
    
    public static final String I18N_PATH = RESOURCE_PATH + "i18n";
    
    public static final String DIVIDIR_PAGINAS_SEPARADOR = ",";
    
    public static final String DIVIDIR_PAGINAS_PATTERN = "^[1-9](\\d{1,})?(,\\d{1,})*$";
    
    public static final String PATH_SEPARATOR = System.getProperty("file.separator");
    
    public static final Insets INSERTS_MARGIN_BUTTON = new Insets(2, 8, 2, 8);
    
    public static final String ACTION_COMMAND_CARPETA_ORIGINAL = "carpetaOriginal";
    public static final String ACTION_COMMAND_CARPETA_DESTINO = "carpetaDestino";
    public static final String ACTION_COMMAND_SOBREESCRIBIR = "sobreescribir";
}
