package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0002H\u000b¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"P1", "P2", "P3", "p1", "p2", "p3", "Lkotlin/m;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MovableContentKt$movableContentOf$4 extends Lambda implements p051dc.q {
    final /* synthetic */ V $movableContent;

    public MovableContentKt$movableContentOf$4(V v3) {
        super(5);
    }

    @Override // p051dc.q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        invoke(obj, obj2, obj3, (InterfaceC0683j) obj4, ((Number) obj5).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(Object obj, Object obj2, Object obj3, InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        if ((i3 & 6) == 0) {
            i10 = ((i3 & 8) == 0 ? ((C0691n) interfaceC0683j).f(obj) : ((C0691n) interfaceC0683j).h(obj) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= (i3 & 64) == 0 ? ((C0691n) interfaceC0683j).f(obj2) : ((C0691n) interfaceC0683j).h(obj2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= (i3 & 512) == 0 ? ((C0691n) interfaceC0683j).f(obj3) : ((C0691n) interfaceC0683j).h(obj3) ? 256 : 128;
        }
        if ((i10 & 1171) == 1170) {
            C0691n c0691n = (C0691n) interfaceC0683j;
            if (c0691n.z()) {
                c0691n.N();
                return;
            }
        }
        new Pair(new Pair(obj, obj2), obj3);
        ((C0691n) interfaceC0683j).A();
        throw null;
    }
}
