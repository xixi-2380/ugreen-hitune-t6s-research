package p167n;

import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f36076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f36077b;

    public o(q qVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f36077b = qVar;
        this.f36076a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f36076a.onMenuItemActionCollapse(this.f36077b.h(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f36076a.onMenuItemActionExpand(this.f36077b.h(menuItem));
    }
}
