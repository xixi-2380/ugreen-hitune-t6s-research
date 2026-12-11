package p235s8;

import io.reactivex.rxjava3.internal.operators.observable.J;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import kotlin.text.c;
import p034c8.e;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f37686a;

    public r(e connector, k configFeature) {
        h.g(connector, "connector");
        h.g(configFeature, "configFeature");
        this.f37686a = connector;
    }

    public final J a(int i3, String str) {
        byte[] bytes = str.getBytes(c.f35000a);
        h.f(bytes, "this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        byte[] bArr = new byte[length + 2];
        bArr[0] = (byte) i3;
        bArr[1] = (byte) length;
        if (length > 0) {
            p.k0(bytes, 2, 0, bArr, 0, 12);
        }
        return a.b((byte) 8, (byte) 37, bArr, this.f37686a);
    }
}
