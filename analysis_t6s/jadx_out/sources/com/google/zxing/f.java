package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f22153b;
    public g[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BarcodeFormat f22154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f22155e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(String str, byte[] bArr, g[] gVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, gVarArr, barcodeFormat, 0);
        System.currentTimeMillis();
    }

    public final void a(Map map) {
        if (map != null) {
            Map map2 = this.f22155e;
            if (map2 == null) {
                this.f22155e = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public final void b(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f22155e == null) {
            this.f22155e = new EnumMap(ResultMetadataType.class);
        }
        this.f22155e.put(resultMetadataType, obj);
    }

    public final String toString() {
        return this.f22152a;
    }

    public f(String str, byte[] bArr, g[] gVarArr, BarcodeFormat barcodeFormat, int i3) {
        this.f22152a = str;
        this.f22153b = bArr;
        this.c = gVarArr;
        this.f22154d = barcodeFormat;
        this.f22155e = null;
    }
}
