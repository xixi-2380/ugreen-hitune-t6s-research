package com.jieli.component.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.jieli.component.Logcat;
import com.jieli.component.network.WifiHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkStateBroadReceiver extends BroadcastReceiver {
    private WifiHelper mWifiHelper;
    private final String tag = getClass().getSimpleName();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        byte b10;
        if (this.mWifiHelper == null) {
            this.mWifiHelper = WifiHelper.getInstance(context.getApplicationContext());
        }
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        action.getClass();
        switch (action) {
            case "android.net.conn.CONNECTIVITY_CHANGE":
                b10 = 0;
                break;
            case "android.net.wifi.STATE_CHANGE":
                b10 = 1;
                break;
            case "android.net.wifi.supplicant.STATE_CHANGE":
                b10 = 2;
                break;
            default:
                b10 = -1;
                break;
        }
        int i3 = WifiHelper.STATE_NETWORK_TYPE_IS_MOBILE;
        switch (b10) {
            case 0:
                if (!this.mWifiHelper.isWifiOpen()) {
                    if (!WifiHelper.isNetWorkConnectedType(context.getApplicationContext(), 0)) {
                        i3 = WifiHelper.STATE_NETWORK_NOT_OPEN;
                    }
                    this.mWifiHelper.notifyWifiState(i3);
                }
                break;
            case 1:
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI)).getConnectionInfo();
                if (networkInfo != null) {
                    Logcat.w(this.tag, "networkInfo : " + networkInfo);
                    if (networkInfo.getDetailedState() == NetworkInfo.DetailedState.CONNECTED) {
                        if (networkInfo.getType() != 1) {
                            Logcat.e(this.tag, "networkType is not TYPE_WIFI");
                            this.mWifiHelper.notifyWifiState(WifiHelper.STATE_NETWORK_TYPE_IS_MOBILE);
                        } else if (connectionInfo == null || TextUtils.isEmpty(connectionInfo.getSSID())) {
                            String str = this.tag;
                            StringBuilder sb2 = new StringBuilder("wifiInfo is  empty or ssid is ");
                            sb2.append(connectionInfo == null ? TmpConstant.GROUP_ROLE_UNKNOWN : connectionInfo.toString());
                            Logcat.e(str, sb2.toString());
                            this.mWifiHelper.notifyWifiState(WifiHelper.STATE_WIFI_INFO_EMPTY);
                        } else {
                            this.mWifiHelper.notifyWifiConnect(connectionInfo);
                        }
                    }
                } else {
                    Logcat.e(this.tag, "networkInfo is null");
                    this.mWifiHelper.notifyWifiState(WifiHelper.STATE_NETWORK_INFO_EMPTY);
                }
                break;
            case 2:
                SupplicantState supplicantState = (SupplicantState) intent.getParcelableExtra("newState");
                int intExtra = intent.getIntExtra("supplicantError", -1);
                Logcat.i(this.tag, "supplicantError=" + intExtra + ", state=" + supplicantState);
                if (SupplicantState.DISCONNECTED.equals(supplicantState) && intExtra == 1) {
                    this.mWifiHelper.notifyWifiState(WifiHelper.STATE_WIFI_PWD_NOT_MATCH);
                    break;
                }
                break;
        }
    }
}
