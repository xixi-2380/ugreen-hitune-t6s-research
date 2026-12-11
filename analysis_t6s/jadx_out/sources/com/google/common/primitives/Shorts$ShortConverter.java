package com.google.common.primitives;

import com.google.common.base.m;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Shorts$ShortConverter extends m implements Serializable {
    static final m INSTANCE = new Shorts$ShortConverter();
    private static final long serialVersionUID = 1;

    private Shorts$ShortConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Shorts.stringConverter()";
    }

    @Override // com.google.common.base.m
    public String doBackward(Short sh) {
        return sh.toString();
    }

    @Override // com.google.common.base.m
    public Short doForward(String str) {
        return Short.decode(str);
    }
}
