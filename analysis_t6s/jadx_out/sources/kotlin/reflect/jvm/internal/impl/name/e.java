package kotlin.reflect.jvm.internal.impl.name;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f34445e = h.g("<root>");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f34446f = Pattern.compile("\\.");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f34447g = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c f34449b;
    public transient e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient h f34450d;

    public e(String str, c cVar) {
        if (str == null) {
            a(0);
            throw null;
        }
        this.f34448a = str;
        this.f34449b = cVar;
    }

    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                i10 = 2;
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        if (i3 != 1) {
            switch (i3) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 18:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "other";
                    break;
                case 17:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i3) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 18:
                objArr[1] = "toString";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                break;
            case 9:
                objArr[2] = MapBundleKey.OfflineMapKey.OFFLINE_CHILD;
                break;
            case 15:
            case 16:
                objArr[2] = "startsWith";
                break;
            case 17:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public final e b(h hVar) {
        String strB;
        if (hVar == null) {
            a(9);
            throw null;
        }
        String str = this.f34448a;
        if (str.isEmpty()) {
            strB = hVar.b();
        } else {
            strB = str + "." + hVar.b();
        }
        return new e(strB, this, hVar);
    }

    public final void c() {
        String str = this.f34448a;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f34450d = h.d(str.substring(iLastIndexOf + 1));
            this.c = new e(str.substring(0, iLastIndexOf));
        } else {
            this.f34450d = h.d(str);
            this.c = c.c.i();
        }
    }

    public final boolean d() {
        if (this.f34449b != null) {
            return true;
        }
        String str = this.f34448a;
        if (str != null) {
            return str.indexOf(60) < 0;
        }
        a(4);
        throw null;
    }

    public final List e() {
        List list;
        String str = this.f34448a;
        if (str.isEmpty()) {
            list = Collections.EMPTY_LIST;
        } else {
            String[] strArrSplit = f34446f.split(str);
            kotlin.jvm.internal.h.g(strArrSplit, "<this>");
            d transform = f34447g;
            kotlin.jvm.internal.h.g(transform, "transform");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            for (String str2 : strArrSplit) {
                arrayList.add(h.d(str2));
            }
            list = arrayList;
        }
        if (list != null) {
            return list;
        }
        a(14);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f34448a.equals(((e) obj).f34448a);
    }

    public final h f() {
        h hVar = this.f34450d;
        if (hVar != null) {
            if (hVar != null) {
                return hVar;
            }
            a(10);
            throw null;
        }
        if (this.f34448a.isEmpty()) {
            throw new IllegalStateException("root");
        }
        c();
        h hVar2 = this.f34450d;
        if (hVar2 != null) {
            return hVar2;
        }
        a(11);
        throw null;
    }

    public final c g() {
        c cVar = this.f34449b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f34449b = cVar2;
        return cVar2;
    }

    public final int hashCode() {
        return this.f34448a.hashCode();
    }

    public final String toString() {
        String strB = this.f34448a;
        if (strB.isEmpty()) {
            strB = f34445e.b();
        }
        if (strB != null) {
            return strB;
        }
        a(18);
        throw null;
    }

    public e(String str) {
        if (str != null) {
            this.f34448a = str;
        } else {
            a(2);
            throw null;
        }
    }

    public e(String str, e eVar, h hVar) {
        if (str != null) {
            this.f34448a = str;
            this.c = eVar;
            this.f34450d = hVar;
            return;
        }
        a(3);
        throw null;
    }
}
