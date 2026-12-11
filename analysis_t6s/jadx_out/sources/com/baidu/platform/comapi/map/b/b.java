package com.baidu.platform.comapi.map.b;

import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.baidu.platform.comapi.map.b.a.a.InterfaceC0107a f18837a = new c(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MapController f18838b;
    private com.baidu.platform.comapi.map.b.a.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.baidu.platform.comapi.map.b.a.a f18839d;

    public b(MapController mapController) {
        this.f18838b = mapController;
        this.c = new com.baidu.platform.comapi.map.b.a.b(new com.baidu.platform.comapi.map.b.b.b(mapController));
        this.f18839d = new com.baidu.platform.comapi.map.b.a.a(this.f18837a, mapController);
    }

    public void a(MotionEvent motionEvent) {
        this.c.a(motionEvent);
        this.f18839d.a(motionEvent);
    }
}
