package androidx.p011lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.p012savedstate.e;
import com.bumptech.glide.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.E0;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f13186f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f13187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f13188b;
    public final LinkedHashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f13189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f13190e;

    public b0(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f13187a = linkedHashMap;
        this.f13188b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.f13189d = new LinkedHashMap();
        this.f13190e = new e() { // from class: androidx.lifecycle.a0
            @Override // androidx.p012savedstate.e
            public final Bundle saveState() {
                return b0.a(this.f13185a);
            }
        };
        linkedHashMap.putAll(map);
    }

    public static Bundle a(b0 b0Var) {
        LinkedHashMap linkedHashMap = b0Var.f13187a;
        for (Map.Entry entry : E.T(b0Var.f13188b).entrySet()) {
            b0Var.d(((e) entry.getValue()).saveState(), (String) entry.getKey());
        }
        Set<String> setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(linkedHashMap.get(str));
        }
        return c.d(new Pair("keys", arrayList), new Pair("values", arrayList2));
    }

    public final Object b(String str) {
        LinkedHashMap linkedHashMap = this.f13187a;
        try {
            return linkedHashMap.get(str);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(str);
            if (this.c.remove(str) != null) {
                throw new ClassCastException();
            }
            this.f13189d.remove(str);
            return null;
        }
    }

    public final G0 c(String str, Serializable serializable) {
        LinkedHashMap linkedHashMap = this.f13189d;
        Object objC = linkedHashMap.get(str);
        if (objC == null) {
            LinkedHashMap linkedHashMap2 = this.f13187a;
            if (!linkedHashMap2.containsKey(str)) {
                linkedHashMap2.put(str, serializable);
            }
            objC = AbstractC2086k.c(linkedHashMap2.get(str));
            linkedHashMap.put(str, objC);
            linkedHashMap.put(str, objC);
        }
        return new G0((E0) objC);
    }

    public final void d(Object obj, String key) {
        h.g(key, "key");
        if (obj != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= 29) {
                    throw new IllegalArgumentException("Can't put value with type " + obj.getClass() + " into saved state");
                }
                Class cls = f13186f[i3];
                h.d(cls);
                if (cls.isInstance(obj)) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        Object obj2 = this.c.get(key);
        N n6 = obj2 instanceof N ? (N) obj2 : null;
        if (n6 != null) {
            n6.h(obj);
        } else {
            this.f13187a.put(key, obj);
        }
        E0 e10 = (E0) this.f13189d.get(key);
        if (e10 == null) {
            return;
        }
        ((U0) e10).k(obj);
    }

    public b0() {
        this.f13187a = new LinkedHashMap();
        this.f13188b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.f13189d = new LinkedHashMap();
        this.f13190e = new e() { // from class: androidx.lifecycle.a0
            @Override // androidx.p012savedstate.e
            public final Bundle saveState() {
                return b0.a(this.f13185a);
            }
        };
    }
}
