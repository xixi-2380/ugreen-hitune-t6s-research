package io.reactivex.rxjava3.internal.functions;

import Ob.j;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
enum Functions$HashSetSupplier implements j {
    INSTANCE;

    @Override // Ob.j
    public Set<Object> get() {
        return new HashSet();
    }
}
