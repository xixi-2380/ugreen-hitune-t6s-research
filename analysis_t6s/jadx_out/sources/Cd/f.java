package Cd;

import Qd.x;
import java.math.BigInteger;
import java.util.Hashtable;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f744b;
    public static final Hashtable c;

    static {
        e eVar = new e(10);
        e eVar2 = new e(15);
        e eVar3 = new e(16);
        e eVar4 = new e(17);
        e eVar5 = new e(18);
        e eVar6 = new e(19);
        e eVar7 = new e(20);
        e eVar8 = new e(21);
        e eVar9 = new e(22);
        e eVar10 = new e(0);
        e eVar11 = new e(1);
        e eVar12 = new e(2);
        e eVar13 = new e(3);
        e eVar14 = new e(4);
        e eVar15 = new e(5);
        e eVar16 = new e(6);
        e eVar17 = new e(7);
        e eVar18 = new e(8);
        e eVar19 = new e(9);
        e eVar20 = new e(11);
        e eVar21 = new e(12);
        e eVar22 = new e(13);
        e eVar23 = new e(14);
        f743a = new Hashtable();
        f744b = new Hashtable();
        c = new Hashtable();
        c("prime192v1", m.f774R0, eVar);
        c("prime192v2", m.f775S0, eVar2);
        c("prime192v3", m.f776T0, eVar3);
        c("prime239v1", m.f777U0, eVar4);
        c("prime239v2", m.f778V0, eVar5);
        c("prime239v3", m.f779W0, eVar6);
        c("prime256v1", m.f780X0, eVar7);
        c("c2pnb163v1", m.f760B0, eVar8);
        c("c2pnb163v2", m.f761C0, eVar9);
        c("c2pnb163v3", m.f762D0, eVar10);
        c("c2pnb176w1", m.f763E0, eVar11);
        c("c2tnb191v1", m.f764F0, eVar12);
        c("c2tnb191v2", m.f765G0, eVar13);
        c("c2tnb191v3", m.f766H0, eVar14);
        c("c2pnb208w1", m.f767I0, eVar15);
        c("c2tnb239v1", m.f768J0, eVar16);
        c("c2tnb239v2", m.f769K0, eVar17);
        c("c2tnb239v3", m.f770L0, eVar18);
        c("c2pnb272w1", m.f771M0, eVar19);
        c("c2pnb304w1", m.N0, eVar20);
        c("c2tnb359v1", m.O0, eVar21);
        c("c2pnb368w1", m.f772P0, eVar22);
        c("c2tnb431r1", m.f773Q0, eVar23);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, se.b.c(str));
    }

    public static k b(Qd.h hVar, String str) {
        k kVar = new k(hVar, se.b.c(str));
        x.d(kVar.h());
        return kVar;
    }

    public static void c(String str, C1922q c1922q, j jVar) {
        f743a.put(str, c1922q);
        c.put(c1922q, str);
        f744b.put(c1922q, jVar);
    }
}
