package kotlinx.coroutines;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class T implements Runnable, Comparable, N {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f35061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35062b = -1;

    public T(long j) {
        this.f35061a = j;
    }

    public final int a(long j, U u3, V v3) {
        synchronized (this) {
            if (this._heap == D.f35042b) {
                return 2;
            }
            synchronized (u3) {
                try {
                    T[] tArr = u3.f35315a;
                    T t3 = tArr != null ? tArr[0] : null;
                    if (V.f35065i.get(v3) != 0) {
                        return 1;
                    }
                    if (t3 == null) {
                        u3.c = j;
                    } else {
                        long j2 = t3.f35061a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - u3.c > 0) {
                            u3.c = j;
                        }
                    }
                    long j3 = this.f35061a;
                    long j9 = u3.c;
                    if (j3 - j9 < 0) {
                        this.f35061a = j9;
                    }
                    u3.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(U u3) {
        if (this._heap == D.f35042b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = u3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f35061a - ((T) obj).f35061a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // kotlinx.coroutines.N
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                com.ugreen.unisdk.h6magic.custom.ota.e eVar = D.f35042b;
                if (obj == eVar) {
                    return;
                }
                U u3 = obj instanceof U ? (U) obj : null;
                if (u3 != null) {
                    synchronized (u3) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof kotlinx.coroutines.internal.x ? (kotlinx.coroutines.internal.x) obj2 : null) != null) {
                            u3.b(this.f35062b);
                        }
                    }
                }
                this._heap = eVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return d1.s(new StringBuilder("Delayed[nanos="), this.f35061a, ']');
    }
}
