package com.horcrux.svg;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReadableMap f22519b;
    public final /* synthetic */ Callback c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22520d;

    public z0(int i3, ReadableMap readableMap, Callback callback, int i10) {
        this.f22518a = i3;
        this.f22519b = readableMap;
        this.c = callback;
        this.f22520d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f22518a;
        SvgView svgViewByTag = SvgViewManager.getSvgViewByTag(i3);
        if (svgViewByTag == null) {
            SvgViewManager.runWhenViewIsAvailable(i3, new y0(0, this));
            return;
        }
        if (svgViewByTag.notRendered()) {
            svgViewByTag.setToDataUrlTask(new y0(1, this));
            return;
        }
        Callback callback = this.c;
        ReadableMap readableMap = this.f22519b;
        if (readableMap != null) {
            callback.invoke(svgViewByTag.toDataURL(readableMap.getInt("width"), readableMap.getInt("height")));
        } else {
            callback.invoke(svgViewByTag.toDataURL());
        }
    }
}
