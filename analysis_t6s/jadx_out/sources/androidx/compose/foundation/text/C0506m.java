package androidx.compose.foundation.text;

import androidx.compose.ui.layout.U;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.text.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0506m implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0506m f9249a = new C0506m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Function1 f9250b = new Function1() { // from class: androidx.compose.foundation.text.EmptyMeasurePolicy$placementBlock$1
        public final void invoke(U u3) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((U) obj);
            return kotlin.m.f33901a;
        }
    };

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        return j.S(T.a.i(j2), T.a.h(j2), kotlin.collections.E.J(), f9250b);
    }
}
