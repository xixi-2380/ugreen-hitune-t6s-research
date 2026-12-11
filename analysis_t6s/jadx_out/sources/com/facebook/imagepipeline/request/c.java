package com.facebook.imagepipeline.request;

import T2.e;
import android.net.Uri;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.DownsampleMode;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final HashSet f20217t = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uri f20218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageRequest$RequestLevel f20219b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T2.d f20220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f20221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public T2.b f20222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageRequest$CacheChoice f20223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20225i;
    public boolean j;
    public Priority k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f20226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Boolean f20227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p002a3.e f20228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public T2.a f20229o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Boolean f20230p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public DownsampleMode f20231q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f20232r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f20233s;

    public static c b(b bVar) {
        c cVarD = d(bVar.getSourceUri());
        cVarD.f20222f = bVar.getImageDecodeOptions();
        cVarD.f20229o = bVar.getBytesRange();
        cVarD.f20223g = bVar.getCacheChoice();
        cVarD.f20225i = bVar.getLocalThumbnailPreviewsEnabled();
        cVarD.j = bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ();
        cVarD.f20219b = bVar.getLowestPermittedRequestLevel();
        cVarD.c = bVar.getCachesDisabled();
        if (cVarD.f20223g != ImageRequest$CacheChoice.DYNAMIC) {
            cVarD.f20233s = null;
        }
        cVarD.f20226l = bVar.getPostprocessor();
        cVarD.f20224h = bVar.getProgressiveRenderingEnabled();
        cVarD.k = bVar.getPriority();
        cVarD.f20220d = bVar.getResizeOptions();
        cVarD.f20228n = bVar.getRequestListener();
        cVarD.f20221e = bVar.getRotationOptions();
        cVarD.f20227m = bVar.shouldDecodePrefetches();
        cVarD.f20232r = bVar.getDelayMs();
        cVarD.f20233s = bVar.getDiskCacheId();
        cVarD.f20231q = bVar.getDownsampleOverride();
        cVarD.f20230p = bVar.getResizingAllowedOverride();
        return cVarD;
    }

    public static boolean c(Uri uri) {
        HashSet hashSet = f20217t;
        if (hashSet == null || uri == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(uri.getScheme())) {
                return true;
            }
        }
        return false;
    }

    public static c d(Uri uri) {
        c cVar = new c();
        cVar.f20218a = null;
        cVar.f20219b = ImageRequest$RequestLevel.FULL_FETCH;
        cVar.c = 0;
        cVar.f20220d = null;
        cVar.f20221e = null;
        cVar.f20222f = T2.b.c;
        cVar.f20223g = ImageRequest$CacheChoice.DEFAULT;
        cVar.f20224h = false;
        cVar.f20225i = false;
        cVar.j = false;
        cVar.k = Priority.HIGH;
        cVar.f20226l = null;
        cVar.f20227m = null;
        cVar.f20229o = null;
        cVar.f20230p = null;
        cVar.f20231q = null;
        cVar.f20233s = null;
        uri.getClass();
        cVar.f20218a = uri;
        return cVar;
    }

    public final b a() {
        Uri uri = this.f20218a;
        if (uri == null) {
            final String str = "Source must be set!";
            throw new RuntimeException(str) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                {
                    super(D0.c.k("Invalid request builder: ", str));
                }
            };
        }
        if (TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES.equals(B2.b.b(uri))) {
            if (!this.f20218a.isAbsolute()) {
                final String str2 = "Resource URI path must be absolute.";
                throw new RuntimeException(str2) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super(D0.c.k("Invalid request builder: ", str2));
                    }
                };
            }
            if (this.f20218a.getPath().isEmpty()) {
                final String str3 = "Resource URI must not be empty";
                throw new RuntimeException(str3) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super(D0.c.k("Invalid request builder: ", str3));
                    }
                };
            }
            try {
                Integer.parseInt(this.f20218a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                final String str4 = "Resource URI path must be a resource id.";
                throw new RuntimeException(str4) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super(D0.c.k("Invalid request builder: ", str4));
                    }
                };
            }
        }
        if (!"asset".equals(B2.b.b(this.f20218a)) || this.f20218a.isAbsolute()) {
            return new b(this);
        }
        final String str5 = "Asset URI path must be absolute.";
        throw new RuntimeException(str5) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
            {
                super(D0.c.k("Invalid request builder: ", str5));
            }
        };
    }
}
