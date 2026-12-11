package p238sd;

import java.util.Hashtable;
import p130jd.C1922q;
import p274wd.f;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f37698a = new Hashtable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hashtable f37699b = new Hashtable();

    static {
        a("B-571", f.f38278E);
        a("B-409", f.f38276C);
        a("B-283", f.f38290m);
        a("B-233", f.f38296s);
        a("B-163", f.k);
        a("K-571", f.f38277D);
        a("K-409", f.f38275B);
        a("K-283", f.f38289l);
        a("K-233", f.f38295r);
        a("K-163", f.f38281a);
        a("P-521", f.f38274A);
        a("P-384", f.f38301z);
        a("P-256", f.f38280G);
        a("P-224", f.f38300y);
        a("P-192", f.f38279F);
    }

    public static void a(String str, C1922q c1922q) {
        f37698a.put(str, c1922q);
        f37699b.put(c1922q, str);
    }
}
