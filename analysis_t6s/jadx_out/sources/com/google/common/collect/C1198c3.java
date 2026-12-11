package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1198c3 implements com.google.common.base.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21815a;

    public /* synthetic */ C1198c3(int i3) {
        this.f21815a = i3;
    }

    @Override // com.google.common.base.p
    public final Object apply(Object obj) {
        switch (this.f21815a) {
            case 0:
                return AbstractC1187a2.b((Collection) obj);
            case 1:
                return ((Range) obj).upperBound();
            case 2:
                return ((Range) obj).lowerBound();
            default:
                return TreeBasedTable.lambda$createColumnKeyIterator$0((Map) obj);
        }
    }
}
