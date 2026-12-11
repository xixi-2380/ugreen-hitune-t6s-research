package com.ugreen.uikit.dialog;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.flow.D0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* JADX INFO: renamed from: com.ugreen.uikit.dialog.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1718q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final WeakHashMap f29777i = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f29778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f29779b;
    public final LinkedHashSet c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1716o f29780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f29781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f29782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x0 f29783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f29784h;

    public C1718q() {
        y0 y0VarE = kotlinx.coroutines.D.e();
        this.f29778a = y0VarE;
        Zc.e eVar = kotlinx.coroutines.L.f35054a;
        this.f29779b = kotlinx.coroutines.D.c(G2.a.H(kotlinx.coroutines.internal.m.f35302a.f35075f, y0VarE));
        this.c = new LinkedHashSet();
        this.f29781e = new ArrayList();
        this.f29784h = new ConcurrentHashMap();
    }

    public static final void a(C1718q c1718q) {
        x0 x0Var = c1718q.f29783g;
        if (x0Var != null) {
            x0Var.a(null);
        }
        c1718q.f29783g = null;
        c1718q.f29780d = null;
        c1718q.f29781e.clear();
        c1718q.f29782f = null;
        c1718q.f29784h.clear();
        synchronized (c1718q.c) {
            c1718q.c.clear();
        }
        c1718q.f29778a.a(null);
    }

    public final void b() {
        Integer num;
        ArrayList<C1716o> arrayList = this.f29781e;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((C1716o) it.next()).f29770b);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((C1716o) it.next()).f29770b);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            for (C1716o c1716o : arrayList) {
                if (c1716o.f29770b == iIntValue) {
                    arrayList.remove(c1716o);
                    this.f29780d = c1716o;
                    e(c1716o);
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    public final void c(String str, boolean z10) {
        D0 d10;
        ConcurrentHashMap concurrentHashMap = this.f29784h;
        if (z10 && (d10 = (D0) concurrentHashMap.get(str)) != null) {
            d10.a(new C1723w());
        }
        concurrentHashMap.remove(str);
    }

    public final void d(p051dc.a aVar) {
        boolean zB;
        try {
            zB = kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper());
        } catch (Exception unused) {
            zB = true;
        }
        if (zB) {
            aVar.invoke();
        } else {
            kotlin.reflect.full.a.U(this.f29779b, new DialogPriorityManager$runOnMain$1(aVar, null));
        }
    }

    public final void e(C1716o c1716o) {
        x0 x0Var = this.f29783g;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f29783g = kotlin.reflect.full.a.U(this.f29779b, new DialogPriorityManager$startCollecting$1(c1716o, this, null));
    }
}
