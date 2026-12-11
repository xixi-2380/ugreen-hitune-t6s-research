package com.horcrux.svg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum FilterProperties$EdgeMode {
    UNKNOWN("unknown"),
    DUPLICATE("duplicate"),
    WRAP("wrap"),
    NONE("none");

    private static final Map<String, FilterProperties$EdgeMode> edgeModeToEnum = new HashMap();
    private final String edgeMode;

    static {
        for (FilterProperties$EdgeMode filterProperties$EdgeMode : values()) {
            edgeModeToEnum.put(filterProperties$EdgeMode.edgeMode, filterProperties$EdgeMode);
        }
    }

    FilterProperties$EdgeMode(String str) {
        this.edgeMode = str;
    }

    public static FilterProperties$EdgeMode getEnum(String str) {
        Map<String, FilterProperties$EdgeMode> map = edgeModeToEnum;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(D0.c.k("Unknown 'edgeMode' Value: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.edgeMode;
    }
}
