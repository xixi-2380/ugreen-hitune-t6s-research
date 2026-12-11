package com.google.common.collect;

import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.google.common.collect.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1185a0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21792a;

    public /* synthetic */ C1185a0(int i3) {
        this.f21792a = i3;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f21792a) {
            case 0:
                return ((V0) obj).d();
            case 1:
                return ((C1285u1) obj).a();
            case 2:
                return ((C1196c1) obj).b();
            case 3:
                return ((C1290v1) obj).b();
            case 4:
                return ImmutableListMultimap.copyOf((T2) obj);
            case 5:
                return ImmutableMultiset.copyFromEntries(((InterfaceC1208e3) obj).entrySet());
            case 6:
                return ImmutableSetMultimap.copyOf((T2) obj);
            case 7:
                return ImmutableSortedMap.copyOfSorted((TreeMap) obj);
            case 8:
                return ((C1270r1) obj).a();
            case 9:
                return ((C1216g1) obj).d();
            case 10:
                return ((C1) obj).b();
            case 11:
                return ((C1201d1) obj).g();
            case 12:
                return ((C1295w1) obj).g();
            case 13:
                return ImmutableMap.copyOf((Map) obj);
            case 14:
                return ((C1310z1) obj).d();
            case 15:
                return ImmutableTable.copyOf(((X3) obj).f21779a);
            default:
                return ((D1) obj).a();
        }
    }
}
