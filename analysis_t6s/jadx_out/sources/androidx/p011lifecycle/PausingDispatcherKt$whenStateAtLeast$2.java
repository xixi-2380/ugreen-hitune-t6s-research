package androidx.p011lifecycle;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/B;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@c(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.jvm.kt", l = {HttpStatusCodesKt.HTTP_RESET_CONTENT}, m = "invokeSuspend")
final class PausingDispatcherKt$whenStateAtLeast$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ Lifecycle$State $minState;
    final /* synthetic */ AbstractC0960s $this_whenStateAtLeast;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PausingDispatcherKt$whenStateAtLeast$2(AbstractC0960s abstractC0960s, Lifecycle$State lifecycle$State, Function2 function2, Continuation<? super PausingDispatcherKt$whenStateAtLeast$2> continuation) {
        super(2, continuation);
        this.$this_whenStateAtLeast = abstractC0960s;
        this.$minState = lifecycle$State;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, continuation);
        pausingDispatcherKt$whenStateAtLeast$2.L$0 = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0961t c0961t;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0961t = (C0961t) this.L$0;
            try {
                f.b(obj);
                c0961t.a();
                return obj;
            } catch (Throwable th) {
                th = th;
                c0961t.a();
                throw th;
            }
        }
        f.b(obj);
        InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) ((B) this.L$0).J().get(C2134x.f35418b);
        if (interfaceC2117g0 == null) {
            throw new IllegalStateException("when[State] methods should have a parent job");
        }
        Q q3 = new Q();
        C0961t c0961t2 = new C0961t(this.$this_whenStateAtLeast, this.$minState, q3.c, interfaceC2117g0);
        try {
            Function2 function2 = this.$block;
            this.L$0 = c0961t2;
            this.label = 1;
            obj = D.N(q3, function2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            c0961t = c0961t2;
            c0961t.a();
            return obj;
        } catch (Throwable th2) {
            th = th2;
            c0961t = c0961t2;
            c0961t.a();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<Object> continuation) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
