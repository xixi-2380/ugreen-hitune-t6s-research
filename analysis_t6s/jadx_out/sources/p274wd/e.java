package p274wd;

import Cd.j;
import Cd.k;
import Ed.a;
import Qd.h;
import Qd.x;
import java.math.BigInteger;
import java.util.Hashtable;
import p130jd.C1922q;
import se.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f38272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f38273b;
    public static final Hashtable c;

    static {
        c cVar = new c(8);
        c cVar2 = new c(19);
        c cVar3 = new c(24);
        c cVar4 = new c(25);
        c cVar5 = new c(26);
        c cVar6 = new c(27);
        c cVar7 = new c(28);
        c cVar8 = new c(29);
        d dVar = new d(0);
        a aVar = new a(28);
        a aVar2 = new a(29);
        c cVar9 = new c(0);
        c cVar10 = new c(1);
        c cVar11 = new c(2);
        c cVar12 = new c(3);
        c cVar13 = new c(4);
        c cVar14 = new c(5);
        c cVar15 = new c(6);
        c cVar16 = new c(7);
        c cVar17 = new c(9);
        c cVar18 = new c(10);
        c cVar19 = new c(11);
        c cVar20 = new c(12);
        c cVar21 = new c(13);
        c cVar22 = new c(14);
        c cVar23 = new c(15);
        c cVar24 = new c(16);
        c cVar25 = new c(17);
        c cVar26 = new c(18);
        c cVar27 = new c(20);
        c cVar28 = new c(21);
        c cVar29 = new c(22);
        c cVar30 = new c(23);
        f38272a = new Hashtable();
        f38273b = new Hashtable();
        c = new Hashtable();
        c("secp112r1", f.f38285f, cVar);
        c("secp112r2", f.f38286g, cVar2);
        c("secp128r1", f.f38297t, cVar3);
        c("secp128r2", f.f38298u, cVar4);
        c("secp160k1", f.f38288i, cVar5);
        c("secp160r1", f.f38287h, cVar6);
        c("secp160r2", f.f38299v, cVar7);
        c("secp192k1", f.w, cVar8);
        c("secp192r1", f.f38279F, dVar);
        c("secp224k1", f.x, aVar);
        c("secp224r1", f.f38300y, aVar2);
        c("secp256k1", f.j, cVar9);
        c("secp256r1", f.f38280G, cVar10);
        c("secp384r1", f.f38301z, cVar11);
        c("secp521r1", f.f38274A, cVar12);
        c("sect113r1", f.f38283d, cVar13);
        c("sect113r2", f.f38284e, cVar14);
        c("sect131r1", f.f38291n, cVar15);
        c("sect131r2", f.f38292o, cVar16);
        c("sect163k1", f.f38281a, cVar17);
        c("sect163r1", f.f38282b, cVar18);
        c("sect163r2", f.k, cVar19);
        c("sect193r1", f.f38293p, cVar20);
        c("sect193r2", f.f38294q, cVar21);
        c("sect233k1", f.f38295r, cVar22);
        c("sect233r1", f.f38296s, cVar23);
        c("sect239k1", f.c, cVar24);
        c("sect283k1", f.f38289l, cVar25);
        c("sect283r1", f.f38290m, cVar26);
        c("sect409k1", f.f38275B, cVar27);
        c("sect409r1", f.f38276C, cVar28);
        c("sect571k1", f.f38277D, cVar29);
        c("sect571r1", f.f38278E, cVar30);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, b.c(str));
    }

    public static k b(h hVar, String str) {
        k kVar = new k(hVar, b.c(str));
        x.d(kVar.h());
        return kVar;
    }

    public static void c(String str, C1922q c1922q, j jVar) {
        f38272a.put(str, c1922q);
        c.put(c1922q, str);
        f38273b.put(c1922q, jVar);
    }
}
