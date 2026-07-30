package com.irs.pdfutility.model;

import java.io.File;
import java.util.Arrays;

import com.lowagie.text.pdf.PdfReader;

/**
 * Modelo de los paneles separados (Split) de la aplicación.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class SplitModel {

	// Opciones de archivo
    private File splitFile;
    private PdfReader splitReader;
    private String nombre;
    private String ruta;
    private int paginas;
    private String password;
    
    // Opciones de division
    private boolean dividirIndividuales;
    private boolean dividirParesImpares;
    private boolean dividirN;
    private boolean dividirPaginas;
    private int pagesPerDocument;
    private String pages;
    private int[] pagesArray;
    
    // Opciones de salida
    private boolean carpetaOriginal;
    private boolean carpetaDestino;
    private String carpetaSalida;
    private boolean sobreescribir;
    
    public SplitModel() {
    	super();
    	
        this.splitFile = null;
        this.splitReader = null;
        this.nombre = null;
        this.ruta = null;
        this.paginas = 0;
        this.password = null;
        
        this.dividirIndividuales = Boolean.TRUE;
        this.dividirParesImpares = Boolean.FALSE;
        this.dividirN = Boolean.FALSE;
        this.dividirPaginas = Boolean.FALSE;
        this.pagesPerDocument = 0;
        this.pages = null;
        this.pagesArray = null;
        
        this.carpetaOriginal = Boolean.TRUE;
        this.carpetaDestino = Boolean.FALSE;
        this.carpetaSalida = null;
        this.sobreescribir = Boolean.TRUE;
    }

    public File getSplitFile() {
        return splitFile;
    }

    public void setSplitFile(File splitFile) {
        this.splitFile = splitFile;
    }

    public PdfReader getSplitReader() {
        return splitReader;
    }

    public void setSplitReader(PdfReader splitReader) {
        this.splitReader = splitReader;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isDividirIndividuales() {
        return dividirIndividuales;
    }

    public void setDividirIndividuales(boolean dividirIndividuales) {
        this.dividirIndividuales = dividirIndividuales;
    }

    public boolean isDividirParesImpares() {
        return dividirParesImpares;
    }

    public void setDividirParesImpares(boolean dividirParesImpares) {
        this.dividirParesImpares = dividirParesImpares;
    }

    public boolean isDividirN() {
        return dividirN;
    }

    public void setDividirN(boolean dividirN) {
        this.dividirN = dividirN;
    }

    public boolean isDividirPaginas() {
        return dividirPaginas;
    }

    public void setDividirPaginas(boolean dividirPaginas) {
        this.dividirPaginas = dividirPaginas;
    }

    public int getPagesPerDocument() {
        return pagesPerDocument;
    }

    public void setPagesPerDocument(int pagesPerDocument) {
        this.pagesPerDocument = pagesPerDocument;
    }
    
    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public int[] getPagesArray() {
        return pagesArray;
    }

    public void setPagesArray(int[] pagesArray) {
        this.pagesArray = pagesArray;
    }
    
    public boolean isCarpetaOriginal() {
        return carpetaOriginal;
    }

    public void setCarpetaOriginal(boolean carpetaOriginal) {
        this.carpetaOriginal = carpetaOriginal;
    }

    public boolean isCarpetaDestino() {
        return carpetaDestino;
    }

    public void setCarpetaDestino(boolean carpetaDestino) {
        this.carpetaDestino = carpetaDestino;
    }

    public String getCarpetaSalida() {
        return carpetaSalida;
    }

    public void setCarpetaSalida(String carpetaSalida) {
        this.carpetaSalida = carpetaSalida;
    }

    public boolean isSobreescribir() {
        return sobreescribir;
    }

    public void setSobreescribir(boolean sobreescribir) {
        this.sobreescribir = sobreescribir;
    }
    
    @Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("SplitModel [splitFile=");
		sb.append(splitFile);
		sb.append(", splitReader=");
		sb.append(splitReader);
		sb.append(", nombre=");
		sb.append(nombre);
		sb.append(", ruta=");
		sb.append(ruta);
		sb.append(", paginas=");
		sb.append(paginas);
		sb.append(", dividirIndividuales=");
		sb.append(dividirIndividuales);
		sb.append(", dividirParesImpares=");
		sb.append(dividirParesImpares);
		sb.append(", dividirN=");
		sb.append(dividirN);
		sb.append(", dividirPaginas=");
		sb.append(dividirPaginas);
		sb.append(", pagesPerDocument=");
		sb.append(pagesPerDocument);
		sb.append(", pages=");
		sb.append(pages);
		sb.append(", pagesArray=");
		sb.append(Arrays.toString(pagesArray));
		sb.append(", carpetaOriginal=");
		sb.append(carpetaOriginal);
		sb.append(", carpetaDestino=");
		sb.append(carpetaDestino);
		sb.append(", carpetaSalida=");
		sb.append(carpetaSalida);
		sb.append(", sobreescribir=");
		sb.append(sobreescribir);
		sb.append("]");
		
		return sb.toString();
	}

	public void resetArchivo() {
        setSplitFile(null);
        setSplitReader(null);
        setNombre(null);
        setRuta(null);
        setPaginas(0);
        setPassword(null);
    }
    
    public void resetOpcionesDivision() {
        setDividirIndividuales(Boolean.TRUE);
        setDividirParesImpares(Boolean.FALSE);
        setDividirN(Boolean.FALSE);
        setPagesPerDocument(0);
        setDividirPaginas(Boolean.FALSE);
        setPages(null);
        setPagesArray(null);
    }
    
    public void resetOpcionesSalida() {
        setCarpetaOriginal(Boolean.TRUE);
        setCarpetaDestino(Boolean.FALSE);
        setCarpetaSalida(null);
        setSobreescribir(Boolean.TRUE);
    }
}
