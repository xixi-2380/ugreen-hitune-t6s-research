package androidx.constraintlayout.core.widgets.analyzer;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f12599f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f12600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12601b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f12602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12603e;

    public final void a(ArrayList arrayList) {
        int size = this.f12600a.size();
        if (this.f12603e != -1 && size > 0) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                p pVar = (p) arrayList.get(i3);
                if (this.f12603e == pVar.f12601b) {
                    c(this.c, pVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(W.c cVar, int i3) {
        int iN;
        int iN2;
        ArrayList arrayList = this.f12600a;
        if (arrayList.size() == 0) {
            return 0;
        }
        Y.f fVar = (Y.f) ((Y.e) arrayList.get(0)).f5822U;
        cVar.t();
        fVar.b(cVar, false);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((Y.e) arrayList.get(i10)).b(cVar, false);
        }
        if (i3 == 0 && fVar.f5884z0 > 0) {
            Y.l.a(fVar, cVar, arrayList, 0);
        }
        if (i3 == 1 && fVar.f5863A0 > 0) {
            Y.l.a(fVar, cVar, arrayList, 1);
        }
        try {
            cVar.p();
        } catch (Exception e10) {
            System.err.println(e10.toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f12602d = new ArrayList();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Y.e eVar = (Y.e) arrayList.get(i11);
            p183o6.a aVar = new p183o6.a(10);
            new WeakReference(eVar);
            W.c.n(eVar.f5810I);
            W.c.n(eVar.f5811J);
            W.c.n(eVar.f5812K);
            W.c.n(eVar.f5813L);
            W.c.n(eVar.f5814M);
            this.f12602d.add(aVar);
        }
        if (i3 == 0) {
            iN = W.c.n(fVar.f5810I);
            iN2 = W.c.n(fVar.f5812K);
            cVar.t();
        } else {
            iN = W.c.n(fVar.f5811J);
            iN2 = W.c.n(fVar.f5813L);
            cVar.t();
        }
        return iN2 - iN;
    }

    public final void c(int i3, p pVar) {
        int i10 = pVar.f12601b;
        for (Y.e eVar : this.f12600a) {
            ArrayList arrayList = pVar.f12600a;
            if (!arrayList.contains(eVar)) {
                arrayList.add(eVar);
            }
            if (i3 == 0) {
                eVar.f5852o0 = i10;
            } else {
                eVar.f5854p0 = i10;
            }
        }
        this.f12603e = i10;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i3 = this.c;
        if (i3 == 0) {
            str = "Horizontal";
        } else if (i3 == 1) {
            str = "Vertical";
        } else {
            str = i3 == 2 ? "Both" : "Unknown";
        }
        sb2.append(str);
        sb2.append(" [");
        String strP = androidx.compose.foundation.text.o.p(sb2, this.f12601b, "] <");
        for (Y.e eVar : this.f12600a) {
            StringBuilder sbR = D0.c.r(strP, " ");
            sbR.append(eVar.f5843i0);
            strP = sbR.toString();
        }
        return androidx.compose.foundation.text.o.m(strP, " >");
    }
}
