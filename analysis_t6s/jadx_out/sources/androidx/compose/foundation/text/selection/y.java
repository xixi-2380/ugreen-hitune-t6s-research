package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.C0373a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0373a f9487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.B f9488b;

    public y(C0373a c0373a, kotlinx.coroutines.B b10) {
        this.f9487a = c0373a;
        this.f9488b = b10;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        long j = ((F.c) obj).f1553a;
        C0373a c0373a = this.f9487a;
        boolean zY = p000a.a.Y(((F.c) c0373a.d()).f1553a);
        kotlin.m mVar = kotlin.m.f33901a;
        if (zY && p000a.a.Y(j) && F.c.e(((F.c) c0373a.d()).f1553a) != F.c.e(j)) {
            kotlinx.coroutines.D.A(this.f9488b, null, null, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$2$1(c0373a, j, null), 3);
            return mVar;
        }
        Object objE = c0373a.e(new F.c(j), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : mVar;
    }
}
