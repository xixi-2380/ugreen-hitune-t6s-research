package androidx.compose.foundation.gestures;

import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.InterfaceC0787t;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0434o extends androidx.compose.ui.o implements InterfaceC0787t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Orientation f8538n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Z f8539o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public InterfaceC0431l f8541q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0759p f8543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0759p f8544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public F.d f8545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8546v;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final i0 f8547y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0429j f8542r = new C0429j();
    public long w = 0;

    public C0434o(Orientation orientation, Z z10, boolean z11, InterfaceC0431l interfaceC0431l) {
        this.f8538n = orientation;
        this.f8539o = z10;
        this.f8540p = z11;
        this.f8541q = interfaceC0431l;
        this.f8547y = new i0(this.f8541q.A());
    }

    public static final float M0(C0434o c0434o) {
        F.d dVar;
        int iCompare;
        if (T.k.a(c0434o.w, 0L)) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        androidx.compose.runtime.collection.d dVar2 = c0434o.f8542r.f8531a;
        int i3 = dVar2.c;
        if (i3 > 0) {
            int i10 = i3 - 1;
            Object[] objArr = dVar2.f10719a;
            dVar = null;
            do {
                F.d dVar3 = (F.d) ((C0432m) objArr[i10]).f8535a.invoke();
                if (dVar3 != null) {
                    long jE = dVar3.e();
                    long jG0 = F0.a.g0(c0434o.w);
                    int i11 = AbstractC0433n.f8537a[c0434o.f8538n.ordinal()];
                    if (i11 == 1) {
                        iCompare = Float.compare(F.f.b(jE), F.f.b(jG0));
                    } else {
                        if (i11 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        iCompare = Float.compare(F.f.d(jE), F.f.d(jG0));
                    }
                    if (iCompare > 0) {
                        if (dVar != null) {
                            break;
                        }
                        dVar = dVar3;
                        break;
                    }
                    dVar = dVar3;
                    i10--;
                } else {
                    i10--;
                }
            } while (i10 >= 0);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            F.d dVarP0 = c0434o.f8546v ? c0434o.P0() : null;
            if (dVarP0 == null) {
                return CropImageView.DEFAULT_ASPECT_RATIO;
            }
            dVar = dVarP0;
        }
        long jG1 = F0.a.g0(c0434o.w);
        int i12 = AbstractC0433n.f8537a[c0434o.f8538n.ordinal()];
        if (i12 == 1) {
            InterfaceC0431l interfaceC0431l = c0434o.f8541q;
            float f10 = dVar.f1556b;
            return interfaceC0431l.g(f10, dVar.f1557d - f10, F.f.b(jG1));
        }
        if (i12 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC0431l interfaceC0431l2 = c0434o.f8541q;
        float f11 = dVar.f1555a;
        return interfaceC0431l2.g(f11, dVar.c - f11, F.f.d(jG1));
    }

    public final Object O0(p051dc.a aVar, Continuation continuation) {
        F.d dVar = (F.d) aVar.invoke();
        kotlin.m mVar = kotlin.m.f33901a;
        if (dVar != null && !Q0(this.w, dVar)) {
            C2122k c2122k = new C2122k(1, J.c.J(continuation));
            c2122k.r();
            final C0432m c0432m = new C0432m(aVar, c2122k);
            final C0429j c0429j = this.f8542r;
            androidx.compose.runtime.collection.d dVar2 = c0429j.f8531a;
            F.d dVar3 = (F.d) aVar.invoke();
            if (dVar3 == null) {
                c2122k.resumeWith(Result.m708constructorimpl(mVar));
            } else {
                c2122k.t(new Function1() { // from class: androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue$enqueue$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(Throwable th) {
                        c0429j.f8531a.l(c0432m);
                    }
                });
                int i3 = new p119ic.i(0, dVar2.c - 1, 1).f31154b;
                if (i3 < 0) {
                    dVar2.a(0, c0432m);
                    break;
                }
                while (true) {
                    F.d dVar4 = (F.d) ((C0432m) dVar2.f10719a[i3]).f8535a.invoke();
                    if (dVar4 != null) {
                        F.d dVarH = dVar3.h(dVar4);
                        if (!dVarH.equals(dVar3)) {
                            if (!dVarH.equals(dVar4)) {
                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                int i10 = dVar2.c - 1;
                                if (i10 <= i3) {
                                    while (true) {
                                        ((C0432m) dVar2.f10719a[i3]).f8536b.h(cancellationException);
                                        if (i10 == i3) {
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                            }
                        } else {
                            dVar2.a(i3 + 1, c0432m);
                            break;
                        }
                    }
                    if (i3 == 0) {
                        dVar2.a(0, c0432m);
                        break;
                    }
                    i3--;
                }
                if (!this.x) {
                    R0();
                }
            }
            Object objQ = c2122k.q();
            if (objQ == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objQ;
            }
        }
        return mVar;
    }

    public final F.d P0() {
        InterfaceC0759p interfaceC0759p;
        InterfaceC0759p interfaceC0759p2 = this.f8543s;
        if (interfaceC0759p2 != null) {
            if (!interfaceC0759p2.j()) {
                interfaceC0759p2 = null;
            }
            if (interfaceC0759p2 != null && (interfaceC0759p = this.f8544t) != null) {
                if (!interfaceC0759p.j()) {
                    interfaceC0759p = null;
                }
                if (interfaceC0759p != null) {
                    return interfaceC0759p2.y(interfaceC0759p, false);
                }
            }
        }
        return null;
    }

    public final boolean Q0(long j, F.d dVar) {
        long jS0 = S0(j, dVar);
        return Math.abs(F.c.d(jS0)) <= 0.5f && Math.abs(F.c.e(jS0)) <= 0.5f;
    }

    public final void R0() {
        if (this.x) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        kotlinx.coroutines.D.A(B0(), null, CoroutineStart.UNDISPATCHED, new ContentInViewNode$launchAnimation$2(this, null), 1);
    }

    public final long S0(long j, F.d dVar) {
        long jG0 = F0.a.g0(j);
        int i3 = AbstractC0433n.f8537a[this.f8538n.ordinal()];
        if (i3 == 1) {
            InterfaceC0431l interfaceC0431l = this.f8541q;
            float f10 = dVar.f1556b;
            return p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0431l.g(f10, dVar.f1557d - f10, F.f.b(jG0)));
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC0431l interfaceC0431l2 = this.f8541q;
        float f11 = dVar.f1555a;
        return p000a.a.b(interfaceC0431l2.g(f11, dVar.c - f11, F.f.d(jG0)), CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.compose.ui.node.InterfaceC0787t
    public final void h(long j) {
        int i3;
        F.d dVarP0;
        long j2 = this.w;
        this.w = j;
        int i10 = AbstractC0433n.f8537a[this.f8538n.ordinal()];
        if (i10 == 1) {
            i3 = kotlin.jvm.internal.h.i((int) (j & 4294967295L), (int) (4294967295L & j2));
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = kotlin.jvm.internal.h.i((int) (j >> 32), (int) (j2 >> 32));
        }
        if (i3 < 0 && (dVarP0 = P0()) != null) {
            F.d dVar = this.f8545u;
            if (dVar == null) {
                dVar = dVarP0;
            }
            if (!this.x && !this.f8546v && Q0(j2, dVar) && !Q0(j, dVarP0)) {
                this.f8546v = true;
                R0();
            }
            this.f8545u = dVarP0;
        }
    }

    @Override // androidx.compose.ui.node.InterfaceC0787t
    public final void q(InterfaceC0759p interfaceC0759p) {
        this.f8543s = interfaceC0759p;
    }
}
