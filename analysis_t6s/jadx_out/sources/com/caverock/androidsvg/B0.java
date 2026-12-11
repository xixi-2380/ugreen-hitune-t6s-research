package com.caverock.androidsvg;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f19636a;

    static {
        HashMap map = new HashMap(10);
        f19636a = map;
        map.put("none", PreserveAspectRatio$Alignment.none);
        map.put("xMinYMin", PreserveAspectRatio$Alignment.xMinYMin);
        map.put("xMidYMin", PreserveAspectRatio$Alignment.xMidYMin);
        map.put("xMaxYMin", PreserveAspectRatio$Alignment.xMaxYMin);
        map.put("xMinYMid", PreserveAspectRatio$Alignment.xMinYMid);
        map.put("xMidYMid", PreserveAspectRatio$Alignment.xMidYMid);
        map.put("xMaxYMid", PreserveAspectRatio$Alignment.xMaxYMid);
        map.put("xMinYMax", PreserveAspectRatio$Alignment.xMinYMax);
        map.put("xMidYMax", PreserveAspectRatio$Alignment.xMidYMax);
        map.put("xMaxYMax", PreserveAspectRatio$Alignment.xMaxYMax);
    }
}
