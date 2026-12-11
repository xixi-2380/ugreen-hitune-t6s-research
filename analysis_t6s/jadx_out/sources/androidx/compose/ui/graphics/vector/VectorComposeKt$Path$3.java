package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.AbstractC0734q;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class VectorComposeKt$Path$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ AbstractC0734q $fill;
    final /* synthetic */ float $fillAlpha;
    final /* synthetic */ String $name;
    final /* synthetic */ List<o> $pathData;
    final /* synthetic */ int $pathFillType;
    final /* synthetic */ AbstractC0734q $stroke;
    final /* synthetic */ float $strokeAlpha;
    final /* synthetic */ int $strokeLineCap;
    final /* synthetic */ int $strokeLineJoin;
    final /* synthetic */ float $strokeLineMiter;
    final /* synthetic */ float $strokeLineWidth;
    final /* synthetic */ float $trimPathEnd;
    final /* synthetic */ float $trimPathOffset;
    final /* synthetic */ float $trimPathStart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VectorComposeKt$Path$3(List<? extends o> list, int i3, String str, AbstractC0734q abstractC0734q, float f10, AbstractC0734q abstractC0734q2, float f11, float f12, int i10, int i11, float f13, float f14, float f15, float f16, int i12, int i13, int i14) {
        super(2);
        this.$pathData = list;
        this.$pathFillType = i3;
        this.$name = str;
        this.$fill = abstractC0734q;
        this.$fillAlpha = f10;
        this.$stroke = abstractC0734q2;
        this.$strokeAlpha = f11;
        this.$strokeLineWidth = f12;
        this.$strokeLineCap = i10;
        this.$strokeLineJoin = i11;
        this.$strokeLineMiter = f13;
        this.$trimPathStart = f14;
        this.$trimPathEnd = f15;
        this.$trimPathOffset = f16;
        this.$$changed = i12;
        this.$$changed1 = i13;
        this.$$default = i14;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        r.b(interfaceC0683j, this.$$default);
        throw null;
    }
}
