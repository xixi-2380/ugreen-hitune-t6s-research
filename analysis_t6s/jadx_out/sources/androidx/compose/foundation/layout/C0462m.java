package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0462m implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0462m f8737b = new C0462m(0);
    public static final C0462m c = new C0462m(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8738a;

    public /* synthetic */ C0462m(int i3) {
        this.f8738a = i3;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        switch (this.f8738a) {
            case 0:
                return j.S(T.a.k(j2), T.a.j(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1$1
                    public final void invoke(androidx.compose.ui.layout.U u3) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.layout.U) obj);
                        return kotlin.m.f33901a;
                    }
                });
            default:
                return j.S(T.a.g(j2) ? T.a.i(j2) : 0, T.a.f(j2) ? T.a.h(j2) : 0, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.SpacerMeasurePolicy$measure$1$1
                    public final void invoke(androidx.compose.ui.layout.U u3) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.layout.U) obj);
                        return kotlin.m.f33901a;
                    }
                });
        }
    }
}
