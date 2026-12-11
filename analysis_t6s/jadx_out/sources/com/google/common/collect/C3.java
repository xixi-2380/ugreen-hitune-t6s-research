package com.google.common.collect;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface C3 extends InterfaceC1208e3, A3 {
    @Override // com.google.common.collect.A3
    Comparator comparator();

    C3 descendingMultiset();

    @Override // com.google.common.collect.InterfaceC1208e3
    NavigableSet elementSet();

    @Override // com.google.common.collect.InterfaceC1208e3
    Set entrySet();

    InterfaceC1203d3 firstEntry();

    C3 headMultiset(Object obj, BoundType boundType);

    InterfaceC1203d3 lastEntry();

    InterfaceC1203d3 pollFirstEntry();

    InterfaceC1203d3 pollLastEntry();

    C3 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    C3 tailMultiset(Object obj, BoundType boundType);
}
