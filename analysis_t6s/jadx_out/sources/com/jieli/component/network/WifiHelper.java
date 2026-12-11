package com.jieli.component.network;

import D0.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mapapi.UIMsg;
import com.jieli.component.Logcat;
import com.jieli.component.receivers.NetworkStateBroadReceiver;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class WifiHelper {
    public static final int STATE_NETWORK_INFO_EMPTY = 61168;
    public static final int STATE_NETWORK_NOT_OPEN = 61172;
    public static final int STATE_NETWORK_TYPE_IS_MOBILE = 61169;
    public static final int STATE_WIFI_INFO_EMPTY = 61170;
    public static final int STATE_WIFI_IS_CONNECTED = 61173;
    public static final int STATE_WIFI_PWD_NOT_MATCH = 61171;
    private static final String TAG = "WifiHelper";
    public static int WIFI_CONNECTED = 1;
    public static int WIFI_CONNECTING = 0;
    public static int WIFI_CONNECT_FAILED = 2;
    public static int WIFI_UNKNOWN_ERROR = -1;
    private static WifiHelper instance;
    private static String otherWifiSSID;
    private NetworkStateBroadReceiver mNetworkStateBroadReceiver;
    private WifiManager mWifiManager;
    private Set<OnWifiCallBack> wifiCallBackSet;
    private WifiManager.WifiLock wifiLock;

    /* JADX INFO: renamed from: com.jieli.component.network.WifiHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$jieli$component$network$WifiHelper$WifiCipherType;

        static {
            int[] iArr = new int[WifiCipherType.values().length];
            $SwitchMap$com$jieli$component$network$WifiHelper$WifiCipherType = iArr;
            try {
                iArr[WifiCipherType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$jieli$component$network$WifiHelper$WifiCipherType[WifiCipherType.IEEE8021XEAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$jieli$component$network$WifiHelper$WifiCipherType[WifiCipherType.WEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$jieli$component$network$WifiHelper$WifiCipherType[WifiCipherType.WPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$jieli$component$network$WifiHelper$WifiCipherType[WifiCipherType.WPA2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum NetState {
        NET_NO,
        NET_2G,
        NET_3G,
        NET_4G,
        NET_WIFI,
        NET_UNKNOWN
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnWifiCallBack {
        void onConnected(WifiInfo wifiInfo);

        void onState(int i3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum WifiCipherType {
        NONE,
        IEEE8021XEAP,
        WEP,
        WPA,
        WPA2,
        WPAWPA2
    }

    private WifiHelper(Context context) {
        if (context != null) {
            this.mWifiManager = (WifiManager) context.getApplicationContext().getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
            this.wifiCallBackSet = new HashSet();
            startScan();
        }
    }

    private boolean configurationNetWorkIdCheck(int i3) {
        List<WifiConfiguration> savedWifiConfiguration = getSavedWifiConfiguration();
        if (savedWifiConfiguration == null) {
            return false;
        }
        for (WifiConfiguration wifiConfiguration : savedWifiConfiguration) {
            if (wifiConfiguration != null && wifiConfiguration.networkId == i3) {
                return true;
            }
        }
        return false;
    }

    private WifiConfiguration createWifiConfiguration(String str, String str2, WifiCipherType wifiCipherType) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = "\"" + str + "\"";
        int i3 = AnonymousClass1.$SwitchMap$com$jieli$component$network$WifiHelper$WifiCipherType[wifiCipherType.ordinal()];
        if (i3 == 1) {
            wifiConfiguration.allowedKeyManagement.set(0);
            return wifiConfiguration;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 == 4) {
                    wifiConfiguration.preSharedKey = o.C("\"", str2, "\"");
                    wifiConfiguration.hiddenSSID = true;
                    wifiConfiguration.allowedAuthAlgorithms.set(0);
                    wifiConfiguration.allowedGroupCiphers.set(2);
                    wifiConfiguration.allowedKeyManagement.set(1);
                    wifiConfiguration.allowedPairwiseCiphers.set(1);
                    wifiConfiguration.allowedGroupCiphers.set(3);
                    wifiConfiguration.allowedPairwiseCiphers.set(2);
                    wifiConfiguration.status = 2;
                    return wifiConfiguration;
                }
                if (i3 != 5) {
                    return null;
                }
                wifiConfiguration.preSharedKey = o.C("\"", str2, "\"");
                wifiConfiguration.allowedAuthAlgorithms.set(0);
                wifiConfiguration.allowedGroupCiphers.set(2);
                wifiConfiguration.allowedGroupCiphers.set(3);
                wifiConfiguration.allowedKeyManagement.set(1);
                wifiConfiguration.allowedPairwiseCiphers.set(1);
                wifiConfiguration.allowedPairwiseCiphers.set(2);
                wifiConfiguration.allowedProtocols.set(1);
                wifiConfiguration.status = 2;
                return wifiConfiguration;
            }
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.wepKeys[0] = o.C("\"", str2, "\"");
            wifiConfiguration.wepTxKeyIndex = 0;
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.allowedGroupCiphers.set(0);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedGroupCiphers.set(1);
            wifiConfiguration.allowedAuthAlgorithms.set(1);
        }
        return wifiConfiguration;
    }

    private static String formatIpAddress(int i3) {
        return (i3 & 255) + "." + ((i3 >> 8) & 255) + "." + ((i3 >> 16) & 255) + "." + ((i3 >> 24) & 255);
    }

    public static String formatSSID(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains("\"")) {
            str = str.replace("\"", "");
        }
        return str.contains(" ") ? str.replace(" ", "") : str;
    }

    @SuppressLint({"MissingPermission"})
    public static NetState getConnectedType(Context context) {
        NetState netState = NetState.NET_NO;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                return type != 1 ? NetState.NET_UNKNOWN : NetState.NET_WIFI;
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return NetState.NET_3G;
                case 13:
                    return NetState.NET_4G;
                default:
                    return (activeNetworkInfo.getSubtypeName().equalsIgnoreCase("TD-SCDMA") || activeNetworkInfo.getSubtypeName().equalsIgnoreCase("WCDMA") || activeNetworkInfo.getSubtypeName().equalsIgnoreCase("CDMA2000")) ? NetState.NET_3G : NetState.NET_UNKNOWN;
            }
        }
        return netState;
    }

    public static WifiHelper getInstance(Context context) {
        synchronized (WifiHelper.class) {
            try {
                if (instance == null) {
                    instance = new WifiHelper(context.getApplicationContext());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return instance;
    }

    private static String getLocalIpAddress() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    String hostAddress = inetAddress.getHostAddress();
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        return hostAddress;
                    }
                }
            }
            return "0.0.0.0";
        } catch (SocketException e10) {
            e10.printStackTrace();
            return "0.0.0.0";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static int getNetWorkType(Context context) {
        NetworkInfo activeNetworkInfo;
        if (!isNetWorkConnectedType(context, 1) || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return 0;
        }
        String typeName = activeNetworkInfo.getTypeName();
        if (typeName.equalsIgnoreCase("WIFI")) {
            return 1;
        }
        if (!typeName.equalsIgnoreCase("MOBILE")) {
            return 0;
        }
        switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
                return 1;
            case 4:
            case 7:
            case 11:
            default:
                return 0;
        }
    }

    @SuppressLint({"MissingPermission"})
    public static NetworkInfo getNetworkInfo(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public static String getWifiIP(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
        if (wifiManager == null) {
            return null;
        }
        String ipAddress = formatIpAddress(wifiManager.getConnectionInfo().getIpAddress());
        if (TextUtils.isEmpty(ipAddress)) {
            return null;
        }
        if (ipAddress.equals("0.0.0.0")) {
            ipAddress = getLocalIpAddress();
            if (ipAddress.equals("0.0.0.0")) {
                Logcat.e(TAG, "WIFI IP Error");
            }
        }
        return ipAddress;
    }

    public static String interceptChar0Before(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb2 = new StringBuilder();
        for (char c : charArray) {
            if (Character.valueOf(c).hashCode() == 0) {
                break;
            }
            sb2.append(c);
        }
        return sb2.toString();
    }

    @SuppressLint({"MissingPermission"})
    public static boolean isNetWorkConnectedType(Context context, int i3) {
        ConnectivityManager connectivityManager;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")) != null) {
            for (NetworkInfo networkInfo : connectivityManager.getAllNetworkInfo()) {
                if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTED) {
                    return networkInfo.getType() == i3;
                }
            }
        }
        return false;
    }

    private WifiConfiguration isWifiConfigurationSaved(String str, WifiCipherType wifiCipherType) {
        List<WifiConfiguration> savedWifiConfiguration = getSavedWifiConfiguration();
        if (savedWifiConfiguration == null) {
            return null;
        }
        String ssid = formatSSID(str);
        for (WifiConfiguration wifiConfiguration : savedWifiConfiguration) {
            if (wifiConfiguration != null) {
                String ssid2 = formatSSID(wifiConfiguration.SSID);
                if (!TextUtils.isEmpty(ssid2) && ssid2.equals(ssid)) {
                    String str2 = null;
                    for (int i3 = 0; i3 < wifiConfiguration.allowedKeyManagement.size(); i3++) {
                        if (wifiConfiguration.allowedKeyManagement.get(i3)) {
                            String[] strArr = WifiConfiguration.KeyMgmt.strings;
                            if (i3 < strArr.length) {
                                str2 = strArr[i3];
                            }
                        }
                    }
                    Logcat.w(TAG, "isWifiConfigurationSaved  keyMgmt = " + str2 + " , wifiCipherType : " + wifiCipherType);
                    if ((wifiCipherType == WifiCipherType.WPA && "WPA_PSK".equals(str2)) || (wifiCipherType == WifiCipherType.NONE && "NONE".equals(str2))) {
                        Logcat.w(TAG, "isWifiConfigurationSaved return object, network id : " + wifiConfiguration.networkId);
                        return wifiConfiguration;
                    }
                }
            }
        }
        return null;
    }

    public void acquireWifiLock() {
        WifiManager.WifiLock wifiLock = this.wifiLock;
        if (wifiLock != null) {
            wifiLock.acquire();
            return;
        }
        createWifiLock("wifiLock");
        WifiManager.WifiLock wifiLock2 = this.wifiLock;
        if (wifiLock2 != null) {
            wifiLock2.acquire();
        }
    }

    @SuppressLint({"MissingPermission"})
    public int addNetWork(WifiConfiguration wifiConfiguration) {
        WifiManager wifiManager;
        return (wifiConfiguration == null || (wifiManager = this.mWifiManager) == null) ? UIMsg.m_AppUI.V_WM_ADDLISTUPDATE : wifiManager.addNetwork(wifiConfiguration);
    }

    @SuppressLint({"MissingPermission"})
    public void addNetWorkAndConnect(WifiConfiguration wifiConfiguration) {
        int iAddNetWork = addNetWork(wifiConfiguration);
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager == null || iAddNetWork == -255) {
            return;
        }
        wifiManager.disconnect();
        this.mWifiManager.enableNetwork(iAddNetWork, true);
    }

    public void clearAllOnWifiCallback() {
        Set<OnWifiCallBack> set = this.wifiCallBackSet;
        if (set != null) {
            set.clear();
        }
    }

    @SuppressLint({"MissingPermission"})
    public void closeWifi() {
        if (this.mWifiManager == null || !isWifiOpened()) {
            return;
        }
        this.mWifiManager.setWifiEnabled(false);
    }

    @SuppressLint({"MissingPermission"})
    public void connectOtherWifi(String str) {
        startScan();
        otherWifiSSID = null;
        List<WifiConfiguration> savedWifiConfiguration = getSavedWifiConfiguration();
        List<ScanResult> wifiScanResult = getWifiScanResult();
        if (wifiScanResult == null || savedWifiConfiguration == null) {
            Logcat.e(TAG, "scanResultList or saveWifiList is null");
            return;
        }
        Iterator<ScanResult> it = wifiScanResult.iterator();
        boolean zEnableNetwork = false;
        while (it.hasNext()) {
            String ssid = formatSSID(it.next().SSID);
            if (!TextUtils.isEmpty(ssid) && !ssid.startsWith(str)) {
                for (WifiConfiguration wifiConfiguration : savedWifiConfiguration) {
                    String ssid2 = formatSSID(wifiConfiguration.SSID);
                    if (!TextUtils.isEmpty(ssid2) && ssid.equals(ssid2)) {
                        StringBuilder sbS = c.s("Save networkName-> ", ssid, " network_id -> ");
                        sbS.append(wifiConfiguration.networkId);
                        sbS.append(" networkName : ");
                        sbS.append(ssid2);
                        Logcat.e(TAG, sbS.toString());
                        WifiManager wifiManager = this.mWifiManager;
                        if (wifiManager != null) {
                            wifiManager.disconnect();
                            zEnableNetwork = this.mWifiManager.enableNetwork(wifiConfiguration.networkId, true);
                        }
                        otherWifiSSID = wifiConfiguration.SSID;
                        break;
                    }
                }
                if (zEnableNetwork) {
                    return;
                }
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public void connectionConfiguration(int i3) {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            wifiManager.disconnect();
            this.mWifiManager.enableNetwork(i3, true);
        }
    }

    public void createWifiLock(String str) {
        if (this.mWifiManager != null) {
            if (TextUtils.isEmpty(str)) {
                str = "wifiLock";
            }
            this.wifiLock = this.mWifiManager.createWifiLock(str);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void disconnectionConfiguration(int i3) {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            wifiManager.disableNetwork(i3);
            this.mWifiManager.disconnect();
        }
    }

    public int getConnectedWifiLevel() {
        WifiInfo wifiConnectionInfo = getWifiConnectionInfo();
        if (wifiConnectionInfo == null) {
            return 1;
        }
        String ssid = formatSSID(wifiConnectionInfo.getSSID());
        List<ScanResult> wifiScanResult = getWifiScanResult();
        if (wifiScanResult == null) {
            return 1;
        }
        for (ScanResult scanResult : wifiScanResult) {
            if (scanResult != null) {
                String ssid2 = formatSSID(scanResult.SSID);
                if (!TextUtils.isEmpty(ssid2) && ssid2.equals(ssid)) {
                    return scanResult.level;
                }
            }
        }
        return 1;
    }

    public String getOtherWifiSSID() {
        return otherWifiSSID;
    }

    @SuppressLint({"MissingPermission"})
    public List<WifiConfiguration> getSavedWifiConfiguration() {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            return wifiManager.getConfiguredNetworks();
        }
        return null;
    }

    public List<ScanResult> getSpecifiedSSIDList(String str) {
        ArrayList arrayList = new ArrayList();
        startScan();
        List<ScanResult> wifiScanResult = getWifiScanResult();
        if (wifiScanResult == null) {
            Logcat.e(TAG, "scanResultList is null");
            return null;
        }
        for (ScanResult scanResult : wifiScanResult) {
            String ssid = formatSSID(scanResult.SSID);
            if (!TextUtils.isEmpty(ssid) && ssid.startsWith(str)) {
                arrayList.add(scanResult);
            }
        }
        return arrayList;
    }

    @SuppressLint({"MissingPermission"})
    public WifiInfo getWifiConnectionInfo() {
        return this.mWifiManager.getConnectionInfo();
    }

    @SuppressLint({"MissingPermission"})
    public List<ScanResult> getWifiScanResult() {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            return wifiManager.getScanResults();
        }
        return null;
    }

    public int getWifiState(Context context) {
        if (context == null) {
            return WIFI_UNKNOWN_ERROR;
        }
        NetworkInfo networkInfo = getNetworkInfo(context);
        if (networkInfo == null) {
            return WIFI_UNKNOWN_ERROR;
        }
        if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.OBTAINING_IPADDR || networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTING) {
            return WIFI_CONNECTING;
        }
        return networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTED ? WIFI_CONNECTED : WIFI_CONNECT_FAILED;
    }

    public boolean isOutSideWifi(String str) {
        WifiInfo wifiConnectionInfo = getWifiConnectionInfo();
        if (wifiConnectionInfo != null) {
            String ssid = formatSSID(wifiConnectionInfo.getSSID());
            if (!TextUtils.isEmpty(ssid) && ssid.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isWifiClosed() {
        int wifiState = getWifiState();
        return wifiState == 1 || wifiState == 0;
    }

    public boolean isWifiOpen() {
        WifiManager wifiManager = this.mWifiManager;
        return wifiManager != null && wifiManager.isWifiEnabled();
    }

    public boolean isWifiOpened() {
        int wifiState = getWifiState();
        return wifiState == 3 || wifiState == 2;
    }

    public void notifyWifiConnect(WifiInfo wifiInfo) {
        Set<OnWifiCallBack> set = this.wifiCallBackSet;
        if (set == null || wifiInfo == null) {
            return;
        }
        Iterator<OnWifiCallBack> it = set.iterator();
        while (it.hasNext()) {
            it.next().onConnected(wifiInfo);
        }
    }

    public void notifyWifiState(int i3) {
        Set<OnWifiCallBack> set = this.wifiCallBackSet;
        if (set != null) {
            Iterator<OnWifiCallBack> it = set.iterator();
            while (it.hasNext()) {
                it.next().onState(i3);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public void openWifi() {
        if (this.mWifiManager == null || !isWifiClosed()) {
            return;
        }
        this.mWifiManager.setWifiEnabled(true);
    }

    public void registerBroadCastReceiver(Context context) {
        if (this.mNetworkStateBroadReceiver == null) {
            this.mNetworkStateBroadReceiver = new NetworkStateBroadReceiver();
        }
        IntentFilter intentFilter = new IntentFilter("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.getApplicationContext().registerReceiver(this.mNetworkStateBroadReceiver, intentFilter);
    }

    public void registerOnWifiCallback(OnWifiCallBack onWifiCallBack) {
        Set<OnWifiCallBack> set = this.wifiCallBackSet;
        if (set == null || onWifiCallBack == null) {
            return;
        }
        set.add(onWifiCallBack);
    }

    public void release() {
        instance = null;
        otherWifiSSID = null;
        releaseWifiLock();
        this.mWifiManager = null;
    }

    public void releaseWifiLock() {
        WifiManager.WifiLock wifiLock = this.wifiLock;
        if (wifiLock == null || !wifiLock.isHeld()) {
            return;
        }
        this.wifiLock.acquire();
    }

    @SuppressLint({"MissingPermission"})
    public void remoteNetWork(int i3) {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            wifiManager.removeNetwork(i3);
        }
    }

    @SuppressLint({"MissingPermission"})
    public boolean removeSavedNetWork(String str) {
        List<WifiConfiguration> savedWifiConfiguration;
        if (TextUtils.isEmpty(str) || this.mWifiManager == null || (savedWifiConfiguration = getSavedWifiConfiguration()) == null) {
            return false;
        }
        for (WifiConfiguration wifiConfiguration : savedWifiConfiguration) {
            if (wifiConfiguration != null) {
                String ssid = formatSSID(wifiConfiguration.SSID);
                str = formatSSID(str);
                if (!TextUtils.isEmpty(str) && str.equals(ssid)) {
                    return this.mWifiManager.removeNetwork(wifiConfiguration.networkId);
                }
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public synchronized void startScan() {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            wifiManager.startScan();
        }
    }

    public void unregisterBroadcastReceiver(Context context) {
        if (this.mNetworkStateBroadReceiver != null) {
            context.getApplicationContext().unregisterReceiver(this.mNetworkStateBroadReceiver);
            this.mNetworkStateBroadReceiver = null;
        }
    }

    public void unregisterOnWifiCallback(OnWifiCallBack onWifiCallBack) {
        Set<OnWifiCallBack> set = this.wifiCallBackSet;
        if (set == null || onWifiCallBack == null) {
            return;
        }
        set.remove(onWifiCallBack);
    }

    @SuppressLint({"MissingPermission"})
    public void addNetWorkAndConnect(String str, String str2, WifiCipherType wifiCipherType) {
        if (this.mWifiManager == null || wifiCipherType == null) {
            return;
        }
        WifiConfiguration wifiConfigurationIsWifiConfigurationSaved = isWifiConfigurationSaved(str, wifiCipherType);
        if (wifiConfigurationIsWifiConfigurationSaved != null) {
            connectionConfiguration(wifiConfigurationIsWifiConfigurationSaved.networkId);
            return;
        }
        addNetWork(createWifiConfiguration(str, str2, wifiCipherType));
        List<WifiConfiguration> savedWifiConfiguration = getSavedWifiConfiguration();
        if (savedWifiConfiguration != null) {
            for (WifiConfiguration wifiConfiguration : savedWifiConfiguration) {
                if (wifiConfiguration != null) {
                    String ssid = formatSSID(wifiConfiguration.SSID);
                    str = formatSSID(str);
                    if (!TextUtils.isEmpty(ssid) && ssid.equals(str)) {
                        this.mWifiManager.disconnect();
                        this.mWifiManager.enableNetwork(wifiConfiguration.networkId, true);
                        return;
                    }
                }
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public int getWifiState() {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 0;
    }
}
