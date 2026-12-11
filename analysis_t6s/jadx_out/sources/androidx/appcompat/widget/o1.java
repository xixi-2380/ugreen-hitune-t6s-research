package androidx.appcompat.widget;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o1 implements p167n.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p167n.j f7923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p167n.l f7924b;
    public final /* synthetic */ Toolbar c;

    public o1(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // p167n.v
    public final boolean a(p167n.C c) {
        return false;
    }

    @Override // p167n.v
    public final boolean d(p167n.l lVar) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.f7754h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f7754h);
            }
            toolbar.addView(toolbar.f7754h);
        }
        View actionView = lVar.getActionView();
        toolbar.f7755i = actionView;
        this.f7924b = lVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f7755i);
            }
            p1 p1VarH = Toolbar.h();
            p1VarH.f7925a = (toolbar.f7758n & 112) | 8388611;
            p1VarH.f7926b = 2;
            toolbar.f7755i.setLayoutParams(p1VarH);
            toolbar.addView(toolbar.f7755i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((p1) childAt.getLayoutParams()).f7926b != 2 && childAt != toolbar.f7748a) {
                toolbar.removeViewAt(childCount);
                toolbar.f7732E.add(childAt);
            }
        }
        toolbar.requestLayout();
        lVar.f36051C = true;
        lVar.f36062n.p(false);
        KeyEvent.Callback callback = toolbar.f7755i;
        if (callback instanceof p154m.c) {
            ((p154m.c) callback).onActionViewExpanded();
        }
        toolbar.w();
        return true;
    }

    @Override // p167n.v
    public final Parcelable e() {
        return null;
    }

    @Override // p167n.v
    public final boolean f(p167n.l lVar) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.f7755i;
        if (callback instanceof p154m.c) {
            ((p154m.c) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f7755i);
        toolbar.removeView(toolbar.f7754h);
        toolbar.f7755i = null;
        ArrayList arrayList = toolbar.f7732E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f7924b = null;
        toolbar.requestLayout();
        lVar.f36051C = false;
        lVar.f36062n.p(false);
        toolbar.w();
        return true;
    }

    @Override // p167n.v
    public final void g(boolean z10) {
        if (this.f7924b != null) {
            p167n.j jVar = this.f7923a;
            if (jVar != null) {
                int size = jVar.f36032f.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (this.f7923a.getItem(i3) == this.f7924b) {
                        return;
                    }
                }
            }
            f(this.f7924b);
        }
    }

    @Override // p167n.v
    public final int getId() {
        return 0;
    }

    @Override // p167n.v
    public final void h(Context context, p167n.j jVar) {
        p167n.l lVar;
        p167n.j jVar2 = this.f7923a;
        if (jVar2 != null && (lVar = this.f7924b) != null) {
            jVar2.d(lVar);
        }
        this.f7923a = jVar;
    }

    @Override // p167n.v
    public final boolean i() {
        return false;
    }

    @Override // p167n.v
    public final void c(Parcelable parcelable) {
    }

    @Override // p167n.v
    public final void b(p167n.j jVar, boolean z10) {
    }
}
