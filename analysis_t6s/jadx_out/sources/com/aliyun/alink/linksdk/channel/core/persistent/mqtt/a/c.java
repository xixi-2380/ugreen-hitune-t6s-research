package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.a;

import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static void a(String str, Map<String, String> map) {
        ALog.d("TrackUtils", "sendEvent() called with: eventName = [" + str + "], trackDataMap = [" + map + "]");
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    HashMap<String, String> mapA = a(map);
                    map.clear();
                    AUserTrack.record(str, mapA);
                    return;
                }
            } catch (Exception unused) {
                ALog.w("TrackUtils", "sendEvent AUserTrack.record failed.");
                return;
            }
        }
        ALog.d("TrackUtils", "sendEvent ignore, data empty.");
    }

    private static HashMap<String, String> a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        HashMap<String, String> map2 = new HashMap<>();
        map2.putAll(map);
        return map2;
    }
}
