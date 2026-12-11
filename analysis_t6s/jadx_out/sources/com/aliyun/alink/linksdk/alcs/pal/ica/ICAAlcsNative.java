package com.aliyun.alink.linksdk.alcs.pal.ica;

import com.aliyun.alink.linksdk.alcs.api.ICAConnectListener;
import com.aliyun.alink.linksdk.alcs.api.ICADisconnectListener;
import com.aliyun.alink.linksdk.alcs.api.ICAMsgListener;
import com.aliyun.alink.linksdk.alcs.api.ICAProbeListener;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthParams;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAConnectParams;
import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAGroupReqMessage;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAInitData;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAReqMessage;
import com.aliyun.alink.linksdk.alcs.data.ica.ICARspMessage;
import com.aliyun.alink.linksdk.alcs.data.ica.ICASubMessage;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAUTConnectListener;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAUTPointEx;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICAAlcsNative {
    public static final int ALCS_DISCOVERY_TYPE_FINISH = 0;
    public static final int ALCS_DISCOVERY_TYPE_FOUND = 1;
    public static final int ALCS_MSG_CODE_DELETE = 4;
    public static final int ALCS_MSG_CODE_GET = 1;
    public static final int ALCS_MSG_CODE_POST = 2;
    public static final int ALCS_MSG_CODE_PUT = 3;
    public static final int ALCS_MSG_TYPE_ACK = 2;
    public static final int ALCS_MSG_TYPE_CON = 0;
    public static final int ALCS_MSG_TYPE_NON = 1;
    public static final int ALCS_MSG_TYPE_RST = 3;
    public static final int ALCS_RESULT_DUPLICATE = 5;
    public static final int ALCS_RESULT_FAIL = 1;
    public static final int ALCS_RESULT_INSUFFICIENT_MEM = 2;
    public static final int ALCS_RESULT_INVALIDPARAM = 4;
    public static final int ALCS_RESULT_NOTFOUND = 3;
    public static final int ALCS_RESULT_OK = 0;
    public static final int ALCS_ROLE_BOTH = 2;
    public static final int ALCS_ROLE_CLIENT = 0;
    public static final int ALCS_ROLE_SERVER = 1;
    private static final String TAG = "[alcs_coap_sdk]ICAAlcsNative";

    static {
        System.loadLibrary("coap");
    }

    public static void connectDevice(String str, int i3, ICAConnectParams iCAConnectParams, ICAConnectListener iCAConnectListener) {
        ICADeviceInfo iCADeviceInfo = iCAConnectParams.deviceInfo;
        ICAUTConnectListener iCAUTConnectListener = new ICAUTConnectListener(iCAConnectListener, new ICAUTPointEx(iCADeviceInfo.productKey, iCADeviceInfo.deviceName));
        int iConnectDeviceNative = connectDeviceNative(str, i3, iCAConnectParams.deviceInfo, iCAConnectParams.authInfo, iCAUTConnectListener);
        ALog.d(TAG, "connectDevice ret:" + iConnectDeviceNative + " listener:" + iCAConnectListener);
        if (iConnectDeviceNative >= 0 || iCAConnectListener == null) {
            return;
        }
        iCAUTConnectListener.onLoad(iConnectDeviceNative, "connect fail", iCAConnectParams.deviceInfo);
    }

    public static native int connectDeviceNative(String str, int i3, ICADeviceInfo iCADeviceInfo, ICAAuthParams iCAAuthParams, ICAConnectListener iCAConnectListener);

    public static void deInitPal() {
        deInitPalNative();
    }

    public static native void deInitPalNative();

    public static void disConnectDevice(ICADeviceInfo iCADeviceInfo) {
        disConnectDeviceNative(iCADeviceInfo);
    }

    public static native int disConnectDeviceNative(ICADeviceInfo iCADeviceInfo);

    public static boolean discoveryDevice(int i3, ICADiscoveryListener iCADiscoveryListener) {
        return discoveryDeviceNative(i3, iCADiscoveryListener) == 0;
    }

    public static native int discoveryDeviceNative(int i3, ICADiscoveryListener iCADiscoveryListener);

    public static void initPal(ICAInitData iCAInitData) {
        initPalNative(iCAInitData.deviceInfo, iCAInitData.role);
    }

    public static native int initPalNative(ICADeviceInfo iCADeviceInfo, int i3);

    public static boolean isDeviceOnline(ICADeviceInfo iCADeviceInfo) {
        return isDeviceOnlineNative(iCADeviceInfo);
    }

    public static native boolean isDeviceOnlineNative(ICADeviceInfo iCADeviceInfo);

    public static void probeDevice(String str, int i3, ICADeviceInfo iCADeviceInfo, ICAProbeListener iCAProbeListener) {
        int iProbeDeviceNative = probeDeviceNative(str, i3, iCADeviceInfo, iCAProbeListener);
        ALog.d(TAG, "probeDevice ret:" + iProbeDeviceNative + " listener:" + iCAProbeListener);
        if (iProbeDeviceNative >= 0 || iCAProbeListener == null) {
            return;
        }
        iCAProbeListener.onComplete(iCADeviceInfo, iProbeDeviceNative);
    }

    public static native int probeDeviceNative(String str, int i3, ICADeviceInfo iCADeviceInfo, ICAProbeListener iCAProbeListener);

    public static boolean regDeviceNotifyListener(ICADiscoveryListener iCADiscoveryListener) {
        return regDeviceNotifyListenerNative(iCADiscoveryListener) == 0;
    }

    public static native int regDeviceNotifyListenerNative(ICADiscoveryListener iCADiscoveryListener);

    public static boolean removeDeviceDisconnectListener(ICADeviceInfo iCADeviceInfo) {
        return removeDeviceDisconnectListenerNative(iCADeviceInfo);
    }

    public static native boolean removeDeviceDisconnectListenerNative(ICADeviceInfo iCADeviceInfo);

    public static boolean sendGroupRequest(ICAGroupReqMessage iCAGroupReqMessage, ICAAuthParams iCAAuthParams, ICAMsgListener iCAMsgListener) {
        int iSendGroupRequestNative = sendGroupRequestNative(iCAGroupReqMessage, iCAAuthParams, iCAMsgListener);
        if (iSendGroupRequestNative < 0 && iCAMsgListener != null) {
            iCAMsgListener.onLoad(new ICARspMessage(iSendGroupRequestNative));
        }
        return iSendGroupRequestNative == 0;
    }

    public static native int sendGroupRequestNative(ICAGroupReqMessage iCAGroupReqMessage, ICAAuthParams iCAAuthParams, ICAMsgListener iCAMsgListener);

    public static boolean sendRequest(ICAReqMessage iCAReqMessage, ICAMsgListener iCAMsgListener) {
        int iSendRequestNative = sendRequestNative(iCAReqMessage, iCAMsgListener);
        if (iSendRequestNative < 0 && iCAMsgListener != null) {
            iCAMsgListener.onLoad(new ICARspMessage(iSendRequestNative));
        }
        return iSendRequestNative == 0;
    }

    public static native int sendRequestNative(ICAReqMessage iCAReqMessage, ICAMsgListener iCAMsgListener);

    public static boolean sendResponse(ICARspMessage iCARspMessage, int i3, ICAMsgListener iCAMsgListener) {
        int iSendResponseNative = sendResponseNative(iCARspMessage, i3, iCAMsgListener);
        if (iSendResponseNative < 0 && iCAMsgListener != null) {
            iCAMsgListener.onLoad(new ICARspMessage(iSendResponseNative));
        }
        return iSendResponseNative == 0;
    }

    public static native int sendResponseNative(ICARspMessage iCARspMessage, int i3, ICAMsgListener iCAMsgListener);

    public static boolean setDeviceDisconnectListener(ICADeviceInfo iCADeviceInfo, ICADisconnectListener iCADisconnectListener) {
        return setDeviceDisconnectListenerNative(iCADeviceInfo, iCADisconnectListener);
    }

    public static native boolean setDeviceDisconnectListenerNative(ICADeviceInfo iCADeviceInfo, ICADisconnectListener iCADisconnectListener);

    public static boolean stopDiscoveryDevice() {
        return stopDiscoveryDeviceNative() == 0;
    }

    public static native int stopDiscoveryDeviceNative();

    public static boolean subcribe(ICASubMessage iCASubMessage, ICAMsgListener iCAMsgListener, ICAMsgListener iCAMsgListener2) {
        int iSubcribeNative = subcribeNative(iCASubMessage, iCAMsgListener, iCAMsgListener2);
        if (iSubcribeNative < 0 && iCAMsgListener != null) {
            iCAMsgListener.onLoad(new ICARspMessage(iSubcribeNative));
        }
        return iSubcribeNative == 0;
    }

    public static native int subcribeNative(ICASubMessage iCASubMessage, ICAMsgListener iCAMsgListener, ICAMsgListener iCAMsgListener2);

    public static boolean unregDeviceNotifyListener() {
        return regDeviceNotifyListenerNative(null) == 0;
    }

    public static boolean unsubcribe(ICASubMessage iCASubMessage, ICAMsgListener iCAMsgListener) {
        int iUnsubcribeNative = unsubcribeNative(iCASubMessage, iCAMsgListener);
        if (iUnsubcribeNative < 0 && iCAMsgListener != null) {
            iCAMsgListener.onLoad(new ICARspMessage(iUnsubcribeNative));
        }
        return iUnsubcribeNative == 0;
    }

    public static native int unsubcribeNative(ICASubMessage iCASubMessage, ICAMsgListener iCAMsgListener);
}
