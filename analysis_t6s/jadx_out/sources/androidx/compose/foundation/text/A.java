package androidx.compose.foundation.text;

import androidx.compose.animation.core.AbstractC0374b;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.B f9172a = AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.foundation.text.TextFieldCursorKt$cursorAnimationSpec$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.G) obj);
            return kotlin.m.f33901a;
        }

        public final void invoke(androidx.compose.animation.core.G g3) {
            g3.f8149a = 1000;
            Float fValueOf = Float.valueOf(1.0f);
            g3.a(0, fValueOf);
            g3.a(499, fValueOf);
            Float fValueOf2 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
            g3.a(500, fValueOf2);
            g3.a(999, fValueOf2);
        }
    }), 0, 6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9173b = 2;
}
