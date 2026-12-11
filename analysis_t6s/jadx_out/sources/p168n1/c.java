package p168n1;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import coil.request.m;
import coil.util.k;
import kotlin.jvm.internal.h;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {
    @Override // p168n1.b
    public final String a(Object obj, m mVar) {
        Uri uri = (Uri) obj;
        if (!h.b(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri);
        sb2.append(Soundex.SILENT_MARKER);
        Configuration configuration = mVar.f14414a.getResources().getConfiguration();
        Bitmap.Config[] configArr = k.f14464a;
        sb2.append(configuration.uiMode & 48);
        return sb2.toString();
    }
}
