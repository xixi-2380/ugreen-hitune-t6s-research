package com.tencent.bugly.proguard;

import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1420n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f26733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f26734b;

    static {
        byte[] bArr = {48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 65, 66, 67, 68, 69, 70};
        byte[] bArr2 = new byte[256];
        byte[] bArr3 = new byte[256];
        for (int i3 = 0; i3 < 256; i3++) {
            bArr2[i3] = bArr[i3 >>> 4];
            bArr3[i3] = bArr[i3 & 15];
        }
        f26733a = bArr2;
        f26734b = bArr3;
    }

    public static boolean a(int i3, int i10) {
        return i3 == i10;
    }

    public static boolean a(long j, long j2) {
        return j == j2;
    }

    public static boolean a(boolean z10, boolean z11) {
        return z10 == z11;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj.equals(obj2);
    }

    public static byte[] a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        byte[] bArr = new byte[iPosition];
        System.arraycopy(byteBuffer.array(), 0, bArr, 0, iPosition);
        return bArr;
    }
}
