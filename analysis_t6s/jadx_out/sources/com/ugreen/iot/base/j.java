package com.ugreen.iot.base;

import F9.f0;
import F9.g0;
import F9.h0;
import com.ugreen.uikit.widget.UPageTitleLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28364b;

    public /* synthetic */ j(Object obj, int i3) {
        this.f28363a = i3;
        this.f28364b = obj;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f28363a) {
            case 0:
                UPageTitleLayout root = ((f0) ((k) this.f28364b).y()).c;
                kotlin.jvm.internal.h.f(root, "root");
                return root;
            case 1:
                return h0.a(((o) this.f28364b).getLayoutInflater(), null);
            case 2:
                UPageTitleLayout ptlRoot = ((g0) ((k) this.f28364b).y()).c;
                kotlin.jvm.internal.h.f(ptlRoot, "ptlRoot");
                return ptlRoot;
            default:
                g0 g0Var = ((p) this.f28364b).f28373f;
                if (g0Var == null) {
                    kotlin.jvm.internal.h.n("actionBinding");
                    throw null;
                }
                UPageTitleLayout ptlRoot2 = g0Var.c;
                kotlin.jvm.internal.h.f(ptlRoot2, "ptlRoot");
                return ptlRoot2;
        }
    }
}
