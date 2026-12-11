package Y1;

import C4.w;
import N1.g;
import X1.h;
import com.bumptech.glide.load.engine.A;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f6056b = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6057a;

    public /* synthetic */ d(int i3) {
        this.f6057a = i3;
    }

    @Override // Y1.a
    public final A i(A a2, g gVar) {
        w wVar;
        byte[] bArrArray;
        switch (this.f6057a) {
            case 0:
                return a2;
            default:
                ByteBuffer byteBufferAsReadOnlyBuffer = ((h) ((X1.d) a2.get()).f5603a.f5602b).f5618a.f3300d.asReadOnlyBuffer();
                AtomicReference atomicReference = p071f2.a.f30288a;
                if (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) {
                    wVar = null;
                } else {
                    wVar = new w(byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit(), 2, byteBufferAsReadOnlyBuffer.array());
                }
                if (wVar != null && wVar.c == 0 && wVar.f647d == wVar.f646b.length) {
                    bArrArray = byteBufferAsReadOnlyBuffer.array();
                } else {
                    ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                    byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
                    byteBufferAsReadOnlyBuffer2.get(bArr);
                    bArrArray = bArr;
                }
                return new U1.b(bArrArray);
        }
    }
}
