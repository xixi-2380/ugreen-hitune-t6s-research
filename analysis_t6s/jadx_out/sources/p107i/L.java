package p107i;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0338m;
import java.lang.ref.WeakReference;
import p095h3.c;
import p154m.a;
import p154m.b;
import p154m.i;
import p167n.h;
import p167n.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L extends b implements h {
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f30884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f30885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f30886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ M f30887g;

    public L(M m2, Context context, c cVar) {
        this.f30887g = m2;
        this.c = context;
        this.f30885e = cVar;
        j jVar = new j(context);
        jVar.f36036l = 1;
        this.f30884d = jVar;
        jVar.f36031e = this;
    }

    @Override // p154m.b
    public final void a() {
        M m2 = this.f30887g;
        if (m2.f30897i != this) {
            return;
        }
        if (m2.f30902p) {
            m2.j = this;
            m2.k = this.f30885e;
        } else {
            this.f30885e.a(this);
        }
        this.f30885e = null;
        m2.t(false);
        ActionBarContextView actionBarContextView = m2.f30894f;
        if (actionBarContextView.k == null) {
            actionBarContextView.e();
        }
        m2.c.setHideOnContentScrollEnabled(m2.f30907u);
        m2.f30897i = null;
    }

    @Override // p154m.b
    public final View b() {
        WeakReference weakReference = this.f30886f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p154m.b
    public final j c() {
        return this.f30884d;
    }

    @Override // p154m.b
    public final MenuInflater d() {
        return new i(this.c);
    }

    @Override // p154m.b
    public final CharSequence e() {
        return this.f30887g.f30894f.getSubtitle();
    }

    @Override // p154m.b
    public final CharSequence f() {
        return this.f30887g.f30894f.getTitle();
    }

    @Override // p154m.b
    public final void g() {
        if (this.f30887g.f30897i != this) {
            return;
        }
        j jVar = this.f30884d;
        jVar.w();
        try {
            this.f30885e.b(this, jVar);
        } finally {
            jVar.v();
        }
    }

    @Override // p154m.b
    public final boolean h() {
        return this.f30887g.f30894f.f7564s;
    }

    @Override // p167n.h
    public final boolean i(j jVar, MenuItem menuItem) {
        c cVar = this.f30885e;
        if (cVar != null) {
            return ((a) cVar.f30783b).f(this, menuItem);
        }
        return false;
    }

    @Override // p154m.b
    public final void j(View view) {
        this.f30887g.f30894f.setCustomView(view);
        this.f30886f = new WeakReference(view);
    }

    @Override // p154m.b
    public final void k(int i3) {
        l(this.f30887g.f30890a.getResources().getString(i3));
    }

    @Override // p154m.b
    public final void l(CharSequence charSequence) {
        this.f30887g.f30894f.setSubtitle(charSequence);
    }

    @Override // p154m.b
    public final void m(int i3) {
        n(this.f30887g.f30890a.getResources().getString(i3));
    }

    @Override // p154m.b
    public final void n(CharSequence charSequence) {
        this.f30887g.f30894f.setTitle(charSequence);
    }

    @Override // p154m.b
    public final void o(boolean z10) {
        this.f35775b = z10;
        this.f30887g.f30894f.setTitleOptional(z10);
    }

    @Override // p167n.h
    public final void s(j jVar) {
        if (this.f30885e == null) {
            return;
        }
        g();
        C0338m c0338m = this.f30887g.f30894f.f7551d;
        if (c0338m != null) {
            c0338m.n();
        }
    }
}
