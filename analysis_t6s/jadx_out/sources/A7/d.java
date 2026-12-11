package A7;

import com.squareup.moshi.C;
import com.squareup.moshi.j;
import com.squareup.moshi.k;
import com.squareup.moshi.z;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f132b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f133d;

    public d(Class cls, List list, List list2, boolean z10) {
        this.f131a = cls;
        this.f132b = list;
        this.c = list2;
        this.f133d = z10;
    }

    @Override // com.squareup.moshi.j
    public final k a(Type type, Set set, z zVar) {
        if (C.d(type) != this.f131a || !set.isEmpty()) {
            return null;
        }
        List list = this.c;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(zVar.b((Type) list.get(i3), B7.e.f345a, null));
        }
        return new c(this.f132b, list, arrayList, this.f133d).d();
    }

    public final d b(Class cls, String str) {
        if (str == null) {
            throw new NullPointerException("label == null");
        }
        List list = this.f132b;
        if (list.contains(str)) {
            throw new IllegalArgumentException("Labels must be unique.");
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(str);
        ArrayList arrayList2 = new ArrayList(this.c);
        arrayList2.add(cls);
        return new d(this.f131a, arrayList, arrayList2, this.f133d);
    }
}
