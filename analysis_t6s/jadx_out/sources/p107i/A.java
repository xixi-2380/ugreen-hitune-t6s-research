package p107i;

import Q3.l;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.p;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.InterfaceC0887n;
import androidx.p012savedstate.i;
import com.ugreen.iot.R;
import p154m.a;
import p154m.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class A extends p implements InterfaceC1758k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f30853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f30854e;

    /* JADX WARN: Type inference failed for: r2v2, types: [i.z] */
    public A(Context context, int i3) {
        int i10;
        if (i3 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i10 = typedValue.resourceId;
        } else {
            i10 = i3;
        }
        super(context, i10);
        this.f30854e = new InterfaceC0887n() { // from class: i.z
            @Override // androidx.core.view.InterfaceC0887n
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f31047a.e(keyEvent);
            }
        };
        o oVarC = c();
        if (i3 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i3 = typedValue2.resourceId;
        }
        ((y) oVarC).f31021T = i3;
        oVarC.g();
    }

    @Override // androidx.activity.p, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        y yVar = (y) c();
        yVar.D();
        ((ViewGroup) yVar.f31002A.findViewById(android.R.id.content)).addView(view, layoutParams);
        yVar.f31035m.a(yVar.f31034l.getCallback());
    }

    public final o c() {
        if (this.f30853d == null) {
            n nVar = o.f30966a;
            this.f30853d = new y(getContext(), getWindow(), this, this);
        }
        return this.f30853d;
    }

    public final void d() {
        androidx.p011lifecycle.A.m(getWindow().getDecorView(), this);
        i.b(getWindow().getDecorView(), this);
        l.V(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().h();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC0880j0.b(this.f30854e, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i3) {
        y yVar = (y) c();
        yVar.D();
        return yVar.f31034l.findViewById(i3);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().e();
    }

    @Override // androidx.activity.p, android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().d();
        super.onCreate(bundle);
        c().g();
    }

    @Override // androidx.activity.p, android.app.Dialog
    public final void onStop() {
        super.onStop();
        y yVar = (y) c();
        yVar.H();
        AbstractC1748a abstractC1748a = yVar.f31037o;
        if (abstractC1748a != null) {
            abstractC1748a.p(false);
        }
    }

    @Override // p107i.InterfaceC1758k
    public final b onWindowStartingSupportActionMode(a aVar) {
        return null;
    }

    @Override // androidx.activity.p, android.app.Dialog
    public void setContentView(int i3) {
        d();
        c().m(i3);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().q(charSequence);
    }

    @Override // androidx.activity.p, android.app.Dialog
    public void setContentView(View view) {
        d();
        c().n(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i3) {
        super.setTitle(i3);
        c().q(getContext().getString(i3));
    }

    @Override // androidx.activity.p, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        c().o(view, layoutParams);
    }

    @Override // p107i.InterfaceC1758k
    public final void onSupportActionModeFinished(b bVar) {
    }

    @Override // p107i.InterfaceC1758k
    public final void onSupportActionModeStarted(b bVar) {
    }
}
