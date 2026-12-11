package com.baidu.mapapi.map;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Stroke {
    public final int color;
    public final int strokeWidth;

    public Stroke(int i3, int i10) {
        this.strokeWidth = i3 <= 0 ? 5 : i3;
        this.color = i10;
    }

    public Bundle a(Bundle bundle) {
        bundle.putInt("width", this.strokeWidth);
        Overlay.a(this.color, bundle);
        return bundle;
    }
}
