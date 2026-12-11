package com.baidu.geofence.a;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static String a(String str) {
        String string = "";
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i3 = 0; i3 < bArrDigest.length; i3++) {
                int i10 = bArrDigest[i3];
                if (i10 < 0) {
                    i10 += 256;
                }
                if (i10 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i10));
            }
            string = stringBuffer.toString();
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            return string;
        }
    }

    private static String b(HashMap<String, String> map, String str) {
        String strEncode;
        Iterator<String> it = map.keySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList);
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = 0;
        while (i3 < arrayList.size()) {
            String str2 = (String) arrayList.get(i3);
            stringBuffer.append(str2);
            stringBuffer.append("=");
            if (str == null) {
                try {
                    strEncode = URLEncoder.encode(map.get(str2), "UTF-8");
                } catch (UnsupportedEncodingException | NullPointerException e10) {
                    e10.printStackTrace();
                    strEncode = null;
                }
            } else {
                strEncode = URLEncoder.encode(map.get(str2), "UTF-8").replaceAll("\\+", "%20").replaceAll("\\%7E", "~");
            }
            stringBuffer.append(strEncode);
            i3++;
            if (i3 < arrayList.size() && str != null) {
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString();
    }

    public static String a(HashMap<String, String> map, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(b(map, str));
        return a(stringBuffer.toString() + "99754106633f94d350db34d548d6091a");
    }
}
