package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.InterfaceC2127p;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2079g0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f35220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.B f35221b;
    public final /* synthetic */ InterfaceC2127p c;

    public C2079g0(Ref$ObjectRef ref$ObjectRef, kotlinx.coroutines.B b10, InterfaceC2127p interfaceC2127p) {
        this.f35220a = ref$ObjectRef;
        this.f35221b = b10;
        this.c = interfaceC2127p;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlinx.coroutines.flow.E0, kotlinx.coroutines.flow.U0] */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        kotlin.m mVar;
        Ref$ObjectRef ref$ObjectRef = this.f35220a;
        E0 e10 = (E0) ref$ObjectRef.element;
        kotlin.m mVar2 = kotlin.m.f33901a;
        if (e10 != null) {
            ((U0) e10).k(obj);
            mVar = mVar2;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            ?? C9 = AbstractC2086k.c(obj);
            kotlinx.coroutines.D.s(this.f35221b.J());
            ((C2128q) this.c).Y(new G0(C9));
            ref$ObjectRef.element = C9;
        }
        return mVar2;
    }
}
