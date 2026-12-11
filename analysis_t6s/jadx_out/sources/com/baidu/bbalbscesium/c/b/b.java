package com.baidu.bbalbscesium.c.b;

import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f15848a = c(new byte[]{Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, 112, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, 110, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, 32, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_AV_PLAY_PAUSE, 45, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_AUDIO_PASS_THROUGH, 32, Mmi.AU_MMI_AUDIO_EQ_SWITCH});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15849b;

    public b(int i3) {
        this.f15849b = i3;
    }

    public static int[] c(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    public int a() {
        return 12;
    }

    public byte[] b(byte[] bArr) {
        return a(ByteBuffer.wrap(bArr));
    }

    private static int a(int i3, int i10) {
        return (i3 >>> (-i10)) | (i3 << i10);
    }

    public ByteBuffer a(byte[] bArr, byte[] bArr2, int i3) {
        int[] iArrA = a(c(bArr), c(bArr2), i3);
        int[] iArr = (int[]) iArrA.clone();
        a(iArr);
        for (int i10 = 0; i10 < iArrA.length; i10++) {
            iArrA[i10] = iArrA[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrA, 0, 16);
        return byteBufferOrder;
    }

    public void a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() - a() < bArr.length) {
            throw new IllegalArgumentException("data output is too small");
        }
        if (bArr2 == null) {
            bArr2 = new byte[a()];
            new Random().nextBytes(bArr2);
        }
        byteBuffer.put(bArr2);
        a(bArr2, com.baidu.bbalbscesium.c.c.b.a(), byteBuffer, ByteBuffer.wrap(bArr));
    }

    private void a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer2.remaining();
        int i3 = iRemaining / 64;
        int i10 = i3 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBufferA = a(bArr, bArr2, this.f15849b + i11);
            int i12 = 64;
            if (i11 == i3) {
                i12 = iRemaining % 64;
            }
            a.a(byteBuffer, byteBuffer2, byteBufferA, i12);
        }
    }

    public static void a(int[] iArr) {
        for (int i3 = 0; i3 < 10; i3++) {
            a(iArr, 0, 4, 8, 12);
            a(iArr, 1, 5, 9, 13);
            a(iArr, 2, 6, 10, 14);
            a(iArr, 3, 7, 11, 15);
            a(iArr, 0, 5, 10, 15);
            a(iArr, 1, 6, 11, 12);
            a(iArr, 2, 7, 8, 13);
            a(iArr, 3, 4, 9, 14);
        }
    }

    public static void a(int[] iArr, int i3, int i10, int i11, int i12) {
        int i13 = iArr[i3] + iArr[i10];
        iArr[i3] = i13;
        int iA = a(i13 ^ iArr[i12], 16);
        iArr[i12] = iA;
        int i14 = iArr[i11] + iA;
        iArr[i11] = i14;
        int iA2 = a(iArr[i10] ^ i14, 12);
        iArr[i10] = iA2;
        int i15 = iArr[i3] + iA2;
        iArr[i3] = i15;
        int iA3 = a(iArr[i12] ^ i15, 8);
        iArr[i12] = iA3;
        int i16 = iArr[i11] + iA3;
        iArr[i11] = i16;
        iArr[i10] = a(iArr[i10] ^ i16, 7);
    }

    public static void a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f15848a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    public byte[] a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < a()) {
            throw new GeneralSecurityException("data too short");
        }
        byte[] bArr = new byte[a()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        a(bArr, com.baidu.bbalbscesium.c.c.b.b(), byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    public byte[] a(byte[] bArr) {
        return a(bArr, (byte[]) null);
    }

    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > Integer.MAX_VALUE - a()) {
            throw new GeneralSecurityException("data too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(a() + bArr.length);
        a(byteBufferAllocate, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    public int[] a(int[] iArr, int[] iArr2, int i3) {
        if (iArr.length != a() / 4) {
            throw new IllegalArgumentException(String.format("need 96-bit param, but got a %d-bit param", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr3 = new int[16];
        a(iArr3, iArr2);
        iArr3[12] = i3;
        System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
        return iArr3;
    }
}
