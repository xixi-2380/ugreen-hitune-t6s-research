package coil.fetch;

import Z0.p;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import androidx.appcompat.widget.d1;
import coil.decode.DataSource;
import coil.decode.w;
import coil.request.m;
import java.io.IOException;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.text.q;
import kotlin.text.x;
import okio.Okio;
import org.xmlpull.v1.XmlPullParserException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f14292b;
    public final m c;

    public /* synthetic */ b(Uri uri, m mVar, int i3) {
        this.f14291a = i3;
        this.f14292b = uri;
        this.c = mVar;
    }

    @Override // coil.fetch.h
    public final Object a(Continuation continuation) throws XmlPullParserException, IOException {
        Integer numW0;
        Drawable drawable;
        int i3 = this.f14291a;
        Uri uri = this.f14292b;
        m mVar = this.c;
        boolean z10 = true;
        switch (i3) {
            case 0:
                String strI0 = s.I0(s.z0(1, uri.getPathSegments()), "/", null, null, null, 62);
                return new l(w.c(Okio.buffer(Okio.source(mVar.f14414a.getAssets().open(strI0))), mVar.f14414a, new coil.decode.a(strI0)), coil.util.k.b(MimeTypeMap.getSingleton(), strI0), DataSource.DISK);
            default:
                String authority = uri.getAuthority();
                if (authority != null) {
                    if (q.N0(authority)) {
                        authority = null;
                    }
                    if (authority != null) {
                        String str = (String) s.M0(uri.getPathSegments());
                        if (str == null || (numW0 = x.w0(str)) == null) {
                            throw new IllegalStateException(d1.n(uri, "Invalid android.resource URI: "));
                        }
                        int iIntValue = numW0.intValue();
                        Context context = mVar.f14414a;
                        Resources resources = authority.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        String strB = coil.util.k.b(MimeTypeMap.getSingleton(), charSequence.subSequence(q.P0(charSequence, '/', 0, 6), charSequence.length()).toString());
                        if (!kotlin.jvm.internal.h.b(strB, "text/xml")) {
                            TypedValue typedValue2 = new TypedValue();
                            return new l(w.c(Okio.buffer(Okio.source(resources.openRawResource(iIntValue, typedValue2))), context, new coil.decode.x(authority, iIntValue, typedValue2.density)), strB, DataSource.DISK);
                        }
                        if (authority.equals(context.getPackageName())) {
                            drawable = kotlin.reflect.full.a.v(iIntValue, context);
                            if (drawable == null) {
                                throw new IllegalStateException(B.b(iIntValue, "Invalid resource ID: ").toString());
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = p081g0.k.f30444a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                throw new IllegalStateException(B.b(iIntValue, "Invalid resource ID: ").toString());
                            }
                        }
                        if (!(drawable instanceof VectorDrawable) && !(drawable instanceof p)) {
                            z10 = false;
                        }
                        if (z10) {
                            drawable = new BitmapDrawable(context.getResources(), coil.util.f.b(drawable, mVar.f14415b, mVar.f14416d, mVar.f14417e, mVar.f14418f));
                        }
                        return new e(drawable, z10, DataSource.DISK);
                    }
                }
                throw new IllegalStateException(d1.n(uri, "Invalid android.resource URI: "));
        }
    }
}
