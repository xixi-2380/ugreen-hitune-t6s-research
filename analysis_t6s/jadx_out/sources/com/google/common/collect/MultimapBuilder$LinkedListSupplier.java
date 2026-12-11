package com.google.common.collect;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum MultimapBuilder$LinkedListSupplier implements com.google.common.base.C {
    INSTANCE;

    public static <V> com.google.common.base.C instance() {
        return INSTANCE;
    }

    @Override // com.google.common.base.C
    public List<?> get() {
        return new LinkedList();
    }
}
