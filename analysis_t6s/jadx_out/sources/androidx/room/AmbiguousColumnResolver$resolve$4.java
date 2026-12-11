package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/room/a;", "it", "Lkotlin/m;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AmbiguousColumnResolver$resolve$4 extends Lambda implements Function1 {
    final /* synthetic */ Ref$ObjectRef<C1021b> $bestSolution;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AmbiguousColumnResolver$resolve$4(Ref$ObjectRef<C1021b> ref$ObjectRef) {
        super(1);
        this.$bestSolution = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<C1020a>) obj);
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, androidx.room.b] */
    public final void invoke(List<C1020a> it) {
        kotlin.jvm.internal.h.g(it, "it");
        int i3 = C1021b.f13600d;
        int i10 = 0;
        int size = 0;
        for (C1020a c1020a : it) {
            p119ic.i iVar = c1020a.f13598a;
            size += ((iVar.f31154b - iVar.f31153a) + 1) - c1020a.f13599b.size();
        }
        Iterator<T> it2 = it.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = ((C1020a) it2.next()).f13598a.f31153a;
        while (it2.hasNext()) {
            int i12 = ((C1020a) it2.next()).f13598a.f31153a;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        Iterator<T> it3 = it.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        int i13 = ((C1020a) it3.next()).f13598a.f31154b;
        while (it3.hasNext()) {
            int i14 = ((C1020a) it3.next()).f13598a.f31154b;
            if (i13 < i14) {
                i13 = i14;
            }
        }
        Iterable iVar2 = new p119ic.i(i11, i13, 1);
        if (!(iVar2 instanceof Collection) || !((Collection) iVar2).isEmpty()) {
            Iterator it4 = iVar2.iterator();
            int i15 = 0;
            while (((p119ic.h) it4).c) {
                int iNextInt = ((kotlin.collections.C) it4).nextInt();
                Iterator<T> it5 = it.iterator();
                int i16 = 0;
                while (it5.hasNext()) {
                    if (((C1020a) it5.next()).f13598a.contains(iNextInt)) {
                        i16++;
                    }
                    if (i16 > 1) {
                        i15++;
                        if (i15 >= 0) {
                            break;
                        }
                        kotlin.collections.t.f0();
                        throw null;
                    }
                }
            }
            i10 = i15;
        }
        ?? c1021b = new C1021b(it, size, i10);
        C1021b other = this.$bestSolution.element;
        kotlin.jvm.internal.h.g(other, "other");
        int i17 = kotlin.jvm.internal.h.i(i10, other.c);
        if (i17 == 0) {
            i17 = kotlin.jvm.internal.h.i(size, other.f13602b);
        }
        if (i17 < 0) {
            this.$bestSolution.element = c1021b;
        }
    }
}
