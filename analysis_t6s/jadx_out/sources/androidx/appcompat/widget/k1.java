package androidx.appcompat.widget;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7886b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7887d;

    public static Object[] d(List list) {
        int size = list.size();
        if (size == 0) {
            org.joda.time.format.A a2 = org.joda.time.format.A.f36786b;
            return new Object[]{a2, a2};
        }
        if (size == 1) {
            return new Object[]{list.get(0), list.get(1)};
        }
        org.joda.time.format.y yVar = new org.joda.time.format.y(list);
        return new Object[]{yVar, yVar};
    }

    public static org.joda.time.format.x f(List list, boolean z10, boolean z11) {
        if (z10 && z11) {
            throw new IllegalStateException("Builder has created neither a printer nor a parser");
        }
        int size = list.size();
        if (size >= 2 && (list.get(0) instanceof org.joda.time.format.C)) {
            org.joda.time.format.C c = (org.joda.time.format.C) list.get(0);
            if (c.f36792f == null && c.f36790d == null) {
                org.joda.time.format.x xVarF = f(list.subList(2, size), z10, z11);
                org.joda.time.format.F f10 = xVarF.f36892a;
                org.joda.time.format.E e10 = xVarF.f36893b;
                c.f36790d = f10;
                c.f36792f = e10;
                return new org.joda.time.format.x(c, c);
            }
        }
        Object[] objArrD = d(list);
        if (z10) {
            return new org.joda.time.format.x(null, (org.joda.time.format.E) objArrD[1]);
        }
        return z11 ? new org.joda.time.format.x((org.joda.time.format.F) objArrD[0], null) : new org.joda.time.format.x((org.joda.time.format.F) objArrD[0], (org.joda.time.format.E) objArrD[1]);
    }

    public void a(org.joda.time.format.F f10, org.joda.time.format.E e10) {
        ((ArrayList) this.c).add(f10);
        ((ArrayList) this.c).add(e10);
        this.f7885a = this.f7885a;
        this.f7886b = this.f7886b;
    }

    public void b(int i3) {
        org.joda.time.format.z zVar = new org.joda.time.format.z(i3, (org.joda.time.format.z[]) this.f7887d);
        a(zVar, zVar);
        ((org.joda.time.format.z[]) this.f7887d)[i3] = zVar;
    }

    public void c(String str) {
        Object objK;
        Object objK2;
        org.joda.time.format.D d10 = new org.joda.time.format.D(str);
        if (((ArrayList) this.c).size() > 0) {
            objK = AbstractC1141j.k(2, (ArrayList) this.c);
            objK2 = AbstractC1141j.k(1, (ArrayList) this.c);
        } else {
            objK = null;
            objK2 = null;
        }
        if (objK == null || objK2 == null || objK != objK2 || !(objK instanceof org.joda.time.format.z)) {
            throw new IllegalStateException("No field to apply suffix to");
        }
        org.joda.time.format.z zVar = new org.joda.time.format.z((org.joda.time.format.z) objK, d10);
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.set(arrayList.size() - 2, zVar);
        ArrayList arrayList2 = (ArrayList) this.c;
        arrayList2.set(arrayList2.size() - 1, zVar);
        ((org.joda.time.format.z[]) this.f7887d)[zVar.f36898d] = zVar;
    }

    public void e() {
        androidx.activity.F onBackPressedDispatcher;
        com.swmansion.rnscreens.H h10 = (com.swmansion.rnscreens.H) this.c;
        if (this.f7885a || !this.f7886b) {
            return;
        }
        androidx.fragment.app.M activity = h10.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.a(h10, (androidx.activity.G) this.f7887d);
        }
        this.f7885a = true;
    }
}
