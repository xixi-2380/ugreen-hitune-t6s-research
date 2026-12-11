package androidx.compose.foundation.lazy.layout;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0483f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f8942a = 2500;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f8943b = 1500;
    public static final float c = 50;

    public static final Object a(InterfaceC0484g interfaceC0484g, int i3, T.b bVar, SuspendLambda suspendLambda) {
        Object objT = interfaceC0484g.t(new LazyAnimateScrollKt$animateScrollToItem$2(i3, bVar, interfaceC0484g, 0, 100, null), suspendLambda);
        return objT == CoroutineSingletons.COROUTINE_SUSPENDED ? objT : kotlin.m.f33901a;
    }

    public static final boolean b(InterfaceC0484g interfaceC0484g, int i3) {
        return i3 <= interfaceC0484g.j() && interfaceC0484g.e() <= i3;
    }
}
