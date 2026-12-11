package com.baidu.bbalbscesium.c.c;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f15855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static byte[] f15856b;

    public static byte[] a() {
        byte[] bArr = f15855a;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(a.f15851a).modPow(new BigInteger(a.f15852b), new BigInteger(a.f15854e)).toByteArray();
        f15855a = byteArray;
        return byteArray;
    }

    public static byte[] b() {
        byte[] bArr = f15856b;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(a.c).modPow(new BigInteger(a.f15853d), new BigInteger(a.f15854e)).toByteArray();
        f15856b = byteArray;
        return byteArray;
    }
}
