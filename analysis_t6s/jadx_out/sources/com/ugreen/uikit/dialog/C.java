package com.ugreen.uikit.dialog;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29665b;

    public /* synthetic */ C(Object obj, int i3) {
        this.f29664a = i3;
        this.f29665b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29664a) {
            case 0:
                UActionSheet uActionSheet = (UActionSheet) this.f29665b;
                CharSequence charSequence = (CharSequence) obj;
                String string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                x0 x0Var = uActionSheet.w;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                androidx.p011lifecycle.C viewLifecycleOwner = uActionSheet.getViewLifecycleOwner();
                kotlin.jvm.internal.h.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                uActionSheet.w = kotlin.reflect.full.a.U(androidx.p011lifecycle.A.h(viewLifecycleOwner), new UActionSheet$debounceSearchKeyChanged$1(uActionSheet, string, null));
                return kotlin.m.f33901a;
            case 1:
                String str = (String) this.f29665b;
                C1716o it = (C1716o) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(kotlin.jvm.internal.h.b(it.f29769a, str));
            case 2:
                C1716o c1716o = (C1716o) this.f29665b;
                C1716o it2 = (C1716o) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return Boolean.valueOf(kotlin.jvm.internal.h.b(it2.f29769a, c1716o.f29769a));
            default:
                C1713l c1713l = (C1713l) this.f29665b;
                View view = (View) obj;
                kotlin.jvm.internal.h.g(view, "view");
                c1713l.getClass();
                return kotlin.m.f33901a;
        }
    }
}
