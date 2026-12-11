package p106he;

import Bd.a;
import Dd.h;
import Dd.k;
import Dd.l;
import Zd.e;
import java.util.HashMap;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.bouncycastle.crypto.d;
import p130jd.C1922q;
import p130jd.W;
import p167n.B;
import p238sd.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f30846b;
    public static final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f30847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f30848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f30849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f30850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f30851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f30852i;

    static {
        C1922q c1922q = e.f6858h;
        f30845a = new a(c1922q);
        C1922q c1922q2 = e.f6859i;
        f30846b = new a(c1922q2);
        c = new a(b.f37704f);
        f30847d = new a(b.f37703e);
        f30848e = new a(b.f37700a);
        f30849f = new a(b.c);
        f30850g = new a(b.f37705g);
        f30851h = new a(b.f37706h);
        HashMap map = new HashMap();
        f30852i = map;
        map.put(c1922q, 5);
        map.put(c1922q2, 6);
    }

    public static a a(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA_1)) {
            return new a(p248td.b.f37760a, W.f33651a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_224)) {
            return new a(b.f37702d);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_256)) {
            return new a(b.f37700a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_384)) {
            return new a(b.f37701b);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_512)) {
            return new a(b.c);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: ".concat(str));
    }

    public static d b(C1922q c1922q) {
        if (c1922q.o(b.f37700a)) {
            return new h();
        }
        if (c1922q.o(b.c)) {
            return new k();
        }
        if (c1922q.o(b.f37705g)) {
            return new l(128);
        }
        if (c1922q.o(b.f37706h)) {
            return new l();
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + c1922q);
    }

    public static String c(C1922q c1922q) {
        if (c1922q.o(p248td.b.f37760a)) {
            return MessageDigestAlgorithms.SHA_1;
        }
        if (c1922q.o(b.f37702d)) {
            return MessageDigestAlgorithms.SHA_224;
        }
        if (c1922q.o(b.f37700a)) {
            return MessageDigestAlgorithms.SHA_256;
        }
        if (c1922q.o(b.f37701b)) {
            return MessageDigestAlgorithms.SHA_384;
        }
        if (c1922q.o(b.c)) {
            return MessageDigestAlgorithms.SHA_512;
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + c1922q);
    }

    public static a d(int i3) {
        if (i3 == 5) {
            return f30845a;
        }
        if (i3 == 6) {
            return f30846b;
        }
        throw new IllegalArgumentException(B.b(i3, "unknown security category: "));
    }

    public static a e(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA3_256)) {
            return c;
        }
        if (str.equals("SHA-512/256")) {
            return f30847d;
        }
        throw new IllegalArgumentException("unknown tree digest: ".concat(str));
    }

    public static String f(Zd.h hVar) {
        a aVar = hVar.f6873b;
        C1922q c1922q = aVar.f490a;
        C1922q c1922q2 = aVar.f490a;
        if (c1922q.o(c.f490a)) {
            return MessageDigestAlgorithms.SHA3_256;
        }
        if (c1922q2.o(f30847d.f490a)) {
            return "SHA-512/256";
        }
        throw new IllegalArgumentException("unknown tree digest: " + c1922q2);
    }

    public static a g(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA_256)) {
            return f30848e;
        }
        if (str.equals(MessageDigestAlgorithms.SHA_512)) {
            return f30849f;
        }
        if (str.equals("SHAKE128")) {
            return f30850g;
        }
        if (str.equals("SHAKE256")) {
            return f30851h;
        }
        throw new IllegalArgumentException("unknown tree digest: ".concat(str));
    }
}
