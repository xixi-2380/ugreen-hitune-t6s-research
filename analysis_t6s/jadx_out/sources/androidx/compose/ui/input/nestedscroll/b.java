package androidx.compose.ui.input.nestedscroll;

import T.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f11369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Lambda f11370b = new p051dc.a() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$calculateNestedScrollScope$1
        {
            super(0);
        }

        @Override // p051dc.a
        public final B invoke() {
            return this.this$0.c;
        }
    };
    public B c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, long j2, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$1;
        long j3;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPostFling$1) {
            nestedScrollDispatcher$dispatchPostFling$1 = (NestedScrollDispatcher$dispatchPostFling$1) continuationImpl;
            int i3 = nestedScrollDispatcher$dispatchPostFling$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPostFling$1.label = i3 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
        }
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$2 = nestedScrollDispatcher$dispatchPostFling$1;
        Object objI = nestedScrollDispatcher$dispatchPostFling$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = nestedScrollDispatcher$dispatchPostFling$2.label;
        if (i10 == 0) {
            f.b(objI);
            d dVarD = d();
            if (dVarD != null) {
                nestedScrollDispatcher$dispatchPostFling$2.label = 1;
                objI = dVarD.i(j, j2, nestedScrollDispatcher$dispatchPostFling$2);
                if (objI == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                j3 = o.f4801b;
            }
            return new o(j3);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(objI);
        j3 = ((o) objI).f4802a;
        return new o(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPreFling$1 nestedScrollDispatcher$dispatchPreFling$1;
        long j2;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPreFling$1) {
            nestedScrollDispatcher$dispatchPreFling$1 = (NestedScrollDispatcher$dispatchPreFling$1) continuationImpl;
            int i3 = nestedScrollDispatcher$dispatchPreFling$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPreFling$1.label = i3 - Integer.MIN_VALUE;
            } else {
                nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
        }
        Object objO0 = nestedScrollDispatcher$dispatchPreFling$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = nestedScrollDispatcher$dispatchPreFling$1.label;
        if (i10 == 0) {
            f.b(objO0);
            d dVarD = d();
            if (dVarD != null) {
                nestedScrollDispatcher$dispatchPreFling$1.label = 1;
                objO0 = dVarD.o0(j, nestedScrollDispatcher$dispatchPreFling$1);
                if (objO0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                j2 = o.f4801b;
            }
            return new o(j2);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(objO0);
        j2 = ((o) objO0).f4802a;
        return new o(j2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [dc.a, kotlin.jvm.internal.Lambda] */
    public final B c() {
        B b10 = (B) this.f11370b.invoke();
        if (b10 != null) {
            return b10;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final d d() {
        d dVar = this.f11369a;
        if (dVar != null) {
            return (d) dVar.a(e.f11374a);
        }
        return null;
    }
}
