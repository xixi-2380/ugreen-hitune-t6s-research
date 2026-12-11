package com.aliyun.alink.linksdk.tmp.device.d;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.listener.IDiscoveryDeviceStateChangeListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15687a = "[Tmp]DiscoveryDeviceStateMgr";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, IDiscoveryDeviceStateChangeListener> f15688b;

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.device.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0072a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static a f15689a = new a();

        private C0072a() {
        }
    }

    public static a a() {
        return C0072a.f15689a;
    }

    public void b(IDiscoveryDeviceStateChangeListener iDiscoveryDeviceStateChangeListener) {
        ALog.d(f15687a, "removeDiscoveryDeviceStateChangeListener listener:" + iDiscoveryDeviceStateChangeListener);
        if (iDiscoveryDeviceStateChangeListener == null) {
            return;
        }
        this.f15688b.remove(Integer.valueOf(iDiscoveryDeviceStateChangeListener.hashCode()));
    }

    private a() {
        this.f15688b = new ConcurrentHashMap();
    }

    public void a(IDiscoveryDeviceStateChangeListener iDiscoveryDeviceStateChangeListener) {
        ALog.d(f15687a, "addDiscoveryDeviceStateChangeListener listener:" + iDiscoveryDeviceStateChangeListener);
        if (iDiscoveryDeviceStateChangeListener == null) {
            return;
        }
        this.f15688b.put(Integer.valueOf(iDiscoveryDeviceStateChangeListener.hashCode()), iDiscoveryDeviceStateChangeListener);
    }

    public void a(DeviceBasicData deviceBasicData, TmpEnum.DiscoveryDeviceState discoveryDeviceState) {
        StringBuilder sb2 = new StringBuilder("onDiscoveryDeviceStateChange basicData:");
        sb2.append(deviceBasicData == null ? "" : deviceBasicData.toString());
        sb2.append(" state:");
        sb2.append(discoveryDeviceState);
        sb2.append(" mDiscoveryDevStateChangeListenerList:");
        sb2.append(this.f15688b);
        ALog.d(f15687a, sb2.toString());
        Map<Integer, IDiscoveryDeviceStateChangeListener> map = this.f15688b;
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<Integer, IDiscoveryDeviceStateChangeListener>> it = this.f15688b.entrySet().iterator();
            while (it.hasNext()) {
                IDiscoveryDeviceStateChangeListener value = it.next().getValue();
                if (value != null) {
                    value.onDiscoveryDeviceStateChange(deviceBasicData, discoveryDeviceState);
                }
            }
            return;
        }
        ALog.w(f15687a, "onDiscoveryDeviceStateChange mDiscoveryDevStateChangeListenerList empty");
    }
}
