package com.facebook.imagepipeline.producers;

import com.alibaba.sdk.android.oss.common.OSSHeaders;
import com.facebook.common.internal.ImmutableSet;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1081e implements V {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ImmutableSet f20149m = ImmutableSet.of((Object[]) new String[]{"id", "uri_source"});

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f20150n = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.imagepipeline.request.b f20151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20152b;
    public final W c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageRequest$RequestLevel f20154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f20155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Priority f20157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20158i;
    public boolean j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final U2.i f20159l;

    public C1081e(com.facebook.imagepipeline.request.b bVar, String str, String str2, W w, Object obj, ImageRequest$RequestLevel imageRequest$RequestLevel, boolean z10, boolean z11, Priority priority, U2.i iVar) {
        this.f20151a = bVar;
        this.f20152b = str;
        HashMap map = new HashMap();
        this.f20155f = map;
        map.put("id", str);
        map.put("uri_source", bVar == null ? "null-request" : bVar.getSourceUri());
        this.c = w;
        this.f20153d = obj == null ? f20150n : obj;
        this.f20154e = imageRequest$RequestLevel;
        this.f20156g = z10;
        this.f20157h = priority;
        this.f20158i = z11;
        this.j = false;
        this.k = new ArrayList();
        this.f20159l = iVar;
    }

    public static void b(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1082f) it.next()).b();
        }
    }

    public static void c(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1082f) it.next()).c();
        }
    }

    public static void d(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1082f) it.next()).d();
        }
    }

    public final void a(AbstractC1082f abstractC1082f) {
        boolean z10;
        synchronized (this) {
            this.k.add(abstractC1082f);
            z10 = this.j;
        }
        if (z10) {
            abstractC1082f.a();
        }
    }

    public final void e() {
        ArrayList arrayList;
        synchronized (this) {
            if (this.j) {
                arrayList = null;
            } else {
                this.j = true;
                arrayList = new ArrayList(this.k);
            }
        }
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1082f) it.next()).a();
        }
    }

    public final synchronized boolean f() {
        return this.f20158i;
    }

    public final synchronized boolean g() {
        return this.f20156g;
    }

    public final void h(Object obj, String str) {
        if (f20149m.contains(str)) {
            return;
        }
        this.f20155f.put(str, obj);
    }

    public final void i(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            h(entry.getValue(), (String) entry.getKey());
        }
    }

    public final void j(String str, String str2) {
        HashMap map = this.f20155f;
        map.put(OSSHeaders.ORIGIN, str);
        map.put("origin_sub", str2);
    }
}
