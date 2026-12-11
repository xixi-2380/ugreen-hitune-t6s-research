package com.baidu.platform.comapi.a;

import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.base.logstatistics.NALogStatistics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NALogStatistics f18596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<c> f18597b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f18598a = new d();
    }

    public static d a() {
        return a.f18598a;
    }

    private boolean b() {
        if (this.f18596a != null) {
            return true;
        }
        this.f18596a = new NALogStatistics();
        return true;
    }

    private d() {
        this.f18596a = null;
        this.f18597b = new ArrayList<>();
        b();
    }

    public void a(int i3, int i10, String str, Map<String, Object> map) {
        String json;
        if (map == null || map.size() <= 0) {
            json = null;
        } else {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.object();
            for (String str2 : map.keySet()) {
                jsonBuilder.key(str2).value(map.get(str2));
            }
            jsonBuilder.endObject();
            json = jsonBuilder.getJson();
        }
        a(i3, i10, str, json);
    }

    public boolean a(int i3, int i10, String str, String str2) {
        if (this.f18596a == null) {
            return false;
        }
        if (com.baidu.platform.comapi.b.e() || com.baidu.platform.comapi.b.g()) {
            a(new b(i3, i10, str, str2));
        }
        return this.f18596a.a(i3, i10, SysOSUtil.getInstance().getNetType(), str, str2);
    }

    public boolean a(b bVar) {
        ArrayList<c> arrayList = this.f18597b;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<c> it = this.f18597b.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        return false;
    }
}
