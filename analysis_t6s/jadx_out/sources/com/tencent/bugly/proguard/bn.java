package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bn extends AbstractC1419m implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static byte[] f26607d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f26608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26609b;
    public byte[] c;

    public bn() {
        this.f26608a = (byte) 0;
        this.f26609b = "";
        this.c = null;
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26608a, 0);
        c1418l.a(this.f26609b, 1);
        byte[] bArr = this.c;
        if (bArr != null) {
            c1418l.a(bArr, 2);
        }
    }

    public bn(byte b10, String str, byte[] bArr) {
        this.f26608a = b10;
        this.f26609b = str;
        this.c = bArr;
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26608a = c1417k.a(this.f26608a, 0, true);
        this.f26609b = c1417k.b(1, true);
        if (f26607d == null) {
            f26607d = new byte[]{0};
        }
        this.c = c1417k.c(2, false);
    }
}
