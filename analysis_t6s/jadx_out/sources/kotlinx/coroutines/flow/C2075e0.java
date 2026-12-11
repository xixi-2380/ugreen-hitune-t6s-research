package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2075e0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f35214a;

    public C2075e0(Ref$ObjectRef ref$ObjectRef) {
        this.f35214a = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ugreen.unisdk.h6magic.custom.ota.e] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.f35214a;
        T t3 = ref$ObjectRef.element;
        ?? r3 = kotlinx.coroutines.flow.internal.b.f35227b;
        if (t3 == r3) {
            ref$ObjectRef.element = obj;
            return kotlin.m.f33901a;
        }
        ref$ObjectRef.element = r3;
        throw new AbortFlowException(this);
    }
}
