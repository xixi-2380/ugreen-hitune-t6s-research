package com.baidu.platform.comapi.map.b.a;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.b.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.baidu.platform.comapi.map.b.a.C0106a f18831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.platform.comapi.map.b.a.C0106a f18832b;
    public com.baidu.platform.comapi.map.b.a.C0106a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MotionEvent f18833d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f18835f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f18834e = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18836g = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        boolean a(b bVar);

        boolean a(b bVar, MotionEvent motionEvent);

        boolean b(b bVar);
    }

    public b(a aVar) {
        this.f18835f = aVar;
    }

    private void b() {
        this.f18834e.b();
        this.f18836g = false;
        this.f18835f.b(this);
    }

    private void c(MotionEvent motionEvent) {
        com.baidu.platform.comapi.map.b.a.C0106a c0106aA = com.baidu.platform.comapi.map.b.a.C0106a.a(motionEvent);
        com.baidu.platform.comapi.map.b.a.C0106a c0106a = this.c;
        if (c0106a == null) {
            c0106a = c0106aA;
        }
        this.f18832b = c0106a;
        this.c = c0106aA;
        if (this.f18831a == null) {
            this.f18831a = c0106aA;
        }
    }

    public void a(MotionEvent motionEvent) {
        this.f18833d = motionEvent;
        int action = motionEvent.getAction();
        if (action == 2) {
            if (this.f18836g) {
                b(motionEvent);
                return;
            } else {
                if (motionEvent.getPointerCount() == 2) {
                    a();
                    return;
                }
                return;
            }
        }
        if (action != 6) {
            if (action == 261) {
                if (this.f18836g) {
                    return;
                }
                a();
                return;
            } else if (action != 262) {
                return;
            }
        }
        if (this.f18836g) {
            b();
        }
    }

    private void b(MotionEvent motionEvent) {
        this.f18834e.a(motionEvent);
        Pair<com.baidu.platform.comapi.map.b.a.d, com.baidu.platform.comapi.map.b.a.d> pairC = this.f18834e.c();
        if (motionEvent.getPointerCount() == 2) {
            if (Math.abs(((com.baidu.platform.comapi.map.b.a.d) pairC.first).f18825a) > 0.0d || Math.abs(((com.baidu.platform.comapi.map.b.a.d) pairC.first).f18826b) > 0.0d || Math.abs(((com.baidu.platform.comapi.map.b.a.d) pairC.second).f18825a) > 0.0d || Math.abs(((com.baidu.platform.comapi.map.b.a.d) pairC.second).f18826b) > 0.0d) {
                c(motionEvent);
                this.f18835f.a(this, motionEvent);
            }
        }
    }

    private void a() {
        this.f18834e.a();
        this.f18831a = null;
        this.f18832b = null;
        this.c = null;
        this.f18836g = true;
        this.f18835f.a(this);
    }
}
