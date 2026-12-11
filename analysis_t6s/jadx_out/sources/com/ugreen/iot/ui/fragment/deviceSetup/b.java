package com.ugreen.iot.ui.fragment.deviceSetup;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28717a;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p022b9.j wifiInfo = (p022b9.j) obj;
        kotlin.jvm.internal.h.g(wifiInfo, "wifiInfo");
        e eVar = this.f28717a;
        eVar.getParentFragment();
        eVar.requireContext();
        eVar.dismiss();
        return kotlin.m.f33901a;
    }
}
