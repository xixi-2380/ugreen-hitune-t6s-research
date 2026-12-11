package com.ugreen.uikit.dialog;

import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class BaseDialogFragment$requestDismiss$1 extends FunctionReferenceImpl implements p051dc.a {
    public BaseDialogFragment$requestDismiss$1(Object obj) {
        super(0, obj, h0.class, "prepareForExit", "prepareForExit()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m507invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m507invoke() {
        h0 h0Var = (h0) this.receiver;
        h0Var.f29753h = true;
        j0 j0Var = h0Var.f29750e;
        if (j0Var != null) {
            j0Var.setScrimAmount(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        j0 j0Var2 = h0Var.f29750e;
        if (j0Var2 != null) {
            ZytComponentDialog$prepareForExit$1 zytComponentDialog$prepareForExit$1 = new ZytComponentDialog$prepareForExit$1(h0Var);
            j0Var2.c = false;
            j0Var2.f29761e = zytComponentDialog$prepareForExit$1;
            j0Var2.f29760d = false;
        }
    }
}
