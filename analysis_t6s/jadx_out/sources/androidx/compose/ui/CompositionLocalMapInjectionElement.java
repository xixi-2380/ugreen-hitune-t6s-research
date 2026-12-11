package androidx.compose.ui;

import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.InterfaceC0712w;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.S;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/CompositionLocalMapInjectionElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/l;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompositionLocalMapInjectionElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0712w f11013a;

    public CompositionLocalMapInjectionElement(InterfaceC0688l0 interfaceC0688l0) {
        this.f11013a = interfaceC0688l0;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        l lVar = new l();
        lVar.f11452n = this.f11013a;
        return lVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        l lVar = (l) oVar;
        InterfaceC0712w interfaceC0712w = this.f11013a;
        lVar.f11452n = interfaceC0712w;
        E.z(lVar).T(interfaceC0712w);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof CompositionLocalMapInjectionElement) && kotlin.jvm.internal.h.b(((CompositionLocalMapInjectionElement) obj).f11013a, this.f11013a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11013a.hashCode();
    }
}
