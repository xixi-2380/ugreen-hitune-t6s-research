package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0733p;
import androidx.compose.ui.graphics.D;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.W;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/D;", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/graphics/D;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BlurKt$blur$1 extends Lambda implements Function1 {
    final /* synthetic */ boolean $clip;
    final /* synthetic */ W $edgeTreatment;
    final /* synthetic */ float $radiusX;
    final /* synthetic */ float $radiusY;
    final /* synthetic */ int $tileMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurKt$blur$1(float f10, float f11, int i3, W w, boolean z10) {
        super(1);
        this.$radiusX = f10;
        this.$radiusY = f11;
        this.$tileMode = i3;
        this.$edgeTreatment = w;
        this.$clip = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((D) obj);
        return m.f33901a;
    }

    public final void invoke(D d10) {
        T t3 = (T) d10;
        float fB = t3.f11142o.b() * this.$radiusX;
        float fB2 = t3.f11142o.b() * this.$radiusY;
        t3.h((fB <= CropImageView.DEFAULT_ASPECT_RATIO || fB2 <= CropImageView.DEFAULT_ASPECT_RATIO) ? null : new C0733p(this.$tileMode, fB, fB2));
        W w = this.$edgeTreatment;
        if (w == null) {
            w = C.f11108a;
        }
        t3.m(w);
        t3.e(this.$clip);
    }
}
