package com.jieli.component.utils;

import androidx.compose.foundation.text.o;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class StringUtil {
    public static boolean isAllLetter(String str) {
        return str.matches("[a-zA-Z]+");
    }

    public static boolean isAllLetterAndNum(String str) {
        return str.matches("[a-zA-Z0-9]+");
    }

    public static String removeAllMark(String str) {
        return Pattern.compile("[`~!@#$%^&*()+=|{}':;',\\[\\].<>/?~！@#￥%……& ;*（）_——+|{}【】‘；：”“’。，、？-]").matcher(str).replaceAll("").trim();
    }

    public static String splitAndFilterString(String str, int i3) {
        if (str == null || str.trim().equals("")) {
            return "";
        }
        String strReplaceAll = str.replaceAll("\\&[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
        return strReplaceAll.length() <= i3 ? strReplaceAll : o.m(strReplaceAll.substring(0, i3), "......");
    }
}
