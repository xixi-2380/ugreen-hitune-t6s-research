package io.reactivex.rxjava3.internal.util;

import Ob.h;
import Ob.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum ArrayListSupplier implements j, h {
    INSTANCE;

    public static <T, O> h asFunction() {
        return INSTANCE;
    }

    public static <T> j asSupplier() {
        return INSTANCE;
    }

    @Override // Ob.h
    public List<Object> apply(Object obj) {
        return new ArrayList();
    }

    @Override // Ob.j
    public List<Object> get() {
        return new ArrayList();
    }
}
