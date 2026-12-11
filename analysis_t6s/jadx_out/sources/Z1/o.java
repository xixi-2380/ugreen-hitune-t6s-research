package Z1;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6469b;

    public /* synthetic */ o(Object obj, int i3) {
        this.f6468a = i3;
        this.f6469b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        switch (this.f6468a) {
            case 0:
                p071f2.n.f().post(new A4.b(this, true, 2));
                break;
            case 1:
                com.ugreen.unisdk.h6magic.jl.operate.c.h((com.ugreen.unisdk.h6magic.jl.operate.c) this.f6469b, network, true);
                break;
            default:
                p159m6.d dVar = (p159m6.d) this.f6469b;
                dVar.k = network;
                dVar.d(250);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f6468a) {
            case 2:
                p159m6.d dVar = (p159m6.d) this.f6469b;
                dVar.k = network;
                dVar.f35884l = networkCapabilities;
                dVar.e();
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        switch (this.f6468a) {
            case 2:
                p159m6.d dVar = (p159m6.d) this.f6469b;
                if (dVar.k != null) {
                    dVar.k = network;
                }
                dVar.d(250);
                break;
            default:
                super.onLinkPropertiesChanged(network, linkProperties);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLosing(Network network, int i3) {
        switch (this.f6468a) {
            case 2:
                p159m6.d dVar = (p159m6.d) this.f6469b;
                dVar.k = network;
                dVar.e();
                break;
            default:
                super.onLosing(network, i3);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f6468a) {
            case 0:
                p071f2.n.f().post(new A4.b(this, false, 2));
                break;
            case 1:
                com.ugreen.unisdk.h6magic.jl.operate.c.h((com.ugreen.unisdk.h6magic.jl.operate.c) this.f6469b, network, false);
                break;
            default:
                p159m6.d dVar = (p159m6.d) this.f6469b;
                dVar.k = null;
                dVar.f35884l = null;
                dVar.e();
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        switch (this.f6468a) {
            case 2:
                p159m6.d dVar = (p159m6.d) this.f6469b;
                dVar.k = null;
                dVar.f35884l = null;
                dVar.e();
                break;
            default:
                super.onUnavailable();
                break;
        }
    }
}
