package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface E3 extends InterfaceC1302x3 {
    @Override // com.google.common.collect.InterfaceC1302x3, com.google.common.collect.T2
    SortedSet get(Object obj);

    @Override // com.google.common.collect.InterfaceC1302x3, com.google.common.collect.T2
    SortedSet removeAll(Object obj);

    @Override // com.google.common.collect.InterfaceC1302x3, com.google.common.collect.T2
    SortedSet replaceValues(Object obj, Iterable iterable);

    Comparator valueComparator();
}
