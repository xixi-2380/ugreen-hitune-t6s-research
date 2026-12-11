package p044d4;

import com.google.android.exoplayer2.C1155y;
import com.th3rdwave.safeareacontext.g;
import p059e4.c;
import p096h4.a;
import p111i4.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30002a = new d();

    public final g a(C1155y c1155y) {
        String str = c1155y.f20969l;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new c(0);
                case "application/x-icy":
                    return new a();
                case "application/id3":
                    return new h(null);
                case "application/x-emsg":
                    return new c(1);
                case "application/x-scte35":
                    return new p134k4.c();
            }
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public final boolean b(C1155y c1155y) {
        String str = c1155y.f20969l;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
