package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1305y1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f21986b;

    public /* synthetic */ C1305y1(Comparator comparator, int i3) {
        this.f21985a = i3;
        this.f21986b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f21985a) {
            case 0:
                return ImmutableSortedMap.lambda$fromEntries$0(this.f21986b, (Map.Entry) obj, (Map.Entry) obj2);
            default:
                return this.f21986b.compare(((L1) obj).a(), ((L1) obj2).a());
        }
    }
}
