package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1322j {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC1327o abstractC1327o, long j, C1315c c1315c, C1315c c1315c2) {
        while (!unsafe.compareAndSwapObject(abstractC1327o, j, c1315c, c1315c2)) {
            if (unsafe.getObject(abstractC1327o, j) != c1315c) {
                return false;
            }
        }
        return true;
    }
}
