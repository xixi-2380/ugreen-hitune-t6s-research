package com.google.common.collect;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21654a = new ArrayList();

    public final ImmutableTable a() {
        ArrayList arrayList = this.f21654a;
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? RegularImmutableTable.forCells(arrayList, null, null) : new SingletonImmutableTable((S3) AbstractC1187a2.E(arrayList));
        }
        return ImmutableTable.of();
    }
}
