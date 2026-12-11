package E8;

import com.topstep.fitcloud.sdk.exception.FcAuthException;
import com.topstep.fitcloud.sdk.exception.FcFormatException;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1332b;
    public final /* synthetic */ p161m8.d c;

    public f(boolean z10, i iVar, p161m8.d dVar) {
        this.f1331a = z10;
        this.f1332b = iVar;
        this.c = dVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        p149l8.a it = (p149l8.a) obj;
        kotlin.jvm.internal.h.g(it, "it");
        byte[] bArr = it.c;
        if (bArr == null || bArr.length < 1) {
            throw new FcFormatException(it);
        }
        byte b10 = bArr[0];
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#AuthOperation");
        bVar.e("doLoginAuth result:%s", Byte.valueOf(b10));
        if (b10 != 0) {
            if (b10 != 1) {
                throw new FcAuthException((byte) -1);
            }
            if (this.f1331a) {
                throw new RuntimeException() { // from class: com.topstep.fitcloud.sdk.v2.operation.a$a
                };
            }
            throw new FcAuthException((byte) 1);
        }
        this.f1332b.f1340e = false;
        i iVar = this.f1332b;
        String str = this.c.f35899a;
        String string = iVar.f1337a.getString("token2_".concat(x.s0(str, ":", "")), "");
        if (string == null || string.length() == 0) {
            string = iVar.f(str);
        }
        iVar.f1341f = string;
        bVar.o("Fc#AuthOperation");
        bVar.e("Auth login:%s", this.f1332b.f1341f);
        return kotlin.m.f33901a;
    }
}
