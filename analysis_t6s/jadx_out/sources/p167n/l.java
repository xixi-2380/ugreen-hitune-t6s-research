package p167n;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import p122j0.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public m f36049A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f36050B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36053b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f36055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f36056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f36057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f36058h;
    public char j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f36060l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f36062n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C f36063o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f36064p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f36065q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f36066r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f36071y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f36072z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36059i = 4096;
    public int k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36061m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f36067s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f36068t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f36069u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f36070v = false;
    public boolean w = false;
    public int x = 16;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f36051C = false;

    public l(j jVar, int i3, int i10, int i11, int i12, CharSequence charSequence, int i13) {
        this.f36062n = jVar;
        this.f36052a = i10;
        this.f36053b = i3;
        this.c = i11;
        this.f36054d = i12;
        this.f36055e = charSequence;
        this.f36071y = i13;
    }

    public static void c(int i3, int i10, String str, StringBuilder sb2) {
        if ((i3 & i10) == i10) {
            sb2.append(str);
        }
    }

    @Override // p122j0.a
    public final m a() {
        return this.f36049A;
    }

    @Override // p122j0.a
    public final a b(m mVar) {
        this.f36072z = null;
        this.f36049A = mVar;
        this.f36062n.p(true);
        m mVar2 = this.f36049A;
        if (mVar2 != null) {
            mVar2.f36073a = new p082g1.a(this, 12);
            mVar2.f36074b.setVisibilityListener(mVar2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f36071y & 8) == 0) {
            return false;
        }
        if (this.f36072z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f36050B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f36062n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.w && (this.f36069u || this.f36070v)) {
            drawable = drawable.mutate();
            if (this.f36069u) {
                drawable.setTintList(this.f36067s);
            }
            if (this.f36070v) {
                drawable.setTintMode(this.f36068t);
            }
            this.w = false;
        }
        return drawable;
    }

    public final boolean e() {
        m mVar;
        if ((this.f36071y & 8) != 0) {
            if (this.f36072z == null && (mVar = this.f36049A) != null) {
                this.f36072z = mVar.f36074b.onCreateActionView(this);
            }
            if (this.f36072z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f36050B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f36062n.f(this);
        }
        return false;
    }

    public final void f(boolean z10) {
        this.x = (z10 ? 4 : 0) | (this.x & (-5));
    }

    public final void g(boolean z10) {
        if (z10) {
            this.x |= 32;
        } else {
            this.x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f36072z;
        if (view != null) {
            return view;
        }
        m mVar = this.f36049A;
        if (mVar == null) {
            return null;
        }
        View viewOnCreateActionView = mVar.f36074b.onCreateActionView(this);
        this.f36072z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f36065q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f36053b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f36060l;
        if (drawable != null) {
            return d(drawable);
        }
        int i3 = this.f36061m;
        if (i3 == 0) {
            return null;
        }
        Drawable drawableV = kotlin.reflect.full.a.v(i3, this.f36062n.f36028a);
        this.f36061m = 0;
        this.f36060l = drawableV;
        return d(drawableV);
    }

    @Override // p122j0.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f36067s;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f36068t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f36057g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f36052a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f36059i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f36058h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f36063o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f36055e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f36056f;
        return charSequence != null ? charSequence : this.f36055e;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f36066r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f36063o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f36051C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        m mVar = this.f36049A;
        if (mVar == null || !mVar.f36074b.overridesItemVisibility()) {
            return (this.x & 8) == 0;
        }
        return (this.x & 8) == 0 && this.f36049A.f36074b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i3;
        this.f36072z = view;
        this.f36049A = null;
        if (view != null && view.getId() == -1 && (i3 = this.f36052a) > 0) {
            view.setId(i3);
        }
        j jVar = this.f36062n;
        jVar.k = true;
        jVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.j == c) {
            return this;
        }
        this.j = Character.toLowerCase(c);
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        int i3 = this.x;
        int i10 = (z10 ? 1 : 0) | (i3 & (-2));
        this.x = i10;
        if (i3 != i10) {
            this.f36062n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        int i3 = this.x;
        int i10 = i3 & 4;
        j jVar = this.f36062n;
        if (i10 == 0) {
            int i11 = (i3 & (-3)) | (z10 ? 2 : 0);
            this.x = i11;
            if (i3 != i11) {
                jVar.p(false);
            }
            return this;
        }
        ArrayList arrayList = jVar.f36032f;
        int size = arrayList.size();
        jVar.w();
        for (int i12 = 0; i12 < size; i12++) {
            l lVar = (l) arrayList.get(i12);
            if (lVar.f36053b == this.f36053b && (lVar.x & 4) != 0 && lVar.isCheckable()) {
                boolean z11 = lVar == this;
                int i13 = lVar.x;
                int i14 = (z11 ? 2 : 0) | (i13 & (-3));
                lVar.x = i14;
                if (i13 != i14) {
                    lVar.f36062n.p(false);
                }
            }
        }
        jVar.v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.x |= 16;
        } else {
            this.x &= -17;
        }
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f36061m = 0;
        this.f36060l = drawable;
        this.w = true;
        this.f36062n.p(false);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f36067s = colorStateList;
        this.f36069u = true;
        this.w = true;
        this.f36062n.p(false);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f36068t = mode;
        this.f36070v = true;
        this.w = true;
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f36057g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f36058h == c) {
            return this;
        }
        this.f36058h = c;
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f36050B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f36064p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c10) {
        this.f36058h = c;
        this.j = Character.toLowerCase(c10);
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i3) {
        int i10 = i3 & 3;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f36071y = i3;
        j jVar = this.f36062n;
        jVar.k = true;
        jVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f36055e = charSequence;
        this.f36062n.p(false);
        C c = this.f36063o;
        if (c != null) {
            c.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f36056f = charSequence;
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        int i3 = this.x;
        int i10 = (z10 ? 0 : 8) | (i3 & (-9));
        this.x = i10;
        if (i3 != i10) {
            j jVar = this.f36062n;
            jVar.f36034h = true;
            jVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f36055e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final a setContentDescription(CharSequence charSequence) {
        this.f36065q = charSequence;
        this.f36062n.p(false);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final a setTooltipText(CharSequence charSequence) {
        this.f36066r = charSequence;
        this.f36062n.p(false);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i3) {
        if (this.j == c && this.k == i3) {
            return this;
        }
        this.j = Character.toLowerCase(c);
        this.k = KeyEvent.normalizeMetaState(i3);
        this.f36062n.p(false);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i3) {
        if (this.f36058h == c && this.f36059i == i3) {
            return this;
        }
        this.f36058h = c;
        this.f36059i = KeyEvent.normalizeMetaState(i3);
        this.f36062n.p(false);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c10, int i3, int i10) {
        this.f36058h = c;
        this.f36059i = KeyEvent.normalizeMetaState(i3);
        this.j = Character.toLowerCase(c10);
        this.k = KeyEvent.normalizeMetaState(i10);
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i3) {
        this.f36060l = null;
        this.f36061m = i3;
        this.w = true;
        this.f36062n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i3) {
        setTitle(this.f36062n.f36028a.getString(i3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i3) {
        int i10;
        j jVar = this.f36062n;
        Context context = jVar.f36028a;
        View viewInflate = LayoutInflater.from(context).inflate(i3, (ViewGroup) new LinearLayout(context), false);
        this.f36072z = viewInflate;
        this.f36049A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i10 = this.f36052a) > 0) {
            viewInflate.setId(i10);
        }
        jVar.k = true;
        jVar.p(true);
        return this;
    }
}
