package androidx.compose.ui.node;

import androidx.compose.ui.layout.AbstractC0744a;
import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.C0753j;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.node.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0769a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.layout.V f11698a;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0770b f11704h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11699b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f11705i = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC0769a(InterfaceC0770b interfaceC0770b) {
        this.f11698a = (androidx.compose.ui.layout.V) interfaceC0770b;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.ui.layout.V, androidx.compose.ui.node.b] */
    public static final void a(AbstractC0769a abstractC0769a, AbstractC0744a abstractC0744a, int i3, Y y6) {
        HashMap map = abstractC0769a.f11705i;
        float f10 = i3;
        long jB = p000a.a.b(f10, f10);
        while (true) {
            jB = abstractC0769a.b(y6, jB);
            y6 = y6.k;
            kotlin.jvm.internal.h.d(y6);
            if (y6.equals(abstractC0769a.f11698a.x())) {
                break;
            } else if (abstractC0769a.c(y6).containsKey(abstractC0744a)) {
                float fD = abstractC0769a.d(y6, abstractC0744a);
                jB = p000a.a.b(fD, fD);
            }
        }
        int iX = abstractC0744a instanceof C0753j ? p078fc.b.X(F.c.e(jB)) : p078fc.b.X(F.c.d(jB));
        if (map.containsKey(abstractC0744a)) {
            int iIntValue = ((Number) kotlin.collections.E.K(abstractC0744a, map)).intValue();
            C0753j c0753j = AbstractC0745b.f11493a;
            iX = ((Number) abstractC0744a.f11492a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iX))).intValue();
        }
        map.put(abstractC0744a, Integer.valueOf(iX));
    }

    public abstract long b(Y y6, long j);

    public abstract Map c(Y y6);

    public abstract int d(Y y6, AbstractC0744a abstractC0744a);

    public final boolean e() {
        return this.c || this.f11701e || this.f11702f || this.f11703g;
    }

    public final boolean f() {
        i();
        return this.f11704h != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.layout.V, androidx.compose.ui.node.b] */
    public final void g() {
        this.f11699b = true;
        ?? r3 = this.f11698a;
        InterfaceC0770b interfaceC0770bI = r3.i();
        if (interfaceC0770bI == null) {
            return;
        }
        if (this.c) {
            interfaceC0770bI.N();
        } else if (this.f11701e || this.f11700d) {
            interfaceC0770bI.requestLayout();
        }
        if (this.f11702f) {
            r3.N();
        }
        if (this.f11703g) {
            r3.requestLayout();
        }
        interfaceC0770bI.a().g();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.layout.V, androidx.compose.ui.node.b] */
    public final void h() {
        HashMap map = this.f11705i;
        map.clear();
        Function1 function1 = new Function1() { // from class: androidx.compose.ui.node.AlignmentLines$recalculate$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InterfaceC0770b) obj);
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Type inference failed for: r0v8, types: [androidx.compose.ui.layout.V, androidx.compose.ui.node.b] */
            public final void invoke(InterfaceC0770b interfaceC0770b) {
                if (interfaceC0770b.s()) {
                    if (interfaceC0770b.a().f11699b) {
                        interfaceC0770b.r();
                    }
                    HashMap map2 = interfaceC0770b.a().f11705i;
                    AbstractC0769a abstractC0769a = this.this$0;
                    for (Map.Entry entry : map2.entrySet()) {
                        AbstractC0769a.a(abstractC0769a, (AbstractC0744a) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC0770b.x());
                    }
                    Y y6 = interfaceC0770b.x().k;
                    kotlin.jvm.internal.h.d(y6);
                    while (!y6.equals(this.this$0.f11698a.x())) {
                        Set<AbstractC0744a> setKeySet = this.this$0.c(y6).keySet();
                        AbstractC0769a abstractC0769a2 = this.this$0;
                        for (AbstractC0744a abstractC0744a : setKeySet) {
                            AbstractC0769a.a(abstractC0769a2, abstractC0744a, abstractC0769a2.d(y6, abstractC0744a), y6);
                        }
                        y6 = y6.k;
                        kotlin.jvm.internal.h.d(y6);
                    }
                }
            }
        };
        ?? r3 = this.f11698a;
        r3.J(function1);
        map.putAll(c(r3.x()));
        this.f11699b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.ui.layout.V, androidx.compose.ui.node.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.node.b] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void i() {
        InterfaceC0770b interfaceC0770b;
        AbstractC0769a abstractC0769aA;
        AbstractC0769a abstractC0769aA2;
        boolean zE = e();
        ?? r3 = this.f11698a;
        ?? r5 = r3;
        if (!zE) {
            InterfaceC0770b interfaceC0770bI = r3.i();
            if (interfaceC0770bI == null) {
                return;
            }
            interfaceC0770b = interfaceC0770bI.a().f11704h;
            if (interfaceC0770b == null || !interfaceC0770b.a().e()) {
                r5 = interfaceC0770b;
                InterfaceC0770b interfaceC0770b2 = this.f11704h;
                if (interfaceC0770b2 == null || interfaceC0770b2.a().e()) {
                    return;
                }
                InterfaceC0770b interfaceC0770bI2 = interfaceC0770b2.i();
                if (interfaceC0770bI2 != null && (abstractC0769aA2 = interfaceC0770bI2.a()) != null) {
                    abstractC0769aA2.i();
                }
                InterfaceC0770b interfaceC0770bI3 = interfaceC0770b2.i();
                r5 = (interfaceC0770bI3 == null || (abstractC0769aA = interfaceC0770bI3.a()) == null) ? 0 : abstractC0769aA.f11704h;
            }
        }
        r5 = interfaceC0770b;
        this.f11704h = r5;
    }
}
