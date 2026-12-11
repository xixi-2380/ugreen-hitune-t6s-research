package com.google.common.collect;

import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1268q3 {
    Set asRanges();

    InterfaceC1268q3 complement();

    boolean encloses(Range range);

    boolean isEmpty();

    void removeAll(InterfaceC1268q3 interfaceC1268q3);
}
