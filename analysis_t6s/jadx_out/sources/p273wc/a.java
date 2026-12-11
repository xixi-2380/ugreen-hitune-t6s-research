package p273wc;

import java.util.Set;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f38253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypeUsage f38254b;
    public final JavaTypeFlexibility c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f38256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f38257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A f38258g;

    public a(TypeUsage howThisTypeIsUsed, JavaTypeFlexibility flexibility, boolean z10, boolean z11, Set set, A a2) {
        h.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        h.g(flexibility, "flexibility");
        this.f38253a = set;
        this.f38254b = howThisTypeIsUsed;
        this.c = flexibility;
        this.f38255d = z10;
        this.f38256e = z11;
        this.f38257f = set;
        this.f38258g = a2;
    }

    public static a a(a aVar, JavaTypeFlexibility javaTypeFlexibility, boolean z10, Set set, A a2, int i3) {
        TypeUsage howThisTypeIsUsed = aVar.f38254b;
        if ((i3 & 2) != 0) {
            javaTypeFlexibility = aVar.c;
        }
        JavaTypeFlexibility flexibility = javaTypeFlexibility;
        if ((i3 & 4) != 0) {
            z10 = aVar.f38255d;
        }
        boolean z11 = z10;
        boolean z12 = aVar.f38256e;
        if ((i3 & 16) != 0) {
            set = aVar.f38257f;
        }
        Set set2 = set;
        if ((i3 & 32) != 0) {
            a2 = aVar.f38258g;
        }
        aVar.getClass();
        h.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        h.g(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z11, z12, set2, a2);
    }

    public final a b(JavaTypeFlexibility flexibility) {
        h.g(flexibility, "flexibility");
        return a(this, flexibility, false, null, null, 61);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(aVar.f38258g, this.f38258g) && aVar.f38254b == this.f38254b && aVar.c == this.c && aVar.f38255d == this.f38255d && aVar.f38256e == this.f38256e;
    }

    public final int hashCode() {
        A a2 = this.f38258g;
        int iHashCode = a2 != null ? a2.hashCode() : 0;
        int iHashCode2 = this.f38254b.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.c.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i3 = (iHashCode3 * 31) + (this.f38255d ? 1 : 0) + iHashCode3;
        return (i3 * 31) + (this.f38256e ? 1 : 0) + i3;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f38254b + ", flexibility=" + this.c + ", isRaw=" + this.f38255d + ", isForAnnotationParameter=" + this.f38256e + ", visitedTypeParameters=" + this.f38257f + ", defaultType=" + this.f38258g + ')';
    }

    public /* synthetic */ a(TypeUsage typeUsage, boolean z10, boolean z11, Set set, int i3) {
        this(typeUsage, JavaTypeFlexibility.INFLEXIBLE, (i3 & 4) != 0 ? false : z10, (i3 & 8) != 0 ? false : z11, (i3 & 16) != 0 ? null : set, null);
    }
}
