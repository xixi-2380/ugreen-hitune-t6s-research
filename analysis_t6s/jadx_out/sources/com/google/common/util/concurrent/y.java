package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC1187a2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        AbstractC1187a2.o(3, "initialArraySize");
        return new ArrayList(3);
    }
}
