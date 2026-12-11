package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.C0382j;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.b0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0382j f9489a = new C0382j(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f9490b;
    public static final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.O f9491d;

    static {
        SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1 selectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m138invokek4lQ0M(((F.c) obj).f1553a);
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final C0382j m138invokek4lQ0M(long j) {
                return p000a.a.Y(j) ? new C0382j(F.c.d(j), F.c.e(j)) : z.f9489a;
            }
        };
        SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2 selectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2
            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new F.c(m139invoketuRUvjQ((C0382j) obj));
            }

            /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
            public final long m139invoketuRUvjQ(C0382j c0382j) {
                return p000a.a.b(c0382j.f8253a, c0382j.f8254b);
            }
        };
        a0 a0Var = b0.f8220a;
        f9490b = new a0(selectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1, selectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2);
        long jB = p000a.a.b(0.01f, 0.01f);
        c = jB;
        f9491d = new androidx.compose.animation.core.O(new F.c(jB), 3);
    }
}
