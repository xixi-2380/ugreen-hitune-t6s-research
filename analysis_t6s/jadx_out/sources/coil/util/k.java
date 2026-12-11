package coil.util;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.webkit.MimeTypeMap;
import coil.p039size.Scale;
import coil.request.s;
import com.ugreen.iot.R;
import java.io.Closeable;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config[] f14464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config f14465b;
    public static final Headers c;

    static {
        int i3 = Build.VERSION.SDK_INT;
        f14464a = i3 >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        f14465b = i3 >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        c = new Headers.Builder().build();
    }

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || kotlin.text.q.N0(str)) {
            return null;
        }
        String strJ1 = kotlin.text.q.j1(kotlin.text.q.j1(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(kotlin.text.q.e1('.', kotlin.text.q.e1('/', strJ1, strJ1), ""));
    }

    public static final s c(View view) {
        s sVar;
        Object tag = view.getTag(R.id.coil_request_manager);
        s sVar2 = tag instanceof s ? (s) tag : null;
        if (sVar2 != null) {
            return sVar2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(R.id.coil_request_manager);
                sVar = tag2 instanceof s ? (s) tag2 : null;
                if (sVar == null) {
                    sVar = new s(view);
                    view.addOnAttachStateChangeListener(sVar);
                    view.setTag(R.id.coil_request_manager, sVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }

    public static final boolean d(Uri uri) {
        return kotlin.jvm.internal.h.b(uri.getScheme(), "file") && kotlin.jvm.internal.h.b((String) kotlin.collections.s.E0(uri.getPathSegments()), "android_asset");
    }

    public static final int e(p000a.a aVar, Scale scale) {
        if (aVar instanceof coil.p039size.a) {
            return ((coil.p039size.a) aVar).f14444e;
        }
        int i3 = j.f14463b[scale.ordinal()];
        if (i3 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i3 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
