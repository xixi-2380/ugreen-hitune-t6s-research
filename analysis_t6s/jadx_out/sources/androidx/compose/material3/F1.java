package androidx.compose.material3;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F1 implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2082i f9866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G1 f9867b;

    public F1(InterfaceC2082i interfaceC2082i, G1 g3) {
        this.f9866a = interfaceC2082i;
        this.f9867b = g3;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objC = this.f9866a.c(new E1(interfaceC2084j, this.f9867b), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
    }
}
