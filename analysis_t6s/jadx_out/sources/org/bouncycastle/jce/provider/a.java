package org.bouncycastle.jce.provider;

import Pd.d;
import java.security.spec.ECParameterSpec;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Ld.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ProviderConfigurationPermission f36571g = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "threadLocalEcImplicitlyCa");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ProviderConfigurationPermission f36572h = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "ecImplicitlyCa");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ProviderConfigurationPermission f36573i = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "threadLocalDhDefaultParams");
    public static final ProviderConfigurationPermission j = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "DhDefaultParams");
    public static final ProviderConfigurationPermission k = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "acceptableEcCurves");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ProviderConfigurationPermission f36574l = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "additionalEcParameters");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadLocal f36575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ThreadLocal f36576b;
    public volatile d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Object f36577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Set f36578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Map f36579f;

    public final d a() {
        d dVar = (d) this.f36575a.get();
        return dVar != null ? dVar : this.c;
    }

    public final void b(String str, Object obj) {
        SecurityManager securityManager = System.getSecurityManager();
        if (str.equals("threadLocalEcImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36571g);
            }
            d dVarF = ((obj instanceof d) || obj == null) ? (d) obj : org.bouncycastle.jcajce.provider.asymmetric.util.d.f((ECParameterSpec) obj);
            if (dVarF == null) {
                this.f36575a.remove();
                return;
            } else {
                this.f36575a.set(dVarF);
                return;
            }
        }
        if (str.equals("ecImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36572h);
            }
            if ((obj instanceof d) || obj == null) {
                this.c = (d) obj;
                return;
            } else {
                this.c = org.bouncycastle.jcajce.provider.asymmetric.util.d.f((ECParameterSpec) obj);
                return;
            }
        }
        if (str.equals("threadLocalDhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36573i);
            }
            if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec");
            }
            ThreadLocal threadLocal = this.f36576b;
            if (obj == null) {
                threadLocal.remove();
                return;
            } else {
                threadLocal.set(obj);
                return;
            }
        }
        if (str.equals("DhDefaultParams")) {
            if (securityManager != null) {
                securityManager.checkPermission(j);
            }
            if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec or DHParameterSpec[]");
            }
            this.f36577d = obj;
            return;
        }
        if (str.equals("acceptableEcCurves")) {
            if (securityManager != null) {
                securityManager.checkPermission(k);
            }
            this.f36578e = (Set) obj;
        } else if (str.equals("additionalEcParameters")) {
            if (securityManager != null) {
                securityManager.checkPermission(f36574l);
            }
            this.f36579f = (Map) obj;
        }
    }
}
