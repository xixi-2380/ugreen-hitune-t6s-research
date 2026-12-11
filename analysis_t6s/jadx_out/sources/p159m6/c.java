package p159m6;

import A6.a;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.quick.qt.analytics.pro.az;
import com.reactnativecommunity.netinfo.types.CellularGeneration;
import com.reactnativecommunity.netinfo.types.ConnectionType;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f35876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WifiManager f35877b;
    public final TelephonyManager c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReactApplicationContext f35878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35879e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConnectionType f35880f = ConnectionType.UNKNOWN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CellularGeneration f35881g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35882h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f35883i;

    public c(ReactApplicationContext reactApplicationContext) {
        this.f35878d = reactApplicationContext;
        this.f35876a = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
        this.f35877b = (WifiManager) reactApplicationContext.getApplicationContext().getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
        this.c = (TelephonyManager) reactApplicationContext.getSystemService("phone");
    }

    public static String b(InetAddress inetAddress) {
        short networkPrefixLength;
        for (InterfaceAddress interfaceAddress : NetworkInterface.getByInetAddress(inetAddress).getInterfaceAddresses()) {
            if (interfaceAddress.getAddress().getAddress().length == 4) {
                networkPrefixLength = interfaceAddress.getNetworkPrefixLength();
                int i3 = (-1) << (32 - networkPrefixLength);
                Locale locale = Locale.US;
                StringBuilder sb2 = new StringBuilder();
                sb2.append((i3 >> 24) & 255);
                sb2.append(".");
                sb2.append((i3 >> 16) & 255);
                sb2.append(".");
                sb2.append((i3 >> 8) & 255);
                return d1.r(sb2, i3 & 255, ".");
            }
        }
        networkPrefixLength = 0;
        int i10 = (-1) << (32 - networkPrefixLength);
        Locale locale2 = Locale.US;
        StringBuilder sb3 = new StringBuilder();
        sb3.append((i10 >> 24) & 255);
        sb3.append(".");
        sb3.append((i10 >> 16) & 255);
        sb3.append(".");
        sb3.append((i10 >> 8) & 255);
        return d1.r(sb3, i10 & 255, ".");
    }

    public final WritableMap a(String str) {
        WifiInfo connectionInfo;
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReactApplicationContext reactApplicationContext = this.f35878d;
        int iA = T4.c.a(reactApplicationContext, "android.permission.ACCESS_WIFI_STATE");
        WifiManager wifiManager = this.f35877b;
        if (iA == 0) {
            writableMapCreateMap.putBoolean("isWifiEnabled", wifiManager != null ? wifiManager.isWifiEnabled() : false);
        }
        writableMapCreateMap.putString("type", str != null ? str : this.f35880f.label);
        boolean z10 = (this.f35880f.equals(ConnectionType.NONE) || this.f35880f.equals(ConnectionType.UNKNOWN)) ? false : true;
        writableMapCreateMap.putBoolean("isConnected", z10);
        writableMapCreateMap.putBoolean("isInternetReachable", this.f35882h && (str == null || str.equals(this.f35880f.label)));
        if (str == null) {
            str = this.f35880f.label;
        }
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        str.getClass();
        switch (str) {
            case "ethernet":
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (true) {
                            if (inetAddresses.hasMoreElements()) {
                                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                    writableMapCreateMap2.putString("ipAddress", inetAddressNextElement.getHostAddress());
                                    writableMapCreateMap2.putString("subnet", b(inetAddressNextElement));
                                    break;
                                }
                            }
                        }
                    }
                    break;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    break;
                }
                break;
            case "cellular":
                CellularGeneration cellularGeneration = this.f35881g;
                if (cellularGeneration != null) {
                    writableMapCreateMap2.putString("cellularGeneration", cellularGeneration.label);
                }
                String networkOperatorName = this.c.getNetworkOperatorName();
                if (networkOperatorName != null) {
                    writableMapCreateMap2.putString(az.f24036P, networkOperatorName);
                    break;
                }
                break;
            case "wifi":
                if (T4.c.a(reactApplicationContext, "android.permission.ACCESS_WIFI_STATE") == 0 && wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    try {
                        String ssid = connectionInfo.getSSID();
                        if (ssid != null && !ssid.contains("<unknown ssid>")) {
                            writableMapCreateMap2.putString("ssid", ssid.replace("\"", ""));
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        String bssid = connectionInfo.getBSSID();
                        if (bssid != null) {
                            writableMapCreateMap2.putString("bssid", bssid);
                        }
                        break;
                    } catch (Exception unused2) {
                    }
                    try {
                        writableMapCreateMap2.putInt("strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100));
                        break;
                    } catch (Exception unused3) {
                    }
                    try {
                        writableMapCreateMap2.putInt("frequency", connectionInfo.getFrequency());
                        break;
                    } catch (Exception unused4) {
                    }
                    try {
                        byte[] byteArray = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        a.k(byteArray);
                        writableMapCreateMap2.putString("ipAddress", InetAddress.getByAddress(byteArray).getHostAddress());
                        break;
                    } catch (Exception unused5) {
                    }
                    try {
                        byte[] byteArray2 = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        a.k(byteArray2);
                        writableMapCreateMap2.putString("subnet", b(InetAddress.getByAddress(byteArray2)));
                        break;
                    } catch (Exception unused6) {
                    }
                    try {
                        writableMapCreateMap2.putInt("linkSpeed", connectionInfo.getLinkSpeed());
                        break;
                    } catch (Exception unused7) {
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            writableMapCreateMap2.putInt("rxLinkSpeed", connectionInfo.getRxLinkSpeedMbps());
                        }
                        break;
                    } catch (Exception unused8) {
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            writableMapCreateMap2.putInt("txLinkSpeed", connectionInfo.getTxLinkSpeedMbps());
                        }
                    } catch (Exception unused9) {
                    }
                    break;
                }
                break;
        }
        if (z10) {
            ConnectivityManager connectivityManager = this.f35876a;
            writableMapCreateMap2.putBoolean("isConnectionExpensive", connectivityManager != null ? connectivityManager.isActiveNetworkMetered() : true);
        }
        writableMapCreateMap.putMap("details", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public final void c(ConnectionType connectionType, CellularGeneration cellularGeneration, boolean z10) {
        Boolean bool = this.f35883i;
        if (bool != null) {
            z10 = bool.booleanValue();
        }
        boolean z11 = connectionType != this.f35880f;
        boolean z12 = cellularGeneration != this.f35881g;
        boolean z13 = z10 != this.f35882h;
        if (z11 || z12 || z13) {
            this.f35880f = connectionType;
            this.f35881g = cellularGeneration;
            this.f35882h = z10;
            if (this.f35879e) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f35878d.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("netInfo.networkStatusDidChange", a(null));
            }
        }
    }
}
