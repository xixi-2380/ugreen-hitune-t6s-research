package p268w0;

import androidx.emoji2.text.flatbuffer.a;
import androidx.emoji2.text.flatbuffer.b;
import java.nio.ByteBuffer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f38037d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f38039b;
    public volatile int c = 0;

    public t(i iVar, int i3) {
        this.f38039b = iVar;
        this.f38038a = i3;
    }

    public final int a(int i3) {
        a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.f12731d;
        int i10 = iA + aVarB.f12729a;
        return byteBuffer.getInt((i3 * 4) + byteBuffer.getInt(i10) + i10 + 4);
    }

    public final a b() {
        ThreadLocal threadLocal = f38037d;
        a aVar = (a) threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        b bVar = (b) this.f38039b.f34681a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i3 = iA + bVar.f12729a;
            int i10 = (this.f38038a * 4) + ((ByteBuffer) bVar.f12731d).getInt(i3) + i3 + 4;
            int i11 = ((ByteBuffer) bVar.f12731d).getInt(i10) + i10;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f12731d;
            aVar.f12731d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f12729a = i11;
                int i12 = i11 - byteBuffer.getInt(i11);
                aVar.f12730b = i12;
                aVar.c = ((ByteBuffer) aVar.f12731d).getShort(i12);
                return aVar;
            }
            aVar.f12729a = 0;
            aVar.f12730b = 0;
            aVar.c = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        a aVarB = b();
        int iA = aVarB.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.f12731d).getInt(iA + aVarB.f12729a) : 0));
        sb2.append(", codepoints:");
        a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i10 = iA2 + aVarB2.f12729a;
            i3 = ((ByteBuffer) aVarB2.f12731d).getInt(((ByteBuffer) aVarB2.f12731d).getInt(i10) + i10);
        } else {
            i3 = 0;
        }
        for (int i11 = 0; i11 < i3; i11++) {
            sb2.append(Integer.toHexString(a(i11)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
