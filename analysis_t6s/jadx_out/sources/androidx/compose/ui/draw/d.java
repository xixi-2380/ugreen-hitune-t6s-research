package androidx.compose.ui.draw;

import androidx.compose.ui.node.D;
import androidx.compose.ui.node.InterfaceC0781m;
import androidx.compose.ui.o;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends o implements InterfaceC0781m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f11048n;

    @Override // androidx.compose.ui.node.InterfaceC0781m
    public final void k(D d10) {
        this.f11048n.invoke(d10);
        d10.a();
    }
}
