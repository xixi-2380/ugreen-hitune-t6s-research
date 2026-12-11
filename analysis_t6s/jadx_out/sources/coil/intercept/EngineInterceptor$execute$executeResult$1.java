package coil.intercept;

import coil.e;
import coil.fetch.f;
import coil.fetch.l;
import coil.request.j;
import coil.request.m;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lcoil/intercept/a;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcoil/intercept/a;"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "coil.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {131}, m = "invokeSuspend")
final class EngineInterceptor$execute$executeResult$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<coil.b> $components;
    final /* synthetic */ e $eventListener;
    final /* synthetic */ Ref$ObjectRef<f> $fetchResult;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ Ref$ObjectRef<m> $options;
    final /* synthetic */ j $request;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$executeResult$1(b bVar, Ref$ObjectRef<f> ref$ObjectRef, Ref$ObjectRef<coil.b> ref$ObjectRef2, j jVar, Object obj, Ref$ObjectRef<m> ref$ObjectRef3, e eVar, Continuation<? super EngineInterceptor$execute$executeResult$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$fetchResult = ref$ObjectRef;
        this.$components = ref$ObjectRef2;
        this.$request = jVar;
        this.$mappedData = obj;
        this.$options = ref$ObjectRef3;
        this.$eventListener = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new EngineInterceptor$execute$executeResult$1(this.this$0, this.$fetchResult, this.$components, this.$request, this.$mappedData, this.$options, this.$eventListener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        b bVar = this.this$0;
        l lVar = (l) this.$fetchResult.element;
        coil.b bVar2 = this.$components.element;
        j jVar = this.$request;
        Object obj2 = this.$mappedData;
        m mVar = this.$options.element;
        e eVar = this.$eventListener;
        this.label = 1;
        Object objA = b.a(bVar, lVar, bVar2, jVar, obj2, mVar, eVar, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super a> continuation) {
        return ((EngineInterceptor$execute$executeResult$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
