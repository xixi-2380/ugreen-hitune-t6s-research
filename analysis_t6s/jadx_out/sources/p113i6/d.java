package p113i6;

import android.util.Pair;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f31082a;

    public d(UUID uuid, Integer num, byte[] bArr) {
        super(uuid, num);
        this.f31082a = bArr;
    }

    @Override // android.util.Pair
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return (obj instanceof e) && super.equals(obj);
        }
        if (super.equals(obj)) {
            return Arrays.equals(this.f31082a, ((d) obj).f31082a);
        }
        return false;
    }

    @Override // android.util.Pair
    public final int hashCode() {
        return Arrays.hashCode(this.f31082a) + (super.hashCode() * 31);
    }

    @Override // p113i6.e, android.util.Pair
    public final String toString() {
        return "CharacteristicChangedEvent{UUID=" + ((UUID) ((Pair) this).first).toString() + ", instanceId=" + ((Integer) ((Pair) this).second).toString() + ", data=" + Arrays.toString(this.f31082a) + '}';
    }
}
