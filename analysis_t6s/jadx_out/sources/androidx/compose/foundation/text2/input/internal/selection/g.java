package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.animation.core.C0373a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f9648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f9649b;

    public g(h hVar, B b10) {
        this.f9648a = hVar;
        this.f9649b = b10;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        long j = ((F.c) obj).f1553a;
        h hVar = this.f9648a;
        C0373a c0373a = hVar.f9655u;
        boolean zY = p000a.a.Y(((F.c) c0373a.d()).f1553a);
        m mVar = m.f33901a;
        if (zY && p000a.a.Y(j) && F.c.e(((F.c) c0373a.d()).f1553a) != F.c.e(j)) {
            D.A(this.f9649b, null, null, new TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1(hVar, j, null), 3);
            return mVar;
        }
        Object objE = c0373a.e(new F.c(j), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : mVar;
    }
}
