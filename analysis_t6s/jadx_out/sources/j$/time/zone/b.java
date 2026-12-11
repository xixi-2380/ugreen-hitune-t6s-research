package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f33406e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocalDateTime f33408b;
    public final ZoneOffset c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ZoneOffset f33409d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f33407a, ((b) obj).f33407a);
    }

    public b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f33407a = localDateTime.toEpochSecond(zoneOffset);
        this.f33408b = localDateTime;
        this.c = zoneOffset;
        this.f33409d = zoneOffset2;
    }

    public b(long j, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f33407a = j;
        this.f33408b = LocalDateTime.I(j, 0, zoneOffset);
        this.c = zoneOffset;
        this.f33409d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    public final boolean r() {
        return this.f33409d.f33182b > this.c.f33182b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f33407a == bVar.f33407a && this.c.equals(bVar.c) && this.f33409d.equals(bVar.f33409d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f33408b.hashCode() ^ this.c.f33182b) ^ Integer.rotateLeft(this.f33409d.f33182b, 16);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Transition[");
        sb2.append(r() ? "Gap" : "Overlap");
        sb2.append(" at ");
        sb2.append(this.f33408b);
        sb2.append(this.c);
        sb2.append(" to ");
        sb2.append(this.f33409d);
        sb2.append(']');
        return sb2.toString();
    }
}
