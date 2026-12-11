package com.quick.qt.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f23907b = "Ă";
    private MessageDigest c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23910e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23908a = MessageDigestAlgorithms.MD5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<Object> f23909d = new HashSet();

    public d(boolean z10, String str) {
        this.f23910e = z10;
        try {
            this.c = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
        }
        if (str != null) {
            int i3 = 0;
            if (!z10) {
                String[] strArrSplit = str.split(f23907b);
                int length = strArrSplit.length;
                while (i3 < length) {
                    this.f23909d.add(strArrSplit[i3]);
                    i3++;
                }
                return;
            }
            try {
                byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
                while (i3 < bArrDecode.length / 4) {
                    int i10 = i3 * 4;
                    this.f23909d.add(Integer.valueOf(((bArrDecode[i10] & 255) << 24) + ((bArrDecode[i10 + 1] & 255) << 16) + ((bArrDecode[i10 + 2] & 255) << 8) + (bArrDecode[i10 + 3] & 255)));
                    i3++;
                }
            } catch (IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
    }

    private Integer c(String str) {
        try {
            this.c.update(str.getBytes());
            byte[] bArrDigest = this.c.digest();
            return Integer.valueOf(((bArrDigest[0] & 255) << 24) + ((bArrDigest[1] & 255) << 16) + ((bArrDigest[2] & 255) << 8) + (bArrDigest[3] & 255));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public boolean a(String str) {
        return this.f23910e ? this.f23909d.contains(c(str)) : this.f23909d.contains(str);
    }

    public void b(String str) {
        if (this.f23910e) {
            this.f23909d.add(c(str));
        } else {
            this.f23909d.add(str);
        }
    }

    public String toString() {
        if (!this.f23910e) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : this.f23909d) {
                if (sb2.length() > 0) {
                    sb2.append(f23907b);
                }
                sb2.append(obj.toString());
            }
            return sb2.toString();
        }
        byte[] bArr = new byte[this.f23909d.size() * 4];
        Iterator<Object> it = this.f23909d.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            bArr[i3] = (byte) (((-16777216) & iIntValue) >> 24);
            bArr[i3 + 1] = (byte) ((16711680 & iIntValue) >> 16);
            int i10 = i3 + 3;
            bArr[i3 + 2] = (byte) ((65280 & iIntValue) >> 8);
            i3 += 4;
            bArr[i10] = (byte) (iIntValue & 255);
        }
        return new String(Base64.encode(bArr, 0));
    }

    public void a() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Object> it = this.f23909d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (sb2.length() > 0) {
                sb2.append(",");
            }
        }
        System.out.println(sb2.toString());
    }
}
