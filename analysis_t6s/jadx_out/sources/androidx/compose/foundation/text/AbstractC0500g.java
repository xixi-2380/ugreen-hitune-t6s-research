package androidx.compose.foundation.text;

import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.text.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0500g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.a f9238a = new androidx.compose.runtime.internal.a(671295101, new p051dc.o() { // from class: androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt$lambda-1$1
        @Override // p051dc.o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            return kotlin.m.f33901a;
        }

        public final void invoke(Function2 function2, InterfaceC0683j interfaceC0683j, int i3) {
            if ((i3 & 14) == 0) {
                i3 |= ((C0691n) interfaceC0683j).h(function2) ? 4 : 2;
            }
            if ((i3 & 91) == 18) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                if (c0691n.z()) {
                    c0691n.N();
                    return;
                }
            }
            function2.invoke(interfaceC0683j, Integer.valueOf(i3 & 14));
        }
    }, false);
}
