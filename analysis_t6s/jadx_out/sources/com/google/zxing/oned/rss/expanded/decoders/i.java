package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends O3.a {
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f22201e;

    public i(int i3, String str) {
        super(i3, 3);
        this.c = str;
        this.f22201e = false;
        this.f22200d = 0;
    }

    public i(int i3, String str, int i10) {
        super(i3, 3);
        this.f22201e = true;
        this.f22200d = i10;
        this.c = str;
    }
}
