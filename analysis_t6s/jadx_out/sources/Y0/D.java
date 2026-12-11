package Y0;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class D extends x {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f5952G;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ArrayList f5950E = new ArrayList();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f5951F = true;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f5953H = false;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f5954I = 0;

    @Override // Y0.x
    public final void A() {
        this.x = 0L;
        int i3 = 0;
        C c = new C(this, i3);
        while (i3 < this.f5950E.size()) {
            x xVar = (x) this.f5950E.get(i3);
            xVar.b(c);
            xVar.A();
            long j = xVar.x;
            if (this.f5951F) {
                this.x = Math.max(this.x, j);
            } else {
                long j2 = this.x;
                xVar.f6050z = j2;
                this.x = j2 + j;
            }
            i3++;
        }
    }

    @Override // Y0.x
    public final x B(u uVar) {
        super.B(uVar);
        return this;
    }

    @Override // Y0.x
    public final void C(View view) {
        for (int i3 = 0; i3 < this.f5950E.size(); i3++) {
            ((x) this.f5950E.get(i3)).C(view);
        }
        this.f6034f.remove(view);
    }

    @Override // Y0.x
    public final void D(View view) {
        super.D(view);
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) this.f5950E.get(i3)).D(view);
        }
    }

    @Override // Y0.x
    public final void E() {
        if (this.f5950E.isEmpty()) {
            M();
            n();
            return;
        }
        C c = new C();
        c.f5949b = this;
        Iterator it = this.f5950E.iterator();
        while (it.hasNext()) {
            ((x) it.next()).b(c);
        }
        this.f5952G = this.f5950E.size();
        if (this.f5951F) {
            Iterator it2 = this.f5950E.iterator();
            while (it2.hasNext()) {
                ((x) it2.next()).E();
            }
            return;
        }
        for (int i3 = 1; i3 < this.f5950E.size(); i3++) {
            ((x) this.f5950E.get(i3 - 1)).b(new C((x) this.f5950E.get(i3), 2));
        }
        x xVar = (x) this.f5950E.get(0);
        if (xVar != null) {
            xVar.E();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // Y0.x
    public final void F(long j, long j2) {
        long j3;
        long j9 = this.x;
        long j10 = 0;
        if (this.f6037i != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > j9 && j2 > j9) {
                return;
            }
        }
        boolean z10 = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= j9 && j2 > j9)) {
            this.f6044r = false;
            y(this, w.f6021d1, z10);
        }
        if (!this.f5951F) {
            int size = 1;
            while (true) {
                if (size >= this.f5950E.size()) {
                    size = this.f5950E.size();
                    break;
                } else if (((x) this.f5950E.get(size)).f6050z > j2) {
                    break;
                } else {
                    size++;
                }
            }
            int i3 = size - 1;
            if (j >= j2) {
                while (true) {
                    if (i3 < this.f5950E.size()) {
                        x xVar = (x) this.f5950E.get(i3);
                        long j11 = xVar.f6050z;
                        j3 = j10;
                        long j12 = j - j11;
                        if (j12 < j3) {
                            break;
                        }
                        xVar.F(j12, j2 - j11);
                        i3++;
                        j10 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (i3 >= 0) {
                    x xVar2 = (x) this.f5950E.get(i3);
                    long j13 = xVar2.f6050z;
                    long j14 = j - j13;
                    xVar2.F(j14, j2 - j13);
                    if (j14 >= 0) {
                        break;
                    } else {
                        i3--;
                    }
                }
            }
            if (this.f6037i != null) {
                if ((j > j9 || j2 > j9) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > j9) {
                    this.f6044r = true;
                }
                y(this, w.f6022e1, z10);
            }
        }
        for (int i10 = 0; i10 < this.f5950E.size(); i10++) {
            ((x) this.f5950E.get(i10)).F(j, j2);
        }
        j3 = j10;
        if (this.f6037i != null) {
            if (j > j9) {
                return;
            } else {
                return;
            }
            if (j > j9) {
                this.f6044r = true;
            }
            y(this, w.f6022e1, z10);
        }
    }

    @Override // Y0.x
    public final void H(p058e3.a aVar) {
        this.f6048v = aVar;
        this.f5954I |= 8;
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) this.f5950E.get(i3)).H(aVar);
        }
    }

    @Override // Y0.x
    public final void J(p031c5.e eVar) {
        super.J(eVar);
        this.f5954I |= 4;
        if (this.f5950E != null) {
            for (int i3 = 0; i3 < this.f5950E.size(); i3++) {
                ((x) this.f5950E.get(i3)).J(eVar);
            }
        }
    }

    @Override // Y0.x
    public final void K() {
        this.f5954I |= 2;
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) this.f5950E.get(i3)).K();
        }
    }

    @Override // Y0.x
    public final void L(long j) {
        this.f6031b = j;
    }

    @Override // Y0.x
    public final String N(String str) {
        String strN = super.N(str);
        for (int i3 = 0; i3 < this.f5950E.size(); i3++) {
            StringBuilder sbR = D0.c.r(strN, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sbR.append(((x) this.f5950E.get(i3)).N(str + "  "));
            strN = sbR.toString();
        }
        return strN;
    }

    public final void O(x xVar) {
        this.f5950E.add(xVar);
        xVar.f6037i = this;
        long j = this.c;
        if (j >= 0) {
            xVar.G(j);
        }
        if ((this.f5954I & 1) != 0) {
            xVar.I(this.f6032d);
        }
        if ((this.f5954I & 2) != 0) {
            xVar.K();
        }
        if ((this.f5954I & 4) != 0) {
            xVar.J(this.w);
        }
        if ((this.f5954I & 8) != 0) {
            xVar.H(this.f6048v);
        }
    }

    public final x P(int i3) {
        if (i3 < 0 || i3 >= this.f5950E.size()) {
            return null;
        }
        return (x) this.f5950E.get(i3);
    }

    @Override // Y0.x
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final void G(long j) {
        ArrayList arrayList;
        this.c = j;
        if (j < 0 || (arrayList = this.f5950E) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) this.f5950E.get(i3)).G(j);
        }
    }

    @Override // Y0.x
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void I(TimeInterpolator timeInterpolator) {
        this.f5954I |= 1;
        ArrayList arrayList = this.f5950E;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((x) this.f5950E.get(i3)).I(timeInterpolator);
            }
        }
        this.f6032d = timeInterpolator;
    }

    public final void S(int i3) {
        if (i3 == 0) {
            this.f5951F = true;
        } else {
            if (i3 != 1) {
                throw new AndroidRuntimeException(p167n.B.b(i3, "Invalid parameter for TransitionSet ordering: "));
            }
            this.f5951F = false;
        }
    }

    @Override // Y0.x
    public final void c(View view) {
        for (int i3 = 0; i3 < this.f5950E.size(); i3++) {
            ((x) this.f5950E.get(i3)).c(view);
        }
        this.f6034f.add(view);
    }

    @Override // Y0.x
    public final void cancel() {
        super.cancel();
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) this.f5950E.get(i3)).cancel();
        }
    }

    @Override // Y0.x
    public final void e(G g3) {
        View view = g3.f5957b;
        if (w(view)) {
            for (x xVar : this.f5950E) {
                if (xVar.w(view)) {
                    xVar.e(g3);
                    g3.c.add(xVar);
                }
            }
        }
    }

    @Override // Y0.x
    public final void g(G g3) {
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) this.f5950E.get(i3)).g(g3);
        }
    }

    @Override // Y0.x
    public final void h(G g3) {
        View view = g3.f5957b;
        if (w(view)) {
            for (x xVar : this.f5950E) {
                if (xVar.w(view)) {
                    xVar.h(g3);
                    g3.c.add(xVar);
                }
            }
        }
    }

    @Override // Y0.x
    /* JADX INFO: renamed from: k */
    public final x clone() {
        D d10 = (D) super.clone();
        d10.f5950E = new ArrayList();
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            x xVarClone = ((x) this.f5950E.get(i3)).clone();
            d10.f5950E.add(xVarClone);
            xVarClone.f6037i = d10;
        }
        return d10;
    }

    @Override // Y0.x
    public final void m(ViewGroup viewGroup, D1.e eVar, D1.e eVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.f6031b;
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            x xVar = (x) this.f5950E.get(i3);
            if (j > 0 && (this.f5951F || i3 == 0)) {
                long j2 = xVar.f6031b;
                if (j2 > 0) {
                    xVar.L(j2 + j);
                } else {
                    xVar.L(j);
                }
            }
            xVar.m(viewGroup, eVar, eVar2, arrayList, arrayList2);
        }
    }

    @Override // Y0.x
    public final boolean t() {
        for (int i3 = 0; i3 < this.f5950E.size(); i3++) {
            if (((x) this.f5950E.get(i3)).t()) {
                return true;
            }
        }
        return false;
    }

    @Override // Y0.x
    public final boolean u() {
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!((x) this.f5950E.get(i3)).u()) {
                return false;
            }
        }
        return true;
    }

    @Override // Y0.x
    public final void z(View view) {
        super.z(view);
        int size = this.f5950E.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((x) this.f5950E.get(i3)).z(view);
        }
    }
}
