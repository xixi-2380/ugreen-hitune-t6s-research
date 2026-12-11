package V1;

import N1.g;
import N1.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.bumptech.glide.load.engine.A;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N1.f f5281b = new N1.f("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, N1.f.f3512e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5282a;

    public e(Context context) {
        this.f5282a = context.getApplicationContext();
    }

    @Override // N1.h
    public final /* bridge */ /* synthetic */ A a(Object obj, int i3, int i10, g gVar) {
        return c((Uri) obj, gVar);
    }

    @Override // N1.h
    public final boolean b(Object obj, g gVar) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    public final A c(Uri uri, g gVar) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new IllegalStateException("Package name for " + uri + " is null or empty");
        }
        Context context = this.f5282a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e10) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException(d1.n(uri, "Failed to obtain context or unrecognized Uri format for: "), e10);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                throw new IllegalArgumentException(d1.n(uri, "Failed to find resource id for: "));
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException(d1.n(uri, "Unrecognized Uri format: "));
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e11) {
                throw new IllegalArgumentException(d1.n(uri, "Unrecognized Uri format: "), e11);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) gVar.c(f5281b) : null;
        Drawable drawableB = theme == null ? p289y3.a.B(context, contextCreatePackageContext, identifier, null) : p289y3.a.B(context, context, identifier, theme);
        if (drawableB != null) {
            return new d(drawableB, 0);
        }
        return null;
    }
}
