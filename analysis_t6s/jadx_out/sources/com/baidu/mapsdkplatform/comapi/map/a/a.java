package com.baidu.mapsdkplatform.comapi.map.a;

import com.baidu.platform.comapi.map.InnerOverlay;
import com.baidu.platform.comapi.map.j;
import com.baidu.platform.comapi.util.JsonBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a extends InnerOverlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<j> f18137a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f18142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18143i;

    public a() {
        super(36);
        this.f18138d = false;
        this.f18139e = 0;
        this.f18140f = 0;
        this.f18141g = 0;
        this.f18142h = true;
        this.f18137a = new ArrayList();
        this.f18143i = true;
    }

    public boolean a(j jVar) {
        synchronized (this.f18137a) {
            try {
                if (this.f18137a.contains(jVar)) {
                    return false;
                }
                boolean zAdd = this.f18137a.add(jVar);
                this.f18143i = zAdd;
                return zAdd;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void clear() {
        synchronized (this.f18137a) {
            this.f18137a.clear();
        }
        super.clear();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getData() {
        if (this.f18143i) {
            synchronized (this.f18137a) {
                try {
                    if (this.f18137a.size() == 0) {
                        return "";
                    }
                    JsonBuilder jsonBuilder = new JsonBuilder();
                    jsonBuilder.object();
                    jsonBuilder.key("dataset").arrayValue();
                    Iterator<j> it = this.f18137a.iterator();
                    while (it.hasNext()) {
                        jsonBuilder.objectValue(it.next().a());
                    }
                    jsonBuilder.endArrayValue();
                    jsonBuilder.key("startValue").value(0);
                    jsonBuilder.key("endValue").value(1);
                    if (this.f18138d) {
                        jsonBuilder.key("isNeedRouteAnimate").value(1);
                        jsonBuilder.key("durationTime").value(this.f18139e);
                        jsonBuilder.key("delayTime").value(this.f18140f);
                        jsonBuilder.key("easingCurve").value(this.f18141g);
                        this.f18138d = false;
                    } else {
                        jsonBuilder.key("isNeedRouteAnimate").value(0);
                        jsonBuilder.key("durationTime").value(0);
                        jsonBuilder.key("delayTime").value(0);
                        jsonBuilder.key("easingCurve").value(0);
                    }
                    if (this.f18142h) {
                        jsonBuilder.key("isRotateWhenTrack").value(1);
                    } else {
                        jsonBuilder.key("isRotateWhenTrack").value(0);
                    }
                    jsonBuilder.endObject();
                    setData(jsonBuilder.getJson());
                    this.f18143i = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return super.getData();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void setData(String str) {
        super.setData(str);
        this.f18143i = true;
    }

    public void a() {
        this.f18143i = true;
        UpdateOverlay();
    }

    public void a(boolean z10, int i3, int i10, int i11) {
        this.f18138d = z10;
        this.f18139e = i3;
        this.f18140f = i10;
        this.f18141g = i11;
    }

    public void a(boolean z10) {
        this.f18142h = z10;
    }
}
