package androidx.compose.foundation.gestures;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0423d implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f8509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.B f8510b;
    public final /* synthetic */ Function2 c;

    public C0423d(Ref$ObjectRef ref$ObjectRef, kotlinx.coroutines.B b10, Function2 function2) {
        this.f8509a = ref$ObjectRef;
        this.f8510b = b10;
        this.c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, kotlinx.coroutines.x0] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        AnchoredDraggableKt$restartable$2$1$emit$1 anchoredDraggableKt$restartable$2$1$emit$1;
        C0423d c0423d;
        if (continuation instanceof AnchoredDraggableKt$restartable$2$1$emit$1) {
            anchoredDraggableKt$restartable$2$1$emit$1 = (AnchoredDraggableKt$restartable$2$1$emit$1) continuation;
            int i3 = anchoredDraggableKt$restartable$2$1$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableKt$restartable$2$1$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, continuation);
            }
        } else {
            anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, continuation);
        }
        Object obj2 = anchoredDraggableKt$restartable$2$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anchoredDraggableKt$restartable$2$1$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) this.f8509a.element;
            if (interfaceC2117g0 != null) {
                interfaceC2117g0.a(new AnchoredDragFinishedSignal());
                anchoredDraggableKt$restartable$2$1$emit$1.L$0 = this;
                anchoredDraggableKt$restartable$2$1$emit$1.L$1 = obj;
                anchoredDraggableKt$restartable$2$1$emit$1.L$2 = interfaceC2117g0;
                anchoredDraggableKt$restartable$2$1$emit$1.label = 1;
                if (interfaceC2117g0.l(anchoredDraggableKt$restartable$2$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            c0423d = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = anchoredDraggableKt$restartable$2$1$emit$1.L$1;
            c0423d = (C0423d) anchoredDraggableKt$restartable$2$1$emit$1.L$0;
            kotlin.f.b(obj2);
        }
        Ref$ObjectRef ref$ObjectRef = c0423d.f8509a;
        kotlinx.coroutines.B b10 = c0423d.f8510b;
        ref$ObjectRef.element = kotlinx.coroutines.D.A(b10, null, CoroutineStart.UNDISPATCHED, new AnchoredDraggableKt$restartable$2$1$2(c0423d.c, obj, b10, null), 1);
        return kotlin.m.f33901a;
    }
}
