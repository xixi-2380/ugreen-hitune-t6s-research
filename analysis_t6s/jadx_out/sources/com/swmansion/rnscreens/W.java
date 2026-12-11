package com.swmansion.rnscreens;

import android.view.View;
import io.mimi.sdk.authflow.step.BaseKeyboardAwareContentSection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class W implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26118b;

    public /* synthetic */ W(Object obj, int i3) {
        this.f26117a = i3;
        this.f26118b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        switch (this.f26117a) {
            case 0:
                Z z11 = (Z) this.f26118b;
                int i3 = z11.f26131m;
                z11.j(z10 ? new com.github.douglasjunior.reactNativePdfRenderer.c(i3, z11.getId(), 11) : new com.github.douglasjunior.reactNativePdfRenderer.c(i3, z11.getId(), 9));
                break;
            case 1:
                p085g5.c cVar = (p085g5.c) this.f26118b;
                cVar.s(cVar.t());
                break;
            case 2:
                p085g5.k kVar = (p085g5.k) this.f26118b;
                kVar.f30512l = z10;
                kVar.p();
                if (!z10) {
                    kVar.s(false);
                    kVar.f30513m = false;
                }
                break;
            default:
                BaseKeyboardAwareContentSection this$0 = (BaseKeyboardAwareContentSection) this.f26118b;
                kotlin.jvm.internal.h.g(this$0, "this$0");
                if (z10) {
                    this$0.e();
                }
                break;
        }
    }
}
