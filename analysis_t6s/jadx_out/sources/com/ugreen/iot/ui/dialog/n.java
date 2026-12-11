package com.ugreen.iot.ui.dialog;

import com.ugreen.common.map.CoordType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f28632b;

    static {
        int[] iArr = new int[CoordType.values().length];
        try {
            iArr[CoordType.WGS84.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f28631a = iArr;
        int[] iArr2 = new int[ChooseMapAppDialog$MapType.values().length];
        try {
            iArr2[ChooseMapAppDialog$MapType.BAIDU.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[ChooseMapAppDialog$MapType.AMAP.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ChooseMapAppDialog$MapType.TENCENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ChooseMapAppDialog$MapType.GOOGLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused5) {
        }
        f28632b = iArr2;
    }
}
