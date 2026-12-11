package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlinx.coroutines.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2129s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2120i f35367b;
    public final Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f35369e;

    public C2129s(Object obj, InterfaceC2120i interfaceC2120i, Function1 function1, Object obj2, Throwable th) {
        this.f35366a = obj;
        this.f35367b = interfaceC2120i;
        this.c = function1;
        this.f35368d = obj2;
        this.f35369e = th;
    }

    public static C2129s a(C2129s c2129s, InterfaceC2120i interfaceC2120i, Throwable th, int i3) {
        Object obj = c2129s.f35366a;
        if ((i3 & 2) != 0) {
            interfaceC2120i = c2129s.f35367b;
        }
        InterfaceC2120i interfaceC2120i2 = interfaceC2120i;
        Function1 function1 = c2129s.c;
        Object obj2 = c2129s.f35368d;
        if ((i3 & 16) != 0) {
            th = c2129s.f35369e;
        }
        return new C2129s(obj, interfaceC2120i2, function1, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2129s)) {
            return false;
        }
        C2129s c2129s = (C2129s) obj;
        return kotlin.jvm.internal.h.b(this.f35366a, c2129s.f35366a) && kotlin.jvm.internal.h.b(this.f35367b, c2129s.f35367b) && kotlin.jvm.internal.h.b(this.c, c2129s.c) && kotlin.jvm.internal.h.b(this.f35368d, c2129s.f35368d) && kotlin.jvm.internal.h.b(this.f35369e, c2129s.f35369e);
    }

    public final int hashCode() {
        Object obj = this.f35366a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC2120i interfaceC2120i = this.f35367b;
        int iHashCode2 = (iHashCode + (interfaceC2120i == null ? 0 : interfaceC2120i.hashCode())) * 31;
        Function1 function1 = this.c;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.f35368d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f35369e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f35366a + ", cancelHandler=" + this.f35367b + ", onCancellation=" + this.c + ", idempotentResume=" + this.f35368d + ", cancelCause=" + this.f35369e + ')';
    }

    public /* synthetic */ C2129s(Object obj, InterfaceC2120i interfaceC2120i, Function1 function1, Throwable th, int i3) {
        this(obj, (i3 & 2) != 0 ? null : interfaceC2120i, (i3 & 4) != 0 ? null : function1, (Object) null, (i3 & 16) != 0 ? null : th);
    }
}
