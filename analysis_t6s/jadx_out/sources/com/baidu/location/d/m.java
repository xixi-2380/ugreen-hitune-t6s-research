package com.baidu.location.d;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.e.o;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f16713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static m f16714b;
    private WifiManager c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f16715d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l f16716e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f16717f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16718g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16719h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConnectivityManager f16720i = null;
    private Handler j = new Handler();
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f16721l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f16722m = 0;

    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f16724b;
        private boolean c;

        private a() {
            this.f16724b = 0L;
            this.c = false;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null) {
                return;
            }
            String action = intent.getAction();
            if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                m.f16713a = System.currentTimeMillis() / 1000;
                m.this.j.post(new n(this, intent.getBooleanExtra("resultsUpdated", true)));
            } else if (action.equals("android.net.wifi.STATE_CHANGE") && ((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState().equals(NetworkInfo.State.CONNECTED) && System.currentTimeMillis() - this.f16724b >= 5000) {
                this.f16724b = System.currentTimeMillis();
                if (this.c) {
                    return;
                }
                this.c = true;
            }
        }
    }

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        WifiManager wifiManager = this.c;
        if (wifiManager == null) {
            return;
        }
        try {
            l lVarA = a(wifiManager, System.currentTimeMillis());
            if (lVarA.f16709a != null) {
                l lVar = this.f16716e;
                if (lVar == null || !lVarA.a(lVar)) {
                    this.f16716e = lVarA;
                }
            }
        } catch (Exception unused) {
        }
    }

    public l a(WifiManager wifiManager, long j) {
        l lVar = new l(null, 0L);
        return (wifiManager == null || o.f16895f == 4) ? lVar : new l(wifiManager.getScanResults(), j);
    }

    public void b() {
        this.f16721l = 0L;
    }

    public List<WifiConfiguration> d() {
        try {
            WifiManager wifiManager = this.c;
            if (wifiManager != null) {
                return wifiManager.getConfiguredNetworks();
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public synchronized void e() {
        if (this.f16719h) {
            try {
                com.baidu.location.f.getServiceContext().unregisterReceiver(this.f16715d);
                f16713a = 0L;
            } catch (Exception unused) {
            }
            this.f16715d = null;
            this.c = null;
            this.f16719h = false;
        }
    }

    public boolean f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f16718g;
        if (jCurrentTimeMillis - j > 0 && jCurrentTimeMillis - j <= 5000) {
            return false;
        }
        this.f16718g = jCurrentTimeMillis;
        b();
        return g();
    }

    public boolean g() {
        if (this.c == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f16717f;
        if (jCurrentTimeMillis - j > 0) {
            long j2 = jCurrentTimeMillis - j;
            long j3 = this.f16721l;
            if (j2 <= j3 + 5000 || jCurrentTimeMillis - (f16713a * 1000) <= j3 + 5000) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 28 && jCurrentTimeMillis - j < 25000) {
                return false;
            }
            if (k() && !h() && jCurrentTimeMillis - this.f16717f <= this.f16721l + OkHttpUtils.DEFAULT_MILLISECONDS) {
                return false;
            }
        }
        return j();
    }

    public boolean h() {
        return false;
    }

    @SuppressLint({"NewApi"})
    public String i() {
        WifiManager wifiManager = this.c;
        if (wifiManager == null) {
            return "";
        }
        try {
            return (wifiManager.isWifiEnabled() || this.c.isScanAlwaysAvailable()) ? "&wifio=1" : "";
        } catch (Exception | NoSuchMethodError unused) {
            return "";
        }
    }

    @SuppressLint({"NewApi"})
    public boolean j() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f16722m;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 2000) {
            return false;
        }
        this.f16722m = System.currentTimeMillis();
        try {
            if ((this.c.isWifiEnabled() || this.c.isScanAlwaysAvailable()) && o.f16895f != 4) {
                this.c.startScan();
                this.f16717f = System.currentTimeMillis();
                return true;
            }
        } catch (Exception | NoSuchMethodError unused) {
        }
        return false;
    }

    public boolean k() {
        try {
            if (this.f16720i == null) {
                this.f16720i = (ConnectivityManager) com.baidu.location.f.getServiceContext().getSystemService("connectivity");
            }
            ConnectivityManager connectivityManager = this.f16720i;
            if (connectivityManager != null) {
                return connectivityManager.getNetworkInfo(1).isConnected();
            }
            return false;
        } catch (Error | Exception unused) {
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    public boolean l() {
        l lVarP;
        try {
            return (this.c.isWifiEnabled() || this.c.isScanAlwaysAvailable()) && !k() && (lVarP = p()) != null && lVarP.e();
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    public WifiInfo m() {
        WifiManager wifiManager = this.c;
        if (wifiManager != null && o.f16895f != 4) {
            try {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                if (connectionInfo != null && connectionInfo.getBSSID() != null && connectionInfo.getRssi() > -100) {
                    String bssid = connectionInfo.getBSSID();
                    if (bssid != null) {
                        String strReplace = bssid.replace(":", "");
                        if ("000000000000".equals(strReplace) || "".equals(strReplace) || strReplace.equals("020000000000")) {
                            return null;
                        }
                    }
                    return connectionInfo;
                }
            } catch (Error | Exception unused) {
            }
        }
        return null;
    }

    public String n() {
        StringBuffer stringBuffer = new StringBuffer("&wf=");
        WifiInfo wifiInfoM = a().m();
        if (wifiInfoM == null || wifiInfoM.getBSSID() == null) {
            return null;
        }
        String strReplace = wifiInfoM.getBSSID().replace(":", "");
        int rssi = wifiInfoM.getRssi();
        String strO = a().o();
        if (rssi < 0) {
            rssi = -rssi;
        }
        if (strReplace == null || rssi >= 100 || strReplace.equals("020000000000")) {
            return null;
        }
        stringBuffer.append(strReplace);
        stringBuffer.append(";");
        stringBuffer.append("" + rssi + ";");
        String ssid = wifiInfoM.getSSID();
        if (ssid != null && (ssid.contains("&") || ssid.contains(";"))) {
            ssid = ssid.replace("&", "_");
        }
        stringBuffer.append(ssid);
        stringBuffer.append("&wf_n=1");
        if (strO != null) {
            stringBuffer.append("&wf_gw=");
            stringBuffer.append(strO);
        }
        return stringBuffer.toString();
    }

    public String o() {
        DhcpInfo dhcpInfo;
        WifiManager wifiManager = this.c;
        if (wifiManager == null || (dhcpInfo = wifiManager.getDhcpInfo()) == null) {
            return null;
        }
        return a(dhcpInfo.gateway);
    }

    public l p() {
        l lVar = this.f16716e;
        return (lVar == null || !lVar.k()) ? r() : this.f16716e;
    }

    public l q() {
        l lVar = this.f16716e;
        return (lVar == null || !lVar.l()) ? r() : this.f16716e;
    }

    public l r() {
        WifiManager wifiManager = this.c;
        if (wifiManager != null) {
            try {
                return a(wifiManager, this.f16717f);
            } catch (Exception unused) {
            }
        }
        return a((WifiManager) null, 0L);
    }

    @SuppressLint({"NewApi"})
    public boolean s() {
        try {
            return this.c.isWifiEnabled() || this.c.isScanAlwaysAvailable();
        } catch (Exception | NoSuchMethodError unused) {
            return false;
        }
    }

    public static synchronized m a() {
        try {
            if (f16714b == null) {
                f16714b = new m();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16714b;
    }

    public synchronized void c() {
        if (this.f16719h) {
            return;
        }
        if (com.baidu.location.f.isServing) {
            this.c = (WifiManager) com.baidu.location.f.getServiceContext().getApplicationContext().getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
            this.f16715d = new a();
            try {
                com.baidu.location.f.getServiceContext().registerReceiver(this.f16715d, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
            } catch (Exception unused) {
            }
            this.f16719h = true;
        }
    }

    private String a(long j) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf((int) (j & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 8) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 16) & 255)));
        stringBuffer.append('.');
        stringBuffer.append(String.valueOf((int) ((j >> 24) & 255)));
        return stringBuffer.toString();
    }

    public static boolean a(l lVar, l lVar2) {
        boolean zA = a(lVar, lVar2, o.az);
        long jCurrentTimeMillis = System.currentTimeMillis() - com.baidu.location.b.b.c;
        if (jCurrentTimeMillis <= 0 || jCurrentTimeMillis >= 30000 || !zA || lVar2.h() - lVar.h() <= 30) {
            return zA;
        }
        return false;
    }

    public static boolean a(l lVar, l lVar2, float f10) {
        if (lVar != null && lVar2 != null) {
            List<ScanResult> list = lVar.f16709a;
            List<ScanResult> list2 = lVar2.f16709a;
            if (list == list2) {
                return true;
            }
            if (list != null && list2 != null) {
                int size = list.size();
                int size2 = list2.size();
                if (size == 0 && size2 == 0) {
                    return true;
                }
                if (size != 0 && size2 != 0) {
                    int i3 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        String str = list.get(i10) != null ? list.get(i10).BSSID : null;
                        if (str != null) {
                            for (int i11 = 0; i11 < size2; i11++) {
                                String str2 = list2.get(i11) != null ? list2.get(i11).BSSID : null;
                                if (str2 != null && str.equals(str2)) {
                                    i3++;
                                    break;
                                }
                            }
                        }
                    }
                    if (i3 >= size * f10) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
