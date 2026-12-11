package androidx.compose.foundation.interaction;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0 f8573a = AbstractC2086k.b(0, 16, BufferOverflow.DROP_OLDEST, 1);

    @Override // androidx.compose.foundation.interaction.l
    public final InterfaceC2082i a() {
        return this.f8573a;
    }

    public final Object b(k kVar, Continuation continuation) throws Throwable {
        Object objEmit = this.f8573a.emit(kVar, continuation);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : kotlin.m.f33901a;
    }

    public final boolean c(k kVar) {
        return this.f8573a.a(kVar);
    }
}
