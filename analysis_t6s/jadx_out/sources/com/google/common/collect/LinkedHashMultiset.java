package com.google.common.collect;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class LinkedHashMultiset<E> extends AbstractMapBasedMultiset<E> {
    public LinkedHashMultiset(int i3) {
        super(i3);
    }

    public static <E> LinkedHashMultiset<E> create() {
        return create(3);
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultiset
    public C1233j3 newBackingMap(int i3) {
        return new C1238k3(i3, 0);
    }

    public static <E> LinkedHashMultiset<E> create(int i3) {
        return new LinkedHashMultiset<>(i3);
    }

    public static <E> LinkedHashMultiset<E> create(Iterable<? extends E> iterable) {
        LinkedHashMultiset<E> linkedHashMultisetCreate = create(iterable instanceof InterfaceC1208e3 ? ((InterfaceC1208e3) iterable).elementSet().size() : 11);
        AbstractC1187a2.g(iterable, linkedHashMultisetCreate);
        return linkedHashMultisetCreate;
    }
}
