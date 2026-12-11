package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Y2 extends AbstractC1213f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f21784a;

    public Y2(Map.Entry entry) {
        this.f21784a = entry;
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final int getCount() {
        return ((Collection) this.f21784a.getValue()).size();
    }

    @Override // com.google.common.collect.InterfaceC1203d3
    public final Object getElement() {
        return this.f21784a.getKey();
    }
}
