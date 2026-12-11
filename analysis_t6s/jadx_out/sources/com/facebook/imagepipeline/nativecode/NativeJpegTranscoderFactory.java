package com.facebook.imagepipeline.nativecode;

import p242t2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class NativeJpegTranscoderFactory implements p072f3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20072b;
    public final boolean c;

    @c
    public NativeJpegTranscoderFactory(int i3, boolean z10, boolean z11) {
        this.f20071a = i3;
        this.f20072b = z10;
        this.c = z11;
    }

    @Override // p072f3.b
    @c
    public p072f3.a createImageTranscoder(Q2.c cVar, boolean z10) {
        if (cVar != Q2.b.f4175a) {
            return null;
        }
        NativeJpegTranscoder nativeJpegTranscoder = new NativeJpegTranscoder();
        nativeJpegTranscoder.f20069a = z10;
        nativeJpegTranscoder.f20070b = this.f20071a;
        nativeJpegTranscoder.c = this.f20072b;
        if (this.c) {
            b.w();
        }
        return nativeJpegTranscoder;
    }
}
