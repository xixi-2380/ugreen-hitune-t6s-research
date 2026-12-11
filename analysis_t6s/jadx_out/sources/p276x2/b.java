package p276x2;

import android.graphics.Bitmap;
import com.facebook.common.references.SharedReference$NullReferenceException;
import com.facebook.imagepipeline.cache.g;
import com.facebook.imagepipeline.cache.m;
import java.io.Closeable;
import java.util.IdentityHashMap;
import p252u2.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Cloneable, Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f38361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f38362f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38363a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f38364b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f38365d;

    static {
        int i3 = 27;
        f38361e = new g(i3);
        f38362f = new m(i3);
    }

    public b(e eVar, a aVar, Throwable th) {
        int i3;
        boolean z10;
        eVar.getClass();
        this.f38364b = eVar;
        synchronized (eVar) {
            synchronized (eVar) {
                i3 = eVar.f38368b;
                z10 = i3 > 0;
            }
            this.c = aVar;
            this.f38365d = th;
        }
        if (!z10) {
            throw new SharedReference$NullReferenceException();
        }
        eVar.f38368b = i3 + 1;
        this.c = aVar;
        this.f38365d = th;
    }

    public static c B(Object obj, d dVar, a aVar) {
        if (obj == null) {
            return null;
        }
        aVar.g();
        if (!(obj instanceof Bitmap)) {
            boolean z10 = obj instanceof Z2.b;
        }
        return new c(obj, dVar, aVar, null, true);
    }

    public static b l(b bVar) {
        if (bVar != null) {
            return bVar.d();
        }
        return null;
    }

    public static void m(b bVar) {
        if (bVar != null) {
            bVar.close();
        }
    }

    public static boolean v(b bVar) {
        return bVar != null && bVar.r();
    }

    public static c w(Closeable closeable) {
        return B(closeable, f38361e, f38362f);
    }

    /* JADX INFO: renamed from: c */
    public abstract b clone();

    /* JADX WARN: Code duplicated, block: B:27:0x002b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0034  */
    /* JADX WARN: Code duplicated, block: B:33:0x0038  */
    /* JADX WARN: Code duplicated, block: B:38:0x0046 A[Catch: all -> 0x0056, TryCatch #2 {all -> 0x0056, blocks: (B:36:0x003e, B:38:0x0046, B:45:0x006e, B:41:0x0058, B:43:0x005e, B:44:0x0062), top: B:70:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0058 A[Catch: all -> 0x0056, TryCatch #2 {all -> 0x0056, blocks: (B:36:0x003e, B:38:0x0046, B:45:0x006e, B:41:0x0058, B:43:0x005e, B:44:0x0062), top: B:70:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:43:0x005e A[Catch: all -> 0x0056, TryCatch #2 {all -> 0x0056, blocks: (B:36:0x003e, B:38:0x0046, B:45:0x006e, B:41:0x0058, B:43:0x005e, B:44:0x0062), top: B:70:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0062 A[Catch: all -> 0x0056, TryCatch #2 {all -> 0x0056, blocks: (B:36:0x003e, B:38:0x0046, B:45:0x006e, B:41:0x0058, B:43:0x005e, B:44:0x0062), top: B:70:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0075 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i3;
        boolean z10;
        int i10;
        Object obj;
        d dVar;
        IdentityHashMap identityHashMap;
        Integer num;
        synchronized (this) {
            try {
                if (this.f38363a) {
                    return;
                }
                this.f38363a = true;
                e eVar = this.f38364b;
                synchronized (eVar) {
                    synchronized (eVar) {
                        i3 = eVar.f38368b;
                        z10 = i3 > 0;
                    }
                    if (i10 == 0) {
                        synchronized (eVar) {
                            obj = eVar.f38367a;
                            eVar.f38367a = null;
                        }
                        if (obj != null) {
                            dVar = eVar.c;
                            if (dVar != null) {
                                dVar.release(obj);
                            }
                            identityHashMap = e.f38366d;
                            synchronized (identityHashMap) {
                                try {
                                    num = (Integer) identityHashMap.get(obj);
                                    if (num == null) {
                                        a.x("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                                    } else if (num.intValue() == 1) {
                                        identityHashMap.remove(obj);
                                    } else {
                                        identityHashMap.put(obj, Integer.valueOf(num.intValue() - 1));
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                }
                if (!z10) {
                    throw new SharedReference$NullReferenceException();
                }
                if (!(i3 > 0)) {
                    throw new IllegalArgumentException();
                }
                i10 = eVar.f38368b - 1;
                eVar.f38368b = i10;
                if (i10 == 0) {
                    synchronized (eVar) {
                        obj = eVar.f38367a;
                        eVar.f38367a = null;
                        if (obj != null) {
                            dVar = eVar.c;
                            if (dVar != null) {
                                dVar.release(obj);
                            }
                            identityHashMap = e.f38366d;
                            synchronized (identityHashMap) {
                                num = (Integer) identityHashMap.get(obj);
                                if (num == null) {
                                    a.x("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                                } else if (num.intValue() == 1) {
                                    identityHashMap.remove(obj);
                                } else {
                                    identityHashMap.put(obj, Integer.valueOf(num.intValue() - 1));
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized b d() {
        if (!r()) {
            return null;
        }
        return clone();
    }

    public final synchronized Object n() {
        Object objA;
        p242t2.g.e(!this.f38363a);
        objA = this.f38364b.a();
        objA.getClass();
        return objA;
    }

    public synchronized boolean r() {
        return !this.f38363a;
    }

    public b(Object obj, d dVar, a aVar, Throwable th, boolean z10) {
        this.f38364b = new e(obj, dVar, z10);
        this.c = aVar;
        this.f38365d = th;
    }
}
