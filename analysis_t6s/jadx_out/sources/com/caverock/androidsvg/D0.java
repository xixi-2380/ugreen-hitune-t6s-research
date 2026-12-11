package com.caverock.androidsvg;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f19648a;

    static {
        HashMap map = new HashMap(9);
        f19648a = map;
        SVG$Unit sVG$Unit = SVG$Unit.pt;
        map.put("xx-small", new B(0.694f, sVG$Unit));
        map.put("x-small", new B(0.833f, sVG$Unit));
        map.put("small", new B(10.0f, sVG$Unit));
        map.put("medium", new B(12.0f, sVG$Unit));
        map.put("large", new B(14.4f, sVG$Unit));
        map.put("x-large", new B(17.3f, sVG$Unit));
        map.put("xx-large", new B(20.7f, sVG$Unit));
        SVG$Unit sVG$Unit2 = SVG$Unit.percent;
        map.put("smaller", new B(83.33f, sVG$Unit2));
        map.put("larger", new B(120.0f, sVG$Unit2));
    }
}
