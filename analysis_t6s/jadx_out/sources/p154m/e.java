package p154m;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0338m;
import java.lang.ref.WeakReference;
import p095h3.c;
import p167n.h;
import p167n.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b implements h {
    public Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContextView f35781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f35782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f35783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f35785h;

    @Override // p154m.b
    public final void a() {
        if (this.f35784g) {
            return;
        }
        this.f35784g = true;
        this.f35782e.a(this);
    }

    @Override // p154m.b
    public final View b() {
        WeakReference weakReference = this.f35783f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p154m.b
    public final j c() {
        return this.f35785h;
    }

    @Override // p154m.b
    public final MenuInflater d() {
        return new i(this.f35781d.getContext());
    }

    @Override // p154m.b
    public final CharSequence e() {
        return this.f35781d.getSubtitle();
    }

    @Override // p154m.b
    public final CharSequence f() {
        return this.f35781d.getTitle();
    }

    @Override // p154m.b
    public final void g() {
        this.f35782e.b(this, this.f35785h);
    }

    @Override // p154m.b
    public final boolean h() {
        return this.f35781d.f7564s;
    }

    @Override // p167n.h
    public final boolean i(j jVar, MenuItem menuItem) {
        return ((a) this.f35782e.f30783b).f(this, menuItem);
    }

    @Override // p154m.b
    public final void j(View view) {
        this.f35781d.setCustomView(view);
        this.f35783f = view != null ? new WeakReference(view) : null;
    }

    @Override // p154m.b
    public final void k(int i3) {
        l(this.c.getString(i3));
    }

    @Override // p154m.b
    public final void l(CharSequence charSequence) {
        this.f35781d.setSubtitle(charSequence);
    }

    @Override // p154m.b
    public final void m(int i3) {
        n(this.c.getString(i3));
    }

    @Override // p154m.b
    public final void n(CharSequence charSequence) {
        this.f35781d.setTitle(charSequence);
    }

    @Override // p154m.b
    public final void o(boolean z10) {
        this.f35775b = z10;
        this.f35781d.setTitleOptional(z10);
    }

    @Override // p167n.h
    public final void s(j jVar) {
        g();
        C0338m c0338m = this.f35781d.f7551d;
        if (c0338m != null) {
            c0338m.n();
        }
    }
}
