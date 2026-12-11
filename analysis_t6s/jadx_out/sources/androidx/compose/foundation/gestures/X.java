package androidx.compose.foundation.gestures;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class X implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f8474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8475b;

    public X(b0 b0Var, boolean z10) {
        this.f8474a = b0Var;
        this.f8475b = z10;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long A(int i3, long j) {
        if (i3 == 2) {
            this.f8474a.f8507g.setValue(Boolean.TRUE);
        }
        return F.c.f1550b;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long K(int i3, long j, long j2) {
        if (!this.f8475b) {
            return F.c.f1550b;
        }
        b0 b0Var = this.f8474a;
        if (b0Var.f8502a.b()) {
            return F.c.f1550b;
        }
        Z z10 = b0Var.f8502a;
        float fD = b0Var.f8503b == Orientation.Horizontal ? F.c.d(j2) : F.c.e(j2);
        if (b0Var.f8504d) {
            fD *= -1;
        }
        float fE = z10.e(fD);
        if (b0Var.f8504d) {
            fE *= -1;
        }
        return b0Var.d(fE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object i(long j, long j2, Continuation continuation) {
        ScrollableNestedScrollConnection$onPostFling$1 scrollableNestedScrollConnection$onPostFling$1;
        long jD;
        X x;
        if (continuation instanceof ScrollableNestedScrollConnection$onPostFling$1) {
            scrollableNestedScrollConnection$onPostFling$1 = (ScrollableNestedScrollConnection$onPostFling$1) continuation;
            int i3 = scrollableNestedScrollConnection$onPostFling$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollableNestedScrollConnection$onPostFling$1.label = i3 - Integer.MIN_VALUE;
            } else {
                scrollableNestedScrollConnection$onPostFling$1 = new ScrollableNestedScrollConnection$onPostFling$1(this, continuation);
            }
        } else {
            scrollableNestedScrollConnection$onPostFling$1 = new ScrollableNestedScrollConnection$onPostFling$1(this, continuation);
        }
        Object objB = scrollableNestedScrollConnection$onPostFling$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = scrollableNestedScrollConnection$onPostFling$1.label;
        if (i10 == 0) {
            kotlin.f.b(objB);
            if (this.f8475b) {
                scrollableNestedScrollConnection$onPostFling$1.L$0 = this;
                scrollableNestedScrollConnection$onPostFling$1.J$0 = j2;
                scrollableNestedScrollConnection$onPostFling$1.label = 1;
                objB = this.f8474a.b(j2, scrollableNestedScrollConnection$onPostFling$1);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                x = this;
            } else {
                jD = T.o.f4801b;
                x = this;
            }
            T.o oVar = new T.o(jD);
            x.f8474a.f8507g.setValue(Boolean.FALSE);
            return oVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j2 = scrollableNestedScrollConnection$onPostFling$1.J$0;
        x = (X) scrollableNestedScrollConnection$onPostFling$1.L$0;
        kotlin.f.b(objB);
        jD = T.o.d(j2, ((T.o) objB).f4802a);
        T.o oVar2 = new T.o(jD);
        x.f8474a.f8507g.setValue(Boolean.FALSE);
        return oVar2;
    }
}
