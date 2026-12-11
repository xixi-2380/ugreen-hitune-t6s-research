package androidx.appcompat.widget;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import p107i.C1751d;
import p107i.C1754g;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements Q, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogInterfaceC1755h f7663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L f7664b;
    public CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S f7665d;

    public K(S s10) {
        this.f7665d = s10;
    }

    @Override // androidx.appcompat.widget.Q
    public final int a() {
        return 0;
    }

    @Override // androidx.appcompat.widget.Q
    public final void b(int i3) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.Q
    public final CharSequence c() {
        return this.c;
    }

    @Override // androidx.appcompat.widget.Q
    public final Drawable d() {
        return null;
    }

    @Override // androidx.appcompat.widget.Q
    public final void dismiss() {
        DialogInterfaceC1755h dialogInterfaceC1755h = this.f7663a;
        if (dialogInterfaceC1755h != null) {
            dialogInterfaceC1755h.dismiss();
            this.f7663a = null;
        }
    }

    @Override // androidx.appcompat.widget.Q
    public final void e(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // androidx.appcompat.widget.Q
    public final void f(int i3) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.Q
    public final void g(int i3) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.Q
    public final void h(int i3, int i10) {
        if (this.f7664b == null) {
            return;
        }
        S s10 = this.f7665d;
        C1754g c1754g = new C1754g(s10.getPopupContext());
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            c1754g.setTitle(charSequence);
        }
        L l3 = this.f7664b;
        int selectedItemPosition = s10.getSelectedItemPosition();
        C1751d c1751d = c1754g.f30957a;
        c1751d.f30925r = l3;
        c1751d.f30926s = this;
        c1751d.f30929v = selectedItemPosition;
        c1751d.f30928u = true;
        DialogInterfaceC1755h dialogInterfaceC1755hCreate = c1754g.create();
        this.f7663a = dialogInterfaceC1755hCreate;
        AlertController$RecycleListView alertController$RecycleListView = dialogInterfaceC1755hCreate.f30960f.f30940f;
        alertController$RecycleListView.setTextDirection(i3);
        alertController$RecycleListView.setTextAlignment(i10);
        this.f7663a.show();
    }

    @Override // androidx.appcompat.widget.Q
    public final int i() {
        return 0;
    }

    @Override // androidx.appcompat.widget.Q
    public final boolean isShowing() {
        DialogInterfaceC1755h dialogInterfaceC1755h = this.f7663a;
        if (dialogInterfaceC1755h != null) {
            return dialogInterfaceC1755h.isShowing();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.Q
    public final void j(ListAdapter listAdapter) {
        this.f7664b = (L) listAdapter;
    }

    @Override // androidx.appcompat.widget.Q
    public final void m(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        S s10 = this.f7665d;
        s10.setSelection(i3);
        if (s10.getOnItemClickListener() != null) {
            s10.performItemClick(null, i3, this.f7664b.getItemId(i3));
        }
        dismiss();
    }
}
