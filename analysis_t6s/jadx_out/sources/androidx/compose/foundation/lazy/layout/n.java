package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.InterfaceC0746c;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC0746c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f8950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f8951b;
    public final /* synthetic */ int c;

    public n(o oVar, Ref$ObjectRef ref$ObjectRef, int i3) {
        this.f8950a = oVar;
        this.f8951b = ref$ObjectRef;
        this.c = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.InterfaceC0746c
    public final boolean a() {
        return this.f8950a.a((j) this.f8951b.element, this.c);
    }
}
