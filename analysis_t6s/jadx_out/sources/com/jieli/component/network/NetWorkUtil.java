package com.jieli.component.network;

import com.jieli.component.Logcat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetWorkUtil {
    public static final String ACTION_JIELI_NET_WORK_STATE_CHANGE = "jieli_network_state_Change";
    private static final String[] ADDRESSES = {"www.baidu.com", "www.qq.com", "www.aliyun.com", "www.fmprc.gov.cn"};
    public static final String EXTRA_DATA_NETWORK_IS_AVAILABLE = "isavailable";
    public static final String EXTRA_DATA_NETWORK_MODE = "networkmode";
    public static final int MOBILE_MODE = 2;
    public static final int UNKONW_MODE = 0;
    public static final int WIFI_MODE = 1;
    private static Thread mWorkThread = null;
    private static final String tag = "NetWorkUtil";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface NetStateCheckCallback {
        void onBack(boolean z10);
    }

    public static boolean checkNetworkIsAvailable() {
        int i3 = 0;
        while (true) {
            try {
                String[] strArr = ADDRESSES;
                if (i3 >= strArr.length) {
                    break;
                }
                boolean zCheckNetworkIsAvailable = checkNetworkIsAvailable(strArr[i3]);
                if (zCheckNetworkIsAvailable) {
                    return zCheckNetworkIsAvailable;
                }
                i3++;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public static boolean checkNetworkIsAvailable(String str) {
        Process processExec = null;
        int iWaitFor = -1;
        try {
            try {
                processExec = Runtime.getRuntime().exec("/system/bin/ping  -c 1 -w 1000 " + str);
                for (int i3 = 0; i3 < 5; i3++) {
                    long time = new Date().getTime();
                    iWaitFor = processExec.waitFor();
                    Logcat.d(tag, "-checkNetworkIsAvailable-->address=" + str + "\ttake time=" + (new Date().getTime() - time) + "\tstate:" + iWaitFor + "\ti=" + i3);
                    if (iWaitFor == 0) {
                        break;
                    }
                    Thread.sleep(i3 * 20);
                }
                if (processExec != null) {
                    processExec.destroy();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                if (processExec != null) {
                }
            }
            return iWaitFor == 0;
        } catch (Throwable th) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th;
        }
    }

    public static void checkNetworkIsAvailable(final NetStateCheckCallback netStateCheckCallback) {
        if (mWorkThread == null) {
            Thread thread = new Thread() { // from class: com.jieli.component.network.NetWorkUtil.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    boolean z10 = false;
                    for (String str : NetWorkUtil.ADDRESSES) {
                        if (NetWorkUtil.checkNetworkIsAvailable(str)) {
                            z10 = true;
                            break;
                        }
                    }
                    netStateCheckCallback.onBack(z10);
                    Thread unused = NetWorkUtil.mWorkThread = null;
                }
            };
            mWorkThread = thread;
            thread.start();
        }
    }
}
