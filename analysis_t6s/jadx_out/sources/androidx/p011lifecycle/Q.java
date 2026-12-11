package androidx.p011lifecycle;

import A0.a;
import N7.k;
import Zc.e;
import java.util.ArrayDeque;
import kotlin.coroutines.h;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.L;
import kotlinx.coroutines.android.d;
import kotlinx.coroutines.internal.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends AbstractC2133w {
    public final k c = new k();

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(h context, Runnable block) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(block, "block");
        k kVar = this.c;
        kVar.getClass();
        e eVar = L.f35054a;
        d dVar = m.f35302a.f35075f;
        if (dVar.e0(context) || kVar.f3774b || !kVar.f3773a) {
            dVar.c0(context, new a(18, kVar, block));
        } else {
            if (!((ArrayDeque) kVar.f3775d).offer(block)) {
                throw new IllegalStateException("cannot enqueue any more runnables");
            }
            kVar.a();
        }
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final boolean e0(h context) {
        kotlin.jvm.internal.h.g(context, "context");
        e eVar = L.f35054a;
        if (m.f35302a.f35075f.e0(context)) {
            return true;
        }
        k kVar = this.c;
        return !(kVar.f3774b || !kVar.f3773a);
    }
}
