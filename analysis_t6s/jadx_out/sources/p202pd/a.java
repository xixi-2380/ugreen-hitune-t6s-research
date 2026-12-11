package p202pd;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.util.h;
import p130jd.C1922q;
import se.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f37321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f37322b;
    public static final Hashtable c;

    static {
        Ed.a aVar = new Ed.a(26);
        Ed.a aVar2 = new Ed.a(27);
        Hashtable hashtable = new Hashtable();
        f37321a = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f37322b = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        c = hashtable3;
        C1922q c1922q = b.f37324b;
        hashtable.put(h.c("wapip192v1"), c1922q);
        hashtable3.put(c1922q, "wapip192v1");
        hashtable2.put(c1922q, aVar2);
        C1922q c1922q2 = b.f37323a;
        hashtable.put(h.c("sm2p256v1"), c1922q2);
        hashtable3.put(c1922q2, "sm2p256v1");
        hashtable2.put(c1922q2, aVar);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, b.c(str));
    }
}
