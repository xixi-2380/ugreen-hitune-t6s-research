package androidx.compose.material3;

import androidx.compose.animation.core.C0378f;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/f;", "", "Landroidx/compose/animation/core/i;", "Lkotlin/m;", "invoke", "(Landroidx/compose/animation/core/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt$settleAppBarBottom$2 extends Lambda implements Function1 {
    final /* synthetic */ Ref$FloatRef $lastValue;
    final /* synthetic */ Ref$FloatRef $remainingVelocity;
    final /* synthetic */ B $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$settleAppBarBottom$2(Ref$FloatRef ref$FloatRef, B b10, Ref$FloatRef ref$FloatRef2) {
        super(1);
        this.$lastValue = ref$FloatRef;
        this.$state = b10;
        this.$remainingVelocity = ref$FloatRef2;
    }

    public final void invoke(C0378f c0378f) {
        float fFloatValue = ((Number) c0378f.f8236e.getValue()).floatValue() - this.$lastValue.element;
        float fK = ((C) this.$state).c.k();
        C c = (C) this.$state;
        c.c.l(p000a.a.o(fK + fFloatValue, c.f9815a.k(), CropImageView.DEFAULT_ASPECT_RATIO));
        float fAbs = Math.abs(fK - ((C) this.$state).c.k());
        this.$lastValue.element = ((Number) c0378f.f8236e.getValue()).floatValue();
        this.$remainingVelocity.element = ((Number) ((androidx.compose.animation.core.a0) c0378f.f8233a).f8212b.invoke(c0378f.f8237f)).floatValue();
        if (Math.abs(fFloatValue - fAbs) > 0.5f) {
            c0378f.a();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C0378f) obj);
        return kotlin.m.f33901a;
    }
}
