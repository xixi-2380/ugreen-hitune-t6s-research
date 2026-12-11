package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final v f9494g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f9495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f9496b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f9497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f9498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f9499f;

    static {
        Function1 function1 = null;
        f9494g = new v(function1, function1, 63);
    }

    public v(Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6) {
        this.f9495a = function1;
        this.f9496b = function2;
        this.c = function3;
        this.f9497d = function4;
        this.f9498e = function5;
        this.f9499f = function6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.h.b(this.f9495a, vVar.f9495a) && kotlin.jvm.internal.h.b(this.f9496b, vVar.f9496b) && kotlin.jvm.internal.h.b(this.c, vVar.c) && kotlin.jvm.internal.h.b(this.f9497d, vVar.f9497d) && kotlin.jvm.internal.h.b(this.f9498e, vVar.f9498e) && kotlin.jvm.internal.h.b(this.f9499f, vVar.f9499f);
    }

    public final int hashCode() {
        Function1 function1 = this.f9495a;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function2 = this.f9496b;
        int iHashCode2 = (iHashCode + (function2 != null ? function2.hashCode() : 0)) * 31;
        Function1 function3 = this.c;
        int iHashCode3 = (iHashCode2 + (function3 != null ? function3.hashCode() : 0)) * 31;
        Function1 function4 = this.f9497d;
        int iHashCode4 = (iHashCode3 + (function4 != null ? function4.hashCode() : 0)) * 31;
        Function1 function5 = this.f9498e;
        int iHashCode5 = (iHashCode4 + (function5 != null ? function5.hashCode() : 0)) * 31;
        Function1 function6 = this.f9499f;
        return iHashCode5 + (function6 != null ? function6.hashCode() : 0);
    }

    public /* synthetic */ v(Function1 function1, Function1 function2, int i3) {
        this(null, null, (i3 & 4) != 0 ? null : function1, null, (i3 & 16) != 0 ? null : function2, null);
    }
}
