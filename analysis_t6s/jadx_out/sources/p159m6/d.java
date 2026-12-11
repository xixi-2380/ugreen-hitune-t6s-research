package p159m6;

import Z1.o;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.ReactApplicationContext;
import com.reactnativecommunity.netinfo.types.CellularGeneration;
import com.reactnativecommunity.netinfo.types.ConnectionType;
import kotlinx.coroutines.rx3.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {
    public final o j;
    public Network k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public NetworkCapabilities f35884l;

    public d(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.k = null;
        this.f35884l = null;
        this.j = new o(this, 2);
    }

    public final void d(int i3) {
        new Handler(Looper.getMainLooper()).postDelayed(new j(this, 2), i3);
    }

    public final void e() {
        NetworkInfo networkInfo;
        boolean z10;
        ConnectionType connectionType = ConnectionType.UNKNOWN;
        Network network = this.k;
        NetworkCapabilities networkCapabilities = this.f35884l;
        CellularGeneration cellularGenerationFromNetworkInfo = null;
        boolean z11 = false;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(2)) {
                connectionType = ConnectionType.BLUETOOTH;
            } else if (networkCapabilities.hasTransport(0)) {
                connectionType = ConnectionType.CELLULAR;
            } else if (networkCapabilities.hasTransport(3)) {
                connectionType = ConnectionType.ETHERNET;
            } else if (networkCapabilities.hasTransport(1)) {
                connectionType = ConnectionType.WIFI;
            } else if (networkCapabilities.hasTransport(4)) {
                connectionType = ConnectionType.VPN;
            }
            if (network != null) {
                try {
                    networkInfo = this.f35876a.getNetworkInfo(network);
                } catch (SecurityException unused) {
                    networkInfo = null;
                }
            } else {
                networkInfo = null;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                z10 = !networkCapabilities.hasCapability(21);
            } else {
                z10 = (network == null || networkInfo == null || networkInfo.getDetailedState().equals(NetworkInfo.DetailedState.CONNECTED)) ? false : true;
            }
            boolean z12 = networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && !z10;
            if (!networkCapabilities.hasTransport(4)) {
                z11 = z12;
            } else if (z12 && networkCapabilities.getLinkDownstreamBandwidthKbps() != 0) {
                z11 = true;
            }
            if (network != null && connectionType == ConnectionType.CELLULAR && z11) {
                cellularGenerationFromNetworkInfo = CellularGeneration.fromNetworkInfo(networkInfo);
            }
        } else {
            connectionType = ConnectionType.NONE;
        }
        c(connectionType, cellularGenerationFromNetworkInfo, z11);
    }
}
