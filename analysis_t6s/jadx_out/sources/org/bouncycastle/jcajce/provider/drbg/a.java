package org.bouncycastle.jcajce.provider.drbg;

import java.security.PrivilegedAction;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36554a;

    public /* synthetic */ a(int i3) {
        this.f36554a = i3;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f36554a) {
            case 0:
                try {
                    return Boolean.valueOf(SecureRandom.class.getMethod("getInstanceStrong", null) != null);
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            default:
                try {
                    return (SecureRandom) SecureRandom.class.getMethod("getInstanceStrong", null).invoke(null, null);
                } catch (Exception unused2) {
                    return e.b();
                }
        }
    }
}
