package com.aliyun.alink.linksdk.tmp.connect.b.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.tmp.listener.IDevStateChangeListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements IConnectNotifyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15453a = "[Tmp]CmpNotifyManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Map<Integer, Map<String, Map<String, IConnectNotifyListener>>> f15454b;
    protected Map<String, Map<Integer, IDevStateChangeListener>> c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static b f15455a = new b();
    }

    public static b a() {
        return a.f15455a;
    }

    public void b(String str, IDevStateChangeListener iDevStateChangeListener) {
        Map<Integer, IDevStateChangeListener> map = this.c.get(str);
        if (map == null) {
            return;
        }
        map.remove(Integer.valueOf(iDevStateChangeListener.hashCode()));
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onConnectStateChange(String str, ConnectState connectState) {
        ALog.d(f15453a, "onConnectStateChange s:" + str + " connectState:" + connectState);
        Map<Integer, IDevStateChangeListener> map = this.c.get(str);
        if (map == null || map.isEmpty()) {
            ALog.d(f15453a, "onConnectStateChange devStateChangeListeners null");
            return;
        }
        Iterator it = new HashMap(map).entrySet().iterator();
        while (it.hasNext()) {
            ((IDevStateChangeListener) ((Map.Entry) it.next()).getValue()).onDevStateChange(TmpEnum.DeviceState.createConnectState(connectState));
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onNotify(String str, String str2, AMessage aMessage) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ALog.w(f15453a, "onNotify null");
            return;
        }
        String strA = a(str, str2);
        Map<Integer, Map<String, Map<String, IConnectNotifyListener>>> map = this.f15454b;
        if (map == null || map.isEmpty()) {
            ALog.w(f15453a, "mNotifyHandlerList null");
            return;
        }
        Iterator<Map.Entry<Integer, Map<String, Map<String, IConnectNotifyListener>>>> it = this.f15454b.entrySet().iterator();
        while (it.hasNext()) {
            Map<String, IConnectNotifyListener> map2 = it.next().getValue().get(str);
            if (map2 != null) {
                IConnectNotifyListener iConnectNotifyListener = map2.get(strA);
                ALog.d(f15453a, "onNotify handler:" + iConnectNotifyListener + " realTopic:" + strA);
                if (iConnectNotifyListener != null) {
                    iConnectNotifyListener.onNotify(str, strA, aMessage);
                }
            }
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public boolean shouldHandle(String str, String str2) {
        androidx.media3.common.d.z("shouldHandle connectId:", str, " topic:", str2, f15453a);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ALog.w(f15453a, "shouldHandle null");
            return false;
        }
        Map<Integer, Map<String, Map<String, IConnectNotifyListener>>> map = this.f15454b;
        if (map != null && !map.isEmpty()) {
            return true;
        }
        ALog.w(f15453a, "mNotifyHandlerList empty");
        return false;
    }

    private b() {
        this.f15454b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        ALog.d(f15453a, "CmpNotifyManager registerNofityListener getPersistentConnectId,getAlcsDiscoveryConnectId,getAlcsServerConnectId");
        ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getPersistentConnectId(), this);
        ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getAlcsDiscoveryConnectId(), this);
        ConnectSDK.getInstance().registerNofityListener(ConnectSDK.getInstance().getAlcsServerConnectId(), this);
    }

    public String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (str.equalsIgnoreCase(ConnectSDK.getInstance().getPersistentConnectId())) {
            if (str2.contains(TmpConstant.MQTT_TOPIC_PREFIX)) {
                return str2.substring(str2.indexOf(TmpConstant.MQTT_TOPIC_PREFIX));
            }
            if (str2.contains(TmpConstant.MQTT_NOTIFY_TOPIC_PREFIX)) {
                return str2.substring(str2.indexOf(TmpConstant.MQTT_NOTIFY_TOPIC_PREFIX));
            }
        }
        return str2;
    }

    public void a(String str, IDevStateChangeListener iDevStateChangeListener) {
        Map<Integer, IDevStateChangeListener> concurrentHashMap = this.c.get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.c.put(str, concurrentHashMap);
        }
        concurrentHashMap.put(Integer.valueOf(iDevStateChangeListener.hashCode()), iDevStateChangeListener);
    }

    public void a(int i3, String str, String str2, IConnectNotifyListener iConnectNotifyListener) {
        StringBuilder sbO = androidx.media3.common.d.o("addHandler connectId:", str, " topic:", str2, " handler:");
        sbO.append(iConnectNotifyListener);
        sbO.append(" ownerId:");
        sbO.append(i3);
        ALog.d(f15453a, sbO.toString());
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Map<String, Map<String, IConnectNotifyListener>> concurrentHashMap = this.f15454b.get(Integer.valueOf(i3));
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>();
                this.f15454b.put(Integer.valueOf(i3), concurrentHashMap);
            }
            Map<String, IConnectNotifyListener> map = concurrentHashMap.get(str);
            if (map == null) {
                map = new HashMap<>();
                concurrentHashMap.put(str, map);
            }
            map.put(str2, iConnectNotifyListener);
            return;
        }
        ALog.w(f15453a, "addHandler connectId or topic null");
    }

    public void a(int i3, String str, String str2) {
        Map<String, IConnectNotifyListener> map;
        StringBuilder sbO = androidx.media3.common.d.o("removeHandler connectId:", str, " topic:", str2, " ownerId:");
        sbO.append(i3);
        ALog.d(f15453a, sbO.toString());
        Map<String, Map<String, IConnectNotifyListener>> map2 = this.f15454b.get(Integer.valueOf(i3));
        if (map2 == null || (map = map2.get(str)) == null) {
            return;
        }
        map.remove(str2);
    }
}
