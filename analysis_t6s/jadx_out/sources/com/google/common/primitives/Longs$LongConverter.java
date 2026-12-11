package com.google.common.primitives;

import com.google.common.base.m;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Longs$LongConverter extends m implements Serializable {
    static final m INSTANCE = new Longs$LongConverter();
    private static final long serialVersionUID = 1;

    private Longs$LongConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Longs.stringConverter()";
    }

    @Override // com.google.common.base.m
    public String doBackward(Long l3) {
        return l3.toString();
    }

    @Override // com.google.common.base.m
    public Long doForward(String str) {
        return Long.decode(str);
    }
}
