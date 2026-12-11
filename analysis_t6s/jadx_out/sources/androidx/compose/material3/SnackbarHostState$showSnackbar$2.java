package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "androidx.compose.material3.SnackbarHostState", f = "SnackbarHost.kt", l = {470, 473}, m = "showSnackbar")
final class SnackbarHostState$showSnackbar$2 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ X2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarHostState$showSnackbar$2(X2 x8, Continuation<? super SnackbarHostState$showSnackbar$2> continuation) {
        super(continuation);
        this.this$0 = x8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SnackbarHostState$showSnackbar$2 snackbarHostState$showSnackbar$2;
        kotlinx.coroutines.sync.d dVar;
        X2 x8;
        kotlinx.coroutines.sync.a aVar;
        X2 x10;
        Throwable th;
        X2 x11;
        kotlinx.coroutines.sync.a aVar2;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        X2 x12 = this.this$0;
        x12.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            snackbarHostState$showSnackbar$2 = this;
        } else {
            snackbarHostState$showSnackbar$2 = new SnackbarHostState$showSnackbar$2(x12, this);
        }
        Object obj2 = snackbarHostState$showSnackbar$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = snackbarHostState$showSnackbar$2.label;
        try {
            try {
                if (i10 == 0) {
                    kotlin.f.b(obj2);
                    dVar = x12.f10065a;
                    snackbarHostState$showSnackbar$2.L$0 = x12;
                    snackbarHostState$showSnackbar$2.L$1 = null;
                    snackbarHostState$showSnackbar$2.L$2 = dVar;
                    snackbarHostState$showSnackbar$2.label = 1;
                    if (dVar.c(snackbarHostState$showSnackbar$2) != coroutineSingletons) {
                    }
                    aVar = dVar;
                    x8 = x12;
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) snackbarHostState$showSnackbar$2.L$2;
                    if (snackbarHostState$showSnackbar$2.L$1 != null) {
                        throw new ClassCastException();
                    }
                    x10 = (X2) snackbarHostState$showSnackbar$2.L$0;
                    try {
                        kotlin.f.b(obj2);
                        x11 = x10;
                        aVar2 = aVar3;
                        x11.f10066b.setValue(null);
                        ((kotlinx.coroutines.sync.d) aVar2).e(null);
                        return obj2;
                    } catch (Throwable th2) {
                        th = th2;
                        x10.f10066b.setValue(null);
                        throw th;
                    }
                }
                kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) snackbarHostState$showSnackbar$2.L$2;
                if (snackbarHostState$showSnackbar$2.L$1 != null) {
                    throw new ClassCastException();
                }
                X2 x13 = (X2) snackbarHostState$showSnackbar$2.L$0;
                kotlin.f.b(obj2);
                aVar = aVar4;
                x8 = x13;
                aVar = dVar;
                x8 = x12;
                snackbarHostState$showSnackbar$2.L$0 = x8;
                snackbarHostState$showSnackbar$2.L$1 = null;
                snackbarHostState$showSnackbar$2.L$2 = aVar;
                snackbarHostState$showSnackbar$2.L$3 = snackbarHostState$showSnackbar$2;
                snackbarHostState$showSnackbar$2.label = 2;
                C2122k c2122k = new C2122k(1, J.c.J(snackbarHostState$showSnackbar$2));
                c2122k.r();
                x8.f10066b.setValue(new W2(c2122k));
                Object objQ = c2122k.q();
                if (objQ != coroutineSingletons) {
                    x11 = x8;
                    aVar2 = aVar;
                    obj2 = objQ;
                    x11.f10066b.setValue(null);
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    return obj2;
                }
                aVar = dVar;
                x8 = x12;
                return coroutineSingletons;
            } catch (Throwable th3) {
                x10 = x8;
                th = th3;
                x10.f10066b.setValue(null);
                throw th;
            }
        } catch (Throwable th4) {
            ((kotlinx.coroutines.sync.d) x12).e(null);
            throw th4;
        }
    }
}
