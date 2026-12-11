package okhttp3.internal;

import java.text.Normalizer;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"normalizeNfc", "", "string", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _NormalizeJvmKt {
    public static final String normalizeNfc(String string) {
        h.g(string, "string");
        String strNormalize = Normalizer.normalize(string, Normalizer.Form.NFC);
        h.f(strNormalize, "normalize(...)");
        return strNormalize;
    }
}
