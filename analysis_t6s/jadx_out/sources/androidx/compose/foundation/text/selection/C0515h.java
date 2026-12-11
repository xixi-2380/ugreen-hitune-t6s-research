package androidx.compose.foundation.text.selection;

import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0515h implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f9445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9446b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0521n f9449f;

    public C0515h(Map map, List list, int i3, int i10, boolean z10, C0521n c0521n) {
        this.f9445a = map;
        this.f9446b = list;
        this.c = i3;
        this.f9447d = i10;
        this.f9448e = z10;
        this.f9449f = c0521n;
        if (list.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + '.').toString());
    }

    public static void n(Map map, C0521n c0521n, C0519l c0519l, int i3, int i10) {
        C0521n c0521n2;
        if (c0521n.c) {
            c0521n2 = new C0521n(c0519l.a(i10), c0519l.a(i3), i10 > i3);
        } else {
            c0521n2 = new C0521n(c0519l.a(i3), c0519l.a(i10), i3 > i10);
        }
        if (i3 <= i10) {
            map.put(Long.valueOf(c0519l.f9454a), c0521n2);
        } else {
            throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + c0521n2).toString());
        }
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final int a() {
        return this.f9446b.size();
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final boolean b() {
        return this.f9448e;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l c() {
        return this.f9448e ? l() : k();
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l d() {
        return f() == CrossStatus.CROSSED ? k() : l();
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final int e() {
        return this.f9447d;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final CrossStatus f() {
        int i3 = this.c;
        int i10 = this.f9447d;
        if (i3 < i10) {
            return CrossStatus.NOT_CROSSED;
        }
        if (i3 > i10) {
            return CrossStatus.CROSSED;
        }
        return ((C0519l) this.f9446b.get(i3 / 2)).b();
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final void g(Function1 function1) {
        int iO = o(d().f9454a);
        int iO2 = o((f() == CrossStatus.CROSSED ? l() : k()).f9454a);
        int i3 = iO + 1;
        if (i3 >= iO2) {
            return;
        }
        while (i3 < iO2) {
            function1.invoke(this.f9446b.get(i3));
            i3++;
        }
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0521n h() {
        return this.f9449f;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final Map i(final C0521n c0521n) {
        C0520m c0520m = c0521n.f9461a;
        boolean z10 = c0521n.c;
        long j = c0520m.c;
        int i3 = c0520m.f9460b;
        C0520m c0520m2 = c0521n.f9462b;
        long j2 = c0520m2.c;
        int i10 = c0520m2.f9460b;
        if (j != j2) {
            final MapBuilder mapBuilder = new MapBuilder();
            n(mapBuilder, c0521n, d(), (z10 ? c0520m2 : c0520m).f9460b, d().f9458f.f12468a.f12460a.f12237a.length());
            g(new Function1() { // from class: androidx.compose.foundation.text.selection.MultiSelectionLayout$createSubSelections$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((C0519l) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(C0519l c0519l) {
                    C0515h c0515h = this.this$0;
                    Map<Long, C0521n> map = mapBuilder;
                    C0521n c0521n2 = c0521n;
                    int length = c0519l.f9458f.f12468a.f12460a.f12237a.length();
                    c0515h.getClass();
                    C0515h.n(map, c0521n2, c0519l, 0, length);
                }
            });
            if (!z10) {
                c0520m = c0520m2;
            }
            n(mapBuilder, c0521n, f() == CrossStatus.CROSSED ? l() : k(), 0, c0520m.f9460b);
            return mapBuilder.build();
        }
        if ((z10 && i3 >= i10) || (!z10 && i3 <= i10)) {
            return kotlin.collections.E.N(new Pair(Long.valueOf(j), c0521n));
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + c0521n).toString());
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final boolean j(u uVar) {
        if (this.f9449f != null && uVar != null && (uVar instanceof C0515h)) {
            C0515h c0515h = (C0515h) uVar;
            List list = c0515h.f9446b;
            if (this.f9448e == c0515h.f9448e && this.c == c0515h.c && this.f9447d == c0515h.f9447d) {
                List list2 = this.f9446b;
                if (list2.size() == list.size()) {
                    int size = list2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        C0519l c0519l = (C0519l) list2.get(i3);
                        C0519l c0519l2 = (C0519l) list.get(i3);
                        if (c0519l.f9454a != c0519l2.f9454a || c0519l.c != c0519l2.c || c0519l.f9456d != c0519l2.f9456d) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l k() {
        return (C0519l) this.f9446b.get(p(this.f9447d, false));
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final C0519l l() {
        return (C0519l) this.f9446b.get(p(this.c, true));
    }

    @Override // androidx.compose.foundation.text.selection.u
    public final int m() {
        return this.c;
    }

    public final int o(long j) {
        Object obj = this.f9445a.get(Long.valueOf(j));
        if (obj != null) {
            return ((Number) obj).intValue();
        }
        throw new IllegalArgumentException(androidx.compose.foundation.text.o.i(j, "Invalid selectableId: ").toString());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i3, boolean z10) {
        int i10 = AbstractC0514g.f9444a[f().ordinal()];
        boolean z11 = z10;
        if (i10 == 1) {
            z11 = 1;
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (z10) {
                z11 = 0;
            } else {
                z11 = 1;
            }
        }
        return (i3 - (!z11)) / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb2.append(this.f9448e);
        sb2.append(", startPosition=");
        boolean z10 = true;
        float f10 = 2;
        sb2.append((this.c + 1) / f10);
        sb2.append(", endPosition=");
        sb2.append((this.f9447d + 1) / f10);
        sb2.append(", crossed=");
        sb2.append(f());
        sb2.append(", infos=");
        StringBuilder sb3 = new StringBuilder("[\n\t");
        List list = this.f9446b;
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            C0519l c0519l = (C0519l) list.get(i3);
            if (z10) {
                z10 = false;
            } else {
                sb3.append(",\n\t");
            }
            StringBuilder sb4 = new StringBuilder();
            i3++;
            sb4.append(i3);
            sb4.append(" -> ");
            sb4.append(c0519l);
            sb3.append(sb4.toString());
        }
        sb3.append("\n]");
        String string = sb3.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        sb2.append(string);
        sb2.append(')');
        return sb2.toString();
    }
}
