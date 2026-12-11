package androidx.compose.animation;

import androidx.compose.animation.core.C0384l;
import androidx.compose.animation.core.Z;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.b0;
import androidx.compose.ui.graphics.C0737u;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f8295a = new Function1() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1
        @Override // kotlin.jvm.functions.Function1
        public final Z invoke(final androidx.compose.ui.graphics.colorspace.c cVar) {
            AnonymousClass1 anonymousClass1 = new Function1() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.1
                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj) {
                    return m16invoke8_81llA(((C0737u) obj).f11265a);
                }

                /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
                public final C0384l m16invoke8_81llA(long j) {
                    long jA = C0737u.a(j, androidx.compose.ui.graphics.colorspace.d.f11188t);
                    return new C0384l(C0737u.d(jA), C0737u.h(jA), C0737u.g(jA), C0737u.e(jA));
                }
            };
            Function1 function1 = new Function1() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj) {
                    return new C0737u(m17invokevNxB06k((C0384l) obj));
                }

                /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
                public final long m17invokevNxB06k(C0384l c0384l) {
                    return C0737u.a(androidx.compose.ui.graphics.C.b(p000a.a.o(c0384l.f8258b, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), p000a.a.o(c0384l.c, -0.5f, 0.5f), p000a.a.o(c0384l.f8259d, -0.5f, 0.5f), p000a.a.o(c0384l.f8257a, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), androidx.compose.ui.graphics.colorspace.d.f11188t), cVar);
                }
            };
            a0 a0Var = b0.f8220a;
            return new a0(anonymousClass1, function1);
        }
    };
}
