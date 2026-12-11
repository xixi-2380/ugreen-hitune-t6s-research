package com.ugreen.uikit.dialog;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class BaseDialogFragment$onCreateDialog$dialog$1 extends FunctionReferenceImpl implements p051dc.a {
    public BaseDialogFragment$onCreateDialog$dialog$1(Object obj) {
        super(0, obj, BaseDialogFragment.class, "onZytCancelRequested", "onZytCancelRequested()Z", 0);
    }

    @Override // p051dc.a
    public final Boolean invoke() {
        boolean z10;
        BaseDialogFragment baseDialogFragment = (BaseDialogFragment) this.receiver;
        if (baseDialogFragment.isAdded()) {
            if (baseDialogFragment.getF29658d()) {
                if (!baseDialogFragment.j) {
                    baseDialogFragment.j = true;
                    baseDialogFragment.u(new C1720t());
                }
                baseDialogFragment.t(BaseDialogFragment.DismissMode.NORMAL);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
