package com.horcrux.svg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum FilterProperties$FeColorMatrixType {
    MATRIX("matrix"),
    SATURATE("saturate"),
    HUE_ROTATE("hueRotate"),
    LUMINANCE_TO_ALPHA("luminanceToAlpha");

    private static final Map<String, FilterProperties$FeColorMatrixType> typeToEnum = new HashMap();
    private final String type;

    static {
        for (FilterProperties$FeColorMatrixType filterProperties$FeColorMatrixType : values()) {
            typeToEnum.put(filterProperties$FeColorMatrixType.type, filterProperties$FeColorMatrixType);
        }
    }

    FilterProperties$FeColorMatrixType(String str) {
        this.type = str;
    }

    public static FilterProperties$FeColorMatrixType getEnum(String str) {
        Map<String, FilterProperties$FeColorMatrixType> map = typeToEnum;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(D0.c.k("Unknown String Value: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }
}
