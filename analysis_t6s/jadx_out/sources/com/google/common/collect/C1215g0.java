package com.google.common.collect;

import java.util.Comparator;
import java.util.TreeMap;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.google.common.collect.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1215g0 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f21854b;

    public /* synthetic */ C1215g0(Comparator comparator, int i3) {
        this.f21853a = i3;
        this.f21854b = comparator;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21853a) {
            case 0:
                return new TreeMap(this.f21854b);
            case 1:
                return new C1(this.f21854b);
            case 2:
                return new C1310z1(this.f21854b);
            default:
                return TreeMultiset.create(this.f21854b);
        }
    }
}
