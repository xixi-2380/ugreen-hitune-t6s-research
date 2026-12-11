package io.mimi.sdk.profile.results.shared;

import io.mimi.sdk.ux.widget.c;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class InfoDialogManager$show$1$1$1 extends FunctionReferenceImpl implements p051dc.a {
    public InfoDialogManager$show$1$1$1(Object obj) {
        super(0, obj, c.class, "dismiss", "dismiss()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m616invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m616invoke() {
        ((c) this.receiver).dismiss();
    }
}
