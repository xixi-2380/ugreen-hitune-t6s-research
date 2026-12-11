package com.ugreen.uikit.dialog;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S f29685b;

    public /* synthetic */ Q(S s10, int i3) {
        this.f29684a = i3;
        this.f29685b = s10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f29684a) {
            case 0:
                C1720t c1720t = new C1720t();
                S s10 = this.f29685b;
                s10.u(c1720t);
                s10.dismiss();
                break;
            case 1:
                C1721u c1721u = new C1721u();
                S s11 = this.f29685b;
                s11.u(c1721u);
                s11.dismiss();
                break;
            case 2:
                C1719s c1719s = new C1719s();
                S s12 = this.f29685b;
                s12.u(c1719s);
                s12.dismiss();
                break;
            default:
                c0 c0Var = (c0) this.f29685b;
                if (c0Var.I(c0Var.H())) {
                    c0Var.u(new C1721u());
                    c0Var.dismiss();
                    break;
                }
                break;
        }
    }
}
