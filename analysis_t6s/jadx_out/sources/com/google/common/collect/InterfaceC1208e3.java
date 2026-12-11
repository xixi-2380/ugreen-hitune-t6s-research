package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1208e3 extends Collection {
    int add(Object obj, int i3);

    int count(Object obj);

    Set elementSet();

    Set entrySet();

    @Override // com.google.common.collect.InterfaceC1208e3
    boolean equals(Object obj);

    @Override // com.google.common.collect.InterfaceC1208e3
    int hashCode();

    int remove(Object obj, int i3);

    int setCount(Object obj, int i3);

    boolean setCount(Object obj, int i3, int i10);
}
