package com.irs.pdfutility.util;

import java.util.HashSet;
import java.util.Set;

/**
 * Clase con diversos métodos de utilidad para la división de páginas.
 * 
 * @author IRS
 * @version 1.0.0
 */
public class DividirPaginasUtil {

    public static int[] numbers(String[] pages) throws NumberFormatException {
        int[] pagesNumbers = new int[pages.length];
        int index = 0;
        for (String page : pages) {
            pagesNumbers[index++] = Integer.parseInt(page);
        }
        
        return pagesNumbers;
    }
    
    public static boolean lessThanTotalPage(int[] pages, int totalPage) {
        for(int p : pages) {
            if (p > totalPage) {
                return false;
            }
        }
        
        return true;
    }
    
    public static boolean duplicates(int[] pages) {
        Set<Integer> values = new HashSet<Integer>();
        
        for (int p : pages) {
            if (values.contains(p)) {
                return true;
            }
            values.add(p);
        }
        
        return false;
    }
}
