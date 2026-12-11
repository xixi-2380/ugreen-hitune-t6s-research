package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlinx.coroutines.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC2117g0 extends kotlin.coroutines.f {
    N C(Function1 function1);

    void a(CancellationException cancellationException);

    kotlin.sequences.j getChildren();

    InterfaceC2117g0 getParent();

    boolean isActive();

    boolean isCancelled();

    Object l(ContinuationImpl continuationImpl);

    N m(boolean z10, boolean z11, Function1 function1);

    CancellationException n();

    InterfaceC2125n r(p0 p0Var);

    boolean start();
}
