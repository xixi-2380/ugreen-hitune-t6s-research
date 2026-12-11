package p146l4;

import com.jieli.jl_rcsp.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35604b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35606e;

    public p(p pVar) {
        this.f35603a = pVar.f35603a;
        this.f35604b = pVar.f35604b;
        this.c = pVar.c;
        this.f35605d = pVar.f35605d;
        this.f35606e = pVar.f35606e;
    }

    public final boolean a() {
        return this.f35604b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f35603a.equals(pVar.f35603a) && this.f35604b == pVar.f35604b && this.c == pVar.c && this.f35605d == pVar.f35605d && this.f35606e == pVar.f35606e;
    }

    public final int hashCode() {
        return ((((((((this.f35603a.hashCode() + BuildConfig.VERSION_CODE) * 31) + this.f35604b) * 31) + this.c) * 31) + ((int) this.f35605d)) * 31) + this.f35606e;
    }

    public p(Object obj, int i3, int i10, long j, int i11) {
        this.f35603a = obj;
        this.f35604b = i3;
        this.c = i10;
        this.f35605d = j;
        this.f35606e = i11;
    }
}
