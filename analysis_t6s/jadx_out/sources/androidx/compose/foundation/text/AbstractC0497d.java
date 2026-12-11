package androidx.compose.foundation.text;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.text.C0849e;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.text.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0497d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pair f9232a;

    static {
        EmptyList emptyList = EmptyList.INSTANCE;
        f9232a = new Pair(emptyList, emptyList);
    }

    public static final void a(final androidx.compose.ui.text.f fVar, final List list, InterfaceC0683j interfaceC0683j, final int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1794596951);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0849e c0849e = (C0849e) list.get(i10);
            p051dc.o oVar = (p051dc.o) c0849e.f12234a;
            int i11 = c0849e.f12235b;
            int i12 = c0849e.c;
            c0691n.U(-1323940314);
            int i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, C0496c.f9231a, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                d1.v(i13, c0691n, i13, function2);
            }
            d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            oVar.invoke(fVar.subSequence(i11, i12).f12237a, c0691n, 0);
            c0691n.q(false);
            c0691n.q(true);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    AbstractC0497d.a(fVar, list, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
