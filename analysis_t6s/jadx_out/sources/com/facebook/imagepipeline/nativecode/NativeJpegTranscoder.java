package com.facebook.imagepipeline.nativecode;

import T2.d;
import T2.e;
import android.graphics.ColorSpace;
import b3.r;
import com.facebook.common.internal.ImmutableList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p242t2.c;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class NativeJpegTranscoder implements p072f3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20070b;
    public boolean c;

    public static void e(InputStream inputStream, r rVar, int i3, int i10, int i11) throws IOException {
        b.w();
        if (!(i10 >= 1)) {
            throw new IllegalArgumentException();
        }
        if (!(i10 <= 16)) {
            throw new IllegalArgumentException();
        }
        if (!(i11 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i11 <= 100)) {
            throw new IllegalArgumentException();
        }
        ImmutableList immutableList = p072f3.c.f30310a;
        if (!(i3 >= 0 && i3 <= 270 && i3 % 90 == 0)) {
            throw new IllegalArgumentException();
        }
        g.b((i10 == 8 && i3 == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg(inputStream, rVar, i3, i10, i11);
    }

    public static void f(InputStream inputStream, r rVar, int i3, int i10, int i11) throws IOException {
        boolean z10;
        b.w();
        if (!(i10 >= 1)) {
            throw new IllegalArgumentException();
        }
        if (!(i10 <= 16)) {
            throw new IllegalArgumentException();
        }
        if (!(i11 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i11 <= 100)) {
            throw new IllegalArgumentException();
        }
        ImmutableList immutableList = p072f3.c.f30310a;
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z10 = true;
                break;
            default:
                z10 = false;
                break;
        }
        if (!z10) {
            throw new IllegalArgumentException();
        }
        g.b((i10 == 8 && i3 == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation(inputStream, rVar, i3, i10, i11);
    }

    @c
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i3, int i10, int i11) throws IOException;

    @c
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i3, int i10, int i11) throws IOException;

    @Override // p072f3.a
    public final String a() {
        return "NativeJpegTranscoder";
    }

    @Override // p072f3.a
    public final boolean b(Z2.g gVar, e eVar, d dVar) {
        if (eVar == null) {
            eVar = e.f4816b;
        }
        return p072f3.c.c(eVar, dVar, gVar, this.f20069a) < 8;
    }

    @Override // p072f3.a
    public final boolean c(Q2.c cVar) {
        return cVar == Q2.b.f4175a;
    }

    @Override // p072f3.a
    public final A3.e d(Z2.g gVar, r rVar, e eVar, d dVar, ColorSpace colorSpace) {
        Integer num = 85;
        if (eVar == null) {
            eVar = e.f4816b;
        }
        int iU = F0.a.u(eVar, dVar, gVar, this.f20070b);
        try {
            int iC = p072f3.c.c(eVar, dVar, gVar, this.f20069a);
            int iMax = Math.max(1, 8 / iU);
            if (this.c) {
                iC = iMax;
            }
            InputStream inputStreamM = gVar.m();
            ImmutableList immutableList = p072f3.c.f30310a;
            gVar.C();
            if (immutableList.contains(Integer.valueOf(gVar.f6489d))) {
                int iA = p072f3.c.a(eVar, gVar);
                g.d(inputStreamM, "Cannot transcode from null input stream!");
                f(inputStreamM, rVar, iA, iC, num.intValue());
            } else {
                int iB = p072f3.c.b(eVar, gVar);
                g.d(inputStreamM, "Cannot transcode from null input stream!");
                e(inputStreamM, rVar, iB, iC, num.intValue());
            }
            p242t2.a.b(inputStreamM);
            return new A3.e(iU != 1 ? 0 : 1, 9);
        } catch (Throwable th) {
            p242t2.a.b(null);
            throw th;
        }
    }
}
