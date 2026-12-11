package com.google.common.cache;

import com.google.common.collect.ImmutableMap;

/* JADX INFO: renamed from: com.google.common.cache.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1173l extends InterfaceC1164c, com.google.common.base.p {
    @Override // com.google.common.base.p
    Object apply(Object obj);

    Object get(Object obj);

    ImmutableMap getAll(Iterable iterable);

    Object getUnchecked(Object obj);

    void refresh(Object obj);
}
