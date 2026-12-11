package kotlinx.coroutines.flow.internal;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000e2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000f\u0010\"R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010&\u001a\u00020%8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00100\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lkotlinx/coroutines/flow/internal/SafeCollector;", "T", "Lkotlinx/coroutines/flow/j;", "Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "LWb/b;", "collector", "Lkotlin/coroutines/h;", "collectContext", "<init>", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/h;)V", "Lkotlin/coroutines/Continuation;", "Lkotlin/m;", "uCont", TmpConstant.PROPERTY_VALUE, "", "emit", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "checkContext", "(Lkotlin/coroutines/h;Lkotlin/coroutines/h;Ljava/lang/Object;)V", "Lkotlinx/coroutines/flow/internal/n;", "exception", "exceptionTransparencyViolated", "(Lkotlinx/coroutines/flow/internal/n;Ljava/lang/Object;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lkotlin/Result;", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "()V", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/j;", "Lkotlin/coroutines/h;", "", "collectContextSize", "I", "lastEmissionContext", "completion_", "Lkotlin/coroutines/Continuation;", "getCallerFrame", "()LWb/b;", "callerFrame", "getContext", "()Lkotlin/coroutines/h;", com.quick.qt.analytics.pro.j.al, "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SafeCollector<T> extends ContinuationImpl implements InterfaceC2084j {
    public final kotlin.coroutines.h collectContext;
    public final int collectContextSize;
    public final InterfaceC2084j collector;
    private Continuation<? super kotlin.m> completion_;
    private kotlin.coroutines.h lastEmissionContext;

    public SafeCollector(InterfaceC2084j interfaceC2084j, kotlin.coroutines.h hVar) {
        super(q.f35247a, EmptyCoroutineContext.INSTANCE);
        this.collector = interfaceC2084j;
        this.collectContext = hVar;
        this.collectContextSize = ((Number) hVar.fold(0, new Function2() { // from class: kotlinx.coroutines.flow.internal.SafeCollector$collectContextSize$1
            public final Integer invoke(int i3, kotlin.coroutines.f fVar) {
                return Integer.valueOf(i3 + 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (kotlin.coroutines.f) obj2);
            }
        })).intValue();
    }

    private final void checkContext(kotlin.coroutines.h currentContext, kotlin.coroutines.h previousContext, T value) {
        if (previousContext instanceof n) {
            exceptionTransparencyViolated((n) previousContext, value);
        }
        if (((Number) currentContext.fold(0, new Function2(this) { // from class: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$checkContext$result$1
            final /* synthetic */ SafeCollector<?> $this_checkContext;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.$this_checkContext = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (kotlin.coroutines.f) obj2);
            }

            public final Integer invoke(int i3, kotlin.coroutines.f fVar) {
                kotlin.coroutines.g key = fVar.getKey();
                kotlin.coroutines.f fVar2 = this.$this_checkContext.collectContext.get(key);
                if (key != C2134x.f35418b) {
                    return Integer.valueOf(fVar != fVar2 ? Integer.MIN_VALUE : i3 + 1);
                }
                InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) fVar2;
                InterfaceC2117g0 parent = (InterfaceC2117g0) fVar;
                while (true) {
                    if (parent != null) {
                        if (parent == interfaceC2117g0 || !(parent instanceof kotlinx.coroutines.internal.q)) {
                            break;
                        }
                        parent = parent.getParent();
                    } else {
                        parent = null;
                        break;
                    }
                }
                if (parent == interfaceC2117g0) {
                    if (interfaceC2117g0 != null) {
                        i3++;
                    }
                    return Integer.valueOf(i3);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + interfaceC2117g0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            }
        })).intValue() == this.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.collectContext + ",\n\t\tbut emission happened in " + currentContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    private final void exceptionTransparencyViolated(n exception, Object value) {
        throw new IllegalStateException(kotlin.text.r.i0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.f35245a + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public Object emit(T t3, Continuation<? super kotlin.m> frame) {
        try {
            Object objEmit = emit(frame, t3);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objEmit == coroutineSingletons) {
                kotlin.jvm.internal.h.g(frame, "frame");
            }
            return objEmit == coroutineSingletons ? objEmit : kotlin.m.f33901a;
        } catch (Throwable th) {
            this.lastEmissionContext = new n(th, frame.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, Wb.b
    public Wb.b getCallerFrame() {
        Continuation<? super kotlin.m> continuation = this.completion_;
        if (continuation instanceof Wb.b) {
            return (Wb.b) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.Continuation
    public kotlin.coroutines.h getContext() {
        kotlin.coroutines.h hVar = this.lastEmissionContext;
        return hVar == null ? EmptyCoroutineContext.INSTANCE : hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object invokeSuspend(Object result) {
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(result);
        if (thM711exceptionOrNullimpl != null) {
            this.lastEmissionContext = new n(thM711exceptionOrNullimpl, getContext());
        }
        Continuation<? super kotlin.m> continuation = this.completion_;
        if (continuation != null) {
            continuation.resumeWith(result);
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    private final Object emit(Continuation<? super kotlin.m> uCont, T value) {
        kotlin.coroutines.h context = uCont.getContext();
        D.o(context);
        kotlin.coroutines.h hVar = this.lastEmissionContext;
        if (hVar != context) {
            checkContext(context, hVar, value);
            this.lastEmissionContext = context;
        }
        this.completion_ = uCont;
        p051dc.o oVar = s.f35250a;
        InterfaceC2084j interfaceC2084j = this.collector;
        kotlin.jvm.internal.h.e(interfaceC2084j, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objInvoke = oVar.invoke(interfaceC2084j, value, this);
        if (!kotlin.jvm.internal.h.b(objInvoke, CoroutineSingletons.COROUTINE_SUSPENDED)) {
            this.completion_ = null;
        }
        return objInvoke;
    }
}
