package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0438t implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f8558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0437s f8559b = new C0437s(this);
    public final androidx.compose.foundation.Y c = new androidx.compose.foundation.Y();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f8560d = C0663c.J(Boolean.FALSE, androidx.compose.runtime.T.f10671f);

    /* JADX WARN: Multi-variable type inference failed */
    public C0438t(Function1 function1) {
        this.f8558a = (Lambda) function1;
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean b() {
        return ((Boolean) this.f8560d.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final Object d(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objL = kotlinx.coroutines.D.l(new DefaultScrollableState$scroll$2(this, mutatePriority, function2, null), continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.foundation.gestures.Z
    public final float e(float f10) {
        return ((Number) this.f8558a.invoke(Float.valueOf(f10))).floatValue();
    }
}
