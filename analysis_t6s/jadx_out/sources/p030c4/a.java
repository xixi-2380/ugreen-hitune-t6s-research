package p030c4;

import C4.AbstractC0166a;
import O3.c;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13982i;
    public int j;
    public int k;

    @Override // O3.c
    public final void k() {
        super.k();
        this.j = 0;
    }

    public final boolean q(c cVar) {
        ByteBuffer byteBuffer;
        AbstractC0166a.e(!cVar.b(Pow2.MAX_POW2));
        AbstractC0166a.e(!cVar.b(ClientDefaults.MAX_MSG_SIZE));
        AbstractC0166a.e(!cVar.b(4));
        int i3 = this.j;
        if (i3 > 0) {
            if (i3 >= this.k || cVar.b(Integer.MIN_VALUE) != b(Integer.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = cVar.f3875d;
            if (byteBuffer2 != null && (byteBuffer = this.f3875d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i10 = this.j;
        this.j = i10 + 1;
        if (i10 == 0) {
            this.f3877f = cVar.f3877f;
            if (cVar.b(1)) {
                this.f3874b = 1;
            }
        }
        if (cVar.b(Integer.MIN_VALUE)) {
            this.f3874b = Integer.MIN_VALUE;
        }
        ByteBuffer byteBuffer3 = cVar.f3875d;
        if (byteBuffer3 != null) {
            n(byteBuffer3.remaining());
            this.f3875d.put(byteBuffer3);
        }
        this.f13982i = cVar.f3877f;
        return true;
    }
}
