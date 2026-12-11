package H4;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends p026c0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f2443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2444b = 0;

    public m() {
    }

    @Override // p026c0.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i3) {
        x(coordinatorLayout, view, i3);
        if (this.f2443a == null) {
            this.f2443a = new n(view);
        }
        n nVar = this.f2443a;
        View view2 = nVar.f2445a;
        nVar.f2446b = view2.getTop();
        nVar.c = view2.getLeft();
        this.f2443a.a();
        int i10 = this.f2444b;
        if (i10 == 0) {
            return true;
        }
        this.f2443a.b(i10);
        this.f2444b = 0;
        return true;
    }

    public final int w() {
        n nVar = this.f2443a;
        if (nVar != null) {
            return nVar.f2447d;
        }
        return 0;
    }

    public void x(CoordinatorLayout coordinatorLayout, View view, int i3) {
        coordinatorLayout.k(i3, view);
    }

    public m(int i3) {
    }
}
