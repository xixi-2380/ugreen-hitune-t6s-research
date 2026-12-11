package p284xd;

import Cd.j;
import Cd.k;
import Qd.g;
import Qd.x;
import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.util.h;
import p130jd.C1922q;
import p274wd.d;
import se.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f38483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f38484b;
    public static final Hashtable c;

    static {
        d dVar = new d(6);
        d dVar2 = new d(7);
        d dVar3 = new d(8);
        d dVar4 = new d(9);
        d dVar5 = new d(10);
        d dVar6 = new d(11);
        d dVar7 = new d(12);
        d dVar8 = new d(13);
        d dVar9 = new d(14);
        d dVar10 = new d(1);
        d dVar11 = new d(2);
        d dVar12 = new d(3);
        d dVar13 = new d(4);
        d dVar14 = new d(5);
        f38483a = new Hashtable();
        f38484b = new Hashtable();
        c = new Hashtable();
        c("brainpoolP160r1", b.f38485a, dVar);
        c("brainpoolP160t1", b.f38486b, dVar2);
        c("brainpoolP192r1", b.c, dVar3);
        c("brainpoolP192t1", b.f38487d, dVar4);
        c("brainpoolP224r1", b.f38488e, dVar5);
        c("brainpoolP224t1", b.f38489f, dVar6);
        c("brainpoolP256r1", b.f38490g, dVar7);
        c("brainpoolP256t1", b.f38491h, dVar8);
        c("brainpoolP320r1", b.f38492i, dVar9);
        c("brainpoolP320t1", b.j, dVar10);
        c("brainpoolP384r1", b.k, dVar11);
        c("brainpoolP384t1", b.f38493l, dVar12);
        c("brainpoolP512r1", b.f38494m, dVar13);
        c("brainpoolP512t1", b.f38495n, dVar14);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, b.c(str));
    }

    public static k b(g gVar, String str) {
        k kVar = new k(gVar, b.c(str));
        x.d(kVar.h());
        return kVar;
    }

    public static void c(String str, C1922q c1922q, j jVar) {
        f38483a.put(h.c(str), c1922q);
        c.put(c1922q, str);
        f38484b.put(c1922q, jVar);
    }
}
