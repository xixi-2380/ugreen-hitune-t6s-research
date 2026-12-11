package kotlin.reflect.jvm.internal.impl.protobuf;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f34536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34537b;
    public final WireFormat$FieldType c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34539e;

    public o(r rVar, int i3, WireFormat$FieldType wireFormat$FieldType, boolean z10, boolean z11) {
        this.f34536a = rVar;
        this.f34537b = i3;
        this.c = wireFormat$FieldType;
        this.f34538d = z10;
        this.f34539e = z11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f34537b - ((o) obj).f34537b;
    }
}
