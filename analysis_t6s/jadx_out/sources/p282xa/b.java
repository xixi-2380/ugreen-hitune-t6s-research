package p282xa;

import androidx.fragment.app.H;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;
import io.mimi.sdk.ux.flow.c;
import kotlin.jvm.internal.h;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f38465b;

    public b(J j) {
        this.f38465b = j;
        this.f38464a = new c(j, 2);
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void a(C owner) {
        h.g(owner, "owner");
        ((H) this.f38465b.f30880b).getViewLifecycleOwnerLiveData().f(this.f38464a);
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        ((H) this.f38465b.f30880b).getViewLifecycleOwnerLiveData().g(this.f38464a);
    }
}
