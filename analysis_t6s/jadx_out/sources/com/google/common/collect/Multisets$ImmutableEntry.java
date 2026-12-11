package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Multisets$ImmutableEntry<E> extends AbstractC1213f3 implements Serializable {
    private static final long serialVersionUID = 0;
    private final int count;
    private final E element;

    public Multisets$ImmutableEntry(E e10, int i3) {
        this.element = e10;
        this.count = i3;
        AbstractC1187a2.o(i3, "count");
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final int getCount() {
        return this.count;
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final E getElement() {
        return this.element;
    }

    public Multisets$ImmutableEntry<E> nextInBucket() {
        return null;
    }
}
