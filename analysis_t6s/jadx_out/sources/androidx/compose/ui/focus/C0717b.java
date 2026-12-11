package androidx.compose.ui.focus;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.focus.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0717b extends androidx.compose.ui.o implements d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f11067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public t f11068o;

    @Override // androidx.compose.ui.focus.d
    public final void H(FocusStateImpl focusStateImpl) {
        if (kotlin.jvm.internal.h.b(this.f11068o, focusStateImpl)) {
            return;
        }
        this.f11068o = focusStateImpl;
        this.f11067n.invoke(focusStateImpl);
    }
}
