package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SymbolTable {
    private final int indexMask;
    private final String[] symbols;

    public SymbolTable(int i3) {
        this.indexMask = i3 - 1;
        this.symbols = new String[i3];
        addSymbol("$ref", 0, 4, 1185263);
        String str = JSON.DEFAULT_TYPE_KEY;
        addSymbol(str, 0, str.length(), JSON.DEFAULT_TYPE_KEY.hashCode());
    }

    public static int hash(char[] cArr, int i3, int i10) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            i12 = (i12 * 31) + cArr[i3];
            i11++;
            i3++;
        }
        return i12;
    }

    private static String subString(String str, int i3, int i10) {
        char[] cArr = new char[i10];
        str.getChars(i3, i10 + i3, cArr, 0);
        return new String(cArr);
    }

    public String addSymbol(char[] cArr, int i3, int i10) {
        return addSymbol(cArr, i3, i10, hash(cArr, i3, i10));
    }

    public String addSymbol(char[] cArr, int i3, int i10, int i11) {
        int i12 = this.indexMask & i11;
        String str = this.symbols[i12];
        if (str != null) {
            if (i11 == str.hashCode() && i10 == str.length()) {
                for (int i13 = 0; i13 < i10; i13++) {
                    if (cArr[i3 + i13] == str.charAt(i13)) {
                    }
                }
                return str;
            }
            return new String(cArr, i3, i10);
        }
        String strIntern = new String(cArr, i3, i10).intern();
        this.symbols[i12] = strIntern;
        return strIntern;
    }

    public String addSymbol(String str, int i3, int i10, int i11) {
        return addSymbol(str, i3, i10, i11, false);
    }

    public String addSymbol(String str, int i3, int i10, int i11, boolean z10) {
        int i12 = this.indexMask & i11;
        String str2 = this.symbols[i12];
        if (str2 != null) {
            if (i11 == str2.hashCode() && i10 == str2.length() && str.startsWith(str2, i3)) {
                return str2;
            }
            String strSubString = subString(str, i3, i10);
            if (z10) {
                this.symbols[i12] = strSubString;
            }
            return strSubString;
        }
        if (i10 != str.length()) {
            str = subString(str, i3, i10);
        }
        String strIntern = str.intern();
        this.symbols[i12] = strIntern;
        return strIntern;
    }
}
