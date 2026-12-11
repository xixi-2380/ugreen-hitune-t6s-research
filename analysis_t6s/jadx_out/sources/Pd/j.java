package Pd;

import java.security.spec.AlgorithmParameterSpec;
import p130jd.C1922q;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements AlgorithmParameterSpec, Od.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4122b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4123d;

    public j(l lVar) {
        this.f4121a = lVar;
        this.c = p178nd.a.c.f33691a;
        this.f4123d = null;
    }

    public static j a(p178nd.e eVar) {
        C1922q c1922q = eVar.c;
        C1922q c1922q2 = eVar.f36198b;
        C1922q c1922q3 = eVar.f36197a;
        return c1922q != null ? new j(c1922q3.f33691a, c1922q2.f33691a, c1922q.f33691a) : new j(c1922q3.f33691a, c1922q2.f33691a, null);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f4121a.equals(jVar.f4121a) && this.c.equals(jVar.c)) {
                Object obj2 = jVar.f4123d;
                String str = this.f4123d;
                if (str == obj2) {
                    return true;
                }
                if (str != null && str.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f4121a.hashCode() ^ this.c.hashCode();
        String str = this.f4123d;
        return iHashCode ^ (str != null ? str.hashCode() : 0);
    }

    public j(String str, String str2, String str3) {
        p178nd.d dVar;
        try {
            dVar = (p178nd.d) p178nd.c.f36194b.get(new C1922q(str));
        } catch (IllegalArgumentException unused) {
            C1922q c1922q = (C1922q) p178nd.c.f36193a.get(str);
            if (c1922q != null) {
                str = c1922q.f33691a;
                dVar = (p178nd.d) p178nd.c.f36194b.get(c1922q);
            } else {
                dVar = null;
            }
        }
        if (dVar == null) {
            throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
        }
        this.f4121a = new l(dVar.f36195a.t(), dVar.f36196b.t(), dVar.c.t());
        this.f4122b = str;
        this.c = str2;
        this.f4123d = str3;
    }
}
