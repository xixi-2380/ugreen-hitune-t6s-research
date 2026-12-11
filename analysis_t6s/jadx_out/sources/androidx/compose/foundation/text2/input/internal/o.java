package androidx.compose.foundation.text2.input.internal;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.G;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.B f9614a = AbstractC0374b.t(AbstractC0374b.u(new Function1() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierKt$cursorAnimationSpec$1
        public final void invoke(G g3) {
            g3.f8149a = 1000;
            Float fValueOf = Float.valueOf(1.0f);
            g3.a(0, fValueOf);
            g3.a(499, fValueOf);
            Float fValueOf2 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
            g3.a(500, fValueOf2);
            g3.a(999, fValueOf2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((G) obj);
            return kotlin.m.f33901a;
        }
    }), 0, 6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9615b = 2;

    public static final F.d a(T.b bVar, int i3, androidx.compose.ui.text.z zVar, boolean z10, int i10) {
        F.d dVarC = zVar != null ? zVar.c(p000a.a.q(i3, new p119ic.i(0, zVar.f12468a.f12460a.f12237a.length(), 1))) : F.d.f1554e;
        float f10 = dVarC.f1555a;
        int iL = bVar.L(f9615b);
        return F.d.a(dVarC, z10 ? (i10 - f10) - iL : f10, z10 ? i10 - f10 : iL + f10, CropImageView.DEFAULT_ASPECT_RATIO, 10);
    }
}
