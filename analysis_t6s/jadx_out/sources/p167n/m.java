package p167n;

import android.view.ActionProvider;
import p082g1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f36073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActionProvider f36074b;

    public m(q qVar, ActionProvider actionProvider) {
        this.f36074b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z10) {
        a aVar = this.f36073a;
        if (aVar != null) {
            j jVar = ((l) aVar.f30455b).f36062n;
            jVar.f36034h = true;
            jVar.p(true);
        }
    }
}
