package com.baidu.mapapi.navi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
/* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f17936a;

    static {
        int[] iArr = new int[NaviParaOption.NaviRoutePolicy.values().length];
        f17936a = iArr;
        try {
            iArr[NaviParaOption.NaviRoutePolicy.BLK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f17936a[NaviParaOption.NaviRoutePolicy.TIME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f17936a[NaviParaOption.NaviRoutePolicy.DIS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f17936a[NaviParaOption.NaviRoutePolicy.FEE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f17936a[NaviParaOption.NaviRoutePolicy.HIGHWAY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f17936a[NaviParaOption.NaviRoutePolicy.DEFAULT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
