package com.aliyun.alink.linksdk.alcs.coap;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Utils {
    private Utils() {
    }

    public static String toHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr == null) {
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            for (byte b10 : bArr) {
                sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
            }
        }
        return sb2.toString();
    }

    public static String toHexText(byte[] bArr, int i3) {
        if (bArr == null) {
            return TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        if (i3 > bArr.length) {
            i3 = bArr.length;
        }
        StringBuilder sb2 = new StringBuilder();
        if (16 < i3) {
            sb2.append(System.lineSeparator());
        }
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append(String.format("%02x", Integer.valueOf(bArr[i10] & 255)));
            if (31 == (i10 & 31)) {
                sb2.append(System.lineSeparator());
            } else {
                sb2.append(' ');
            }
        }
        if (i3 < bArr.length) {
            sb2.append(" .. ");
            sb2.append(bArr.length);
            sb2.append(" bytes");
        }
        return sb2.toString();
    }
}
