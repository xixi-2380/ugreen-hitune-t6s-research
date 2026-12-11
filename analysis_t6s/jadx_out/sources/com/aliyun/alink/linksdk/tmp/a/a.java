package com.aliyun.alink.linksdk.tmp.a;

import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15409a = "[Tmp]LocalDeviceListChangeNotifier";
    private static volatile a c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, InterfaceC0064a> f15410b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface InterfaceC0064a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f15411a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f15412b = 2;
        public static final int c = 3;

        void onDeviceListChange(int i3, DeviceBasicData deviceBasicData);
    }

    private a() {
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public void b(InterfaceC0064a interfaceC0064a) {
        if (interfaceC0064a == null) {
            ALog.e(f15409a, "addDeviceListChangeListener listChangeListener empty");
        } else {
            this.f15410b.remove(Integer.valueOf(interfaceC0064a.hashCode()));
        }
    }

    public void a(InterfaceC0064a interfaceC0064a) {
        if (interfaceC0064a == null) {
            ALog.e(f15409a, "addDeviceListChangeListener listChangeListener empty");
        } else {
            this.f15410b.put(Integer.valueOf(interfaceC0064a.hashCode()), interfaceC0064a);
        }
    }

    public void a(int i3, DeviceBasicData deviceBasicData) {
        Map<Integer, InterfaceC0064a> map = this.f15410b;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry entry : new HashMap(this.f15410b).entrySet()) {
            if (entry.getValue() != null) {
                ((InterfaceC0064a) entry.getValue()).onDeviceListChange(i3, deviceBasicData);
            }
        }
    }
}
