package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032*\u0010\u0005\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00040\u0004H\u000b¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"R", "P1", "P2", "P3", "Lkotlin/Pair;", "it", "Lkotlin/m;", "invoke", "(Lkotlin/Pair;Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MovableContentKt$movableContentWithReceiverOf$movableContent$4 extends Lambda implements p051dc.o {
    final /* synthetic */ p051dc.r $content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovableContentKt$movableContentWithReceiverOf$movableContent$4(p051dc.r rVar) {
        super(3);
        this.$content = rVar;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Pair<? extends Pair<Object, Object>, ? extends Pair<Object, Object>>) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(Pair<? extends Pair<Object, Object>, ? extends Pair<Object, Object>> pair, InterfaceC0683j interfaceC0683j, int i3) {
        if ((i3 & 6) == 0) {
            i3 |= (i3 & 8) == 0 ? ((C0691n) interfaceC0683j).f(pair) : ((C0691n) interfaceC0683j).h(pair) ? 4 : 2;
        }
        if ((i3 & 19) == 18) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        this.$content.invoke(pair.getFirst().getFirst(), pair.getFirst().getSecond(), pair.getSecond().getFirst(), pair.getSecond().getSecond(), interfaceC0683j, 0);
    }
}
