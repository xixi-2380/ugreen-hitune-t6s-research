package T2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f4816b = new e(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4817a;

    public e(int i3) {
        this.f4817a = i3;
    }

    public final boolean a() {
        return this.f4817a == -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            return this.f4817a == ((e) obj).f4817a;
        }
        return false;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f4817a);
        Boolean bool = Boolean.FALSE;
        return ((numValueOf.hashCode() + 31) * 31) + bool.hashCode();
    }

    public final String toString() {
        return String.format(null, "%d defer:%b", Arrays.copyOf(new Object[]{Integer.valueOf(this.f4817a), Boolean.FALSE}, 2));
    }
}
