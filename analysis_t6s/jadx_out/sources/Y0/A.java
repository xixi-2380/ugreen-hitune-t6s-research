package Y0;

import android.animation.Animator;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f5944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f5945b;

    /* JADX WARN: Code duplicated, block: B:101:0x0220  */
    /* JADX WARN: Code duplicated, block: B:103:0x022e  */
    /* JADX WARN: Code duplicated, block: B:104:0x023a  */
    /* JADX WARN: Code duplicated, block: B:108:0x024c  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:148:0x0304  */
    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0313 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:154:0x01f8 A[EDGE_INSN: B:154:0x01f8->B:91:0x01f8 BREAK  A[LOOP:1: B:19:0x0087->B:90:0x01ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 A[LOOP:0: B:15:0x0052->B:17:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107  */
    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0171  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x020d  */
    /* JADX WARN: Instruction removed from duplicated block: B:146:0x02f5, please report this as an issue */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i3;
        D1.e eVar;
        D1.e eVar2;
        androidx.collection.f fVar;
        androidx.collection.f fVar2;
        int i10;
        int[] iArr;
        boolean z10;
        int i11;
        int i12;
        androidx.collection.f fVarQ;
        int i13;
        Animator animator;
        C0291q c0291q;
        G g3;
        G g10;
        int i14;
        D1.e eVar3;
        boolean z11;
        int i15;
        View view;
        G g11;
        androidx.collection.f fVar3;
        int i16;
        int i17;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i18;
        View view4;
        View view5;
        androidx.collection.k kVar;
        int i19;
        int i20;
        View view6;
        D1.e eVar4;
        Iterator it;
        x xVar = this.f5944a;
        ViewGroup viewGroup = this.f5945b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z12 = true;
        if (!B.c.remove(viewGroup)) {
            return true;
        }
        androidx.collection.f fVarB = B.b();
        ArrayList arrayList2 = (ArrayList) fVarB.get(viewGroup);
        if (arrayList2 != null) {
            arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
            arrayList2.add(xVar);
            xVar.b(new z(this, fVarB));
            i3 = 0;
            xVar.i(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((x) it.next()).D(viewGroup);
                }
            }
            xVar.k = new ArrayList();
            xVar.f6038l = new ArrayList();
            eVar = xVar.f6035g;
            eVar2 = xVar.f6036h;
            fVar = new androidx.collection.f((androidx.collection.f) eVar.f801b);
            fVar2 = new androidx.collection.f((androidx.collection.f) eVar2.f801b);
            i10 = 0;
            while (true) {
                iArr = xVar.j;
                if (i10 < iArr.length) {
                    break;
                }
                i14 = iArr[i10];
                if (i14 != z12) {
                    eVar3 = eVar2;
                    z11 = z12;
                    for (i15 = fVar.c - 1; i15 >= 0; i15--) {
                        view = (View) fVar.f(i15);
                        if (view == null && xVar.w(view) && (g11 = (G) fVar2.remove(view)) != null && xVar.w(g11.f5957b)) {
                            xVar.k.add((G) fVar.h(i15));
                            xVar.f6038l.add(g11);
                        }
                    }
                } else if (i14 != 2) {
                    eVar3 = eVar2;
                    z11 = z12;
                    fVar3 = (androidx.collection.f) eVar.f803e;
                    androidx.collection.f fVar4 = (androidx.collection.f) eVar3.f803e;
                    i16 = fVar3.c;
                    for (i17 = 0; i17 < i16; i17++) {
                        view2 = (View) fVar3.j(i17);
                        if (view2 == null && xVar.w(view2) && (view3 = (View) fVar4.get(fVar3.f(i17))) != null && xVar.w(view3)) {
                            G g12 = (G) fVar.get(view2);
                            G g13 = (G) fVar2.get(view3);
                            if (g12 != null && g13 != null) {
                                xVar.k.add(g12);
                                xVar.f6038l.add(g13);
                                fVar.remove(view2);
                                fVar2.remove(view3);
                            }
                        }
                    }
                } else if (i14 != 3) {
                    z11 = z12;
                    sparseArray = (SparseArray) eVar.c;
                    eVar3 = eVar2;
                    SparseArray sparseArray2 = (SparseArray) eVar3.c;
                    size = sparseArray.size();
                    for (i18 = 0; i18 < size; i18++) {
                        view4 = (View) sparseArray.valueAt(i18);
                        if (view4 == null && xVar.w(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i18))) != null && xVar.w(view5)) {
                            G g14 = (G) fVar.get(view4);
                            G g15 = (G) fVar2.get(view5);
                            if (g14 != null && g15 != null) {
                                xVar.k.add(g14);
                                xVar.f6038l.add(g15);
                                fVar.remove(view4);
                                fVar2.remove(view5);
                            }
                        }
                    }
                } else if (i14 != 4) {
                    eVar3 = eVar2;
                    z11 = z12;
                } else {
                    kVar = (androidx.collection.k) eVar.f802d;
                    androidx.collection.k kVar2 = (androidx.collection.k) eVar2.f802d;
                    i19 = kVar.i();
                    i20 = i3;
                    while (i20 < i19) {
                        view6 = (View) kVar.j(i20);
                        if (view6 == null && xVar.w(view6)) {
                            eVar4 = eVar2;
                            View view7 = (View) kVar2.c(kVar.f(i20));
                            if (view7 != null && xVar.w(view7)) {
                                G g16 = (G) fVar.get(view6);
                                G g17 = (G) fVar2.get(view7);
                                if (g16 != null && g17 != null) {
                                    xVar.k.add(g16);
                                    xVar.f6038l.add(g17);
                                    fVar.remove(view6);
                                    fVar2.remove(view7);
                                }
                            }
                            i20++;
                            eVar2 = eVar4;
                            z12 = z12;
                        } else {
                            eVar4 = eVar2;
                        }
                        i20++;
                        eVar2 = eVar4;
                        z12 = z12;
                    }
                    z11 = z12;
                    eVar3 = eVar2;
                }
                i10++;
                eVar2 = eVar3;
                z12 = z11;
                i3 = 0;
            }
            z10 = z12;
            for (i11 = 0; i11 < fVar.c; i11++) {
                g10 = (G) fVar.j(i11);
                if (xVar.w(g10.f5957b)) {
                    xVar.k.add(g10);
                    xVar.f6038l.add(null);
                }
            }
            for (i12 = 0; i12 < fVar2.c; i12++) {
                g3 = (G) fVar2.j(i12);
                if (xVar.w(g3.f5957b)) {
                    xVar.f6038l.add(g3);
                    xVar.k.add(null);
                }
            }
            fVarQ = x.q();
            int i21 = fVarQ.c;
            WindowId windowId = viewGroup.getWindowId();
            i13 = i21 - 1;
            while (i13 >= 0) {
                animator = (Animator) fVarQ.f(i13);
                if (animator == null && (c0291q = (C0291q) fVarQ.get(animator)) != null) {
                    x xVar2 = c0291q.f6011e;
                    View view8 = c0291q.f6008a;
                    if (view8 != null && windowId.equals(c0291q.f6010d)) {
                        G g18 = c0291q.c;
                        boolean z13 = z10;
                        G gS = xVar.s(view8, z13);
                        G gO = xVar.o(view8, z13);
                        if (gS == null && gO == null) {
                            gO = (G) ((androidx.collection.f) xVar.f6036h.f801b).get(view8);
                        }
                        if ((gS != null || gO != null) && xVar2.v(g18, gO)) {
                            x xVarP = xVar2.p();
                            ArrayList arrayList3 = xVar2.f6040n;
                            if (xVarP.f6049y != null) {
                                animator.cancel();
                                arrayList3.remove(animator);
                                fVarQ.remove(animator);
                                if (arrayList3.size() == 0) {
                                    xVar2.y(xVar2, w.f6023f1, false);
                                    if (!xVar2.f6044r) {
                                        xVar2.f6044r = true;
                                        xVar2.y(xVar2, w.f6022e1, false);
                                    }
                                }
                            } else if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                fVarQ.remove(animator);
                            }
                        }
                    }
                }
                i13--;
                z10 = true;
            }
            xVar.m(viewGroup, xVar.f6035g, xVar.f6036h, xVar.k, xVar.f6038l);
            if (xVar.f6049y == null) {
                xVar.E();
                return true;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                return true;
            }
            xVar.A();
            t tVar = xVar.f6049y;
            D d10 = tVar.f6019g;
            long j = d10.x == 0 ? 1L : 0L;
            d10.F(j, tVar.f6014a);
            tVar.f6014a = j;
            xVar.f6049y.f6015b = true;
            return true;
        }
        arrayList2 = new ArrayList();
        fVarB.put(viewGroup, arrayList2);
        arrayList2.add(xVar);
        xVar.b(new z(this, fVarB));
        i3 = 0;
        xVar.i(viewGroup, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((x) it.next()).D(viewGroup);
            }
        }
        xVar.k = new ArrayList();
        xVar.f6038l = new ArrayList();
        eVar = xVar.f6035g;
        eVar2 = xVar.f6036h;
        fVar = new androidx.collection.f((androidx.collection.f) eVar.f801b);
        fVar2 = new androidx.collection.f((androidx.collection.f) eVar2.f801b);
        i10 = 0;
        while (true) {
            iArr = xVar.j;
            if (i10 < iArr.length) {
                break;
                break;
            }
            i14 = iArr[i10];
            if (i14 != z12) {
                eVar3 = eVar2;
                z11 = z12;
                while (i15 >= 0) {
                    view = (View) fVar.f(i15);
                    if (view == null) {
                    }
                }
            } else if (i14 != 2) {
                eVar3 = eVar2;
                z11 = z12;
                fVar3 = (androidx.collection.f) eVar.f803e;
                androidx.collection.f fVar5 = (androidx.collection.f) eVar3.f803e;
                i16 = fVar3.c;
                while (i17 < i16) {
                    view2 = (View) fVar3.j(i17);
                    if (view2 == null) {
                    }
                }
            } else if (i14 != 3) {
                z11 = z12;
                sparseArray = (SparseArray) eVar.c;
                eVar3 = eVar2;
                SparseArray sparseArray3 = (SparseArray) eVar3.c;
                size = sparseArray.size();
                while (i18 < size) {
                    view4 = (View) sparseArray.valueAt(i18);
                    if (view4 == null) {
                    }
                }
            } else if (i14 != 4) {
                eVar3 = eVar2;
                z11 = z12;
            } else {
                kVar = (androidx.collection.k) eVar.f802d;
                androidx.collection.k kVar3 = (androidx.collection.k) eVar2.f802d;
                i19 = kVar.i();
                i20 = i3;
                while (i20 < i19) {
                    view6 = (View) kVar.j(i20);
                    if (view6 == null) {
                        eVar4 = eVar2;
                    } else {
                        eVar4 = eVar2;
                    }
                    i20++;
                    eVar2 = eVar4;
                    z12 = z12;
                }
                z11 = z12;
                eVar3 = eVar2;
            }
            i10++;
            eVar2 = eVar3;
            z12 = z11;
            i3 = 0;
        }
        z10 = z12;
        while (i11 < fVar.c) {
            g10 = (G) fVar.j(i11);
            if (xVar.w(g10.f5957b)) {
                xVar.k.add(g10);
                xVar.f6038l.add(null);
            }
        }
        while (i12 < fVar2.c) {
            g3 = (G) fVar2.j(i12);
            if (xVar.w(g3.f5957b)) {
                xVar.f6038l.add(g3);
                xVar.k.add(null);
            }
        }
        fVarQ = x.q();
        int i22 = fVarQ.c;
        WindowId windowId2 = viewGroup.getWindowId();
        i13 = i22 - 1;
        while (i13 >= 0) {
            animator = (Animator) fVarQ.f(i13);
            if (animator == null) {
            }
            i13--;
            z10 = true;
        }
        xVar.m(viewGroup, xVar.f6035g, xVar.f6036h, xVar.k, xVar.f6038l);
        if (xVar.f6049y == null) {
            xVar.E();
            return true;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        xVar.A();
        t tVar2 = xVar.f6049y;
        D d11 = tVar2.f6019g;
        if (d11.x == 0) {
        }
        d11.F(j, tVar2.f6014a);
        tVar2.f6014a = j;
        xVar.f6049y.f6015b = true;
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.f5945b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        B.c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) B.b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((x) it.next()).D(viewGroup);
            }
        }
        this.f5944a.j(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
