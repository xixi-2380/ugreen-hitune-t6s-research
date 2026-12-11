package androidx.compose.ui.window;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.a f12513a = new androidx.compose.runtime.internal.a(-1131826196, new Function2() { // from class: androidx.compose.ui.window.ComposableSingletons$AndroidPopup_androidKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
            return kotlin.m.f33901a;
        }

        public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
            if ((i3 & 11) == 2) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                if (c0691n.z()) {
                    c0691n.N();
                }
            }
        }
    }, false);
}
