package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "it", "Lkotlin/m;", "invoke", "(Ljava/lang/Object;Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MovableContentKt$movableContentWithReceiverOf$movableContent$1 extends Lambda implements p051dc.o {
    final /* synthetic */ p051dc.o $content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovableContentKt$movableContentWithReceiverOf$movableContent$1(p051dc.o oVar) {
        super(3);
        this.$content = oVar;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(Object obj, InterfaceC0683j interfaceC0683j, int i3) {
        if ((i3 & 6) == 0) {
            i3 |= (i3 & 8) == 0 ? ((C0691n) interfaceC0683j).f(obj) : ((C0691n) interfaceC0683j).h(obj) ? 4 : 2;
        }
        if ((i3 & 19) == 18) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        this.$content.invoke(obj, interfaceC0683j, Integer.valueOf(i3 & 14));
    }
}
