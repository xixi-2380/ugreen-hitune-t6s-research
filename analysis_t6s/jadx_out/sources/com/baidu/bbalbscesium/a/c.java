package com.baidu.bbalbscesium.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class c {
    public static void a(byte[] bArr, byte[] bArr2, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("start should be more than zero!");
        }
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("dst array should not be null or empty");
        }
        if (bArr2 == null || bArr2.length == 0) {
            throw new IllegalArgumentException("src array should not be null or empty");
        }
        if (bArr.length < bArr2.length) {
            throw new IllegalArgumentException("dst array length should be longer than:" + bArr2.length);
        }
        if (bArr.length >= bArr2.length + i3) {
            System.arraycopy(bArr2, 0, bArr, i3, bArr2.length);
        } else {
            throw new IllegalArgumentException("start should be less than:" + (bArr.length - bArr2.length));
        }
    }

    public static byte[] a(byte[] bArr, int i3) {
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("original array should not be null or empty");
        }
        if (i3 >= 0) {
            return Arrays.copyOf(bArr, i3);
        }
        throw new IllegalArgumentException("length should be more than zero!");
    }
}
