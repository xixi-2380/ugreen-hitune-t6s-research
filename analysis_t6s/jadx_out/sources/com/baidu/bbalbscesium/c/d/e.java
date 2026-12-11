package com.baidu.bbalbscesium.c.d;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f15867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f15868b;

    public e(byte[] bArr, byte[] bArr2) {
        this.f15867a = new BigInteger(bArr);
        this.f15868b = new BigInteger(bArr2);
    }

    @Override // com.baidu.bbalbscesium.c.d.d
    public BigInteger a() {
        return this.f15867a;
    }

    @Override // com.baidu.bbalbscesium.c.d.d
    public BigInteger b() {
        return this.f15868b;
    }
}
