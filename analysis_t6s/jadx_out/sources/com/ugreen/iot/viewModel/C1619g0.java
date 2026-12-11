package com.ugreen.iot.viewModel;

import com.tencent.mmkv.MMKV;
import kotlin.Lazy;
import kotlin.collections.builders.ListBuilder;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1619g0 extends C1620h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f29232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.G0 f29233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.G0 f29234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f29235i;
    public final T0 j;

    public C1619g0(androidx.p011lifecycle.b0 savedStateHandle) {
        kotlin.jvm.internal.h.g(savedStateHandle, "savedStateHandle");
        this.f29231e = savedStateHandle;
        Lazy lazyB = kotlin.d.b(new C(2));
        this.f29232f = lazyB;
        boolean zE = ((MMKV) lazyB.getValue()).e(com.ugreen.common.g.f27628H, true);
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        listBuilderP.add(MainTab.Device);
        if (zE) {
            listBuilderP.add(MainTab.WhiteNoise);
        }
        listBuilderP.add(MainTab.Mine);
        this.f29233g = new kotlinx.coroutines.flow.G0(AbstractC2086k.c(listBuilderP.build()));
        this.f29234h = new kotlinx.coroutines.flow.G0(AbstractC2086k.c(Boolean.valueOf(((MMKV) lazyB.getValue()).e(com.ugreen.common.g.f27629I, true))));
        Lazy lazyB2 = kotlin.d.b(new C1639x(this, 1));
        this.f29235i = lazyB2;
        this.j = (T0) lazyB2.getValue();
    }
}
