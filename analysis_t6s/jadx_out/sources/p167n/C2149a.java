package p167n;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p122j0.a;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2149a implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f35980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f35981b;
    public Intent c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f35982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f35984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f35986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f35987i;
    public CharSequence j;
    public CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f35988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f35989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f35992p;

    @Override // p122j0.a
    public final m a() {
        return null;
    }

    @Override // p122j0.a
    public final a b(m mVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f35986h;
        if (drawable != null) {
            if (this.f35990n || this.f35991o) {
                this.f35986h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f35986h = drawableMutate;
                if (this.f35990n) {
                    drawableMutate.setTintList(this.f35988l);
                }
                if (this.f35991o) {
                    this.f35986h.setTintMode(this.f35989m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f35985g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f35984f;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f35986h;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f35988l;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f35989m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f35983e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f35982d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f35980a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f35981b;
        return charSequence != null ? charSequence : this.f35980a;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f35992p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f35992p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f35992p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f35992p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.f35984f = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f35992p = (z10 ? 1 : 0) | (this.f35992p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f35992p = (z10 ? 2 : 0) | (this.f35992p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f35992p = (z10 ? 16 : 0) | (this.f35992p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f35986h = drawable;
        c();
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f35988l = colorStateList;
        this.f35990n = true;
        c();
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f35989m = mode;
        this.f35991o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.f35982d = c;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c10) {
        this.f35982d = c;
        this.f35984f = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f35980a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f35981b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        this.f35992p = (this.f35992p & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i3) {
        this.f35984f = Character.toLowerCase(c);
        this.f35985g = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final a setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i3) {
        this.f35982d = c;
        this.f35983e = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i3) {
        this.f35980a = this.f35987i.getResources().getString(i3);
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final a setTooltipText(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i3) {
        this.f35986h = this.f35987i.getDrawable(i3);
        c();
        return this;
    }

    @Override // p122j0.a, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c10, int i3, int i10) {
        this.f35982d = c;
        this.f35983e = KeyEvent.normalizeMetaState(i3);
        this.f35984f = Character.toLowerCase(c10);
        this.f35985g = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i3) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i3) {
        return this;
    }
}
