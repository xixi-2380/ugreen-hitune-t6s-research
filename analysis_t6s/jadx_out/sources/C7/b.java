package C7;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC1938h;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.U;
import kotlin.reflect.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC1938h {
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f679d;

    public b(List parameterKeys, Object[] objArr) {
        h.h(parameterKeys, "parameterKeys");
        this.c = parameterKeys;
        this.f679d = objArr;
    }

    @Override // kotlin.collections.AbstractC1938h
    public final Set a() {
        List list = this.c;
        ArrayList arrayList = new ArrayList(u.h0(list));
        int i3 = 0;
        for (Object obj : list) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            arrayList.add(new AbstractMap.SimpleEntry((p) obj, this.f679d[i3]));
            i3 = i10;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj2 : arrayList) {
            if (((AbstractMap.SimpleEntry) obj2).getValue() != e.f685a) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.collections.AbstractC1938h, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj instanceof p) {
            if (this.f679d[((U) ((p) obj)).f33953b] != e.f685a) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof p) {
            Object obj2 = this.f679d[((U) ((p) obj)).f33953b];
            if (obj2 != e.f685a) {
                return obj2;
            }
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return obj instanceof p ? super.getOrDefault((p) obj, obj2) : obj2;
    }
}
