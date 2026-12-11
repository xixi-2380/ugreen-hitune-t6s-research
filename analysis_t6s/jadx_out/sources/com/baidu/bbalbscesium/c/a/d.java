package com.baidu.bbalbscesium.c.a;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes.dex */
class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected byte[] f15833a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f15834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f15835f;

    public d(b bVar) {
        super(bVar);
        this.f15835f = null;
        int i3 = this.c;
        this.f15834e = new byte[i3];
        this.f15833a = new byte[i3];
    }

    @Override // com.baidu.bbalbscesium.c.a.f
    public void a() {
        System.arraycopy(this.f15845d, 0, this.f15833a, 0, this.c);
    }

    @Override // com.baidu.bbalbscesium.c.a.f
    public void b() {
        if (this.f15835f == null) {
            this.f15835f = new byte[this.c];
        }
        System.arraycopy(this.f15833a, 0, this.f15835f, 0, this.c);
    }

    @Override // com.baidu.bbalbscesium.c.a.f
    public void c() {
        System.arraycopy(this.f15835f, 0, this.f15833a, 0, this.c);
    }

    @Override // com.baidu.bbalbscesium.c.a.f
    public void a(boolean z10, String str, byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        if (bArr == null || bArr2 == null || bArr2.length != this.c) {
            throw new InvalidKeyException("Internal error");
        }
        this.f15845d = bArr2;
        a();
        this.f15844b.a(z10, str, bArr);
    }

    @Override // com.baidu.bbalbscesium.c.a.f
    public void b(byte[] bArr, int i3, int i10, byte[] bArr2, int i11) {
        int i12;
        int i13 = i10 + i3;
        byte[] bArr3 = (bArr != bArr2 || i3 < i11 || i3 - i11 >= this.c) ? null : (byte[]) bArr.clone();
        while (i3 < i13) {
            this.f15844b.b(bArr, i3, this.f15834e, 0);
            int i14 = 0;
            while (true) {
                i12 = this.c;
                if (i14 >= i12) {
                    break;
                }
                bArr2[i14 + i11] = (byte) (this.f15834e[i14] ^ this.f15833a[i14]);
                i14++;
            }
            byte[] bArr4 = this.f15833a;
            if (bArr3 == null) {
                System.arraycopy(bArr, i3, bArr4, 0, i12);
            } else {
                System.arraycopy(bArr3, i3, bArr4, 0, i12);
            }
            int i15 = this.c;
            i3 += i15;
            i11 += i15;
        }
    }

    @Override // com.baidu.bbalbscesium.c.a.f
    public void a(byte[] bArr, int i3, int i10, byte[] bArr2, int i11) {
        int i12 = i10 + i3;
        while (i3 < i12) {
            for (int i13 = 0; i13 < this.c; i13++) {
                this.f15834e[i13] = (byte) (bArr[i13 + i3] ^ this.f15833a[i13]);
            }
            this.f15844b.a(this.f15834e, 0, bArr2, i11);
            System.arraycopy(bArr2, i11, this.f15833a, 0, this.c);
            int i14 = this.c;
            i3 += i14;
            i11 += i14;
        }
    }
}
