package androidx.collection;

import android.view.View;
import androidx.recyclerview.widget.S0;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8060b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8064g;

    public m(int i3) {
        this.f8059a = 0;
        this.f8060b = i3;
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f8063f = new androidx.room.v(1);
        this.f8064g = new com.facebook.imagepipeline.cache.g(26);
    }

    public void a() {
        View view = (View) AbstractC1141j.k(1, (ArrayList) this.f8063f);
        S0 s10 = (S0) view.getLayoutParams();
        this.c = ((StaggeredGridLayoutManager) this.f8064g).c.b(view);
        s10.getClass();
    }

    public void b() {
        ((ArrayList) this.f8063f).clear();
        this.f8060b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.f8061d = 0;
    }

    public void c(Object key, Object oldValue, Object obj) {
        kotlin.jvm.internal.h.g(key, "key");
        kotlin.jvm.internal.h.g(oldValue, "oldValue");
    }

    public int d() {
        ArrayList arrayList = (ArrayList) this.f8063f;
        return ((StaggeredGridLayoutManager) this.f8064g).f13400h ? f(arrayList.size() - 1, -1) : f(0, arrayList.size());
    }

    public int e() {
        ArrayList arrayList = (ArrayList) this.f8063f;
        return ((StaggeredGridLayoutManager) this.f8064g).f13400h ? f(0, arrayList.size()) : f(arrayList.size() - 1, -1);
    }

    public int f(int i3, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f8064g;
        int iK = staggeredGridLayoutManager.c.k();
        int iG = staggeredGridLayoutManager.c.g();
        int i11 = i10 > i3 ? 1 : -1;
        while (i3 != i10) {
            View view = (View) ((ArrayList) this.f8063f).get(i3);
            int iE = staggeredGridLayoutManager.c.e(view);
            int iB = staggeredGridLayoutManager.c.b(view);
            boolean z10 = iE <= iG;
            boolean z11 = iB >= iK;
            if (z10 && z11 && (iE < iK || iB > iG)) {
                return staggeredGridLayoutManager.getPosition(view);
            }
            i3 += i11;
        }
        return -1;
    }

    public Object g(Object key) {
        kotlin.jvm.internal.h.g(key, "key");
        synchronized (((com.facebook.imagepipeline.cache.g) this.f8064g)) {
            androidx.room.v vVar = (androidx.room.v) this.f8063f;
            vVar.getClass();
            Object obj = vVar.f13646a.get(key);
            if (obj != null) {
                this.f8061d++;
                return obj;
            }
            this.f8062e++;
            return null;
        }
    }

    public int h(int i3) {
        int i10 = this.c;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (((ArrayList) this.f8063f).size() == 0) {
            return i3;
        }
        a();
        return this.c;
    }

    public View i(int i3, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f8064g;
        ArrayList arrayList = (ArrayList) this.f8063f;
        View view = null;
        if (i10 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f13400h && staggeredGridLayoutManager.getPosition(view2) >= i3) || ((!staggeredGridLayoutManager.f13400h && staggeredGridLayoutManager.getPosition(view2) <= i3) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i11 = 0;
        while (i11 < size2) {
            View view3 = (View) arrayList.get(i11);
            if ((staggeredGridLayoutManager.f13400h && staggeredGridLayoutManager.getPosition(view3) <= i3) || ((!staggeredGridLayoutManager.f13400h && staggeredGridLayoutManager.getPosition(view3) >= i3) || !view3.hasFocusable())) {
                break;
            }
            i11++;
            view = view3;
        }
        return view;
    }

    public int j(int i3) {
        ArrayList arrayList = (ArrayList) this.f8063f;
        int i10 = this.f8060b;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (arrayList.size() == 0) {
            return i3;
        }
        View view = (View) arrayList.get(0);
        S0 s10 = (S0) view.getLayoutParams();
        this.f8060b = ((StaggeredGridLayoutManager) this.f8064g).c.e(view);
        s10.getClass();
        return this.f8060b;
    }

    public Object k(Object key, Object value) {
        Object objPut;
        kotlin.jvm.internal.h.g(key, "key");
        kotlin.jvm.internal.h.g(value, "value");
        synchronized (((com.facebook.imagepipeline.cache.g) this.f8064g)) {
            this.c += l(key, value);
            androidx.room.v vVar = (androidx.room.v) this.f8063f;
            vVar.getClass();
            objPut = vVar.f13646a.put(key, value);
            if (objPut != null) {
                this.c -= l(key, objPut);
            }
        }
        if (objPut != null) {
            c(key, objPut, value);
        }
        n(this.f8060b);
        return objPut;
    }

    public int l(Object obj, Object obj2) {
        int iM = m(obj, obj2);
        if (iM >= 0) {
            return iM;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    public int m(Object key, Object value) {
        kotlin.jvm.internal.h.g(key, "key");
        kotlin.jvm.internal.h.g(value, "value");
        return 1;
    }

    public void n(int i3) {
        Object key;
        Object value;
        while (true) {
            synchronized (((com.facebook.imagepipeline.cache.g) this.f8064g)) {
                try {
                    if (this.c < 0 || (((androidx.room.v) this.f8063f).f13646a.isEmpty() && this.c != 0)) {
                        break;
                    }
                    if (this.c > i3 && !((androidx.room.v) this.f8063f).f13646a.isEmpty()) {
                        Set setEntrySet = ((androidx.room.v) this.f8063f).f13646a.entrySet();
                        kotlin.jvm.internal.h.f(setEntrySet, "map.entries");
                        Map.Entry entry = (Map.Entry) kotlin.collections.s.D0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        androidx.room.v vVar = (androidx.room.v) this.f8063f;
                        vVar.getClass();
                        kotlin.jvm.internal.h.g(key, "key");
                        vVar.f13646a.remove(key);
                        this.c -= l(key, value);
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c(key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        switch (this.f8059a) {
            case 0:
                synchronized (((com.facebook.imagepipeline.cache.g) this.f8064g)) {
                    try {
                        int i3 = this.f8061d;
                        int i10 = this.f8062e + i3;
                        str = "LruCache[maxSize=" + this.f8060b + ",hits=" + this.f8061d + ",misses=" + this.f8062e + ",hitRate=" + (i10 != 0 ? (i3 * 100) / i10 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public m(StaggeredGridLayoutManager staggeredGridLayoutManager, int i3) {
        this.f8059a = 1;
        this.f8064g = staggeredGridLayoutManager;
        this.f8063f = new ArrayList();
        this.f8060b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.f8061d = 0;
        this.f8062e = i3;
    }
}
