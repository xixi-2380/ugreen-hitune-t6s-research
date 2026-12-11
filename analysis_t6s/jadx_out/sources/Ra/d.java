package Ra;

import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.n;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f4588b = new d(0);
    public static final d c = new d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4589a;

    public /* synthetic */ d(int i3) {
        this.f4589a = i3;
    }

    @Override // com.squareup.moshi.k
    public final Object a(n reader) {
        switch (this.f4589a) {
            case 0:
                h.g(reader, "reader");
                return Double.valueOf(reader.n());
            default:
                h.g(reader, "reader");
                float fN = (float) reader.n();
                if (reader.f25995e || !Float.isInfinite(fN)) {
                    return Float.valueOf(fN);
                }
                throw new JsonDataException("JSON forbids NaN and infinities: " + fN + " at path " + reader.getPath());
        }
    }

    public final String toString() {
        switch (this.f4589a) {
            case 0:
                return "RationalNumberAdapter(Double)";
            default:
                return "RationalNumberAdapter(Float)";
        }
    }
}
