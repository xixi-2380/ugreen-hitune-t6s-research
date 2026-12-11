package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.layout.InterfaceC0759p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G implements E {
    public static final X1.b k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9386a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f9388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f9389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p051dc.p f9390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p051dc.r f9391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p051dc.a f9392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f9393i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9387b = new ArrayList();
    public final LinkedHashMap c = new LinkedHashMap();
    public final C0682i0 j = C0663c.J(kotlin.collections.E.J(), androidx.compose.runtime.T.f10671f);

    static {
        SelectionRegistrarImpl$Companion$Saver$1 selectionRegistrarImpl$Companion$Saver$1 = new Function2() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            public final Long invoke(androidx.compose.runtime.saveable.l lVar, G g3) {
                return Long.valueOf(g3.f9388d.get());
            }
        };
        SelectionRegistrarImpl$Companion$Saver$2 selectionRegistrarImpl$Companion$Saver$2 = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).longValue());
            }

            public final G invoke(long j) {
                return new G(j);
            }
        };
        X1.b bVar = androidx.compose.runtime.saveable.k.f10893a;
        k = new X1.b(15, selectionRegistrarImpl$Companion$Saver$1, selectionRegistrarImpl$Companion$Saver$2);
    }

    public G(long j) {
        this.f9388d = new AtomicLong(j);
    }

    public final Map a() {
        return (Map) this.j.getValue();
    }

    public final boolean b(InterfaceC0759p interfaceC0759p, long j, long j2, InterfaceC0524q interfaceC0524q, boolean z10) {
        p051dc.r rVar = this.f9391g;
        if (rVar != null) {
            return ((Boolean) rVar.invoke(Boolean.valueOf(z10), interfaceC0759p, new F.c(j), new F.c(j2), Boolean.FALSE, interfaceC0524q)).booleanValue();
        }
        return true;
    }

    public final ArrayList c(final InterfaceC0759p interfaceC0759p) {
        boolean z10 = this.f9386a;
        ArrayList arrayList = this.f9387b;
        if (!z10) {
            kotlin.collections.x.k0(arrayList, new F(new Function2() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$sort$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Integer invoke(InterfaceC0518k interfaceC0518k, InterfaceC0518k interfaceC0518k2) {
                    long jE;
                    long jE2;
                    InterfaceC0759p interfaceC0759pC = ((C0516i) interfaceC0518k).c();
                    InterfaceC0759p interfaceC0759pC2 = ((C0516i) interfaceC0518k2).c();
                    if (interfaceC0759pC != null) {
                        InterfaceC0759p interfaceC0759p2 = interfaceC0759p;
                        int i3 = F.c.f1552e;
                        jE = interfaceC0759p2.e(interfaceC0759pC, F.c.f1550b);
                    } else {
                        int i10 = F.c.f1552e;
                        jE = F.c.f1550b;
                    }
                    if (interfaceC0759pC2 != null) {
                        InterfaceC0759p interfaceC0759p3 = interfaceC0759p;
                        int i11 = F.c.f1552e;
                        jE2 = interfaceC0759p3.e(interfaceC0759pC2, F.c.f1550b);
                    } else {
                        int i12 = F.c.f1552e;
                        jE2 = F.c.f1550b;
                    }
                    return Integer.valueOf(F.c.e(jE) == F.c.e(jE2) ? R5.a.l(Float.valueOf(F.c.d(jE)), Float.valueOf(F.c.d(jE2))) : R5.a.l(Float.valueOf(F.c.e(jE)), Float.valueOf(F.c.e(jE2))));
                }
            }, 0));
            this.f9386a = true;
        }
        return arrayList;
    }

    public final void d(C0516i c0516i) {
        Long lValueOf = Long.valueOf(c0516i.f9450a);
        LinkedHashMap linkedHashMap = this.c;
        if (linkedHashMap.containsKey(lValueOf)) {
            this.f9387b.remove(c0516i);
            long j = c0516i.f9450a;
            linkedHashMap.remove(Long.valueOf(j));
            Function1 function1 = this.f9393i;
            if (function1 != null) {
                function1.invoke(Long.valueOf(j));
            }
        }
    }
}
