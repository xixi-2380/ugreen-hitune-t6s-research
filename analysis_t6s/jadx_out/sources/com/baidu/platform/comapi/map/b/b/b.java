package com.baidu.platform.comapi.map.b.b;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.b.f;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.baidu.platform.comapi.map.b.a.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList<com.baidu.platform.comapi.map.b.a.C0106a> f18841a = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f18842b;
    private MapController c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f18844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18845f;

    public b(MapController mapController) {
        f fVar = new f();
        this.f18842b = fVar;
        this.f18843d = false;
        this.c = mapController;
        this.f18845f = fVar.f18871b / 3;
    }

    private void c(com.baidu.platform.comapi.map.b.a.b bVar) {
        if (this.f18841a.size() < 5) {
            this.f18841a.addLast(bVar.c);
            this.f18842b.a(bVar.f18833d);
        } else if (!this.f18843d && this.f18841a.size() == 5 && a()) {
            d(bVar);
        }
    }

    private void d(com.baidu.platform.comapi.map.b.a.b bVar) {
        if (this.c.isOverlookGestureEnable()) {
            this.f18844e.a(bVar, (Pair<com.baidu.platform.comapi.map.b.a.d, com.baidu.platform.comapi.map.b.a.d>) null);
            c cVar = new c(this.c);
            this.f18844e = cVar;
            cVar.a(bVar);
        }
    }

    @Override // com.baidu.platform.comapi.map.b.a.b.a
    public boolean a(com.baidu.platform.comapi.map.b.a.b bVar) {
        this.f18841a.clear();
        this.f18842b.a();
        this.f18844e = new d(this.c);
        this.f18843d = false;
        return true;
    }

    @Override // com.baidu.platform.comapi.map.b.a.b.a
    public boolean b(com.baidu.platform.comapi.map.b.a.b bVar) {
        Pair<com.baidu.platform.comapi.map.b.a.d, com.baidu.platform.comapi.map.b.a.d> pairC = this.f18842b.c();
        this.f18842b.b();
        this.f18844e.a(bVar, pairC);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.b.a.b.a
    public boolean a(com.baidu.platform.comapi.map.b.a.b bVar, MotionEvent motionEvent) {
        c(bVar);
        if (this.f18841a.size() == 1) {
            this.f18844e.a(bVar);
        }
        this.f18844e.a(bVar, motionEvent);
        return true;
    }

    private boolean a() {
        int iA;
        double dA;
        this.f18843d = true;
        Iterator<com.baidu.platform.comapi.map.b.a.C0106a> it = this.f18841a.iterator();
        while (it.hasNext()) {
            double dA2 = com.baidu.platform.comapi.map.b.a.d.a(com.baidu.platform.comapi.map.b.a.f18817a.c(), it.next().c());
            if (Math.abs(dA2) > 45.0d && Math.abs(dA2) < 135.0d) {
                return false;
            }
        }
        Pair<com.baidu.platform.comapi.map.b.a.d, com.baidu.platform.comapi.map.b.a.d> pairC = this.f18842b.c();
        com.baidu.platform.comapi.map.b.a.d dVar = (com.baidu.platform.comapi.map.b.a.d) pairC.first;
        com.baidu.platform.comapi.map.b.a.d dVar2 = (com.baidu.platform.comapi.map.b.a.d) pairC.second;
        boolean z10 = Math.abs(dVar.f18826b) > ((double) this.f18845f) && Math.abs(dVar2.f18826b) > ((double) this.f18845f);
        com.baidu.platform.comapi.map.b.a.C0106a first = this.f18841a.getFirst();
        com.baidu.platform.comapi.map.b.a.C0106a last = this.f18841a.getLast();
        com.baidu.platform.comapi.map.b.a.C0106a c0106a = new com.baidu.platform.comapi.map.b.a.C0106a(last.f18819a, first.f18819a);
        com.baidu.platform.comapi.map.b.a.C0106a c0106a2 = new com.baidu.platform.comapi.map.b.a.C0106a(last.f18820b, first.f18820b);
        if (dVar.f18826b > 0.0d && dVar2.f18826b > 0.0d) {
            com.baidu.platform.comapi.map.b.a.d dVarC = c0106a.c();
            com.baidu.platform.comapi.map.b.a.C0106a c0106a3 = com.baidu.platform.comapi.map.b.a.c;
            iA = (int) com.baidu.platform.comapi.map.b.a.d.a(dVarC, c0106a3.c());
            dA = com.baidu.platform.comapi.map.b.a.d.a(c0106a2.c(), c0106a3.c());
        } else {
            com.baidu.platform.comapi.map.b.a.d dVarC2 = c0106a.c();
            com.baidu.platform.comapi.map.b.a.C0106a c0106a4 = com.baidu.platform.comapi.map.b.a.f18818b;
            iA = (int) com.baidu.platform.comapi.map.b.a.d.a(dVarC2, c0106a4.c());
            dA = com.baidu.platform.comapi.map.b.a.d.a(c0106a2.c(), c0106a4.c());
        }
        return z10 && (Math.abs(iA) < 40 && Math.abs((int) dA) < 40);
    }
}
