package com.irs.pdfutility.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de los paneles de fusion (Merge) de la aplicación.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class MergeModel {

	// Opciones de Archivos
	private List<PdfFileInfo> archivos;

	// Opciones de salida
	private boolean carpetaOriginal;
	private boolean carpetaDestino;
	private String carpetaSalida;
	private boolean sobreescribir;

	public MergeModel() {
		super();
		
		this.archivos = null;
		this.carpetaOriginal = Boolean.TRUE;
		this.carpetaDestino = false;
		this.carpetaSalida = null;
		this.sobreescribir = Boolean.TRUE;
	}

	public List<PdfFileInfo> getArchivos() {
		return archivos;
	}

	public void setArchivos(List<PdfFileInfo> archivos) {
		this.archivos = archivos;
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
		
		sb.append("MergeModel [archivos=");
		sb.append(archivos);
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

	public void addArchivo(PdfFileInfo pdfFileInfo) {
		int index = 1;

		if (archivos == null) {
			this.archivos = new ArrayList<>();
		} else {
			index = this.archivos.size() + 1;
		}
		pdfFileInfo.setIndex(index);

		this.archivos.add(pdfFileInfo);
	}

	public void removeArchivo(int index) {
		this.archivos.remove(index);
	}
	
	public void cleanArchivos() {
		setArchivos(null);
	}
	
	public void upArchivo(int selectedRow) {
		int upRow = selectedRow - 1;

		// Actualizo los indices
		PdfFileInfo pdfFileInfoSelected = this.archivos.get(selectedRow);
		pdfFileInfoSelected.setIndex(pdfFileInfoSelected.getIndex() - 1);
		
		PdfFileInfo pdfFileInfoUp = this.archivos.get(upRow);
		pdfFileInfoUp.setIndex(pdfFileInfoUp.getIndex() + 1);

		// Intercambio los elementos
		this.archivos.set(upRow, pdfFileInfoSelected);
		this.archivos.set(selectedRow, pdfFileInfoUp);
	}
	
	public void downArchivo(int selectedRow) {
		int downRow = selectedRow + 1;
		
		// Actualizo los indices
		PdfFileInfo pdfFileInfoSelected = this.archivos.get(selectedRow);
		pdfFileInfoSelected.setIndex(pdfFileInfoSelected.getIndex() + 1);
		
		PdfFileInfo pdfFileInfoDown = this.archivos.get(downRow);
		pdfFileInfoDown.setIndex(pdfFileInfoDown.getIndex() - 1);

		// Intercambio los elementos
		this.archivos.set(downRow, pdfFileInfoSelected);
		this.archivos.set(selectedRow, pdfFileInfoDown);
	}
	
	public void resetArchivo() {
		setArchivos(null);
	}
	
	public void resetOpcionesSalida() {
		setCarpetaOriginal(Boolean.TRUE);
		setCarpetaDestino(false);
		setCarpetaSalida(null);
		setSobreescribir(Boolean.TRUE);
	}
}
