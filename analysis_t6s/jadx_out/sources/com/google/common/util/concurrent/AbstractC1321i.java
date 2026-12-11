package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1321i {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC1327o abstractC1327o, long j, C1326n c1326n, C1326n c1326n2) {
        while (!unsafe.compareAndSwapObject(abstractC1327o, j, c1326n, c1326n2)) {
            if (unsafe.getObject(abstractC1327o, j) != c1326n) {
                return false;
            }
        }
        return true;
    }
}
