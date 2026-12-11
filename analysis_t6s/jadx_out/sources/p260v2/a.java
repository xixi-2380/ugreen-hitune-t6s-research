package p260v2;

import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f37930a = E.O(new Pair("mkv", "video/x-matroska"), new Pair("glb", "model/gltf-binary"));

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, java.util.Map] */
    public static final String a(String path) {
        String strSubstring;
        h.g(path, "path");
        int iP0 = q.P0(path, '.', 0, 6);
        if (iP0 < 0 || iP0 == path.length() - 1) {
            strSubstring = null;
        } else {
            strSubstring = path.substring(iP0 + 1);
            h.f(strSubstring, "substring(...)");
        }
        if (strSubstring == null) {
            return null;
        }
        Locale US = Locale.US;
        h.f(US, "US");
        String lowerCase = strSubstring.toLowerCase(US);
        h.f(lowerCase, "toLowerCase(...)");
        String mimeTypeFromExtension = (String) b.c.get(lowerCase);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = b.f37931a.getMimeTypeFromExtension(lowerCase);
        }
        return mimeTypeFromExtension == null ? (String) f37930a.get(lowerCase) : mimeTypeFromExtension;
    }
}
