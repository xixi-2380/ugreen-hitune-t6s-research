package Y;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.p;
import androidx.constraintlayout.core.widgets.analyzer.r;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.common.reflect.x;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f5863A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public b[] f5864B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public b[] f5865C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f5866D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f5867E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f5868F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public WeakReference f5869G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public WeakReference f5870H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public WeakReference f5871I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public WeakReference f5872J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final HashSet f5873K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final androidx.constraintlayout.core.widgets.analyzer.b f5874L0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ArrayList f5875q0 = new ArrayList();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final x f5876r0 = new x(this);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final androidx.constraintlayout.core.widgets.analyzer.e f5877s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f5878t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public p001a0.f f5879u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f5880v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final W.c f5881w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f5882x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f5883y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f5884z0;

    public f() {
        androidx.constraintlayout.core.widgets.analyzer.e eVar = new androidx.constraintlayout.core.widgets.analyzer.e();
        eVar.f12577b = true;
        eVar.c = true;
        eVar.f12579e = new ArrayList();
        new ArrayList();
        eVar.f12580f = null;
        eVar.f12581g = new androidx.constraintlayout.core.widgets.analyzer.b();
        eVar.f12582h = new ArrayList();
        eVar.f12576a = this;
        eVar.f12578d = this;
        this.f5877s0 = eVar;
        this.f5879u0 = null;
        this.f5880v0 = false;
        this.f5881w0 = new W.c();
        this.f5884z0 = 0;
        this.f5863A0 = 0;
        this.f5864B0 = new b[4];
        this.f5865C0 = new b[4];
        this.f5866D0 = 257;
        this.f5867E0 = false;
        this.f5868F0 = false;
        this.f5869G0 = null;
        this.f5870H0 = null;
        this.f5871I0 = null;
        this.f5872J0 = null;
        this.f5873K0 = new HashSet();
        this.f5874L0 = new androidx.constraintlayout.core.widgets.analyzer.b();
    }

    public static void V(e eVar, p001a0.f fVar, androidx.constraintlayout.core.widgets.analyzer.b bVar) {
        int i3;
        int i10;
        if (fVar == null) {
            return;
        }
        int i11 = eVar.f5841h0;
        int[] iArr = eVar.f5858t;
        if (i11 == 8 || (eVar instanceof j) || (eVar instanceof a)) {
            bVar.f12570e = 0;
            bVar.f12571f = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.f5821T;
        bVar.f12567a = constraintWidget$DimensionBehaviourArr[0];
        bVar.f12568b = constraintWidget$DimensionBehaviourArr[1];
        bVar.c = eVar.q();
        bVar.f12569d = eVar.k();
        bVar.f12574i = false;
        bVar.j = 0;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f12567a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z10 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z11 = bVar.f12568b == constraintWidget$DimensionBehaviour2;
        boolean z12 = z10 && eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO;
        boolean z13 = z11 && eVar.f5824X > CropImageView.DEFAULT_ASPECT_RATIO;
        if (z10 && eVar.t(0) && eVar.f5856r == 0 && !z12) {
            bVar.f12567a = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (z11 && eVar.f5857s == 0) {
                bVar.f12567a = ConstraintWidget$DimensionBehaviour.FIXED;
            }
            z10 = false;
        }
        if (z11 && eVar.t(1) && eVar.f5857s == 0 && !z13) {
            bVar.f12568b = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (z10 && eVar.f5856r == 0) {
                bVar.f12568b = ConstraintWidget$DimensionBehaviour.FIXED;
            }
            z11 = false;
        }
        if (eVar.A()) {
            bVar.f12567a = ConstraintWidget$DimensionBehaviour.FIXED;
            z10 = false;
        }
        if (eVar.B()) {
            bVar.f12568b = ConstraintWidget$DimensionBehaviour.FIXED;
            z11 = false;
        }
        if (z12) {
            if (iArr[0] == 4) {
                bVar.f12567a = ConstraintWidget$DimensionBehaviour.FIXED;
            } else if (!z11) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = bVar.f12568b;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                    i10 = bVar.f12569d;
                } else {
                    bVar.f12567a = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    fVar.b(eVar, bVar);
                    i10 = bVar.f12571f;
                }
                bVar.f12567a = constraintWidget$DimensionBehaviour4;
                bVar.c = (int) (eVar.f5824X * i10);
            }
        }
        if (z13) {
            if (iArr[1] == 4) {
                bVar.f12568b = ConstraintWidget$DimensionBehaviour.FIXED;
            } else if (!z10) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = bVar.f12567a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                    i3 = bVar.c;
                } else {
                    bVar.f12568b = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    fVar.b(eVar, bVar);
                    i3 = bVar.f12570e;
                }
                bVar.f12568b = constraintWidget$DimensionBehaviour6;
                if (eVar.f5825Y == -1) {
                    bVar.f12569d = (int) (i3 / eVar.f5824X);
                } else {
                    bVar.f12569d = (int) (eVar.f5824X * i3);
                }
            }
        }
        fVar.b(eVar, bVar);
        eVar.O(bVar.f12570e);
        eVar.L(bVar.f12571f);
        eVar.f5806E = bVar.f12573h;
        eVar.I(bVar.f12572g);
        bVar.j = 0;
    }

    @Override // Y.e
    public final void C() {
        this.f5881w0.t();
        this.f5882x0 = 0;
        this.f5883y0 = 0;
        this.f5875q0.clear();
        super.C();
    }

    @Override // Y.e
    public final void F(com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        super.F(cVar);
        int size = this.f5875q0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((e) this.f5875q0.get(i3)).F(cVar);
        }
    }

    @Override // Y.e
    public final void P(boolean z10, boolean z11) {
        super.P(z10, z11);
        int size = this.f5875q0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((e) this.f5875q0.get(i3)).P(z10, z11);
        }
    }

    public final void R(e eVar, int i3) {
        if (i3 == 0) {
            int i10 = this.f5884z0 + 1;
            b[] bVarArr = this.f5865C0;
            if (i10 >= bVarArr.length) {
                this.f5865C0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f5865C0;
            int i11 = this.f5884z0;
            bVarArr2[i11] = new b(eVar, 0, this.f5880v0);
            this.f5884z0 = i11 + 1;
            return;
        }
        if (i3 == 1) {
            int i12 = this.f5863A0 + 1;
            b[] bVarArr3 = this.f5864B0;
            if (i12 >= bVarArr3.length) {
                this.f5864B0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f5864B0;
            int i13 = this.f5863A0;
            bVarArr4[i13] = new b(eVar, 1, this.f5880v0);
            this.f5863A0 = i13 + 1;
        }
    }

    public final void S(W.c cVar) {
        f fVar;
        W.c cVar2;
        boolean zW = W(64);
        b(cVar, zW);
        int size = this.f5875q0.size();
        boolean z10 = false;
        for (int i3 = 0; i3 < size; i3++) {
            e eVar = (e) this.f5875q0.get(i3);
            boolean[] zArr = eVar.f5820S;
            zArr[0] = false;
            zArr[1] = false;
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i10 = 0; i10 < size; i10++) {
                e eVar2 = (e) this.f5875q0.get(i10);
                if (eVar2 instanceof a) {
                    a aVar = (a) eVar2;
                    for (int i11 = 0; i11 < aVar.f5942r0; i11++) {
                        e eVar3 = aVar.f5941q0[i11];
                        if (aVar.f5776t0 || eVar3.c()) {
                            int i12 = aVar.f5775s0;
                            if (i12 == 0 || i12 == 1) {
                                eVar3.f5820S[0] = true;
                            } else if (i12 == 2 || i12 == 3) {
                                eVar3.f5820S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f5873K0;
        hashSet.clear();
        for (int i13 = 0; i13 < size; i13++) {
            e eVar4 = (e) this.f5875q0.get(i13);
            eVar4.getClass();
            boolean z11 = eVar4 instanceof h;
            if (z11 || (eVar4 instanceof j)) {
                if (z11) {
                    hashSet.add(eVar4);
                } else {
                    eVar4.b(cVar, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                h hVar = (h) ((e) it.next());
                for (int i14 = 0; i14 < hVar.f5942r0; i14++) {
                    if (hashSet.contains(hVar.f5941q0[i14])) {
                        hVar.b(cVar, zW);
                        hashSet.remove(hVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).b(cVar, zW);
                }
                hashSet.clear();
            }
        }
        if (W.c.f5410q) {
            HashSet<e> hashSet2 = new HashSet();
            for (int i15 = 0; i15 < size; i15++) {
                e eVar5 = (e) this.f5875q0.get(i15);
                eVar5.getClass();
                if (!(eVar5 instanceof h) && !(eVar5 instanceof j)) {
                    hashSet2.add(eVar5);
                }
            }
            fVar = this;
            cVar2 = cVar;
            fVar.a(this, cVar2, hashSet2, this.f5821T[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (e eVar6 : hashSet2) {
                l.b(this, cVar2, eVar6);
                eVar6.b(cVar2, zW);
            }
        } else {
            fVar = this;
            cVar2 = cVar;
            for (int i16 = 0; i16 < size; i16++) {
                e eVar7 = (e) fVar.f5875q0.get(i16);
                if (eVar7 instanceof f) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar7.f5821T;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        eVar7.M(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        eVar7.N(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    eVar7.b(cVar2, zW);
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        eVar7.M(constraintWidget$DimensionBehaviour);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        eVar7.N(constraintWidget$DimensionBehaviour2);
                    }
                } else {
                    l.b(this, cVar2, eVar7);
                    if (!(eVar7 instanceof h) && !(eVar7 instanceof j)) {
                        eVar7.b(cVar2, zW);
                    }
                }
            }
        }
        if (fVar.f5884z0 > 0) {
            l.a(this, cVar2, null, 0);
        }
        if (fVar.f5863A0 > 0) {
            l.a(this, cVar2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    public final boolean T(int i3, boolean z10) {
        boolean z11;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        androidx.constraintlayout.core.widgets.analyzer.e eVar = this.f5877s0;
        ArrayList<r> arrayList = eVar.f12579e;
        f fVar = eVar.f12576a;
        boolean z12 = false;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ = fVar.j(0);
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar.f5821T;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ2 = fVar.j(1);
        int iR = fVar.r();
        int iS = fVar.s();
        if (z10 && (constraintWidget$DimensionBehaviourJ == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviourJ2 == constraintWidget$DimensionBehaviour)) {
            for (r rVar : arrayList) {
                if (rVar.f12609f == i3 && !rVar.k()) {
                    z10 = false;
                    break;
                }
            }
            if (i3 == 0) {
                if (z10 && constraintWidget$DimensionBehaviourJ == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                    fVar.M(ConstraintWidget$DimensionBehaviour.FIXED);
                    fVar.O(eVar.d(fVar, 0));
                    fVar.f5832d.f12608e.d(fVar.q());
                }
            } else if (z10 && constraintWidget$DimensionBehaviourJ2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                fVar.N(ConstraintWidget$DimensionBehaviour.FIXED);
                fVar.L(eVar.d(fVar, 1));
                fVar.f5834e.f12608e.d(fVar.k());
            }
        }
        if (i3 == 0) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
            if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iQ = fVar.q() + iR;
                fVar.f5832d.f12612i.d(iQ);
                fVar.f5832d.f12608e.d(iQ - iR);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[1];
            if (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iK = fVar.k() + iS;
                fVar.f5834e.f12612i.d(iK);
                fVar.f5834e.f12608e.d(iK - iS);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        eVar.g();
        for (r rVar2 : arrayList) {
            if (rVar2.f12609f == i3 && (rVar2.f12606b != fVar || rVar2.f12610g)) {
                rVar2.e();
            }
        }
        for (r rVar3 : arrayList) {
            if (rVar3.f12609f == i3 && (z11 || rVar3.f12606b != fVar)) {
                if (!rVar3.f12611h.j || !rVar3.f12612i.j || (!(rVar3 instanceof androidx.constraintlayout.core.widgets.analyzer.c) && !rVar3.f12608e.j)) {
                    fVar.M(constraintWidget$DimensionBehaviourJ);
                    fVar.N(constraintWidget$DimensionBehaviourJ2);
                    return z12;
                }
            }
        }
        z12 = true;
        fVar.M(constraintWidget$DimensionBehaviourJ);
        fVar.N(constraintWidget$DimensionBehaviourJ2);
        return z12;
    }

    /* JADX WARN: Code duplicated, block: B:361:0x0628  */
    /* JADX WARN: Code duplicated, block: B:375:0x065c  */
    /* JADX WARN: Code duplicated, block: B:399:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:404:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:411:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:414:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:416:0x06da  */
    /* JADX WARN: Code duplicated, block: B:420:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:423:0x06fd A[Catch: Exception -> 0x070b, LOOP:12: B:422:0x06fb->B:423:0x06fd, LOOP_END, TryCatch #2 {Exception -> 0x070b, blocks: (B:421:0x06ef, B:423:0x06fd, B:426:0x0711), top: B:539:0x06ef }] */
    /* JADX WARN: Code duplicated, block: B:439:0x0742  */
    /* JADX WARN: Code duplicated, block: B:442:0x0748 A[Catch: Exception -> 0x0739, TryCatch #3 {Exception -> 0x0739, blocks: (B:433:0x0732, B:440:0x0744, B:442:0x0748, B:444:0x074e, B:445:0x0767, B:447:0x076b, B:449:0x0771, B:453:0x0786, B:456:0x0791, B:458:0x0795, B:460:0x079b), top: B:541:0x0732 }] */
    /* JADX WARN: Code duplicated, block: B:447:0x076b A[Catch: Exception -> 0x0739, TryCatch #3 {Exception -> 0x0739, blocks: (B:433:0x0732, B:440:0x0744, B:442:0x0748, B:444:0x074e, B:445:0x0767, B:447:0x076b, B:449:0x0771, B:453:0x0786, B:456:0x0791, B:458:0x0795, B:460:0x079b), top: B:541:0x0732 }] */
    /* JADX WARN: Code duplicated, block: B:456:0x0791 A[Catch: Exception -> 0x0739, PHI: r23
  0x0791: PHI (r23v7 Y.c) = (r23v2 Y.c), (r23v2 Y.c), (r23v9 Y.c) binds: [B:446:0x0769, B:448:0x076f, B:453:0x0786] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {Exception -> 0x0739, blocks: (B:433:0x0732, B:440:0x0744, B:442:0x0748, B:444:0x074e, B:445:0x0767, B:447:0x076b, B:449:0x0771, B:453:0x0786, B:456:0x0791, B:458:0x0795, B:460:0x079b), top: B:541:0x0732 }] */
    /* JADX WARN: Code duplicated, block: B:458:0x0795 A[Catch: Exception -> 0x0739, TryCatch #3 {Exception -> 0x0739, blocks: (B:433:0x0732, B:440:0x0744, B:442:0x0748, B:444:0x074e, B:445:0x0767, B:447:0x076b, B:449:0x0771, B:453:0x0786, B:456:0x0791, B:458:0x0795, B:460:0x079b), top: B:541:0x0732 }] */
    /* JADX WARN: Code duplicated, block: B:468:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:474:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:476:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:478:0x080c  */
    /* JADX WARN: Code duplicated, block: B:480:0x0810  */
    /* JADX WARN: Code duplicated, block: B:483:0x081c  */
    /* JADX WARN: Code duplicated, block: B:485:0x0825 A[LOOP:15: B:484:0x0823->B:485:0x0825, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:489:0x0838 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:505:0x08a3 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:508:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:511:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:512:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:514:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:516:0x08e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:519:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:522:0x08ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:526:0x0915 A[PHI: r13 r14
  0x0915: PHI (r13v6 ??) = (r13v5 ??), (r13v8 ??), (r13v8 ??), (r13v8 ??) binds: [B:513:0x08de, B:521:0x08fd, B:522:0x08ff, B:524:0x0905] A[DONT_GENERATE, DONT_INLINE]
  0x0915: PHI (r14v10 boolean) = (r14v9 boolean), (r14v14 boolean), (r14v14 boolean), (r14v14 boolean) binds: [B:513:0x08de, B:521:0x08fd, B:522:0x08ff, B:524:0x0905] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:528:0x0919  */
    /* JADX WARN: Code duplicated, block: B:532:0x0929  */
    /* JADX WARN: Code duplicated, block: B:593:0x06df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x091a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v67 */
    /* JADX WARN: Type inference failed for: r13v68 */
    /* JADX WARN: Type inference failed for: r13v69 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v70 */
    /* JADX WARN: Type inference failed for: r13v71 */
    /* JADX WARN: Type inference failed for: r13v72 */
    /* JADX WARN: Type inference failed for: r13v73 */
    /* JADX WARN: Type inference failed for: r13v74 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r31v0, types: [Y.e, Y.f] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final void U() {
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr;
        c cVar;
        int i3;
        boolean z10;
        boolean z11;
        char c;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z12;
        int i10;
        boolean zW;
        ?? r13;
        int i11;
        boolean z13;
        int i12;
        c cVar2;
        boolean z14;
        boolean[] zArr;
        boolean[] zArr2;
        int i13;
        boolean z15;
        int i14;
        int iMax;
        boolean z16;
        ?? r14;
        int iMax2;
        ?? r5;
        boolean z17;
        ?? r15;
        int i15;
        boolean z18;
        ?? r16;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        boolean zW2;
        int size;
        int i16;
        boolean z19;
        e eVar;
        boolean z20;
        int i17;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        e eVar2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        p pVar;
        p pVar2;
        int iB;
        int iB2;
        int i18;
        ArrayList arrayList;
        p pVar3;
        p pVar4;
        boolean z21;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i19;
        int i20;
        this.f5826Z = 0;
        this.f5828a0 = 0;
        this.f5867E0 = false;
        this.f5868F0 = false;
        int size2 = this.f5875q0.size();
        int iMax3 = Math.max(0, q());
        int iMax4 = Math.max(0, k());
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.f5821T;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr2[1];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviourArr2[0];
        int i21 = this.f5878t0;
        c cVar3 = this.f5811J;
        c cVar4 = this.f5810I;
        if (i21 == 0 && l.c(this.f5866D0, 1)) {
            p001a0.f fVar = this.f5879u0;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviourArr2[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviourArr2[1];
            E();
            ArrayList arrayList5 = this.f5875q0;
            int size3 = arrayList5.size();
            for (int i22 = 0; i22 < size3; i22++) {
                ((e) arrayList5.get(i22)).E();
            }
            boolean z22 = this.f5880v0;
            if (constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.FIXED) {
                J(0, q());
            } else {
                cVar4.l(0);
                this.f5826Z = 0;
            }
            boolean z23 = false;
            int i23 = 0;
            boolean z24 = false;
            while (i23 < size3) {
                boolean z25 = z23;
                e eVar3 = (e) arrayList5.get(i23);
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = constraintWidget$DimensionBehaviourArr2;
                if (eVar3 instanceof j) {
                    j jVar = (j) eVar3;
                    i20 = i23;
                    if (jVar.f5939u0 == 1) {
                        int i24 = jVar.f5936r0;
                        if (i24 != -1) {
                            jVar.R(i24);
                        } else if (jVar.f5937s0 != -1 && A()) {
                            jVar.R(q() - jVar.f5937s0);
                        } else if (A()) {
                            jVar.R((int) ((jVar.f5935q0 * q()) + 0.5f));
                        }
                        z25 = true;
                    }
                } else {
                    i20 = i23;
                    if ((eVar3 instanceof a) && ((a) eVar3).U() == 0) {
                        z23 = z25;
                        z24 = true;
                    }
                    i23 = i20 + 1;
                    constraintWidget$DimensionBehaviourArr2 = constraintWidget$DimensionBehaviourArr3;
                }
                z23 = z25;
                i23 = i20 + 1;
                constraintWidget$DimensionBehaviourArr2 = constraintWidget$DimensionBehaviourArr3;
            }
            constraintWidget$DimensionBehaviourArr = constraintWidget$DimensionBehaviourArr2;
            if (z23) {
                for (int i25 = 0; i25 < size3; i25 = i19 + 1) {
                    e eVar4 = (e) arrayList5.get(i25);
                    if (eVar4 instanceof j) {
                        j jVar2 = (j) eVar4;
                        i19 = i25;
                        if (jVar2.f5939u0 == 1) {
                            androidx.constraintlayout.core.widgets.analyzer.h.c(0, jVar2, fVar, z22);
                        }
                    } else {
                        i19 = i25;
                    }
                }
            }
            androidx.constraintlayout.core.widgets.analyzer.h.c(0, this, fVar, z22);
            if (z24) {
                for (int i26 = 0; i26 < size3; i26++) {
                    e eVar5 = (e) arrayList5.get(i26);
                    if (eVar5 instanceof a) {
                        a aVar = (a) eVar5;
                        if (aVar.U() == 0 && aVar.T()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.c(1, aVar, fVar, z22);
                        }
                    }
                }
            }
            if (constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.FIXED) {
                K(0, k());
            } else {
                cVar3.l(0);
                this.f5828a0 = 0;
            }
            int i27 = 0;
            boolean z26 = false;
            boolean z27 = false;
            while (i27 < size3) {
                e eVar6 = (e) arrayList5.get(i27);
                int i28 = i27;
                if (eVar6 instanceof j) {
                    j jVar3 = (j) eVar6;
                    if (jVar3.f5939u0 == 0) {
                        int i29 = jVar3.f5936r0;
                        if (i29 != -1) {
                            jVar3.R(i29);
                        } else if (jVar3.f5937s0 != -1 && B()) {
                            jVar3.R(k() - jVar3.f5937s0);
                        } else if (B()) {
                            jVar3.R((int) ((jVar3.f5935q0 * k()) + 0.5f));
                        }
                        z26 = true;
                    }
                } else if ((eVar6 instanceof a) && ((a) eVar6).U() == 1) {
                    z27 = true;
                }
                i27 = i28 + 1;
            }
            if (z26) {
                for (int i30 = 0; i30 < size3; i30++) {
                    e eVar7 = (e) arrayList5.get(i30);
                    if (eVar7 instanceof j) {
                        j jVar4 = (j) eVar7;
                        if (jVar4.f5939u0 == 0) {
                            androidx.constraintlayout.core.widgets.analyzer.h.i(1, jVar4, fVar);
                        }
                    }
                }
            }
            androidx.constraintlayout.core.widgets.analyzer.h.i(0, this, fVar);
            if (z27) {
                for (int i31 = 0; i31 < size3; i31++) {
                    e eVar8 = (e) arrayList5.get(i31);
                    if (eVar8 instanceof a) {
                        a aVar2 = (a) eVar8;
                        if (aVar2.U() == 1 && aVar2.T()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.i(1, aVar2, fVar);
                        }
                    }
                }
            }
            for (int i32 = 0; i32 < size3; i32++) {
                e eVar9 = (e) arrayList5.get(i32);
                if (eVar9.z() && androidx.constraintlayout.core.widgets.analyzer.h.a(eVar9)) {
                    V(eVar9, fVar, androidx.constraintlayout.core.widgets.analyzer.h.f12593a);
                    if (!(eVar9 instanceof j)) {
                        androidx.constraintlayout.core.widgets.analyzer.h.c(0, eVar9, fVar, z22);
                        androidx.constraintlayout.core.widgets.analyzer.h.i(0, eVar9, fVar);
                    } else if (((j) eVar9).f5939u0 == 0) {
                        androidx.constraintlayout.core.widgets.analyzer.h.i(0, eVar9, fVar);
                    } else {
                        androidx.constraintlayout.core.widgets.analyzer.h.c(0, eVar9, fVar, z22);
                    }
                }
            }
            for (int i33 = 0; i33 < size2; i33++) {
                e eVar10 = (e) this.f5875q0.get(i33);
                if (eVar10.z() && !(eVar10 instanceof j) && !(eVar10 instanceof a) && !(eVar10 instanceof h) && !eVar10.f5807F) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ = eVar10.j(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourJ2 = eVar10.j(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviourJ != constraintWidget$DimensionBehaviour10 || eVar10.f5856r == 1 || constraintWidget$DimensionBehaviourJ2 != constraintWidget$DimensionBehaviour10 || eVar10.f5857s == 1) {
                        V(eVar10, this.f5879u0, new androidx.constraintlayout.core.widgets.analyzer.b());
                    }
                }
            }
        } else {
            constraintWidget$DimensionBehaviourArr = constraintWidget$DimensionBehaviourArr2;
        }
        W.c cVar5 = this.f5881w0;
        if (size2 > 2 && ((constraintWidget$DimensionBehaviour7 == (constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour5) && l.c(this.f5866D0, 1024))) {
            p001a0.f fVar2 = this.f5879u0;
            ArrayList arrayList6 = this.f5875q0;
            int size4 = arrayList6.size();
            int i34 = 0;
            while (true) {
                if (i34 >= size4) {
                    cVar = cVar4;
                    int i35 = 0;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    ArrayList arrayList12 = null;
                    while (i35 < size4) {
                        int i36 = i35;
                        e eVar11 = (e) arrayList6.get(i35);
                        ArrayList arrayList13 = arrayList7;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviourArr[0];
                        ArrayList arrayList14 = arrayList8;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = constraintWidget$DimensionBehaviourArr[1];
                        ArrayList arrayList15 = arrayList9;
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr4 = eVar11.f5821T;
                        ArrayList arrayList16 = arrayList10;
                        if (!androidx.constraintlayout.core.widgets.analyzer.h.h(constraintWidget$DimensionBehaviour11, constraintWidget$DimensionBehaviour12, constraintWidget$DimensionBehaviourArr4[0], constraintWidget$DimensionBehaviourArr4[1])) {
                            V(eVar11, fVar2, this.f5874L0);
                        }
                        boolean z28 = eVar11 instanceof j;
                        if (z28) {
                            j jVar5 = (j) eVar11;
                            if (jVar5.f5939u0 == 0) {
                                arrayList9 = arrayList15 == null ? new ArrayList() : arrayList15;
                                arrayList9.add(jVar5);
                            } else {
                                arrayList9 = arrayList15;
                            }
                            z21 = z28;
                            if (jVar5.f5939u0 == 1) {
                                arrayList2 = arrayList13 == null ? new ArrayList() : arrayList13;
                                arrayList2.add(jVar5);
                            } else {
                                arrayList2 = arrayList13;
                            }
                        } else {
                            z21 = z28;
                            arrayList2 = arrayList13;
                            arrayList9 = arrayList15;
                        }
                        if (!(eVar11 instanceof k)) {
                            arrayList8 = arrayList14;
                            arrayList10 = arrayList16;
                        } else if (eVar11 instanceof a) {
                            a aVar3 = (a) eVar11;
                            if (aVar3.U() == 0) {
                                arrayList3 = arrayList14 == null ? new ArrayList() : arrayList14;
                                arrayList3.add(aVar3);
                            } else {
                                arrayList3 = arrayList14;
                            }
                            if (aVar3.U() == 1) {
                                arrayList4 = arrayList16 == null ? new ArrayList() : arrayList16;
                                arrayList4.add(aVar3);
                            } else {
                                arrayList4 = arrayList16;
                            }
                            arrayList8 = arrayList3;
                            arrayList10 = arrayList4;
                        } else {
                            k kVar = (k) eVar11;
                            arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                            arrayList8.add(kVar);
                            arrayList10 = arrayList16 == null ? new ArrayList() : arrayList16;
                            arrayList10.add(kVar);
                        }
                        if (eVar11.f5810I.f5797f == null && eVar11.f5812K.f5797f == null && !z21 && !(eVar11 instanceof a)) {
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                            }
                            ArrayList arrayList17 = arrayList11;
                            arrayList17.add(eVar11);
                            arrayList11 = arrayList17;
                        }
                        if (eVar11.f5811J.f5797f == null && eVar11.f5813L.f5797f == null && eVar11.f5814M.f5797f == null && !z21 && !(eVar11 instanceof a)) {
                            if (arrayList12 == null) {
                                arrayList12 = new ArrayList();
                            }
                            ArrayList arrayList18 = arrayList12;
                            arrayList18.add(eVar11);
                            arrayList12 = arrayList18;
                        }
                        i35 = i36 + 1;
                        arrayList7 = arrayList2;
                        fVar2 = fVar2;
                    }
                    ArrayList arrayList19 = arrayList7;
                    ArrayList<k> arrayList20 = arrayList8;
                    ArrayList arrayList21 = arrayList9;
                    ArrayList<k> arrayList22 = arrayList10;
                    ArrayList<p> arrayList23 = new ArrayList();
                    if (arrayList19 != null) {
                        Iterator it = arrayList19.iterator();
                        while (it.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b((j) it.next(), 0, arrayList23, null);
                        }
                    }
                    p pVar5 = null;
                    int i37 = 0;
                    if (arrayList20 != null) {
                        for (k kVar2 : arrayList20) {
                            p pVarB = androidx.constraintlayout.core.widgets.analyzer.h.b(kVar2, i37, arrayList23, pVar5);
                            kVar2.R(i37, pVarB, arrayList23);
                            pVarB.a(arrayList23);
                            pVar5 = null;
                            i37 = 0;
                        }
                    }
                    HashSet hashSet = i(ConstraintAnchor$Type.LEFT).f5793a;
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it2.next()).f5795d, 0, arrayList23, null);
                        }
                    }
                    HashSet hashSet2 = i(ConstraintAnchor$Type.RIGHT).f5793a;
                    if (hashSet2 != null) {
                        Iterator it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it3.next()).f5795d, 0, arrayList23, null);
                        }
                    }
                    HashSet hashSet3 = i(ConstraintAnchor$Type.CENTER).f5793a;
                    if (hashSet3 != null) {
                        Iterator it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it4.next()).f5795d, 0, arrayList23, null);
                        }
                    }
                    p pVar6 = null;
                    if (arrayList11 != null) {
                        Iterator it5 = arrayList11.iterator();
                        while (it5.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b((e) it5.next(), 0, arrayList23, null);
                        }
                    }
                    if (arrayList21 != null) {
                        Iterator it6 = arrayList21.iterator();
                        while (it6.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b((j) it6.next(), 1, arrayList23, null);
                        }
                    }
                    int i38 = 1;
                    if (arrayList22 != null) {
                        for (k kVar3 : arrayList22) {
                            p pVarB2 = androidx.constraintlayout.core.widgets.analyzer.h.b(kVar3, i38, arrayList23, pVar6);
                            kVar3.R(i38, pVarB2, arrayList23);
                            pVarB2.a(arrayList23);
                            pVar6 = null;
                            i38 = 1;
                        }
                    }
                    HashSet hashSet4 = i(ConstraintAnchor$Type.TOP).f5793a;
                    if (hashSet4 != null) {
                        Iterator it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it7.next()).f5795d, 1, arrayList23, null);
                        }
                    }
                    HashSet hashSet5 = i(ConstraintAnchor$Type.BASELINE).f5793a;
                    if (hashSet5 != null) {
                        Iterator it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it8.next()).f5795d, 1, arrayList23, null);
                        }
                    }
                    HashSet hashSet6 = i(ConstraintAnchor$Type.BOTTOM).f5793a;
                    if (hashSet6 != null) {
                        Iterator it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it9.next()).f5795d, 1, arrayList23, null);
                        }
                    }
                    HashSet hashSet7 = i(ConstraintAnchor$Type.CENTER).f5793a;
                    if (hashSet7 != null) {
                        Iterator it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b(((c) it10.next()).f5795d, 1, arrayList23, null);
                        }
                    }
                    if (arrayList12 != null) {
                        Iterator it11 = arrayList12.iterator();
                        while (it11.hasNext()) {
                            androidx.constraintlayout.core.widgets.analyzer.h.b((e) it11.next(), 1, arrayList23, null);
                        }
                    }
                    int i39 = 0;
                    while (i39 < size4) {
                        e eVar12 = (e) arrayList6.get(i39);
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr5 = eVar12.f5821T;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = constraintWidget$DimensionBehaviourArr5[0];
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        if (constraintWidget$DimensionBehaviour13 == constraintWidget$DimensionBehaviour14 && constraintWidget$DimensionBehaviourArr5[1] == constraintWidget$DimensionBehaviour14) {
                            int i40 = eVar12.f5852o0;
                            int size5 = arrayList23.size();
                            int i41 = 0;
                            while (true) {
                                if (i41 >= size5) {
                                    i18 = i39;
                                    arrayList = arrayList6;
                                    pVar3 = null;
                                    break;
                                }
                                i18 = i39;
                                pVar3 = (p) arrayList23.get(i41);
                                arrayList = arrayList6;
                                if (i40 == pVar3.f12601b) {
                                    break;
                                }
                                i41++;
                                arrayList6 = arrayList;
                                i39 = i18;
                            }
                            int i42 = eVar12.f5854p0;
                            int size6 = arrayList23.size();
                            int i43 = 0;
                            while (true) {
                                if (i43 >= size6) {
                                    pVar4 = null;
                                    break;
                                }
                                pVar4 = (p) arrayList23.get(i43);
                                if (i42 == pVar4.f12601b) {
                                    break;
                                } else {
                                    i43++;
                                }
                            }
                            if (pVar3 != null && pVar4 != null) {
                                pVar3.c(0, pVar4);
                                pVar4.c = 2;
                                arrayList23.remove(pVar3);
                            }
                        } else {
                            i18 = i39;
                            arrayList = arrayList6;
                        }
                        i39 = i18 + 1;
                        arrayList6 = arrayList;
                    }
                    if (arrayList23.size() > 1) {
                        if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                            int i44 = 0;
                            pVar = null;
                            for (p pVar7 : arrayList23) {
                                if (pVar7.c != 1 && (iB2 = pVar7.b(cVar5, 0)) > i44) {
                                    pVar = pVar7;
                                    i44 = iB2;
                                }
                            }
                            if (pVar != null) {
                                M(ConstraintWidget$DimensionBehaviour.FIXED);
                                O(i44);
                            } else {
                                pVar = null;
                            }
                        } else {
                            pVar = null;
                        }
                        if (constraintWidget$DimensionBehaviourArr[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                            int i45 = 0;
                            pVar2 = null;
                            for (p pVar8 : arrayList23) {
                                if (pVar8.c != 0 && (iB = pVar8.b(cVar5, 1)) > i45) {
                                    pVar2 = pVar8;
                                    i45 = iB;
                                }
                            }
                            if (pVar2 != null) {
                                N(ConstraintWidget$DimensionBehaviour.FIXED);
                                L(i45);
                            } else {
                                pVar2 = null;
                            }
                        } else {
                            pVar2 = null;
                        }
                        if (pVar != null || pVar2 != null) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour15) {
                                if (iMax3 >= q() || iMax3 <= 0) {
                                    iMax3 = q();
                                } else {
                                    O(iMax3);
                                    this.f5867E0 = true;
                                }
                            }
                            if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour15) {
                                if (iMax4 >= k() || iMax4 <= 0) {
                                    iMax4 = k();
                                } else {
                                    L(iMax4);
                                    this.f5868F0 = true;
                                }
                            }
                            i3 = iMax3;
                            z10 = true;
                            break;
                        }
                    }
                } else {
                    e eVar13 = (e) arrayList6.get(i34);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = constraintWidget$DimensionBehaviourArr[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = constraintWidget$DimensionBehaviourArr[1];
                    int i46 = i34;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr6 = eVar13.f5821T;
                    cVar = cVar4;
                    if (androidx.constraintlayout.core.widgets.analyzer.h.h(constraintWidget$DimensionBehaviour16, constraintWidget$DimensionBehaviour17, constraintWidget$DimensionBehaviourArr6[0], constraintWidget$DimensionBehaviourArr6[1]) && !(eVar13 instanceof h)) {
                        i34 = i46 + 1;
                        cVar4 = cVar;
                    }
                }
            }
            if (!W(64) || W(128)) {
                z11 = true;
            } else {
                z11 = false;
            }
            cVar5.getClass();
            cVar5.f5417h = false;
            if (this.f5866D0 == 0 && z11) {
                c = 1;
                cVar5.f5417h = true;
            } else {
                c = 1;
            }
            ArrayList arrayList24 = this.f5875q0;
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[c] == constraintWidget$DimensionBehaviour2) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f5884z0 = 0;
            this.f5863A0 = 0;
            for (i10 = 0; i10 < size2; i10++) {
                eVar2 = (e) this.f5875q0.get(i10);
                if (eVar2 instanceof f) {
                    ((f) eVar2).U();
                }
            }
            zW = W(64);
            r13 = z10;
            i11 = 0;
            z13 = true;
            while (z13) {
                i12 = i11 + 1;
                try {
                    cVar5.t();
                    this.f5884z0 = 0;
                    this.f5863A0 = 0;
                    g(cVar5);
                    for (i17 = 0; i17 < size2; i17++) {
                        ((e) this.f5875q0.get(i17)).g(cVar5);
                    }
                    S(cVar5);
                    try {
                        weakReference = this.f5869G0;
                        if (weakReference != null || weakReference.get() == null) {
                            cVar2 = cVar3;
                        } else {
                            cVar2 = cVar3;
                            try {
                                cVar5.f(cVar5.k((c) this.f5869G0.get()), cVar5.k(cVar3), 0, 5);
                                this.f5869G0 = null;
                            } catch (Exception e10) {
                                e = e10;
                                z20 = true;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                z14 = z20;
                                zArr = l.f5943a;
                                if (z14) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(cVar5, zW2);
                                    size = this.f5875q0.size();
                                    i16 = 0;
                                    z19 = false;
                                    while (i16 < size) {
                                        boolean[] zArr3 = zArr;
                                        eVar = (e) this.f5875q0.get(i16);
                                        eVar.Q(cVar5, zW2);
                                        int i47 = i16;
                                        boolean z29 = zW2;
                                        if (eVar.f5840h == -1) {
                                            z19 = true;
                                        } else {
                                            z19 = true;
                                        }
                                        i16 = i47 + 1;
                                        zArr = zArr3;
                                        zW2 = z29;
                                        z19 = z19;
                                    }
                                    zArr2 = zArr;
                                    z15 = z19;
                                } else {
                                    zArr2 = zArr;
                                    Q(cVar5, zW);
                                    for (i13 = 0; i13 < size2; i13++) {
                                        ((e) this.f5875q0.get(i13)).Q(cVar5, zW);
                                    }
                                    z15 = false;
                                }
                                if (z12 == 0) {
                                    i14 = size2;
                                } else {
                                    i14 = size2;
                                }
                                iMax = Math.max(this.f5831c0, q());
                                r14 = r13;
                                z16 = z15;
                                if (iMax > q()) {
                                    O(iMax);
                                    constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                    r14 = 1;
                                    z16 = true;
                                }
                                iMax2 = Math.max(this.f5833d0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    r5 = 1;
                                    constraintWidget$DimensionBehaviourArr[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                    r15 = 1;
                                    z17 = true;
                                } else {
                                    r5 = 1;
                                }
                                if (r15 == 0) {
                                    r15 = r14;
                                    z17 = z16;
                                    constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
                                    constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                                        r15 = r15;
                                        z17 = z17;
                                        if (q() > i3) {
                                            this.f5867E0 = r5;
                                            constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                            O(i3);
                                            ?? r17 = r5;
                                            z17 = r17 == true ? 1 : 0;
                                            r15 = r17;
                                        }
                                    }
                                    r15 = r15;
                                    r15 = r15;
                                    z17 = z17;
                                    z17 = z17;
                                    if (constraintWidget$DimensionBehaviourArr[r5] == constraintWidget$DimensionBehaviour4) {
                                        r15 = r14;
                                        z17 = z16;
                                        i15 = 8;
                                        r16 = r15;
                                        z18 = z17;
                                    } else {
                                        r15 = r14;
                                        z17 = z16;
                                        i15 = 8;
                                        r16 = r15;
                                        z18 = z17;
                                    }
                                } else {
                                    r15 = r14;
                                    z17 = z16;
                                    i15 = 8;
                                    r16 = r15;
                                    z18 = z17;
                                }
                                if (i12 > i15) {
                                    z18 = false;
                                }
                                i11 = i12;
                                cVar3 = cVar2;
                                z12 = z12;
                                size2 = i14;
                                r13 = r16;
                                z13 = z18;
                            }
                        }
                        weakReference2 = this.f5871I0;
                        if (weakReference2 != null && weakReference2.get() != null) {
                            cVar5.f(cVar5.k(this.f5813L), cVar5.k((c) this.f5871I0.get()), 0, 5);
                            this.f5871I0 = null;
                        }
                        weakReference3 = this.f5870H0;
                        if (weakReference3 != null || weakReference3.get() == null) {
                            weakReference4 = this.f5872J0;
                            if (weakReference4 == null && weakReference4.get() != null) {
                                try {
                                    cVar5.f(cVar5.k(this.f5812K), cVar5.k((c) this.f5872J0.get()), 0, 5);
                                    try {
                                        this.f5872J0 = null;
                                    } catch (Exception e11) {
                                        e = e11;
                                        z20 = true;
                                        e.printStackTrace();
                                        System.out.println("EXCEPTION : " + e);
                                        z14 = z20;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    z20 = true;
                                    e.printStackTrace();
                                    System.out.println("EXCEPTION : " + e);
                                    z14 = z20;
                                    zArr = l.f5943a;
                                    if (z14) {
                                        zArr[2] = false;
                                        zW2 = W(64);
                                        Q(cVar5, zW2);
                                        size = this.f5875q0.size();
                                        i16 = 0;
                                        z19 = false;
                                        while (i16 < size) {
                                            boolean[] zArr4 = zArr;
                                            eVar = (e) this.f5875q0.get(i16);
                                            eVar.Q(cVar5, zW2);
                                            int i48 = i16;
                                            boolean z210 = zW2;
                                            if (eVar.f5840h == -1) {
                                                z19 = true;
                                            } else {
                                                z19 = true;
                                            }
                                            i16 = i48 + 1;
                                            zArr = zArr4;
                                            zW2 = z210;
                                            z19 = z19;
                                        }
                                        zArr2 = zArr;
                                        z15 = z19;
                                    } else {
                                        zArr2 = zArr;
                                        Q(cVar5, zW);
                                        while (i13 < size2) {
                                            ((e) this.f5875q0.get(i13)).Q(cVar5, zW);
                                        }
                                        z15 = false;
                                    }
                                    if (z12 == 0) {
                                        i14 = size2;
                                    } else {
                                        i14 = size2;
                                    }
                                    iMax = Math.max(this.f5831c0, q());
                                    r14 = r13;
                                    z16 = z15;
                                    if (iMax > q()) {
                                        O(iMax);
                                        constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                        r14 = 1;
                                        z16 = true;
                                    }
                                    iMax2 = Math.max(this.f5833d0, k());
                                    if (iMax2 > k()) {
                                        L(iMax2);
                                        r5 = 1;
                                        constraintWidget$DimensionBehaviourArr[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                        r15 = 1;
                                        z17 = true;
                                    } else {
                                        r5 = 1;
                                    }
                                    if (r15 == 0) {
                                        r15 = r14;
                                        z17 = z16;
                                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
                                        constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                                            r15 = r15;
                                            z17 = z17;
                                            if (q() > i3) {
                                                this.f5867E0 = r5;
                                                constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                O(i3);
                                                ?? r18 = r5;
                                                z17 = r18 == true ? 1 : 0;
                                                r15 = r18;
                                            }
                                        }
                                        r15 = r15;
                                        r15 = r15;
                                        z17 = z17;
                                        z17 = z17;
                                        if (constraintWidget$DimensionBehaviourArr[r5] == constraintWidget$DimensionBehaviour4) {
                                            r15 = r14;
                                            z17 = z16;
                                            i15 = 8;
                                            r16 = r15;
                                            z18 = z17;
                                        } else {
                                            r15 = r14;
                                            z17 = z16;
                                            i15 = 8;
                                            r16 = r15;
                                            z18 = z17;
                                        }
                                    } else {
                                        r15 = r14;
                                        z17 = z16;
                                        i15 = 8;
                                        r16 = r15;
                                        z18 = z17;
                                    }
                                    if (i12 > i15) {
                                        z18 = false;
                                    }
                                    i11 = i12;
                                    cVar3 = cVar2;
                                    z12 = z12;
                                    size2 = i14;
                                    r13 = r16;
                                    z13 = z18;
                                }
                            }
                            cVar5.p();
                            z14 = true;
                        } else {
                            c cVar6 = cVar;
                            try {
                                cVar = cVar6;
                                cVar5.f(cVar5.k((c) this.f5870H0.get()), cVar5.k(cVar6), 0, 5);
                                this.f5870H0 = null;
                                weakReference4 = this.f5872J0;
                                if (weakReference4 == null) {
                                }
                                cVar5.p();
                                z14 = true;
                            } catch (Exception e13) {
                                e = e13;
                                cVar = cVar6;
                                z20 = true;
                                e.printStackTrace();
                                System.out.println("EXCEPTION : " + e);
                                z14 = z20;
                                zArr = l.f5943a;
                                if (z14) {
                                    zArr[2] = false;
                                    zW2 = W(64);
                                    Q(cVar5, zW2);
                                    size = this.f5875q0.size();
                                    i16 = 0;
                                    z19 = false;
                                    while (i16 < size) {
                                        boolean[] zArr5 = zArr;
                                        eVar = (e) this.f5875q0.get(i16);
                                        eVar.Q(cVar5, zW2);
                                        int i49 = i16;
                                        boolean z211 = zW2;
                                        if (eVar.f5840h == -1) {
                                            z19 = true;
                                        } else {
                                            z19 = true;
                                        }
                                        i16 = i49 + 1;
                                        zArr = zArr5;
                                        zW2 = z211;
                                        z19 = z19;
                                    }
                                    zArr2 = zArr;
                                    z15 = z19;
                                } else {
                                    zArr2 = zArr;
                                    Q(cVar5, zW);
                                    while (i13 < size2) {
                                        ((e) this.f5875q0.get(i13)).Q(cVar5, zW);
                                    }
                                    z15 = false;
                                }
                                if (z12 == 0) {
                                    i14 = size2;
                                } else {
                                    i14 = size2;
                                }
                                iMax = Math.max(this.f5831c0, q());
                                r14 = r13;
                                z16 = z15;
                                if (iMax > q()) {
                                    O(iMax);
                                    constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                    r14 = 1;
                                    z16 = true;
                                }
                                iMax2 = Math.max(this.f5833d0, k());
                                if (iMax2 > k()) {
                                    L(iMax2);
                                    r5 = 1;
                                    constraintWidget$DimensionBehaviourArr[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                    r15 = 1;
                                    z17 = true;
                                } else {
                                    r5 = 1;
                                }
                                if (r15 == 0) {
                                    r15 = r14;
                                    z17 = z16;
                                    constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
                                    constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                                        r15 = r15;
                                        z17 = z17;
                                        if (q() > i3) {
                                            this.f5867E0 = r5;
                                            constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                            O(i3);
                                            ?? r19 = r5;
                                            z17 = r19 == true ? 1 : 0;
                                            r15 = r19;
                                        }
                                    }
                                    r15 = r15;
                                    r15 = r15;
                                    z17 = z17;
                                    z17 = z17;
                                    if (constraintWidget$DimensionBehaviourArr[r5] == constraintWidget$DimensionBehaviour4) {
                                        r15 = r14;
                                        z17 = z16;
                                        i15 = 8;
                                        r16 = r15;
                                        z18 = z17;
                                    } else {
                                        r15 = r14;
                                        z17 = z16;
                                        i15 = 8;
                                        r16 = r15;
                                        z18 = z17;
                                    }
                                } else {
                                    r15 = r14;
                                    z17 = z16;
                                    i15 = 8;
                                    r16 = r15;
                                    z18 = z17;
                                }
                                if (i12 > i15) {
                                    z18 = false;
                                }
                                i11 = i12;
                                cVar3 = cVar2;
                                z12 = z12;
                                size2 = i14;
                                r13 = r16;
                                z13 = z18;
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                        cVar2 = cVar3;
                    }
                } catch (Exception e15) {
                    e = e15;
                    cVar2 = cVar3;
                    z20 = z13;
                }
                zArr = l.f5943a;
                if (z14) {
                    zArr[2] = false;
                    zW2 = W(64);
                    Q(cVar5, zW2);
                    size = this.f5875q0.size();
                    i16 = 0;
                    z19 = false;
                    while (i16 < size) {
                        boolean[] zArr6 = zArr;
                        eVar = (e) this.f5875q0.get(i16);
                        eVar.Q(cVar5, zW2);
                        int i410 = i16;
                        boolean z212 = zW2;
                        if (eVar.f5840h == -1 || eVar.f5842i != -1) {
                            z19 = true;
                        }
                        i16 = i410 + 1;
                        zArr = zArr6;
                        zW2 = z212;
                        z19 = z19;
                    }
                    zArr2 = zArr;
                    z15 = z19;
                } else {
                    zArr2 = zArr;
                    Q(cVar5, zW);
                    while (i13 < size2) {
                        ((e) this.f5875q0.get(i13)).Q(cVar5, zW);
                    }
                    z15 = false;
                }
                if (z12 == 0 && i12 < 8 && zArr2[2]) {
                    int i50 = 0;
                    int iMax5 = 0;
                    int iMax6 = 0;
                    while (i50 < size2) {
                        e eVar14 = (e) this.f5875q0.get(i50);
                        iMax6 = Math.max(iMax6, eVar14.q() + eVar14.f5826Z);
                        iMax5 = Math.max(iMax5, eVar14.k() + eVar14.f5828a0);
                        i50++;
                        size2 = size2;
                    }
                    i14 = size2;
                    int iMax7 = Math.max(this.f5831c0, iMax6);
                    int iMax8 = Math.max(this.f5833d0, iMax5);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    r13 = r13;
                    z15 = z15;
                    if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour18 && q() < iMax7) {
                        r13 = r13;
                        z15 = z15;
                        O(iMax7);
                        constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour18;
                        r13 = 1;
                        z15 = true;
                    }
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour18 && k() < iMax8) {
                        L(iMax8);
                        constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour18;
                        r13 = 1;
                        z15 = true;
                    }
                } else {
                    i14 = size2;
                }
                iMax = Math.max(this.f5831c0, q());
                r14 = r13;
                z16 = z15;
                if (iMax > q()) {
                    O(iMax);
                    constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                    r14 = 1;
                    z16 = true;
                }
                iMax2 = Math.max(this.f5833d0, k());
                if (iMax2 > k()) {
                    L(iMax2);
                    r5 = 1;
                    constraintWidget$DimensionBehaviourArr[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                    r15 = 1;
                    z17 = true;
                } else {
                    r5 = 1;
                }
                if (r15 == 0) {
                    r15 = r14;
                    z17 = z16;
                    constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
                    constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && i3 > 0) {
                        r15 = r15;
                        z17 = z17;
                        if (q() > i3) {
                            this.f5867E0 = r5;
                            constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                            O(i3);
                            ?? r110 = r5;
                            z17 = r110 == true ? 1 : 0;
                            r15 = r110;
                        }
                    }
                    r15 = r15;
                    r15 = r15;
                    z17 = z17;
                    z17 = z17;
                    if (constraintWidget$DimensionBehaviourArr[r5] == constraintWidget$DimensionBehaviour4 || iMax4 <= 0 || k() <= iMax4) {
                        r15 = r14;
                        z17 = z16;
                        i15 = 8;
                        r16 = r15;
                        z18 = z17;
                    } else {
                        this.f5868F0 = r5;
                        constraintWidget$DimensionBehaviourArr[r5] = ConstraintWidget$DimensionBehaviour.FIXED;
                        L(iMax4);
                        i15 = 8;
                        r16 = 1;
                        z18 = true;
                    }
                } else {
                    r15 = r14;
                    z17 = z16;
                    i15 = 8;
                    r16 = r15;
                    z18 = z17;
                }
                if (i12 > i15) {
                    z18 = false;
                }
                i11 = i12;
                cVar3 = cVar2;
                z12 = z12;
                size2 = i14;
                r13 = r16;
                z13 = z18;
            }
            this.f5875q0 = arrayList24;
            if (r13 != 0) {
                constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour7;
                constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour6;
            }
            F(cVar5.f5420m);
        }
        cVar = cVar4;
        i3 = iMax3;
        z10 = false;
        if (W(64)) {
            z11 = true;
        } else {
            z11 = true;
        }
        cVar5.getClass();
        cVar5.f5417h = false;
        if (this.f5866D0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList arrayList25 = this.f5875q0;
        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
            z12 = true;
        } else {
            z12 = true;
        }
        this.f5884z0 = 0;
        this.f5863A0 = 0;
        while (i10 < size2) {
            eVar2 = (e) this.f5875q0.get(i10);
            if (eVar2 instanceof f) {
                ((f) eVar2).U();
            }
        }
        zW = W(64);
        r13 = z10;
        i11 = 0;
        z13 = true;
        while (z13) {
            i12 = i11 + 1;
            cVar5.t();
            this.f5884z0 = 0;
            this.f5863A0 = 0;
            g(cVar5);
            while (i17 < size2) {
                ((e) this.f5875q0.get(i17)).g(cVar5);
            }
            S(cVar5);
            weakReference = this.f5869G0;
            if (weakReference != null) {
                cVar2 = cVar3;
                weakReference2 = this.f5871I0;
                if (weakReference2 != null) {
                    cVar5.f(cVar5.k(this.f5813L), cVar5.k((c) this.f5871I0.get()), 0, 5);
                    this.f5871I0 = null;
                }
                weakReference3 = this.f5870H0;
                if (weakReference3 != null) {
                    weakReference4 = this.f5872J0;
                    if (weakReference4 == null) {
                    }
                    cVar5.p();
                    z14 = true;
                } else {
                    weakReference4 = this.f5872J0;
                    if (weakReference4 == null) {
                    }
                    cVar5.p();
                    z14 = true;
                }
            } else {
                cVar2 = cVar3;
                weakReference2 = this.f5871I0;
                if (weakReference2 != null) {
                    cVar5.f(cVar5.k(this.f5813L), cVar5.k((c) this.f5871I0.get()), 0, 5);
                    this.f5871I0 = null;
                }
                weakReference3 = this.f5870H0;
                if (weakReference3 != null) {
                    weakReference4 = this.f5872J0;
                    if (weakReference4 == null) {
                    }
                    cVar5.p();
                    z14 = true;
                } else {
                    weakReference4 = this.f5872J0;
                    if (weakReference4 == null) {
                    }
                    cVar5.p();
                    z14 = true;
                }
            }
            zArr = l.f5943a;
            if (z14) {
                zArr[2] = false;
                zW2 = W(64);
                Q(cVar5, zW2);
                size = this.f5875q0.size();
                i16 = 0;
                z19 = false;
                while (i16 < size) {
                    boolean[] zArr7 = zArr;
                    eVar = (e) this.f5875q0.get(i16);
                    eVar.Q(cVar5, zW2);
                    int i411 = i16;
                    boolean z213 = zW2;
                    if (eVar.f5840h == -1) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    i16 = i411 + 1;
                    zArr = zArr7;
                    zW2 = z213;
                    z19 = z19;
                }
                zArr2 = zArr;
                z15 = z19;
            } else {
                zArr2 = zArr;
                Q(cVar5, zW);
                while (i13 < size2) {
                    ((e) this.f5875q0.get(i13)).Q(cVar5, zW);
                }
                z15 = false;
            }
            if (z12 == 0) {
                i14 = size2;
            } else {
                i14 = size2;
            }
            iMax = Math.max(this.f5831c0, q());
            r14 = r13;
            z16 = z15;
            if (iMax > q()) {
                O(iMax);
                constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                r14 = 1;
                z16 = true;
            }
            iMax2 = Math.max(this.f5833d0, k());
            if (iMax2 > k()) {
                L(iMax2);
                r5 = 1;
                constraintWidget$DimensionBehaviourArr[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                r15 = 1;
                z17 = true;
            } else {
                r5 = 1;
            }
            if (r15 == 0) {
                r15 = r14;
                z17 = z16;
                constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
                constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                    r15 = r15;
                    z17 = z17;
                    if (q() > i3) {
                        this.f5867E0 = r5;
                        constraintWidget$DimensionBehaviourArr[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                        O(i3);
                        ?? r111 = r5;
                        z17 = r111 == true ? 1 : 0;
                        r15 = r111;
                    }
                }
                r15 = r15;
                r15 = r15;
                z17 = z17;
                z17 = z17;
                if (constraintWidget$DimensionBehaviourArr[r5] == constraintWidget$DimensionBehaviour4) {
                    r15 = r14;
                    z17 = z16;
                    i15 = 8;
                    r16 = r15;
                    z18 = z17;
                } else {
                    r15 = r14;
                    z17 = z16;
                    i15 = 8;
                    r16 = r15;
                    z18 = z17;
                }
            } else {
                r15 = r14;
                z17 = z16;
                i15 = 8;
                r16 = r15;
                z18 = z17;
            }
            if (i12 > i15) {
                z18 = false;
            }
            i11 = i12;
            cVar3 = cVar2;
            z12 = z12;
            size2 = i14;
            r13 = r16;
            z13 = z18;
        }
        this.f5875q0 = arrayList25;
        if (r13 != 0) {
            constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour7;
            constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour6;
        }
        F(cVar5.f5420m);
    }

    public final boolean W(int i3) {
        return (this.f5866D0 & i3) == i3;
    }

    @Override // Y.e
    public final void n(StringBuilder sb2) {
        sb2.append(this.j + ":{\n");
        StringBuilder sb3 = new StringBuilder("  actualWidth:");
        sb3.append(this.V);
        sb2.append(sb3.toString());
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("  actualHeight:" + this.f5823W);
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        Iterator it = this.f5875q0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).n(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }
}
