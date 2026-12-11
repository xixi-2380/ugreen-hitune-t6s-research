package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.m;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.a f10394a = new androidx.compose.runtime.internal.a(1116780789, new o() { // from class: androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt$lambda-1$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((d) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            return m.f33901a;
        }

        public final void invoke(d dVar, InterfaceC0683j interfaceC0683j, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= ((C0691n) interfaceC0683j).f(dVar) ? 4 : 2;
            }
            if ((i3 & 19) == 18) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                if (c0691n.z()) {
                    c0691n.N();
                    return;
                }
            }
            b.f10395a.a(dVar, null, 0L, interfaceC0683j, (i3 & 14) | 3072, 6);
        }
    }, false);
}
