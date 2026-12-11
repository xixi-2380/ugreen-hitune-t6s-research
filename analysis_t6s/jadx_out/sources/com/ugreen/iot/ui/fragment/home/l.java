package com.ugreen.iot.ui.fragment.home;

import F9.G;
import androidx.core.view.L0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.ui.fragment.c f28765b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(com.ugreen.iot.ui.fragment.c cVar, Object obj, int i3) {
        this.f28764a = i3;
        this.f28765b = cVar;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f28764a) {
            case 0:
                return DevicesFragment$gotoConnectSpp$1.invokeSuspend$lambda$1$lambda$0((DevicesFragment) this.f28765b, (String) this.c, ((Boolean) obj).booleanValue());
            default:
                r rVar = (r) this.f28765b;
                G g3 = (G) this.c;
                L0 it = (L0) obj;
                kotlin.jvm.internal.h.g(it, "it");
                rVar.j = g3.f1809d.getPaddingTop();
                return kotlin.m.f33901a;
        }
    }
}
