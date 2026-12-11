package com.bumptech.glide.load.data;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends FilterInputStream {
    public static final byte[] c = {-1, -31, 0, BinaryMemcacheOpcodes.TOUCH, 69, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f19323d = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f19324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19325b;

    public i(InputStream inputStream, int i3) {
        super(inputStream);
        if (i3 < -1 || i3 > 8) {
            throw new IllegalArgumentException(B.b(i3, "Cannot add invalid orientation: "));
        }
        this.f19324a = (byte) i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i3;
        int i10;
        int i11 = this.f19325b;
        if (i11 < 2 || i11 > (i10 = f19323d)) {
            i3 = super.read();
        } else {
            i3 = i11 == i10 ? this.f19324a : c[i11 - 2] & 255;
        }
        if (i3 != -1) {
            this.f19325b++;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f19325b = (int) (((long) this.f19325b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i10) throws IOException {
        int i11;
        int i12 = this.f19325b;
        int i13 = f19323d;
        if (i12 > i13) {
            i11 = super.read(bArr, i3, i10);
        } else if (i12 == i13) {
            bArr[i3] = this.f19324a;
            i11 = 1;
        } else if (i12 < 2) {
            i11 = super.read(bArr, i3, 2 - i12);
        } else {
            int iMin = Math.min(i13 - i12, i10);
            System.arraycopy(c, this.f19325b - 2, bArr, i3, iMin);
            i11 = iMin;
        }
        if (i11 > 0) {
            this.f19325b += i11;
        }
        return i11;
    }
}
