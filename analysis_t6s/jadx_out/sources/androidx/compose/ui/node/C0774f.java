package androidx.compose.ui.node;

/* JADX INFO: renamed from: androidx.compose.ui.node.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0774f implements androidx.compose.ui.focus.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0774f f11716a = new C0774f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f11717b;

    @Override // androidx.compose.ui.focus.m
    public final void a(boolean z10) {
        f11717b = Boolean.valueOf(z10);
    }

    @Override // androidx.compose.ui.focus.m
    public final boolean b() {
        Boolean bool = f11717b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("canFocus is read before it is written");
    }
}
