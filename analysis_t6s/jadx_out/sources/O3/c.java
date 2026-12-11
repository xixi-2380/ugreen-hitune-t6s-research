package O3;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class c extends a {
    public final I2.b c = new I2.b(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f3875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f3878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3879h;

    public c(int i3) {
        this.f3879h = i3;
    }

    public void k() {
        this.f3874b = 0;
        ByteBuffer byteBuffer = this.f3875d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f3878g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f3876e = false;
    }

    public final ByteBuffer l(final int i3) {
        int i10 = this.f3879h;
        if (i10 == 1) {
            return ByteBuffer.allocate(i3);
        }
        if (i10 == 2) {
            return ByteBuffer.allocateDirect(i3);
        }
        ByteBuffer byteBuffer = this.f3875d;
        final int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException(iCapacity, i3) { // from class: com.google.android.exoplayer2.decoder.DecoderInputBuffer$InsufficientCapacityException
            public final int currentCapacity;
            public final int requiredCapacity;

            {
                StringBuilder sb2 = new StringBuilder(44);
                sb2.append("Buffer too small (");
                sb2.append(iCapacity);
                sb2.append(" < ");
                sb2.append(i3);
                sb2.append(")");
                super(sb2.toString());
                this.currentCapacity = iCapacity;
                this.requiredCapacity = i3;
            }
        };
    }

    public final void n(int i3) {
        ByteBuffer byteBuffer = this.f3875d;
        if (byteBuffer == null) {
            this.f3875d = l(i3);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i10 = i3 + iPosition;
        if (iCapacity >= i10) {
            this.f3875d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferL = l(i10);
        byteBufferL.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferL.put(byteBuffer);
        }
        this.f3875d = byteBufferL;
    }

    public final void o() {
        ByteBuffer byteBuffer = this.f3875d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f3878g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
