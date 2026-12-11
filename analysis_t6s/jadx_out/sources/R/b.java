package R;

import com.facebook.imagepipeline.cache.m;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;
import p268w0.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4369b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4373g;

    public b() {
        this.f4368a = 0;
        this.f4371e = new m(10);
        this.f4372f = new HashMap(0, 0.75f);
        this.f4373g = new LinkedHashSet();
    }

    public Object a(Object obj) {
        synchronized (((m) this.f4371e)) {
            Object obj2 = ((HashMap) this.f4372f).get(obj);
            if (obj2 == null) {
                this.f4370d++;
                return null;
            }
            ((LinkedHashSet) this.f4373g).remove(obj);
            ((LinkedHashSet) this.f4373g).add(obj);
            this.c++;
            return obj2;
        }
    }

    public Object b(Object obj, Object obj2) {
        Object objPut;
        Object objB0;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (((m) this.f4371e)) {
            try {
                this.f4369b = f() + 1;
                objPut = ((HashMap) this.f4372f).put(obj, obj2);
                if (objPut != null) {
                    this.f4369b = f() - 1;
                }
                if (((LinkedHashSet) this.f4373g).contains(obj)) {
                    ((LinkedHashSet) this.f4373g).remove(obj);
                }
                ((LinkedHashSet) this.f4373g).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (((m) this.f4371e)) {
                try {
                    if (f() >= 0 && (!((HashMap) this.f4372f).isEmpty() || f() == 0)) {
                        if (((HashMap) this.f4372f).isEmpty() != ((LinkedHashSet) this.f4373g).isEmpty()) {
                            break;
                        }
                        if (f() <= 16 || ((HashMap) this.f4372f).isEmpty()) {
                            objB0 = null;
                            obj3 = null;
                        } else {
                            objB0 = s.B0((LinkedHashSet) this.f4373g);
                            obj3 = ((HashMap) this.f4372f).get(objB0);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            n.c((HashMap) this.f4372f).remove(objB0);
                            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f4373g;
                            n.a(linkedHashSet);
                            linkedHashSet.remove(objB0);
                            int iF = f();
                            h.d(objB0);
                            this.f4369b = iF - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objB0 == null && obj3 == null) {
                return objPut;
            }
            h.d(objB0);
            h.d(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public Object c(Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (((m) this.f4371e)) {
            objRemove = ((HashMap) this.f4372f).remove(obj);
            ((LinkedHashSet) this.f4373g).remove(obj);
            if (objRemove != null) {
                this.f4369b = f() - 1;
            }
        }
        return objRemove;
    }

    public void d() {
        this.f4369b = 1;
        this.f4372f = (q) this.f4371e;
        this.f4370d = 0;
    }

    public boolean e() {
        androidx.emoji2.text.flatbuffer.a aVarB = ((q) this.f4372f).f38032b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.f12731d).get(iA + aVarB.f12729a) == 0) || this.c == 65039;
    }

    public int f() {
        int i3;
        synchronized (((m) this.f4371e)) {
            i3 = this.f4369b;
        }
        return i3;
    }

    public String toString() {
        String str;
        switch (this.f4368a) {
            case 0:
                synchronized (((m) this.f4371e)) {
                    try {
                        int i3 = this.c;
                        int i10 = this.f4370d + i3;
                        str = "LruCache[maxSize=16,hits=" + this.c + ",misses=" + this.f4370d + ",hitRate=" + (i10 != 0 ? (i3 * 100) / i10 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public b(q qVar) {
        this.f4368a = 1;
        this.f4369b = 1;
        this.f4371e = qVar;
        this.f4372f = qVar;
    }
}
