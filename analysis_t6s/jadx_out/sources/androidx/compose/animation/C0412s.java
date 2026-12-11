package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.h0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.animation.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0412s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f8296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f8297b;
    public final C0674e0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N f8298d;

    public C0412s(B b10, D d10) {
        N n6 = new N(new Function2() { // from class: androidx.compose.animation.AnimatedContentKt$SizeTransform$1
            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m11invokeTemP2vQ(((T.k) obj).f4796a, ((T.k) obj2).f4796a);
            }

            /* JADX INFO: renamed from: invoke-TemP2vQ, reason: not valid java name */
            public final androidx.compose.animation.core.O m11invokeTemP2vQ(long j, long j2) {
                F.d dVar = h0.f8250a;
                return AbstractC0374b.w(1, new T.k(F0.a.a(1, 1)));
            }
        });
        this.f8296a = b10;
        this.f8297b = d10;
        this.c = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f8298d = n6;
    }
}
