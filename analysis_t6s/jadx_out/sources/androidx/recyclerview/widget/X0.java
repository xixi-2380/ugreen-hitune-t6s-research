package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W0 f13435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0 f13436b;

    public X0(W0 w3) {
        this.f13435a = w3;
        V0 v1 = new V0();
        v1.f13429b = 0;
        this.f13436b = v1;
    }

    public final View a(int i3, int i10, int i11, int i12) {
        W0 w3 = this.f13435a;
        int iB = w3.b();
        int iC = w3.c();
        int i13 = i10 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i10) {
            View childAt = w3.getChildAt(i3);
            int iA = w3.a(childAt);
            int iD = w3.d(childAt);
            V0 v1 = this.f13436b;
            v1.c = iB;
            v1.f13430d = iC;
            v1.f13431e = iA;
            v1.f13432f = iD;
            if (i11 != 0) {
                v1.f13429b = i11;
                if (v1.a()) {
                    return childAt;
                }
            }
            if (i12 != 0) {
                v1.f13429b = i12;
                if (v1.a()) {
                    view = childAt;
                }
            }
            i3 += i13;
        }
        return view;
    }

    public final boolean b(View view) {
        W0 w3 = this.f13435a;
        int iB = w3.b();
        int iC = w3.c();
        int iA = w3.a(view);
        int iD = w3.d(view);
        V0 v1 = this.f13436b;
        v1.c = iB;
        v1.f13430d = iC;
        v1.f13431e = iA;
        v1.f13432f = iD;
        v1.f13429b = 24579;
        return v1.a();
    }
}
