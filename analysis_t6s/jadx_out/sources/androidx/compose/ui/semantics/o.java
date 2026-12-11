package androidx.compose.ui.semantics;

import androidx.compose.ui.node.l0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends androidx.compose.ui.o implements l0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Lambda f12129n;

    /* JADX WARN: Multi-variable type inference failed */
    public o(Function1 function1) {
        this.f12129n = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.ui.node.l0
    public final void w0(v vVar) {
        this.f12129n.invoke(vVar);
    }
}
