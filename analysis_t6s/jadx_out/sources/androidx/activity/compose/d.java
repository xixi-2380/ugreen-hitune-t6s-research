package androidx.activity.compose;

import androidx.activity.A;
import androidx.compose.runtime.InterfaceC0662b0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0662b0 f7449a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z10, InterfaceC0662b0 interfaceC0662b0) {
        super(z10);
        this.f7449a = interfaceC0662b0;
    }

    @Override // androidx.activity.A
    public final void handleOnBackPressed() {
        ((p051dc.a) this.f7449a.getValue()).invoke();
    }
}
