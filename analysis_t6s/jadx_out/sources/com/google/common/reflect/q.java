package com.google.common.reflect;

import com.google.common.collect.AbstractC1253n3;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends AbstractC1253n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Comparator f22058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f22059b;

    public q(AbstractC1253n3 abstractC1253n3, HashMap map) {
        this.f22058a = abstractC1253n3;
        this.f22059b = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        HashMap map = this.f22059b;
        Object obj3 = map.get(obj);
        Objects.requireNonNull(obj3);
        Object obj4 = map.get(obj2);
        Objects.requireNonNull(obj4);
        return this.f22058a.compare(obj3, obj4);
    }
}
