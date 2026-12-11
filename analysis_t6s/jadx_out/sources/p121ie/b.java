package p121ie;

import D0.c;
import Jd.a;
import Q3.l;
import java.security.PrivilegedAction;
import java.security.Security;
import org.bouncycastle.jcajce.provider.drbg.e;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31183b;

    public /* synthetic */ b(String str, int i3) {
        this.f31182a = i3;
        this.f31183b = str;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f31182a) {
            case 0:
                try {
                    return Class.forName(this.f31183b);
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                String str = this.f31183b;
                try {
                    return (a) l.L(e.class, str).newInstance();
                } catch (Exception e10) {
                    StringBuilder sbS = c.s("entropy source ", str, " not created: ");
                    sbS.append(e10.getMessage());
                    throw new IllegalStateException(sbS.toString(), e10);
                }
            case 2:
                try {
                    return Class.forName(this.f31183b);
                } catch (Exception unused2) {
                    return null;
                }
            case 3:
                return Security.getProperty(this.f31183b);
            default:
                return System.getProperty(this.f31183b);
        }
    }
}
