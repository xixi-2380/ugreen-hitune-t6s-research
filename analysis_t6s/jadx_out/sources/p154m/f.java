package p154m;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import p167n.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f35787b;

    public f(Context context, b bVar) {
        this.f35786a = context;
        this.f35787b = bVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f35787b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f35787b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new y(this.f35786a, this.f35787b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f35787b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f35787b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f35787b.f35774a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f35787b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f35787b.f35775b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f35787b.g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f35787b.h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f35787b.j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f35787b.l(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f35787b.f35774a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f35787b.n(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z10) {
        this.f35787b.o(z10);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i3) {
        this.f35787b.k(i3);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i3) {
        this.f35787b.m(i3);
    }
}
