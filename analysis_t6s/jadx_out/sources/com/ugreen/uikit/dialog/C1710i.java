package com.ugreen.uikit.dialog;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1710i implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29755b;

    public /* synthetic */ C1710i(Object obj, int i3) {
        this.f29754a = i3;
        this.f29755b = obj;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f29754a) {
            case 0:
                return BaseDialogFragment$showFlowWithPriority$2.invokeSuspend$lambda$1((BaseDialogFragment) this.f29755b);
            case 1:
                return ((c0) this.f29755b).H();
            default:
                d0 d0Var = (d0) this.f29755b;
                Function1 function1 = d0Var.f29735f;
                if (function1 != null) {
                    function1.invoke(((c0) d0Var.f29734e.f29755b).H());
                }
                return kotlin.m.f33901a;
        }
    }
}
