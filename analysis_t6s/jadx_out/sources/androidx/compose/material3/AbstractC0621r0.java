package androidx.compose.material3;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;

/* JADX INFO: renamed from: androidx.compose.material3.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0621r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.a f10433a = new androidx.compose.runtime.internal.a(818736383, new p051dc.o() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarHostKt$lambda-1$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((V2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            return kotlin.m.f33901a;
        }

        public final void invoke(V2 v3, InterfaceC0683j interfaceC0683j, int i3) {
            V2 v8;
            int i10;
            if ((i3 & 6) == 0) {
                v8 = v3;
                i10 = i3 | (((C0691n) interfaceC0683j).f(v8) ? 4 : 2);
            } else {
                v8 = v3;
                i10 = i3;
            }
            if ((i10 & 19) == 18) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                if (c0691n.z()) {
                    c0691n.N();
                    return;
                }
            }
            Y2.a(v8, null, false, null, 0L, 0L, 0L, 0L, 0L, interfaceC0683j, i10 & 14, 510);
        }
    }, false);
}
