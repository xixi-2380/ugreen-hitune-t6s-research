package androidx.appcompat.widget;

import androidx.core.view.AbstractC0880j0;
import androidx.core.view.InterfaceC0884l0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends AbstractC0880j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f7955h;

    public t1(u1 u1Var, int i3) {
        this.f7952e = 0;
        this.f7955h = u1Var;
        this.f7954g = i3;
        this.f7953f = false;
    }

    @Override // androidx.core.view.AbstractC0880j0, androidx.core.view.InterfaceC0884l0
    public void onAnimationCancel() {
        switch (this.f7952e) {
            case 0:
                this.f7953f = true;
                break;
        }
    }

    @Override // androidx.core.view.InterfaceC0884l0
    public final void onAnimationEnd() {
        switch (this.f7952e) {
            case 0:
                if (!this.f7953f) {
                    ((u1) this.f7955h).f7967a.setVisibility(this.f7954g);
                }
                break;
            default:
                int i3 = this.f7954g + 1;
                this.f7954g = i3;
                p154m.j jVar = (p154m.j) this.f7955h;
                if (i3 == jVar.f35821a.size()) {
                    InterfaceC0884l0 interfaceC0884l0 = jVar.f35823d;
                    if (interfaceC0884l0 != null) {
                        interfaceC0884l0.onAnimationEnd();
                    }
                    this.f7954g = 0;
                    this.f7953f = false;
                    jVar.f35824e = false;
                }
                break;
        }
    }

    @Override // androidx.core.view.AbstractC0880j0, androidx.core.view.InterfaceC0884l0
    public final void onAnimationStart() {
        switch (this.f7952e) {
            case 0:
                ((u1) this.f7955h).f7967a.setVisibility(0);
                break;
            default:
                if (!this.f7953f) {
                    this.f7953f = true;
                    InterfaceC0884l0 interfaceC0884l0 = ((p154m.j) this.f7955h).f35823d;
                    if (interfaceC0884l0 != null) {
                        interfaceC0884l0.onAnimationStart();
                    }
                    break;
                }
                break;
        }
    }

    public t1(p154m.j jVar) {
        this.f7952e = 1;
        this.f7955h = jVar;
        this.f7953f = false;
        this.f7954g = 0;
    }
}
