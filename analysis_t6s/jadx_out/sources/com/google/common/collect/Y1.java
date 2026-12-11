package com.google.common.collect;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface Y1 extends T2 {
    @Override // com.google.common.collect.T2
    List get(Object obj);

    @Override // com.google.common.collect.T2
    List removeAll(Object obj);

    @Override // com.google.common.collect.T2
    List replaceValues(Object obj, Iterable iterable);
}
