package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import p167n.C2149a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2149a f7944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u1 f7945b;

    public s1(u1 u1Var) {
        this.f7945b = u1Var;
        Context context = u1Var.f7967a.getContext();
        CharSequence charSequence = u1Var.f7973h;
        C2149a c2149a = new C2149a();
        c2149a.f35983e = 4096;
        c2149a.f35985g = 4096;
        c2149a.f35988l = null;
        c2149a.f35989m = null;
        c2149a.f35990n = false;
        c2149a.f35991o = false;
        c2149a.f35992p = 16;
        c2149a.f35987i = context;
        c2149a.f35980a = charSequence;
        this.f7944a = c2149a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        u1 u1Var = this.f7945b;
        Window.Callback callback = u1Var.k;
        if (callback == null || !u1Var.f7975l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f7944a);
    }
}
