package com.irs.pdfutility.model;

import java.io.File;

import com.lowagie.text.pdf.PdfReader;

/**
 * Modelo de la información de un archivo pdf.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class PdfFileInfo {
    
	private int index;
    private File file;
    private PdfReader pdfReader;
    private String name;
    private String path;
    private int numberOfPages;
    private String password;

    /**
     * Constructor por defecto.
     */
    public PdfFileInfo() {
    	super();
    	
    	this.index = 0;
        this.file = null;
        this.pdfReader = null;
        this.name = null;
        this.path = null;
        this.numberOfPages = 0;
        this.password = null;
    }

    public int getIndex() {
		return index;
	}
    
    public void setIndex(int index) {
		this.index = index;
	}
    
    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public PdfReader getPdfReader() {
        return pdfReader;
    }

    public void setPdfReader(PdfReader pdfReader) {
        this.pdfReader = pdfReader;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPath() {
        return path;
    }
    
    public void setPath(String path) {
        this.path = path;
    }
  
    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		
		sb.append("PdfFileInfo [index=");
		sb.append(index);
		sb.append(", file=");
		sb.append(file);
		sb.append(", pdfReader=");
		sb.append(pdfReader);
		sb.append(", name=");
		sb.append(name);
		sb.append(", path=");
		sb.append(path);
		sb.append(", numberOfPages=");
		sb.append(numberOfPages);
		sb.append("]");
		
		return sb.toString();
	}
}
