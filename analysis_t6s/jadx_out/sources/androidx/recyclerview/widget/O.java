package androidx.recyclerview.widget;

import android.view.View;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0969a0 f13366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13367b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13369e;

    public O() {
        d();
    }

    public final void a() {
        this.c = this.f13368d ? this.f13366a.g() : this.f13366a.k();
    }

    public final void b(int i3, View view) {
        if (this.f13368d) {
            int iB = this.f13366a.b(view);
            AbstractC0969a0 abstractC0969a0 = this.f13366a;
            this.c = (Integer.MIN_VALUE == abstractC0969a0.f13445b ? 0 : abstractC0969a0.l() - abstractC0969a0.f13445b) + iB;
        } else {
            this.c = this.f13366a.e(view);
        }
        this.f13367b = i3;
    }

    public final void c(int i3, View view) {
        AbstractC0969a0 abstractC0969a0 = this.f13366a;
        int iL = Integer.MIN_VALUE == abstractC0969a0.f13445b ? 0 : abstractC0969a0.l() - abstractC0969a0.f13445b;
        if (iL >= 0) {
            b(i3, view);
            return;
        }
        this.f13367b = i3;
        if (!this.f13368d) {
            int iE = this.f13366a.e(view);
            int iK = iE - this.f13366a.k();
            this.c = iE;
            if (iK > 0) {
                int iG = (this.f13366a.g() - Math.min(0, (this.f13366a.g() - iL) - this.f13366a.b(view))) - (this.f13366a.c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (this.f13366a.g() - iL) - this.f13366a.b(view);
        this.c = this.f13366a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - this.f13366a.c(view);
            int iK2 = this.f13366a.k();
            int iMin = iC - (Math.min(this.f13366a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public final void d() {
        this.f13367b = -1;
        this.c = Integer.MIN_VALUE;
        this.f13368d = false;
        this.f13369e = false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
        sb2.append(this.f13367b);
        sb2.append(", mCoordinate=");
        sb2.append(this.c);
        sb2.append(", mLayoutFromEnd=");
        sb2.append(this.f13368d);
        sb2.append(", mValid=");
        return d1.u(sb2, this.f13369e, '}');
    }
}
