package p165mc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public static final m c = new m(t.b0(g.c, j.c, h.c, i.c));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f35960b;

    public m(List kinds) {
        h.g(kinds, "kinds");
        this.f35959a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            c cVar = ((k) obj).f35955a;
            Object arrayList = linkedHashMap.get(cVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVar, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f35960b = linkedHashMap;
    }

    public final l a(String str, c packageFqName) {
        Integer numValueOf;
        h.g(packageFqName, "packageFqName");
        List<k> list = (List) this.f35960b.get(packageFqName);
        if (list != null) {
            for (k kVar : list) {
                int i3 = 0;
                if (x.v0(str, kVar.f35956b, false)) {
                    String strSubstring = str.substring(kVar.f35956b.length());
                    h.f(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        numValueOf = null;
                        break;
                    }
                    int length = strSubstring.length();
                    int i10 = 0;
                    while (true) {
                        if (i3 >= length) {
                            numValueOf = Integer.valueOf(i10);
                            break;
                        }
                        int iCharAt = strSubstring.charAt(i3) - '0';
                        if (iCharAt < 0 || iCharAt >= 10) {
                            numValueOf = null;
                            break;
                        }
                        i10 = (i10 * 10) + iCharAt;
                        i3++;
                    }
                    if (numValueOf != null) {
                        return new l(kVar, numValueOf.intValue());
                    }
                }
            }
        }
        return null;
    }
}
