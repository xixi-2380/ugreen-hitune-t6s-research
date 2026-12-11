package com.aliyun.alink.linksdk.alcs.coap;

import D0.c;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.coap.option.Option;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionSet;
import com.aliyun.alink.linksdk.alcs.coap.resources.AlcsCoAPResource;
import com.aliyun.alink.linksdk.alcs.coap.resources.Resource;
import com.aliyun.alink.linksdk.tools.ALog;
import java.net.InetAddress;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsCoAP {
    protected static final String TAG = "[alcs_coap_sdk]AlcsCoAP";
    protected static SparseArray<IAuthHandler> mAuthHandlerList;
    protected static Map<Long, AlcsCoAPContext> mContextList;
    protected static Map<Long, Map<Long, IAlcsCoAPReqHandler>> mReqHandlerList;
    protected static Map<String, AlcsCoAPResource> mResourceList;
    protected static AtomicInteger mUserData;

    static {
        System.loadLibrary("coap");
        mUserData = new AtomicInteger(0);
    }

    public AlcsCoAP() {
        if (mContextList == null) {
            mContextList = new HashMap();
        }
        if (mResourceList == null) {
            mResourceList = new HashMap();
        }
        if (mReqHandlerList == null) {
            mReqHandlerList = new HashMap();
        }
        if (mAuthHandlerList == null) {
            mAuthHandlerList = new SparseArray<>();
        }
    }

    public static IAlcsCoAPReqHandler getRequestCallback(long j, long j2) {
        StringBuilder sbV = o.v(j, "getRequestCallback coapContextId: ", " msgId:");
        sbV.append(j2);
        ALog.d(TAG, sbV.toString());
        Map<Long, IAlcsCoAPReqHandler> map = mReqHandlerList.get(Long.valueOf(j));
        if (map != null) {
            return map.get(Long.valueOf(j2));
        }
        ALog.e(TAG, "getRequestCallback not find context");
        return null;
    }

    public static void onClientAuthComplete(long j, String str, int i3, int i10, int i11) {
        ALog.d(TAG, "onClientAuthComplete contextId:" + j + " Ip:" + str + " port:" + i3 + " result:" + i11 + " userdata:" + i10);
        IAuthHandler iAuthHandler = mAuthHandlerList.get(i10);
        if (iAuthHandler != null) {
            iAuthHandler.onAuthResult(str, i3, i11);
        } else {
            ALog.e(TAG, "onClientAuthComplete error handler not found");
        }
        mAuthHandlerList.remove(i10);
    }

    public static void onRecvRequestHandler(long j, String str, String str2, int i3, AlcsCoAPRequest alcsCoAPRequest) {
        InetAddress byName;
        ALog.d(TAG, "onRecvRequestHandler test contextId:" + j + " resourceId:" + str + " Ip:" + str2 + " port:" + i3 + " request:" + alcsCoAPRequest);
        alcsCoAPRequest.setSourcePort(i3);
        try {
            byName = InetAddress.getByName(str2);
        } catch (Exception e10) {
            e10.printStackTrace();
            byName = null;
        }
        alcsCoAPRequest.setSource(byName);
        AlcsCoAPResource alcsCoAPResource = mResourceList.get(str);
        AlcsCoAPContext alcsCoAPContext = mContextList.get(Long.valueOf(j));
        if (alcsCoAPResource == null || alcsCoAPResource.getHandler() == null) {
            ALog.e(TAG, "onRecvRequestHandler callback error null");
        } else {
            alcsCoAPResource.getHandler().onRecRequest(alcsCoAPContext, alcsCoAPRequest);
        }
    }

    public static void onSendRequestComplete(long j, long j2, String str, int i3, int i10, AlcsCoAPResponse alcsCoAPResponse) {
        InetAddress byName;
        StringBuilder sbV = o.v(j, "onSendRequestComplete contextId:", " msgId:");
        sbV.append(j2);
        sbV.append(" Ip:");
        sbV.append(str);
        sbV.append(" port:");
        sbV.append(i3);
        sbV.append(" result:");
        sbV.append(i10);
        sbV.append(" response:");
        sbV.append(alcsCoAPResponse);
        ALog.d(TAG, sbV.toString());
        try {
            byName = InetAddress.getByName(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            byName = null;
        }
        if (alcsCoAPResponse != null) {
            alcsCoAPResponse.setSource(byName);
            alcsCoAPResponse.setSourcePort(i3);
        }
        AlcsCoAPContext alcsCoAPContext = mContextList.get(Long.valueOf(j));
        IAlcsCoAPReqHandler requestCallback = getRequestCallback(j, j2);
        if (requestCallback != null) {
            requestCallback.onReqComplete(alcsCoAPContext, i10, alcsCoAPResponse);
        } else {
            ALog.e(TAG, "onSendRequestComplete callback error null");
        }
    }

    public static void setLogLevelEx(int i3) {
        ALog.d(TAG, "setNativeLogLevel logLevel:" + i3);
        setLogLevelNative(i3);
    }

    public static native void setLogLevelNative(int i3);

    public boolean addAlcsSvrAccessKey(long j, String str, String str2) {
        boolean zAddSvrAccessKey = addSvrAccessKey(j, str, str2);
        ALog.d(TAG, "addAlcsSvrAccessKey coapContextId:" + j + " prefix:" + str + " ret:" + zAddSvrAccessKey);
        return zAddSvrAccessKey;
    }

    public native void addIntOption(long j, long j2, int i3, int i10);

    public native boolean addKey(String str, int i3, int i10, String str2);

    public native void addStringOption(long j, long j2, int i3, String str);

    public native boolean addSvrAccessKey(long j, String str, String str2);

    public native void alcsStart(long j);

    public native void alcsStop(long j);

    public native boolean authHasKey(long j, String str, int i3, String str2, String str3, String str4, String str5, int i10);

    public boolean authHasKey(long j, String str, int i3, String str2, String str3, String str4, String str5, IAuthHandler iAuthHandler) {
        int iIncrementAndGet = mUserData.incrementAndGet();
        StringBuilder sb2 = new StringBuilder("authHasKey coapContextId:");
        sb2.append(j);
        sb2.append(" ip:");
        sb2.append(str);
        sb2.append(" port:");
        sb2.append(i3);
        sb2.append(" userData:");
        sb2.append(iIncrementAndGet);
        c.C(sb2, " productKey:", str2, " deviceName:", str3);
        ALog.d(TAG, d.k(sb2, " accessKey:", str4, " accessToken:", str5));
        mAuthHandlerList.put(iIncrementAndGet, iAuthHandler);
        return authHasKey(j, str, i3, str2, str3, str4, str5, iIncrementAndGet);
    }

    public native boolean cancelMessage(long j, long j2);

    public native long createCoAPContext(AlcsCoAPContext alcsCoAPContext);

    public long createCoAPContext(AlcsCoAPContext alcsCoAPContext, AlcsCoAPResource alcsCoAPResource) {
        long jCreateNewCoAPContext = createNewCoAPContext(alcsCoAPContext);
        registerAllResource(jCreateNewCoAPContext, alcsCoAPResource, null, null);
        return jCreateNewCoAPContext;
    }

    public long createNewCoAPContext(AlcsCoAPContext alcsCoAPContext) {
        if (alcsCoAPContext == null) {
            ALog.e(TAG, "createNewCoAPContext error context null");
            return -1L;
        }
        long contextByPort = getContextByPort(alcsCoAPContext.getPort());
        if (contextByPort != 0) {
            alcsCoAPContext.mContextId = contextByPort;
            return contextByPort;
        }
        long jCreateCoAPContext = createCoAPContext(alcsCoAPContext);
        alcsCoAPContext.setContextId(jCreateCoAPContext);
        mContextList.put(Long.valueOf(jCreateCoAPContext), alcsCoAPContext);
        return jCreateCoAPContext;
    }

    public long freeCoAPContext(long j) {
        mContextList.remove(Long.valueOf(j));
        freeContext(j);
        return j;
    }

    public native void freeContext(long j);

    public long getContextByPort(int i3) {
        Map<Long, AlcsCoAPContext> map = mContextList;
        long jLongValue = 0;
        if (map == null) {
            ALog.e(TAG, "getContextByPort mContextList empty");
            return 0L;
        }
        for (Map.Entry<Long, AlcsCoAPContext> entry : map.entrySet()) {
            if (entry.getValue().getPort() == i3) {
                jLongValue = entry.getKey().longValue();
                break;
            }
        }
        ALog.d(TAG, "getContextByPort port:" + i3 + " contextId:" + jLongValue);
        return jLongValue;
    }

    public native boolean initAuth(long j, String str, String str2, int i3);

    public void initOptionSet(long j, long j2, OptionSet optionSet) {
        List<Option> listAsSortedList;
        if (optionSet == null || (listAsSortedList = optionSet.asSortedList()) == null || listAsSortedList.isEmpty()) {
            return;
        }
        for (Option option : listAsSortedList) {
            if (TextUtils.isEmpty(option.getStringValue())) {
                ALog.e(TAG, "initOptionSet stringvalue empty");
            } else {
                addStringOption(j, j2, option.getNumber(), option.getStringValue());
            }
        }
    }

    public native long initRequest(long j, AlcsCoAPRequest alcsCoAPRequest);

    public native long initResponse(long j, AlcsCoAPResponse alcsCoAPResponse);

    public boolean isServerDevOnline(long j, String str, int i3, String str2, String str3) {
        boolean zIsServerOnLine = isServerOnLine(j, str, i3, str2, str3);
        ALog.d(TAG, "isServerDevOnline coapContextId:" + j + " ip:" + str + " port:" + i3 + " pk:" + str2 + " dn:" + str3 + " ret:" + zIsServerOnLine);
        return zIsServerOnLine;
    }

    public native boolean isServerOnLine(long j, String str, int i3, String str2, String str3);

    public native boolean notifyObserve(long j, String str, byte[] bArr);

    public void putRequestCallback(long j, long j2, IAlcsCoAPReqHandler iAlcsCoAPReqHandler) {
        StringBuilder sbV = o.v(j, "putRequestCallback coapContextId: ", " msgId:");
        sbV.append(j2);
        ALog.d(TAG, sbV.toString());
        Map<Long, IAlcsCoAPReqHandler> map = mReqHandlerList.get(Long.valueOf(j));
        if (map == null) {
            map = new HashMap<>();
            mReqHandlerList.put(Long.valueOf(j), map);
        }
        map.put(Long.valueOf(j2), iAlcsCoAPReqHandler);
    }

    public void registerAllResource(long j, AlcsCoAPResource alcsCoAPResource, String str, String str2) {
        if (alcsCoAPResource == null || TextUtils.isEmpty(alcsCoAPResource.getPath())) {
            ALog.e(TAG, "registerAllResource resource null");
            return;
        }
        registerResource(j, alcsCoAPResource, str, str2);
        mResourceList.put(alcsCoAPResource.getPath(), alcsCoAPResource);
        Collection<Resource> children = alcsCoAPResource.getChildren();
        if (children == null || children.isEmpty()) {
            return;
        }
        Iterator<Resource> it = children.iterator();
        while (it.hasNext()) {
            registerResource(j, (AlcsCoAPResource) it.next(), str, str2);
        }
    }

    public native long registerResource(long j, AlcsCoAPResource alcsCoAPResource, String str, String str2);

    public boolean removeAlcsSvrKey(long j, String str) {
        boolean zRemoveSvrKey = removeSvrKey(j, str);
        ALog.d(TAG, "removeAlcsSvrKey coapContextId:" + j + " prefix:" + str + " ret:" + zRemoveSvrKey);
        return zRemoveSvrKey;
    }

    public native boolean removeKey(String str, int i3, int i10);

    public native boolean removeSvrKey(long j, String str);

    public native boolean sendAlcsRequest(long j, long j2, String str, int i3);

    public native boolean sendAlcsRequestSecure(long j, long j2, String str, int i3, String str2, String str3);

    public native boolean sendAlcsResponse(long j, long j2, String str, int i3);

    public native boolean sendAlcsResponseSecure(long j, long j2, String str, int i3, String str2, String str3);

    public boolean sendObserveResponse(long j, AlcsCoAPRequest alcsCoAPRequest, AlcsCoAPResponse alcsCoAPResponse) {
        ALog.d(TAG, "sendObserveResponse coapContextId:" + j);
        return notifyObserve(j, alcsCoAPRequest.getURI(), alcsCoAPResponse.getPayload());
    }

    public long sendRequest(long j, AlcsCoAPRequest alcsCoAPRequest, IAlcsCoAPReqHandler iAlcsCoAPReqHandler) {
        ALog.d(TAG, "sendRequest coapContextId:" + j + " requestCallback:" + iAlcsCoAPReqHandler);
        long jInitRequest = initRequest(j, alcsCoAPRequest);
        putRequestCallback(j, jInitRequest, iAlcsCoAPReqHandler);
        initOptionSet(j, jInitRequest, alcsCoAPRequest.getOptions());
        sendAlcsRequest(j, jInitRequest, alcsCoAPRequest.getDestination().getHostAddress(), alcsCoAPRequest.getDestinationPort());
        unInitMessage(j, jInitRequest);
        return jInitRequest;
    }

    public long sendRequestS(long j, AlcsCoAPRequest alcsCoAPRequest, String str, String str2, IAlcsCoAPReqHandler iAlcsCoAPReqHandler) {
        ALog.d(TAG, "sendRequests coapContextId:" + j + " requestCallback:" + iAlcsCoAPReqHandler);
        long jInitRequest = initRequest(j, alcsCoAPRequest);
        putRequestCallback(j, jInitRequest, iAlcsCoAPReqHandler);
        initOptionSet(j, jInitRequest, alcsCoAPRequest.getOptions());
        sendAlcsRequestSecure(j, jInitRequest, alcsCoAPRequest.getDestination().getHostAddress(), alcsCoAPRequest.getDestinationPort(), str, str2);
        unInitMessage(j, jInitRequest);
        return jInitRequest;
    }

    public boolean sendResponse(long j, AlcsCoAPResponse alcsCoAPResponse) {
        long jInitResponse = initResponse(j, alcsCoAPResponse);
        StringBuilder sbV = o.v(j, "sendResponse coapContextId:", " msgId:");
        sbV.append(jInitResponse);
        ALog.d(TAG, sbV.toString());
        initOptionSet(j, jInitResponse, alcsCoAPResponse.getOptions());
        sendAlcsResponse(j, jInitResponse, alcsCoAPResponse.getDestination().getHostAddress(), alcsCoAPResponse.getDestinationPort());
        unInitMessage(j, jInitResponse);
        return true;
    }

    public boolean sendResponseS(long j, AlcsCoAPResponse alcsCoAPResponse, String str, String str2) {
        ALog.d(TAG, "sendResponse coapContextId:" + j);
        long jInitResponse = initResponse(j, alcsCoAPResponse);
        initOptionSet(j, jInitResponse, alcsCoAPResponse.getOptions());
        sendAlcsResponseSecure(j, jInitResponse, alcsCoAPResponse.getDestination().getHostAddress(), alcsCoAPResponse.getDestinationPort(), str, str2);
        unInitMessage(j, jInitResponse);
        return true;
    }

    public void setLogLevel(int i3) {
        ALog.d(TAG, "setNativeLogLevel logLevel:" + i3);
        setLogLevelNative(i3);
    }

    public native void unInitMessage(long j, long j2);

    public native long unRegisterResource(long j, String str);

    public void unRegisterResource(long j, AlcsCoAPResource alcsCoAPResource) {
        unRegisterResourceByPath(j, alcsCoAPResource.getPath());
    }

    public long unRegisterResourceByPath(long j, String str) {
        ALog.d(TAG, "unRegisterResourceByPath contextId:" + j + " path:" + str);
        return unRegisterResource(j, str);
    }

    public boolean updateAlcsSvrBlackList(long j, String str) {
        boolean zUpdateSvrBlackList = updateSvrBlackList(j, str);
        ALog.d(TAG, "updateAlcsSvrBlackList coapContextId:" + j + " blackList:" + str);
        return zUpdateSvrBlackList;
    }

    public native boolean updateSvrBlackList(long j, String str);

    public void registerAllResource(long j, AlcsCoAPResource alcsCoAPResource) {
        registerAllResource(j, alcsCoAPResource, null, null);
    }
}
