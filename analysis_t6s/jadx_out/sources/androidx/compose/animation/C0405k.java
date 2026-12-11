package androidx.compose.animation;

import androidx.compose.animation.core.W;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: androidx.compose.animation.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0405k implements InterfaceC0402h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f8283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.ui.e f8284b;
    public final C0682i0 c = C0663c.J(new T.k(0), T.f10671f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f8285d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.animation.core.Q f8286e;

    public C0405k(W w, androidx.compose.ui.e eVar) {
        this.f8283a = w;
        this.f8284b = eVar;
    }

    public static final long d(C0405k c0405k, long j, long j2) {
        return ((androidx.compose.ui.i) c0405k.f8284b).a(j, j2, LayoutDirection.Ltr);
    }

    public static final long e(C0405k c0405k) {
        androidx.compose.animation.core.Q q3 = c0405k.f8286e;
        return q3 != null ? ((T.k) q3.getValue()).f4796a : ((T.k) c0405k.c.getValue()).f4796a;
    }

    @Override // androidx.compose.animation.core.T
    public final Object a() {
        return this.f8283a.c().a();
    }

    @Override // androidx.compose.animation.core.T
    public final Object b() {
        return this.f8283a.c().b();
    }
}
