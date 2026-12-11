package com.baidu.bbalbscesium.c.a;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandom f15831a = new SecureRandom();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f15832b;

    public c() {
        this.f15832b = null;
        this.f15832b = new e(new b(), 16);
    }

    public void a(int i3, byte[] bArr, byte[] bArr2) throws InvalidAlgorithmParameterException {
        this.f15832b.a(i3, bArr, bArr2, f15831a);
    }

    public final byte[] a(byte[] bArr) {
        if (bArr != null) {
            return this.f15832b.a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws InvalidAlgorithmParameterException {
        c cVar = new c();
        cVar.a(2, bArr, bArr2);
        return cVar.a(bArr3);
    }
}
