package com.baidu.bbalbscesium.c.a;

import javax.crypto.ShortBufferException;

/* JADX INFO: loaded from: classes.dex */
final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15847a;

    public h(int i3) {
        this.f15847a = i3;
    }

    @Override // com.baidu.bbalbscesium.c.a.i
    public int a(int i3) {
        int i10 = this.f15847a;
        return i10 - (i3 % i10);
    }

    @Override // com.baidu.bbalbscesium.c.a.i
    public int b(byte[] bArr, int i3, int i10) {
        int i11;
        if (bArr == null || i10 == 0) {
            return 0;
        }
        int i12 = i10 + i3;
        int i13 = bArr[i12 - 1];
        int i14 = i13 & 255;
        if (i14 < 1 || i14 > this.f15847a || (i11 = i12 - i14) < i3) {
            return -1;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if (bArr[i11 + i15] != i13) {
                return -1;
            }
        }
        return i11;
    }

    @Override // com.baidu.bbalbscesium.c.a.i
    public void a(byte[] bArr, int i3, int i10) throws ShortBufferException {
        if (bArr == null) {
            return;
        }
        if (i3 + i10 > bArr.length) {
            throw new ShortBufferException("Buffer too small to hold padding");
        }
        byte b10 = (byte) (i10 & 255);
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11 + i3] = b10;
        }
    }
}
