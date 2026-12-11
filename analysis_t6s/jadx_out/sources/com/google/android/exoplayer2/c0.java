package com.google.android.exoplayer2;

import android.media.MediaFormat;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements D4.j, E4.a, V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D4.j f20743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E4.a f20744b;
    public D4.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E4.a f20745d;

    @Override // com.google.android.exoplayer2.V
    public final void a(int i3, Object obj) {
        if (i3 == 6) {
            this.f20743a = (D4.j) obj;
            return;
        }
        if (i3 == 7) {
            this.f20744b = (E4.a) obj;
            return;
        }
        if (i3 != 10000) {
            return;
        }
        E4.l lVar = (E4.l) obj;
        if (lVar == null) {
            this.c = null;
            this.f20745d = null;
        } else {
            this.c = lVar.getVideoFrameMetadataListener();
            this.f20745d = lVar.getCameraMotionListener();
        }
    }

    @Override // D4.j
    public final void b(long j, long j2, C1155y c1155y, MediaFormat mediaFormat) {
        long j3;
        long j9;
        C1155y c1155y2;
        MediaFormat mediaFormat2;
        D4.j jVar = this.c;
        if (jVar != null) {
            jVar.b(j, j2, c1155y, mediaFormat);
            mediaFormat2 = mediaFormat;
            c1155y2 = c1155y;
            j9 = j2;
            j3 = j;
        } else {
            j3 = j;
            j9 = j2;
            c1155y2 = c1155y;
            mediaFormat2 = mediaFormat;
        }
        D4.j jVar2 = this.f20743a;
        if (jVar2 != null) {
            jVar2.b(j3, j9, c1155y2, mediaFormat2);
        }
    }

    @Override // E4.a
    public final void c(long j, float[] fArr) {
        E4.a aVar = this.f20745d;
        if (aVar != null) {
            aVar.c(j, fArr);
        }
        E4.a aVar2 = this.f20744b;
        if (aVar2 != null) {
            aVar2.c(j, fArr);
        }
    }

    @Override // E4.a
    public final void d() {
        E4.a aVar = this.f20745d;
        if (aVar != null) {
            aVar.d();
        }
        E4.a aVar2 = this.f20744b;
        if (aVar2 != null) {
            aVar2.d();
        }
    }
}
