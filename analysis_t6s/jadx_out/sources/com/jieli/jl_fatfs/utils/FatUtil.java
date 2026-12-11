package com.jieli.jl_fatfs.utils;

import androidx.compose.foundation.text.o;
import com.jieli.jl_fatfs.model.CallInfo;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.util.WatchFileUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FatUtil {
    public static byte[] getCallInfoData(List<CallInfo> list) {
        if (list == null || list.isEmpty()) {
            return new byte[20];
        }
        byte[] bArr = new byte[list.size() * 40];
        Iterator<CallInfo> it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            byte[] bytes = it.next().getBytes();
            if (bytes != null) {
                System.arraycopy(bytes, 0, bArr, length, bytes.length);
                length += bytes.length;
            }
        }
        return bArr;
    }

    public static String getFatFilePath(String str) {
        return getFatFilePath("/", str);
    }

    public static String getFatFsErrorCodeMsg(int i3) {
        return WatchError.getErrorDesc(WatchError.fatfsToWatchErr(i3));
    }

    public static String getFatFsName(String str) {
        return getFatFsName(12, str);
    }

    public static List<CallInfo> parseCallInfoList(byte[] bArr) {
        if (bArr == null || bArr.length < 40) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (bArr.length - i3 >= 40) {
            String strTrim = new String(bArr, i3, 20).trim();
            String strTrim2 = new String(bArr, i3 + 20, 20).trim();
            i3 += 40;
            arrayList.add(new CallInfo(strTrim, strTrim2));
        }
        return arrayList;
    }

    public static String getFatFilePath(String str, String str2) {
        String fileName = WatchFileUtil.getFileName(str2);
        if (fileName == null || str == null) {
            return null;
        }
        String fatFsName = getFatFsName(fileName);
        if (str.equalsIgnoreCase(fatFsName)) {
            return str;
        }
        return str.equalsIgnoreCase("/") ? o.m(str, fatFsName) : o.o(str, "/", fatFsName);
    }

    public static String getFatFsName(int i3, String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (str.length() > i3) {
            int iLastIndexOf = str.lastIndexOf(".");
            if (iLastIndexOf != -1) {
                String strSubstring = str.substring(0, iLastIndexOf);
                String strSubstring2 = str.substring(iLastIndexOf + 1);
                int length = (i3 - 1) - strSubstring2.length();
                if (length > strSubstring.length()) {
                    length = strSubstring.length();
                }
                str = o.o(strSubstring.substring(0, length).replaceAll("\\.", "_"), ".", strSubstring2);
            } else {
                str = str.substring(0, i3);
            }
        }
        return str.toUpperCase();
    }
}
