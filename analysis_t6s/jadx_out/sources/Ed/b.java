package Ed;

import Cd.e;
import Cd.i;
import Cd.j;
import Cd.k;
import Qd.h;
import Qd.x;
import java.util.Hashtable;
import java.util.Vector;
import p130jd.C1922q;
import p274wd.f;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f1424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f1425b;
    public static final Hashtable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Hashtable f1426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Vector f1427e;

    static {
        a aVar = new a(3);
        a aVar2 = new a(14);
        a aVar3 = new a(18);
        a aVar4 = new a(19);
        a aVar5 = new a(20);
        a aVar6 = new a(21);
        a aVar7 = new a(22);
        a aVar8 = new a(23);
        a aVar9 = new a(24);
        e eVar = new e(23);
        e eVar2 = new e(24);
        e eVar3 = new e(25);
        e eVar4 = new e(26);
        e eVar5 = new e(27);
        e eVar6 = new e(28);
        e eVar7 = new e(29);
        a aVar10 = new a(0);
        a aVar11 = new a(1);
        a aVar12 = new a(2);
        a aVar13 = new a(4);
        a aVar14 = new a(5);
        a aVar15 = new a(6);
        a aVar16 = new a(7);
        a aVar17 = new a(8);
        a aVar18 = new a(9);
        a aVar19 = new a(10);
        a aVar20 = new a(11);
        a aVar21 = new a(12);
        a aVar22 = new a(13);
        a aVar23 = new a(15);
        a aVar24 = new a(16);
        a aVar25 = new a(17);
        f1424a = new Hashtable();
        f1425b = new Hashtable();
        c = new Hashtable();
        f1426d = new Hashtable();
        f1427e = new Vector();
        c("curve25519", p166md.a.f35961a, aVar);
        c("secp128r1", f.f38297t, aVar2);
        c("secp160k1", f.f38288i, aVar3);
        c("secp160r1", f.f38287h, aVar4);
        c("secp160r2", f.f38299v, aVar5);
        c("secp192k1", f.w, aVar6);
        C1922q c1922q = f.f38279F;
        c("secp192r1", c1922q, aVar7);
        c("secp224k1", f.x, aVar8);
        C1922q c1922q2 = f.f38300y;
        c("secp224r1", c1922q2, aVar9);
        c("secp256k1", f.j, eVar);
        C1922q c1922q3 = f.f38280G;
        c("secp256r1", c1922q3, eVar2);
        C1922q c1922q4 = f.f38301z;
        c("secp384r1", c1922q4, eVar3);
        C1922q c1922q5 = f.f38274A;
        c("secp521r1", c1922q5, eVar4);
        c("sect113r1", f.f38283d, eVar5);
        c("sect113r2", f.f38284e, eVar6);
        c("sect131r1", f.f38291n, eVar7);
        c("sect131r2", f.f38292o, aVar10);
        C1922q c1922q6 = f.f38281a;
        c("sect163k1", c1922q6, aVar11);
        c("sect163r1", f.f38282b, aVar12);
        C1922q c1922q7 = f.k;
        c("sect163r2", c1922q7, aVar13);
        c("sect193r1", f.f38293p, aVar14);
        c("sect193r2", f.f38294q, aVar15);
        C1922q c1922q8 = f.f38295r;
        c("sect233k1", c1922q8, aVar16);
        C1922q c1922q9 = f.f38296s;
        c("sect233r1", c1922q9, aVar17);
        c("sect239k1", f.c, aVar18);
        C1922q c1922q10 = f.f38289l;
        c("sect283k1", c1922q10, aVar19);
        C1922q c1922q11 = f.f38290m;
        c("sect283r1", c1922q11, aVar20);
        C1922q c1922q12 = f.f38275B;
        c("sect409k1", c1922q12, aVar21);
        C1922q c1922q13 = f.f38276C;
        c("sect409r1", c1922q13, aVar22);
        C1922q c1922q14 = f.f38277D;
        c("sect571k1", c1922q14, aVar23);
        C1922q c1922q15 = f.f38278E;
        c("sect571r1", c1922q15, aVar24);
        c("sm2p256v1", p202pd.b.f37323a, aVar25);
        b("B-163", c1922q7);
        b("B-233", c1922q9);
        b("B-283", c1922q11);
        b("B-409", c1922q13);
        b("B-571", c1922q15);
        b("K-163", c1922q6);
        b("K-233", c1922q8);
        b("K-283", c1922q10);
        b("K-409", c1922q12);
        b("K-571", c1922q14);
        b("P-192", c1922q);
        b("P-224", c1922q2);
        b("P-256", c1922q3);
        b("P-384", c1922q4);
        b("P-521", c1922q5);
    }

    public static k a(h hVar, String str) {
        k kVar = new k(hVar, se.b.c(str));
        x.d(kVar.h());
        return kVar;
    }

    public static void b(String str, C1922q c1922q) {
        Object obj = c.get(c1922q);
        if (obj == null) {
            throw new IllegalStateException();
        }
        String strC = org.bouncycastle.util.h.c(str);
        f1425b.put(strC, c1922q);
        f1424a.put(strC, obj);
    }

    public static void c(String str, C1922q c1922q, j jVar) {
        f1427e.addElement(str);
        f1426d.put(c1922q, str);
        c.put(c1922q, jVar);
        String strC = org.bouncycastle.util.h.c(str);
        f1425b.put(strC, c1922q);
        f1424a.put(strC, jVar);
    }

    public static i d(String str) {
        j jVar = (j) f1424a.get(org.bouncycastle.util.h.c(str));
        if (jVar == null) {
            return null;
        }
        return jVar.b();
    }
}
