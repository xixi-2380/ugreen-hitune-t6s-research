package p167n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends j implements SubMenu {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final l f35978A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final j f35979z;

    public C(Context context, j jVar, l lVar) {
        super(context);
        this.f35979z = jVar;
        this.f35978A = lVar;
    }

    @Override // p167n.j
    public final boolean d(l lVar) {
        return this.f35979z.d(lVar);
    }

    @Override // p167n.j
    public final boolean e(j jVar, MenuItem menuItem) {
        return super.e(jVar, menuItem) || this.f35979z.e(jVar, menuItem);
    }

    @Override // p167n.j
    public final boolean f(l lVar) {
        return this.f35979z.f(lVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f35978A;
    }

    @Override // p167n.j
    public final String j() {
        l lVar = this.f35978A;
        int i3 = lVar != null ? lVar.f36052a : 0;
        if (i3 == 0) {
            return null;
        }
        return B.b(i3, "android:menu:actionviewstates:");
    }

    @Override // p167n.j
    public final j k() {
        return this.f35979z.k();
    }

    @Override // p167n.j
    public final boolean m() {
        return this.f35979z.m();
    }

    @Override // p167n.j
    public final boolean n() {
        return this.f35979z.n();
    }

    @Override // p167n.j
    public final boolean o() {
        return this.f35979z.o();
    }

    @Override // p167n.j, android.view.Menu
    public final void setGroupDividerEnabled(boolean z10) {
        this.f35979z.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f35978A.setIcon(drawable);
        return this;
    }

    @Override // p167n.j, android.view.Menu
    public final void setQwertyMode(boolean z10) {
        this.f35979z.setQwertyMode(z10);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i3) {
        u(0, null, i3, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i3) {
        u(i3, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i3) {
        this.f35978A.setIcon(i3);
        return this;
    }
}
