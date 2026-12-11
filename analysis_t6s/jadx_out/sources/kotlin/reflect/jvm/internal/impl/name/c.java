package kotlin.reflect.jvm.internal.impl.name;

import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final c c = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f34443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient c f34444b;

    public c(String str) {
        if (str != null) {
            this.f34443a = new e(str, this);
        } else {
            a(1);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i10 = 2;
                break;
            case 8:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "other";
                break;
            case 14:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i3) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i3) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = MapBundleKey.OfflineMapKey.OFFLINE_CHILD;
                break;
            case 12:
            case 13:
                objArr[2] = "startsWith";
                break;
            case 14:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static c j(h hVar) {
        if (hVar != null) {
            return new c(new e(hVar.b(), c.i(), hVar));
        }
        a(14);
        throw null;
    }

    public final String b() {
        String str = this.f34443a.f34448a;
        if (str != null) {
            return str;
        }
        e.a(4);
        throw null;
    }

    public final c c(h hVar) {
        if (hVar != null) {
            return new c(this.f34443a.b(hVar), this);
        }
        a(8);
        throw null;
    }

    public final boolean d() {
        return this.f34443a.f34448a.isEmpty();
    }

    public final c e() {
        c cVar = this.f34444b;
        if (cVar != null) {
            return cVar;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        e eVar = this.f34443a;
        e eVar2 = eVar.c;
        if (eVar2 == null) {
            if (eVar.f34448a.isEmpty()) {
                throw new IllegalStateException("root");
            }
            eVar.c();
            eVar2 = eVar.c;
            if (eVar2 == null) {
                e.a(8);
                throw null;
            }
        }
        c cVar2 = new c(eVar2);
        this.f34444b = cVar2;
        return cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f34443a.equals(((c) obj).f34443a);
    }

    public final h f() {
        h hVarF = this.f34443a.f();
        if (hVarF != null) {
            return hVarF;
        }
        a(9);
        throw null;
    }

    public final h g() {
        e eVar = this.f34443a;
        if (eVar.f34448a.isEmpty()) {
            h hVar = e.f34445e;
            if (hVar != null) {
                return hVar;
            }
            e.a(12);
            throw null;
        }
        h hVarF = eVar.f();
        if (hVarF != null) {
            return hVarF;
        }
        e.a(13);
        throw null;
    }

    public final boolean h(h hVar) {
        if (hVar == null) {
            a(12);
            throw null;
        }
        String str = this.f34443a.f34448a;
        if (!str.isEmpty()) {
            int iIndexOf = str.indexOf(46);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            String strB = hVar.b();
            if (iIndexOf == strB.length() && str.regionMatches(0, strB, 0, iIndexOf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f34443a.f34448a.hashCode();
    }

    public final e i() {
        e eVar = this.f34443a;
        if (eVar != null) {
            return eVar;
        }
        a(5);
        throw null;
    }

    public final String toString() {
        return this.f34443a.toString();
    }

    public c(e eVar) {
        this.f34443a = eVar;
    }

    public c(e eVar, c cVar) {
        this.f34443a = eVar;
        this.f34444b = cVar;
    }
}
