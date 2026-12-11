package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.modifier.i;
import androidx.compose.ui.o;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.f;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends o implements androidx.compose.ui.modifier.e, a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f11371n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b f11372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i f11373p;

    public d(a aVar, b bVar) {
        this.f11371n = aVar;
        this.f11372o = bVar == null ? new b() : bVar;
        this.f11373p = ve.a.M(new Pair(e.f11374a, this));
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long A(int i3, long j) {
        long jA;
        a aVarO0 = O0();
        if (aVarO0 != null) {
            jA = aVarO0.A(i3, j);
        } else {
            int i10 = F.c.f1552e;
            jA = F.c.f1550b;
        }
        return F.c.g(jA, this.f11371n.A(i3, F.c.f(j, jA)));
    }

    @Override // androidx.compose.ui.modifier.e
    public final p195p6.a C() {
        return this.f11373p;
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        b bVar = this.f11372o;
        bVar.f11369a = this;
        bVar.f11370b = new NestedScrollNode$updateDispatcherFields$1(this);
        this.f11372o.c = B0();
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        b bVar = this.f11372o;
        if (bVar.f11369a == this) {
            bVar.f11369a = null;
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long K(int i3, long j, long j2) {
        long jK;
        long jK2 = this.f11371n.K(i3, j, j2);
        a aVarO0 = O0();
        if (aVarO0 != null) {
            jK = aVarO0.K(i3, F.c.g(j, jK2), F.c.f(j2, jK2));
        } else {
            int i10 = F.c.f1552e;
            jK = F.c.f1550b;
        }
        return F.c.g(jK2, jK);
    }

    public final B M0() {
        d dVar = this.f11766m ? (d) a(e.f11374a) : null;
        if (dVar != null) {
            return dVar.M0();
        }
        B b10 = this.f11372o.c;
        if (b10 != null) {
            return b10;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final a O0() {
        if (this.f11766m) {
            return (a) a(e.f11374a);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object i(long j, long j2, Continuation continuation) {
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$1;
        d dVar;
        long j3;
        long j9;
        long j10;
        long j11;
        long j12;
        if (continuation instanceof NestedScrollNode$onPostFling$1) {
            nestedScrollNode$onPostFling$1 = (NestedScrollNode$onPostFling$1) continuation;
            int i3 = nestedScrollNode$onPostFling$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nestedScrollNode$onPostFling$1.label = i3 - Integer.MIN_VALUE;
            } else {
                nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, continuation);
            }
        } else {
            nestedScrollNode$onPostFling$1 = new NestedScrollNode$onPostFling$1(this, continuation);
        }
        NestedScrollNode$onPostFling$1 nestedScrollNode$onPostFling$2 = nestedScrollNode$onPostFling$1;
        Object objI = nestedScrollNode$onPostFling$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = nestedScrollNode$onPostFling$2.label;
        if (i10 != 0) {
            if (i10 == 1) {
                j9 = nestedScrollNode$onPostFling$2.J$1;
                j3 = nestedScrollNode$onPostFling$2.J$0;
                dVar = (d) nestedScrollNode$onPostFling$2.L$0;
                f.b(objI);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j12 = nestedScrollNode$onPostFling$2.J$0;
                f.b(objI);
            }
            j11 = ((T.o) objI).f4802a;
            j10 = j12;
            return new T.o(T.o.e(j10, j11));
        }
        f.b(objI);
        a aVar = this.f11371n;
        nestedScrollNode$onPostFling$2.L$0 = this;
        nestedScrollNode$onPostFling$2.J$0 = j;
        nestedScrollNode$onPostFling$2.J$1 = j2;
        nestedScrollNode$onPostFling$2.label = 1;
        objI = aVar.i(j, j2, nestedScrollNode$onPostFling$2);
        if (objI != coroutineSingletons) {
            dVar = this;
            j3 = j;
            j9 = j2;
        }
        return coroutineSingletons;
        j10 = ((T.o) objI).f4802a;
        a aVarO0 = dVar.O0();
        if (aVarO0 != null) {
            long jE = T.o.e(j3, j10);
            long jD = T.o.d(j9, j10);
            nestedScrollNode$onPostFling$2.L$0 = null;
            nestedScrollNode$onPostFling$2.J$0 = j10;
            nestedScrollNode$onPostFling$2.label = 2;
            objI = aVarO0.i(jE, jD, nestedScrollNode$onPostFling$2);
            if (objI != coroutineSingletons) {
                j12 = j10;
                j11 = ((T.o) objI).f4802a;
                j10 = j12;
            }
            return coroutineSingletons;
        }
        j11 = T.o.f4801b;
        return new T.o(T.o.e(j10, j11));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (r11 == r1) goto L27;
     */
    @Override // androidx.compose.ui.input.nestedscroll.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o0(long r9, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            long r9 = r0.J$0
            kotlin.f.b(r11)
            goto L75
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            long r9 = r0.J$0
            java.lang.Object r2 = r0.L$0
            androidx.compose.ui.input.nestedscroll.d r2 = (androidx.compose.ui.input.nestedscroll.d) r2
            kotlin.f.b(r11)
            goto L55
        L3e:
            kotlin.f.b(r11)
            androidx.compose.ui.input.nestedscroll.a r11 = r8.O0()
            if (r11 == 0) goto L5d
            r0.L$0 = r8
            r0.J$0 = r9
            r0.label = r4
            java.lang.Object r11 = r11.o0(r9, r0)
            if (r11 != r1) goto L54
            goto L74
        L54:
            r2 = r8
        L55:
            T.o r11 = (T.o) r11
            long r4 = r11.f4802a
        L59:
            r6 = r4
            r4 = r9
            r9 = r6
            goto L61
        L5d:
            long r4 = T.o.f4801b
            r2 = r8
            goto L59
        L61:
            androidx.compose.ui.input.nestedscroll.a r11 = r2.f11371n
            long r4 = T.o.d(r4, r9)
            r2 = 0
            r0.L$0 = r2
            r0.J$0 = r9
            r0.label = r3
            java.lang.Object r11 = r11.o0(r4, r0)
            if (r11 != r1) goto L75
        L74:
            return r1
        L75:
            T.o r11 = (T.o) r11
            long r0 = r11.f4802a
            long r9 = T.o.e(r9, r0)
            T.o r11 = new T.o
            r11.<init>(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.d.o0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
