package Y8;

import androidx.media3.common.d;
import com.google.android.exoplayer2.AbstractC1141j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6364b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6365d;

    public a(byte[] bArr) {
        this.f6363a = bArr;
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        this.f6364b = byteBufferOrder.getInt();
        this.c = byteBufferOrder.getInt();
        this.f6365d = byteBufferOrder.get() == 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && h.b(this.f6363a, ((a) obj).f6363a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6363a);
    }

    public final String toString() {
        return AbstractC1141j.q(d.l(this.f6364b, this.c, "OtaInfo(startAddress=", ",blockSize=", ",allowUpdate="), this.f6365d, ")");
    }
}
