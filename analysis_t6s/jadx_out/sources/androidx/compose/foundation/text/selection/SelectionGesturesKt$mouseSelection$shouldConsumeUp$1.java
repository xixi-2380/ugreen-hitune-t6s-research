package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/o;", "it", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/input/pointer/o;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SelectionGesturesKt$mouseSelection$shouldConsumeUp$1 extends Lambda implements Function1 {
    final /* synthetic */ InterfaceC0513f $observer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionGesturesKt$mouseSelection$shouldConsumeUp$1(InterfaceC0513f interfaceC0513f) {
        super(1);
        this.$observer = interfaceC0513f;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((androidx.compose.ui.input.pointer.o) obj);
        return kotlin.m.f33901a;
    }

    public final void invoke(androidx.compose.ui.input.pointer.o oVar) {
        if (this.$observer.b(oVar.c)) {
            oVar.a();
        }
    }
}
