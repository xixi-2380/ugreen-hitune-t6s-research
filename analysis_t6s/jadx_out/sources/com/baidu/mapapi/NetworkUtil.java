package com.baidu.mapapi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NetworkUtil {
    public static NetworkInfo getActiveNetworkInfo(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getCurrentNetMode(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return null;
        }
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo(context);
        int i3 = 0;
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() != 1) {
                if (Build.VERSION.SDK_INT <= 29) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        switch (telephonyManager.getNetworkType()) {
                            case 1:
                            case 2:
                                i3 = 6;
                                break;
                            case 3:
                            case 9:
                            case 10:
                            case 15:
                                i3 = 9;
                                break;
                            case 4:
                                i3 = 5;
                                break;
                            case 5:
                            case 6:
                            case 7:
                            case 12:
                                i3 = 7;
                                break;
                            case 8:
                                i3 = 8;
                                break;
                            case 11:
                                i3 = 2;
                                break;
                            case 13:
                                i3 = 4;
                                break;
                            case 14:
                                i3 = 10;
                                break;
                        }
                    } else {
                        return Integer.toString(0);
                    }
                } else {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
                        return "mobile";
                    }
                    boolean zHasTransport = networkCapabilities.hasTransport(1);
                    boolean zHasTransport2 = networkCapabilities.hasTransport(0);
                    boolean zHasTransport3 = networkCapabilities.hasTransport(3);
                    boolean zHasTransport4 = networkCapabilities.hasTransport(6);
                    boolean zHasTransport5 = networkCapabilities.hasTransport(4);
                    boolean zHasTransport6 = networkCapabilities.hasTransport(5);
                    if (zHasTransport) {
                        return "WIFI";
                    }
                    if (zHasTransport2) {
                        return "CELLULAR";
                    }
                    if (zHasTransport3) {
                        return "ETHERNET";
                    }
                    if (zHasTransport4) {
                        return "LoWPAN";
                    }
                    if (zHasTransport5) {
                        return "VPN";
                    }
                    return zHasTransport6 ? "WifiAware" : "mobile";
                }
            } else {
                i3 = 1;
            }
        }
        return Integer.toString(i3);
    }

    public static boolean initConnectState() {
        return true;
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            if (isWifiConnected(context)) {
                return true;
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean isWifiConnected(NetworkInfo networkInfo) {
        if (networkInfo != null) {
            try {
                return 1 == networkInfo.getType() && networkInfo.isConnected();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static void updateNetworkProxy(Context context) {
        SysUpdateObservable.getInstance().updateNetworkProxy(context);
    }

    public static boolean isWifiConnected(Context context) {
        ConnectivityManager connectivityManager;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && 1 == activeNetworkInfo.getType() && activeNetworkInfo.isConnected()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
