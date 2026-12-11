package com.doubaosdk.doubaoagentsdk.domain;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Sid {
    public static final String CCM = "CCM";
    public static final String FGS = "FGS";
    public static final String FND = "FND";
    public static final String GTD = "GTD";
    public static final String TKN = "TKN";
    public static HashMap<String, String> map;

    static {
        HashMap<String, String> map2 = new HashMap<>();
        map = map2;
        map2.put(FGS, FGS);
        map.put(GTD, GTD);
        map.put(FND, FND);
        map.put(CCM, CCM);
    }
}
