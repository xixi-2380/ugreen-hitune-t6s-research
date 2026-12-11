package androidx.compose.runtime.internal;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.InterfaceC0683j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;
import kotlin.m;
import p119ic.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/j;", "nc", "", "<anonymous parameter 1>", "Lkotlin/m;", "invoke", "(Landroidx/compose/runtime/j;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableLambdaNImpl$invoke$1 extends Lambda implements Function2 {
    final /* synthetic */ Object[] $args;
    final /* synthetic */ int $realParams;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableLambdaNImpl$invoke$1(Object[] objArr, int i3, c cVar) {
        super(2);
        this.$args = objArr;
        this.$realParams = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        Object[] objArr = this.$args;
        i indices = p000a.a.D0(0, this.$realParams);
        h.g(objArr, "<this>");
        h.g(indices, "indices");
        Object[] array = (indices.isEmpty() ? EmptyList.INSTANCE : p.a0(p.n0(objArr, indices.f31153a, indices.f31154b + 1))).toArray(new Object[0]);
        Object obj = this.$args[this.$realParams + 1];
        h.e(obj, "null cannot be cast to non-null type kotlin.Int");
        int iV = C0663c.V(((Integer) obj).intValue());
        int length = (this.$args.length - this.$realParams) - 2;
        Object[] objArr2 = new Object[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj2 = this.$args[this.$realParams + 2 + i10];
            h.e(obj2, "null cannot be cast to non-null type kotlin.Int");
            objArr2[i10] = Integer.valueOf(C0663c.V(((Integer) obj2).intValue()));
        }
        p016b2.b bVar = new p016b2.b(4);
        bVar.c(array);
        bVar.b(interfaceC0683j);
        bVar.b(Integer.valueOf(iV | 1));
        bVar.c(objArr2);
        ArrayList arrayList = bVar.f13791a;
        arrayList.toArray(new Object[arrayList.size()]);
        throw null;
    }
}
