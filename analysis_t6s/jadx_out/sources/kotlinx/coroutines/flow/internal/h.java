package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.B;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f35232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f35233b;
    public final /* synthetic */ i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f35234d;

    public h(Ref$ObjectRef ref$ObjectRef, B b10, i iVar, InterfaceC2084j interfaceC2084j) {
        this.f35232a = ref$ObjectRef;
        this.f35233b = b10;
        this.c = iVar;
        this.f35234d = interfaceC2084j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, kotlinx.coroutines.x0] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
        h hVar;
        if (continuation instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) continuation;
            int i3 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
            }
        } else {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
        }
        Object obj2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) this.f35232a.element;
            if (interfaceC2117g0 != null) {
                interfaceC2117g0.a(new ChildCancelledException());
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = obj;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$2 = interfaceC2117g0;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                if (interfaceC2117g0.l(channelFlowTransformLatest$flowCollect$3$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            hVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
            hVar = (h) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
            kotlin.f.b(obj2);
        }
        hVar.f35232a.element = D.A(hVar.f35233b, null, CoroutineStart.UNDISPATCHED, new ChannelFlowTransformLatest$flowCollect$3$1$2(hVar.c, hVar.f35234d, obj, null), 1);
        return kotlin.m.f33901a;
    }
}
