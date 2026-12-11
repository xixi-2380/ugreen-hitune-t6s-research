package p141kd;

import java.util.Hashtable;
import org.bouncycastle.util.h;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f33818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f33819b;
    public static final Hashtable c;

    static {
        Ed.a aVar = new Ed.a(25);
        Hashtable hashtable = new Hashtable();
        f33818a = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f33819b = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        c = hashtable3;
        C1922q c1922q = b.f33820a;
        hashtable.put(h.c("FRP256v1"), c1922q);
        hashtable3.put(c1922q, "FRP256v1");
        hashtable2.put(c1922q, aVar);
    }
}
