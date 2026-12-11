package androidx.compose.foundation;

import androidx.compose.ui.platform.AbstractC0827q0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.foundation.Magnifier_androidKt$magnifier-jPUL71Q$$inlined$debugInspectorInfo$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/q0;", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/platform/q0;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class Magnifier_androidKt$magnifierjPUL71Q$$inlined$debugInspectorInfo$1 extends Lambda implements Function1 {
    final /* synthetic */ boolean $clippingEnabled$inlined;
    final /* synthetic */ float $cornerRadius$inlined;
    final /* synthetic */ float $elevation$inlined;
    final /* synthetic */ Function1 $magnifierCenter$inlined;
    final /* synthetic */ long $size$inlined;
    final /* synthetic */ Function1 $sourceCenter$inlined;
    final /* synthetic */ float $zoom$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Magnifier_androidKt$magnifierjPUL71Q$$inlined$debugInspectorInfo$1(Function1 function1, Function1 function2, float f10, long j, float f11, float f12, boolean z10) {
        super(1);
        this.$sourceCenter$inlined = function1;
        this.$magnifierCenter$inlined = function2;
        this.$zoom$inlined = f10;
        this.$size$inlined = j;
        this.$cornerRadius$inlined = f11;
        this.$elevation$inlined = f12;
        this.$clippingEnabled$inlined = z10;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        invoke((AbstractC0827q0) null);
        return kotlin.m.f33901a;
    }

    public final void invoke(AbstractC0827q0 abstractC0827q0) {
        throw null;
    }
}
