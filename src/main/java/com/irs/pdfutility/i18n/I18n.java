package com.irs.pdfutility.i18n;

import java.net.URL;
import java.text.MessageFormat;
import java.util.ResourceBundle;

import com.irs.pdfutility.Const;

/**
 * Clase principal para la gestión de la internacionalización (i18n).
 * 
 * @author IRS
 * @version 1.0.0
 */
public class I18n {
    
    private static I18n instance;
    
    private final ResourceBundle rb;
    
    private String baseName;
    
    private I18n() {
        rb = ResourceBundle.getBundle(Const.I18N_PATH);
        this.baseName = "/" + Const.RESOURCE_PATH;
    }
    
    public static I18n getInstance() {
        if (instance == null) {
            instance = new I18n();
        }
        
        return instance;
    }

    public ResourceBundle getResourceBundle() {
        return rb;
    }
        
    public String getMessage(String key) {
        return rb.getString(key);
    }
    
    public String getMessage(String key, Object[] args) {
    	return MessageFormat.format(getMessage(key), args);
    }
    
    public URL getResource(String key) {
		return getClass().getResource(this.baseName + getMessage(key));
    }
}
