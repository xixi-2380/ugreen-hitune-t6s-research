package p107i;

import C4.C0171f;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C0338m;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o1;
import androidx.appcompat.widget.u1;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.unisdk.h6magic.custom.ota.e;
import com.ugreen.unisdk.h6magic.utlis.f;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p082g1.a;
import p167n.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class H extends AbstractC1748a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f30868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window.Callback f30869b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f30873g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G f30874h = new G(this, 0);

    public H(Toolbar toolbar, CharSequence charSequence, u uVar) {
        a aVar = new a(this, 2);
        u1 u1Var = new u1(toolbar, false);
        this.f30868a = u1Var;
        uVar.getClass();
        this.f30869b = uVar;
        u1Var.k = uVar;
        toolbar.setOnMenuItemClickListener(aVar);
        if (!u1Var.f7972g) {
            u1Var.f7973h = charSequence;
            if ((u1Var.f7968b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (u1Var.f7972g) {
                    AbstractC0872f0.p(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.c = new f(this, 7);
    }

    @Override // p107i.AbstractC1748a
    public final boolean a() {
        C0338m c0338m;
        ActionMenuView actionMenuView = this.f30868a.f7967a.f7748a;
        return (actionMenuView == null || (c0338m = actionMenuView.f7597t) == null || !c0338m.l()) ? false : true;
    }

    @Override // p107i.AbstractC1748a
    public final boolean b() {
        l lVar;
        o1 o1Var = this.f30868a.f7967a.f7740M;
        if (o1Var == null || (lVar = o1Var.f7924b) == null) {
            return false;
        }
        if (o1Var == null) {
            lVar = null;
        }
        if (lVar == null) {
            return true;
        }
        lVar.collapseActionView();
        return true;
    }

    @Override // p107i.AbstractC1748a
    public final void c(boolean z10) {
        if (z10 == this.f30872f) {
            return;
        }
        this.f30872f = z10;
        ArrayList arrayList = this.f30873g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p107i.AbstractC1748a
    public final int d() {
        return this.f30868a.f7968b;
    }

    @Override // p107i.AbstractC1748a
    public final Context e() {
        return this.f30868a.f7967a.getContext();
    }

    @Override // p107i.AbstractC1748a
    public final boolean f() {
        u1 u1Var = this.f30868a;
        Toolbar toolbar = u1Var.f7967a;
        G g3 = this.f30874h;
        toolbar.removeCallbacks(g3);
        Toolbar toolbar2 = u1Var.f7967a;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        toolbar2.postOnAnimation(g3);
        return true;
    }

    @Override // p107i.AbstractC1748a
    public final void h() {
        this.f30868a.f7967a.removeCallbacks(this.f30874h);
    }

    @Override // p107i.AbstractC1748a
    public final boolean i(int i3, KeyEvent keyEvent) {
        Menu menuT = t();
        if (menuT == null) {
            return false;
        }
        menuT.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuT.performShortcut(i3, keyEvent, 0);
    }

    @Override // p107i.AbstractC1748a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // p107i.AbstractC1748a
    public final boolean k() {
        return this.f30868a.f7967a.v();
    }

    @Override // p107i.AbstractC1748a
    public final void m(boolean z10) {
        int i3 = z10 ? 4 : 0;
        u1 u1Var = this.f30868a;
        u1Var.a((i3 & 4) | (u1Var.f7968b & (-5)));
    }

    @Override // p107i.AbstractC1748a
    public final void n() {
        u1 u1Var = this.f30868a;
        u1Var.a(u1Var.f7968b & (-9));
    }

    @Override // p107i.AbstractC1748a
    public final void o(Drawable drawable) {
        u1 u1Var = this.f30868a;
        u1Var.f7971f = drawable;
        Toolbar toolbar = u1Var.f7967a;
        if ((u1Var.f7968b & 4) == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = u1Var.f7978o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // p107i.AbstractC1748a
    public final void q(CharSequence charSequence) {
        u1 u1Var = this.f30868a;
        u1Var.f7972g = true;
        Toolbar toolbar = u1Var.f7967a;
        u1Var.f7973h = charSequence;
        if ((u1Var.f7968b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (u1Var.f7972g) {
                AbstractC0872f0.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p107i.AbstractC1748a
    public final void r(CharSequence charSequence) {
        u1 u1Var = this.f30868a;
        if (u1Var.f7972g) {
            return;
        }
        Toolbar toolbar = u1Var.f7967a;
        u1Var.f7973h = charSequence;
        if ((u1Var.f7968b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (u1Var.f7972g) {
                AbstractC0872f0.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu t() {
        boolean z10 = this.f30871e;
        u1 u1Var = this.f30868a;
        if (!z10) {
            C0171f c0171f = new C0171f(this, 10);
            e eVar = new e(this, 8);
            Toolbar toolbar = u1Var.f7967a;
            toolbar.f7741N = c0171f;
            toolbar.f7742O = eVar;
            ActionMenuView actionMenuView = toolbar.f7748a;
            if (actionMenuView != null) {
                actionMenuView.f7598u = c0171f;
                actionMenuView.f7599v = eVar;
            }
            this.f30871e = true;
        }
        return u1Var.f7967a.getMenu();
    }

    @Override // p107i.AbstractC1748a
    public final void g() {
    }

    @Override // p107i.AbstractC1748a
    public final void l(boolean z10) {
    }

    @Override // p107i.AbstractC1748a
    public final void p(boolean z10) {
    }
}
