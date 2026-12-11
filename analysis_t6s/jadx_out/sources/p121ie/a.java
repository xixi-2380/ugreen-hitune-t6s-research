package p121ie;

import java.io.IOException;
import java.io.Serializable;
import java.net.URL;
import java.security.PrivilegedAction;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.jcajce.provider.BouncyCastlePQCProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f31181b;

    public /* synthetic */ a(int i3, Serializable serializable) {
        this.f31180a = i3;
        this.f31181b = serializable;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f31180a) {
            case 0:
                ((BouncyCastlePQCProvider) this.f31181b).setup();
                return null;
            case 1:
                try {
                    return ((URL) this.f31181b).openStream();
                } catch (IOException unused) {
                    throw new IllegalStateException("unable to open random source");
                }
            default:
                ((BouncyCastleProvider) this.f31181b).setup();
                return null;
        }
    }
}
