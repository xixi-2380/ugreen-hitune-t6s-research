package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.facebook.common.util.TriState;
import com.facebook.imagepipeline.common.Priority;
import com.yalantis.ucrop.view.CropImageView;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f20114b = new CopyOnWriteArraySet();
    public Closeable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f20115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1081e f20117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V2.a f20118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1084h f20119h;

    public P(C1084h c1084h, Object obj) {
        this.f20119h = c1084h;
        this.f20113a = obj;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final boolean a(InterfaceC1088l interfaceC1088l, V v3) {
        P p3;
        Pair pairCreate = Pair.create(interfaceC1088l, v3);
        synchronized (this) {
            try {
                C1084h c1084h = this.f20119h;
                Object obj = this.f20113a;
                synchronized (c1084h) {
                    p3 = (P) c1084h.f20166a.get(obj);
                }
                if (p3 != this) {
                    return false;
                }
                this.f20114b.add(pairCreate);
                ArrayList arrayListK = k();
                ArrayList arrayListL = l();
                ArrayList arrayListJ = j();
                Closeable closeableC = this.c;
                float f10 = this.f20115d;
                int i3 = this.f20116e;
                C1081e.c(arrayListK);
                C1081e.d(arrayListL);
                C1081e.b(arrayListJ);
                synchronized (pairCreate) {
                    try {
                        synchronized (this) {
                            try {
                                if (closeableC != this.c) {
                                    closeableC = null;
                                } else if (closeableC != null) {
                                    closeableC = this.f20119h.c(closeableC);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (closeableC != null) {
                            if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                ((AbstractC1079c) interfaceC1088l).i(f10);
                            }
                            ((AbstractC1079c) interfaceC1088l).g(i3, closeableC);
                            b(closeableC);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ((C1081e) v3).a(new R2.c(this, 2, pairCreate, false));
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final synchronized boolean c() {
        Iterator it = this.f20114b.iterator();
        while (it.hasNext()) {
            if (((C1081e) ((V) ((Pair) it.next()).second)).f()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean d() {
        Iterator it = this.f20114b.iterator();
        while (it.hasNext()) {
            if (!((C1081e) ((V) ((Pair) it.next()).second)).g()) {
                return false;
            }
        }
        return true;
    }

    public final synchronized Priority e() {
        Priority higherPriority;
        Priority priority;
        higherPriority = Priority.LOW;
        Iterator it = this.f20114b.iterator();
        while (it.hasNext()) {
            C1081e c1081e = (C1081e) ((V) ((Pair) it.next()).second);
            synchronized (c1081e) {
                priority = c1081e.f20157h;
            }
            higherPriority = Priority.getHigherPriority(higherPriority, priority);
        }
        return higherPriority;
    }

    public final void f(V2.a aVar, Throwable th) {
        synchronized (this) {
            try {
                if (this.f20118g != aVar) {
                    return;
                }
                this.f20114b.clear();
                this.f20119h.e(this.f20113a, this);
                b(this.c);
                this.c = null;
                for (Pair pair : this.f20114b) {
                    synchronized (pair) {
                        try {
                            Object obj = pair.second;
                            ((C1081e) ((V) obj)).c.k((V) obj, this.f20119h.c, th, null);
                            C1081e c1081e = this.f20117f;
                            if (c1081e != null) {
                                ((C1081e) ((V) pair.second)).i(c1081e.f20155f);
                            }
                            ((AbstractC1079c) ((InterfaceC1088l) pair.first)).e(th);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void g(V2.a aVar, Closeable closeable, int i3) {
        synchronized (this) {
            try {
                if (this.f20118g != aVar) {
                    return;
                }
                b(this.c);
                this.c = null;
                int size = this.f20114b.size();
                if (AbstractC1079c.b(i3)) {
                    this.c = this.f20119h.c(closeable);
                    this.f20116e = i3;
                } else {
                    this.f20114b.clear();
                    this.f20119h.e(this.f20113a, this);
                }
                for (Pair pair : this.f20114b) {
                    synchronized (pair) {
                        try {
                            if (AbstractC1079c.a(i3)) {
                                Object obj = pair.second;
                                ((C1081e) ((V) obj)).c.i((V) obj, this.f20119h.c, null);
                                C1081e c1081e = this.f20117f;
                                if (c1081e != null) {
                                    ((C1081e) ((V) pair.second)).i(c1081e.f20155f);
                                }
                                V v3 = (V) pair.second;
                                C1081e c1081e2 = (C1081e) v3;
                                c1081e2.h(Integer.valueOf(size), this.f20119h.f20168d);
                            }
                            ((AbstractC1079c) ((InterfaceC1088l) pair.first)).g(i3, closeable);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(V2.a aVar, float f10) {
        synchronized (this) {
            try {
                if (this.f20118g != aVar) {
                    return;
                }
                this.f20115d = f10;
                for (Pair pair : this.f20114b) {
                    synchronized (pair) {
                        ((AbstractC1079c) ((InterfaceC1088l) pair.first)).i(f10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(TriState triState) {
        synchronized (this) {
            try {
                if (!(this.f20117f == null)) {
                    throw new IllegalArgumentException();
                }
                if (!(this.f20118g == null)) {
                    throw new IllegalArgumentException();
                }
                if (this.f20114b.isEmpty()) {
                    this.f20119h.e(this.f20113a, this);
                    return;
                }
                V v3 = (V) ((Pair) this.f20114b.iterator().next()).second;
                C1081e c1081e = new C1081e(((C1081e) v3).f20151a, ((C1081e) v3).f20152b, null, ((C1081e) v3).c, ((C1081e) v3).f20153d, ((C1081e) v3).f20154e, d(), c(), e(), ((C1081e) v3).f20159l);
                this.f20117f = c1081e;
                c1081e.i(((C1081e) v3).f20155f);
                if (triState.isSet()) {
                    this.f20117f.h(Boolean.valueOf(triState.asBoolean()), "started_as_prefetch");
                }
                V2.a aVar = new V2.a(this, 1);
                this.f20118g = aVar;
                this.f20119h.f20167b.b(aVar, this.f20117f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized ArrayList j() {
        C1081e c1081e = this.f20117f;
        ArrayList arrayList = null;
        if (c1081e == null) {
            return null;
        }
        boolean zC = c();
        synchronized (c1081e) {
            if (zC != c1081e.f20158i) {
                c1081e.f20158i = zC;
                arrayList = new ArrayList(c1081e.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList k() {
        C1081e c1081e = this.f20117f;
        ArrayList arrayList = null;
        if (c1081e == null) {
            return null;
        }
        boolean zD = d();
        synchronized (c1081e) {
            if (zD != c1081e.f20156g) {
                c1081e.f20156g = zD;
                arrayList = new ArrayList(c1081e.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList l() {
        ArrayList arrayList;
        C1081e c1081e = this.f20117f;
        if (c1081e == null) {
            return null;
        }
        Priority priorityE = e();
        synchronized (c1081e) {
            if (priorityE == c1081e.f20157h) {
                arrayList = null;
            } else {
                c1081e.f20157h = priorityE;
                arrayList = new ArrayList(c1081e.k);
            }
        }
        return arrayList;
    }
}
