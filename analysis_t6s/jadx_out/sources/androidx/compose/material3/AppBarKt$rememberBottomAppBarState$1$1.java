package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/B;", "invoke", "()Landroidx/compose/material3/B;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt$rememberBottomAppBarState$1$1 extends Lambda implements p051dc.a {
    final /* synthetic */ float $initialContentOffset;
    final /* synthetic */ float $initialHeightOffset;
    final /* synthetic */ float $initialHeightOffsetLimit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$rememberBottomAppBarState$1$1(float f10, float f11, float f12) {
        super(0);
        this.$initialHeightOffsetLimit = f10;
        this.$initialHeightOffset = f11;
        this.$initialContentOffset = f12;
    }

    @Override // p051dc.a
    public final B invoke() {
        float f10 = this.$initialHeightOffsetLimit;
        float f11 = this.$initialHeightOffset;
        float f12 = this.$initialContentOffset;
        float f13 = AbstractC0625s.f10476a;
        return new C(f10, f11, f12);
    }
}
