package com.google.common.primitives;

import com.google.common.base.m;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Ints$IntConverter extends m implements Serializable {
    static final m INSTANCE = new Ints$IntConverter();
    private static final long serialVersionUID = 1;

    private Ints$IntConverter() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Ints.stringConverter()";
    }

    @Override // com.google.common.base.m
    public String doBackward(Integer num) {
        return num.toString();
    }

    @Override // com.google.common.base.m
    public Integer doForward(String str) {
        return Integer.decode(str);
    }
}
