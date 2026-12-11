package com.baidu.mshield.utility;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.ac.F;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public static String a(Context context, String str, boolean z10, boolean z11) throws Throwable {
        return a(context, str, "", z10, z11, true, null);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return c(bArr, bArr2);
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i3 = (i3 + 1) & 255;
            byte b10 = bArrA[i3];
            i10 = ((b10 & 255) + i10) & 255;
            bArrA[i3] = bArrA[i10];
            bArrA[i10] = b10;
            byte b11 = (byte) (bArrA[((bArrA[i3] & 255) + (b10 & 255)) & 255] ^ bArr[i11]);
            bArr3[i11] = b11;
            bArr3[i11] = (byte) (b11 ^ 42);
        }
        return bArr3;
    }

    public static String a(Context context, String str, String str2, boolean z10, boolean z11) throws Throwable {
        return a(context, str, str2, z10, z11, false, "");
    }

    public static String a(Context context, String str, String str2, boolean z10, boolean z11, String str3) throws Throwable {
        return a(context, str, str2, z10, z11, false, str3);
    }

    public static String a(Context context, String str, String str2, boolean z10, boolean z11, boolean z12, String str3) throws Throwable {
        byte[] bytes;
        String strA;
        String str4 = "";
        if (!com.baidu.mshield.b.e.a.c(context)) {
            return "";
        }
        String[] strArrB = a.b(context);
        String str5 = strArrB[0];
        String str6 = strArrB[1];
        String strValueOf = String.valueOf(new Date().getTime() / 1000);
        String strA2 = com.baidu.mshield.b.f.e.a(str5 + strValueOf + str6);
        byte[] bArrA = com.baidu.mshield.core.c.a();
        com.baidu.mshield.b.c.a.b("after get aesKey:".concat(new String(bArrA)));
        com.baidu.mshield.b.c.a.b("after get aesKey:base64:" + Base64.encode(bArrA, 0));
        if (!TextUtils.isEmpty(str2)) {
            byte[] bArrA2 = com.baidu.mshield.b.a.c.a(str2.getBytes());
            com.baidu.mshield.b.c.a.b("afterGzipPostBody,length=" + bArrA2.length);
            bytes = F.getInstance().ae(bArrA2, bArrA);
        } else {
            bytes = "".getBytes();
        }
        com.baidu.mshield.b.c.a.b("afterEncryptPostBody length=" + bytes.length + "," + new String(bytes));
        byte[] bytes2 = com.baidu.mshield.b.f.e.a(c.a(context)).getBytes();
        com.baidu.mshield.b.c.a.b("afterLoadRc4Key:".concat(new String(bytes2)));
        byte[] bArrRe = F.getInstance().re(bArrA, bytes2);
        com.baidu.mshield.b.c.a.b("after ar:sKey length=" + bArrRe.length);
        String strEncodeToString = Base64.encodeToString(bArrRe, 0);
        com.baidu.mshield.b.c.a.b("after Base64:sKey=" + strEncodeToString);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/250/");
        sb2.append(str5);
        D0.c.C(sb2, "/", strValueOf, "/", strA2);
        if (!TextUtils.isEmpty(strEncodeToString)) {
            sb2.append("?skey=");
            sb2.append(URLEncoder.encode(strEncodeToString, "utf-8"));
        }
        com.baidu.mshield.b.c.a.b(sb2.toString());
        try {
            if (z12) {
                strA = new com.baidu.mshield.b.d.b(context, null).a(sb2.toString());
            } else {
                strA = new com.baidu.mshield.b.d.b(context, null).a(sb2.toString(), bytes);
            }
            str4 = strA;
        } catch (Throwable th) {
            a.a(th);
        }
        com.baidu.mshield.b.c.a.b("r:" + str4);
        if (z10 && TextUtils.isEmpty(str4)) {
            a(context);
            throw new NetworkErrorException("response is empty");
        }
        if (!z11) {
            return str4;
        }
        JSONObject jSONObject = new JSONObject(str4);
        String strOptString = jSONObject.optString("skey");
        com.baidu.mshield.b.c.a.b("base sKey from server:" + strOptString);
        byte[] bArrDecode = Base64.decode(strOptString, 0);
        com.baidu.mshield.b.c.a.b("after Base64 decode:server aeskey size=" + bArrDecode.length);
        byte[] bArrRd = F.getInstance().rd(bArrDecode, bytes2);
        com.baidu.mshield.b.c.a.b("after dr aes key:size=".concat(new String(bArrRd)));
        String strOptString2 = jSONObject.optString("response");
        com.baidu.mshield.b.c.a.b("plugins:requestId:" + jSONObject.optString("request_id"));
        com.baidu.mshield.b.c.a.b("plugins:response Base64:" + strOptString2);
        byte[] bArrDecode2 = Base64.decode(strOptString2, 0);
        com.baidu.mshield.b.c.a.b("after Base64 decode:server aeskey size=" + bArrDecode2.length);
        byte[] bArrAd = F.getInstance().ad(bArrDecode2, bArrRd);
        if (bArrDecode2.length > 0 && (bArrAd == null || bArrAd.length == 0)) {
            a.d(context);
            throw new NetworkErrorException("aes is fail");
        }
        String str7 = new String(bArrAd);
        com.baidu.mshield.b.c.a.b("sdk res:".concat(str7));
        return str7;
    }

    public static void a(Context context) {
        try {
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(context);
            if (System.currentTimeMillis() - aVarA.f() > 86400000) {
                HashMap map = new HashMap();
                if (com.baidu.mshield.b.a.d.a(context)) {
                    map.put("0", Integer.valueOf(aVarA.j() + 1));
                    map.put("1", Integer.valueOf(aVarA.k()));
                } else {
                    map.put("0", Integer.valueOf(aVarA.j()));
                    map.put("1", Integer.valueOf(aVarA.k() + 1));
                }
                aVarA.d(0);
                aVarA.c(0);
                aVarA.g();
                a.a(context, "1067112", map);
                return;
            }
            if (com.baidu.mshield.b.a.d.a(context)) {
                aVarA.a(aVarA.j() + 1);
            } else {
                aVarA.b(aVarA.k() + 1);
            }
        } catch (Throwable th) {
            a.a(th);
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return c(bArr, bArr2);
    }

    public static byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i3 = 0; i3 < 256; i3++) {
            bArr2[i3] = (byte) i3;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = bArr[length] & 255;
            byte b10 = bArr2[i11];
            i10 = (i12 + (b10 & 255) + i10) & 255;
            bArr2[i11] = bArr2[i10];
            bArr2[i10] = b10;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }
}
