package com.ugreen.iot.base;

import F9.h0;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B;
import androidx.core.view.I0;
import androidx.core.view.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28368b;

    public /* synthetic */ l(Object obj, int i3) {
        this.f28367a = i3;
        this.f28368b = obj;
    }

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View v3, L0 l3) {
        switch (this.f28367a) {
            case 0:
                o oVar = (o) this.f28368b;
                kotlin.jvm.internal.h.g(v3, "v");
                I0 i3 = l3.f12715a;
                int i10 = i3.g(519).f30716b;
                int i11 = i3.g(519).f30717d;
                View view = oVar.z().f1926d;
                ViewGroup.LayoutParams layoutParams = oVar.z().f1926d.getLayoutParams();
                layoutParams.height = i10;
                view.setLayoutParams(layoutParams);
                oVar.z().f1926d.requestLayout();
                View view2 = oVar.z().f1925b;
                ViewGroup.LayoutParams layoutParams2 = oVar.z().f1925b.getLayoutParams();
                layoutParams2.height = i11;
                view2.setLayoutParams(layoutParams2);
                oVar.z().f1925b.requestLayout();
                break;
            default:
                p pVar = (p) this.f28368b;
                kotlin.jvm.internal.h.g(v3, "<unused var>");
                p093h0.c cVarG = l3.f12715a.g(519);
                kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
                p015b1.a aVar = pVar.f28679b;
                kotlin.jvm.internal.h.d(aVar);
                View view3 = ((h0) aVar).f1926d;
                p015b1.a aVar2 = pVar.f28679b;
                kotlin.jvm.internal.h.d(aVar2);
                ViewGroup.LayoutParams layoutParams3 = ((h0) aVar2).f1926d.getLayoutParams();
                layoutParams3.height = cVarG.f30716b;
                view3.setLayoutParams(layoutParams3);
                p015b1.a aVar3 = pVar.f28679b;
                kotlin.jvm.internal.h.d(aVar3);
                ((h0) aVar3).f1926d.requestLayout();
                p015b1.a aVar4 = pVar.f28679b;
                kotlin.jvm.internal.h.d(aVar4);
                View view4 = ((h0) aVar4).f1925b;
                p015b1.a aVar5 = pVar.f28679b;
                kotlin.jvm.internal.h.d(aVar5);
                ViewGroup.LayoutParams layoutParams4 = ((h0) aVar5).f1925b.getLayoutParams();
                layoutParams4.height = cVarG.f30717d;
                view4.setLayoutParams(layoutParams4);
                p015b1.a aVar6 = pVar.f28679b;
                kotlin.jvm.internal.h.d(aVar6);
                ((h0) aVar6).f1925b.requestLayout();
                break;
        }
        return l3;
    }
}
