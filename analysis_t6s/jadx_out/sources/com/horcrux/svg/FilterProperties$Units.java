package com.horcrux.svg;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum FilterProperties$Units {
    OBJECT_BOUNDING_BOX("objectBoundingBox"),
    USER_SPACE_ON_USE("userSpaceOnUse");

    private static final Map<String, FilterProperties$Units> unitsToEnum = new HashMap();
    private final String units;

    static {
        for (FilterProperties$Units filterProperties$Units : values()) {
            unitsToEnum.put(filterProperties$Units.units, filterProperties$Units);
        }
    }

    FilterProperties$Units(String str) {
        this.units = str;
    }

    public static FilterProperties$Units getEnum(String str) {
        Map<String, FilterProperties$Units> map = unitsToEnum;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException(D0.c.k("Unknown 'Unit' Value: ", str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.units;
    }
}
