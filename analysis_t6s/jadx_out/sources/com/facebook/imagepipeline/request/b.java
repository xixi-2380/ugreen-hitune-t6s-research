package com.facebook.imagepipeline.request;

import android.net.Uri;
import android.os.Build;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.DownsampleMode;
import java.io.File;
import java.util.HashMap;
import kotlin.text.x;
import p002a3.e;
import p107i.J;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final p242t2.d REQUEST_TO_URI_FN = new p206q2.a(15);
    private static boolean sCacheHashcode;
    private static boolean sUseCachedHashcodeInEquals;
    private final T2.a mBytesRange;
    private final ImageRequest$CacheChoice mCacheChoice;
    protected int mCachesDisabled;
    private final Boolean mDecodePrefetches;
    private final int mDelayMs;
    private final String mDiskCacheId;
    private final DownsampleMode mDownsampleOverride;
    private int mHashcode;
    private final T2.b mImageDecodeOptions;
    private final boolean mIsDiskCacheEnabled;
    private final boolean mIsMemoryCacheEnabled;
    private final boolean mLoadThumbnailOnly;
    private final boolean mLocalThumbnailPreviewsEnabled;
    private final ImageRequest$RequestLevel mLowestPermittedRequestLevel;
    private final d mPostprocessor;
    private final boolean mProgressiveRenderingEnabled;
    private final e mRequestListener;
    private final Priority mRequestPriority;
    private final T2.d mResizeOptions;
    private final Boolean mResizingAllowedOverride;
    private final T2.e mRotationOptions;
    private File mSourceFile;
    private final Uri mSourceUri;
    private final int mSourceUriType;

    public b(c cVar) {
        this.mCacheChoice = cVar.f20223g;
        Uri uri = cVar.f20218a;
        this.mSourceUri = uri;
        int i3 = -1;
        if (uri != null) {
            if (B2.b.c(uri)) {
                i3 = 0;
            } else if (uri.getPath() != null && "file".equals(B2.b.b(uri))) {
                String strA = p260v2.a.a(uri.getPath());
                i3 = strA != null ? x.v0(strA, "video/", false) : false ? 2 : 3;
            } else if ("content".equals(B2.b.b(uri))) {
                i3 = 4;
            } else if ("asset".equals(B2.b.b(uri))) {
                i3 = 5;
            } else if (TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES.equals(B2.b.b(uri))) {
                i3 = 6;
            } else if ("data".equals(uri.getScheme())) {
                i3 = 7;
            } else if ("android.resource".equals(B2.b.b(uri))) {
                i3 = 8;
            }
        }
        this.mSourceUriType = i3;
        this.mProgressiveRenderingEnabled = cVar.f20224h;
        this.mLocalThumbnailPreviewsEnabled = cVar.f20225i;
        this.mLoadThumbnailOnly = cVar.j;
        this.mImageDecodeOptions = cVar.f20222f;
        this.mResizeOptions = cVar.f20220d;
        T2.e eVar = cVar.f20221e;
        this.mRotationOptions = eVar == null ? T2.e.f4816b : eVar;
        this.mBytesRange = cVar.f20229o;
        this.mRequestPriority = cVar.k;
        this.mLowestPermittedRequestLevel = cVar.f20219b;
        boolean z10 = (cVar.c & 48) == 0 && (B2.b.c(cVar.f20218a) || c.c(cVar.f20218a));
        this.mIsDiskCacheEnabled = z10;
        int i10 = cVar.c;
        this.mCachesDisabled = !z10 ? i10 | 48 : i10;
        this.mIsMemoryCacheEnabled = (i10 & 15) == 0;
        this.mDecodePrefetches = cVar.f20227m;
        this.mPostprocessor = cVar.f20226l;
        this.mRequestListener = cVar.f20228n;
        this.mResizingAllowedOverride = cVar.f20230p;
        this.mDownsampleOverride = cVar.f20231q;
        this.mDelayMs = cVar.f20232r;
        this.mDiskCacheId = cVar.f20233s;
    }

    public static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static b fromFile(File file) {
        if (file == null) {
            return null;
        }
        Uri uri = B2.b.f201a;
        return fromUri(Uri.fromFile(file));
    }

    public static b fromUri(Uri uri) {
        if (uri == null) {
            return null;
        }
        return c.d(uri).a();
    }

    public static void setCacheHashcode(boolean z10) {
        sCacheHashcode = z10;
    }

    public static void setUseCachedHashcodeInEquals(boolean z10) {
        sUseCachedHashcodeInEquals = z10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (sUseCachedHashcodeInEquals) {
            int i3 = this.mHashcode;
            int i10 = bVar.mHashcode;
            if (i3 != 0 && i10 != 0 && i3 != i10) {
                return false;
            }
        }
        if (this.mLocalThumbnailPreviewsEnabled != bVar.mLocalThumbnailPreviewsEnabled || this.mIsDiskCacheEnabled != bVar.mIsDiskCacheEnabled || this.mIsMemoryCacheEnabled != bVar.mIsMemoryCacheEnabled || !g.f(this.mSourceUri, bVar.mSourceUri) || !g.f(this.mCacheChoice, bVar.mCacheChoice) || !g.f(this.mDiskCacheId, bVar.mDiskCacheId) || !g.f(this.mSourceFile, bVar.mSourceFile) || !g.f(this.mBytesRange, bVar.mBytesRange) || !g.f(this.mImageDecodeOptions, bVar.mImageDecodeOptions) || !g.f(this.mResizeOptions, bVar.mResizeOptions) || !g.f(this.mRequestPriority, bVar.mRequestPriority) || !g.f(this.mLowestPermittedRequestLevel, bVar.mLowestPermittedRequestLevel) || !g.f(Integer.valueOf(this.mCachesDisabled), Integer.valueOf(bVar.mCachesDisabled)) || !g.f(this.mDecodePrefetches, bVar.mDecodePrefetches) || !g.f(this.mResizingAllowedOverride, bVar.mResizingAllowedOverride) || !g.f(this.mDownsampleOverride, bVar.mDownsampleOverride) || !g.f(this.mRotationOptions, bVar.mRotationOptions) || this.mLoadThumbnailOnly != bVar.mLoadThumbnailOnly) {
            return false;
        }
        d dVar = this.mPostprocessor;
        p192p2.a postprocessorCacheKey = dVar != null ? dVar.getPostprocessorCacheKey() : null;
        d dVar2 = bVar.mPostprocessor;
        return g.f(postprocessorCacheKey, dVar2 != null ? dVar2.getPostprocessorCacheKey() : null) && this.mDelayMs == bVar.mDelayMs;
    }

    @Deprecated
    public boolean getAutoRotateEnabled() {
        return this.mRotationOptions.a();
    }

    public T2.a getBytesRange() {
        return this.mBytesRange;
    }

    public ImageRequest$CacheChoice getCacheChoice() {
        return this.mCacheChoice;
    }

    public int getCachesDisabled() {
        return this.mCachesDisabled;
    }

    public int getDelayMs() {
        return this.mDelayMs;
    }

    public String getDiskCacheId() {
        return this.mDiskCacheId;
    }

    public DownsampleMode getDownsampleOverride() {
        return this.mDownsampleOverride;
    }

    public T2.b getImageDecodeOptions() {
        return this.mImageDecodeOptions;
    }

    public boolean getLoadThumbnailOnlyForAndroidSdkAboveQ() {
        return Build.VERSION.SDK_INT >= 29 && this.mLoadThumbnailOnly;
    }

    public boolean getLocalThumbnailPreviewsEnabled() {
        return this.mLocalThumbnailPreviewsEnabled;
    }

    public ImageRequest$RequestLevel getLowestPermittedRequestLevel() {
        return this.mLowestPermittedRequestLevel;
    }

    public d getPostprocessor() {
        return this.mPostprocessor;
    }

    public int getPreferredHeight() {
        T2.d dVar = this.mResizeOptions;
        if (dVar != null) {
            return dVar.f4815b;
        }
        return 2048;
    }

    public int getPreferredWidth() {
        T2.d dVar = this.mResizeOptions;
        if (dVar != null) {
            return dVar.f4814a;
        }
        return 2048;
    }

    public Priority getPriority() {
        return this.mRequestPriority;
    }

    public boolean getProgressiveRenderingEnabled() {
        return this.mProgressiveRenderingEnabled;
    }

    public e getRequestListener() {
        return this.mRequestListener;
    }

    public T2.d getResizeOptions() {
        return this.mResizeOptions;
    }

    public Boolean getResizingAllowedOverride() {
        return this.mResizingAllowedOverride;
    }

    public T2.e getRotationOptions() {
        return this.mRotationOptions;
    }

    public synchronized File getSourceFile() {
        try {
            if (this.mSourceFile == null) {
                this.mSourceUri.getPath().getClass();
                this.mSourceFile = new File(this.mSourceUri.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mSourceFile;
    }

    public Uri getSourceUri() {
        return this.mSourceUri;
    }

    public int getSourceUriType() {
        return this.mSourceUriType;
    }

    public int hashCode() {
        boolean z10 = sCacheHashcode;
        int i3 = z10 ? this.mHashcode : 0;
        if (i3 != 0) {
            return i3;
        }
        d dVar = this.mPostprocessor;
        int iY = ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(ve.a.y(0, this.mCacheChoice), this.mSourceUri), Boolean.valueOf(this.mLocalThumbnailPreviewsEnabled)), this.mBytesRange), this.mRequestPriority), this.mLowestPermittedRequestLevel), Integer.valueOf(this.mCachesDisabled)), Boolean.valueOf(this.mIsDiskCacheEnabled)), Boolean.valueOf(this.mIsMemoryCacheEnabled)), this.mImageDecodeOptions), this.mDecodePrefetches), this.mResizeOptions), this.mRotationOptions), dVar != null ? dVar.getPostprocessorCacheKey() : null), this.mResizingAllowedOverride), this.mDownsampleOverride), Integer.valueOf(this.mDelayMs)), Boolean.valueOf(this.mLoadThumbnailOnly));
        if (z10) {
            this.mHashcode = iY;
        }
        return iY;
    }

    public boolean isCacheEnabled(int i3) {
        return (i3 & getCachesDisabled()) == 0;
    }

    public boolean isDiskCacheEnabled() {
        return this.mIsDiskCacheEnabled;
    }

    public boolean isMemoryCacheEnabled() {
        return this.mIsMemoryCacheEnabled;
    }

    public void recordHashCode(HashMap<String, Integer> map) {
        d dVar = this.mPostprocessor;
        p192p2.a postprocessorCacheKey = dVar != null ? dVar.getPostprocessorCacheKey() : null;
        map.put("ImageRequest", Integer.valueOf(hashCode()));
        map.put("ImageRequest.mSourceUri", Integer.valueOf(a(this.mSourceUri)));
        map.put("ImageRequest.mLocalThumbnailPreviewsEnabled", Integer.valueOf(Boolean.valueOf(this.mLocalThumbnailPreviewsEnabled).hashCode()));
        map.put("ImageRequest.mBytesRange", Integer.valueOf(a(this.mBytesRange)));
        map.put("ImageRequest.mRequestPriority", Integer.valueOf(a(this.mRequestPriority)));
        map.put("ImageRequest.mLowestPermittedRequestLevel", Integer.valueOf(a(this.mLowestPermittedRequestLevel)));
        map.put("ImageRequest.mCachesDisabled", Integer.valueOf(Integer.valueOf(this.mCachesDisabled).hashCode()));
        map.put("ImageRequest.mIsDiskCacheEnabled", Integer.valueOf(Boolean.valueOf(this.mIsDiskCacheEnabled).hashCode()));
        map.put("ImageRequest.mIsMemoryCacheEnabled", Integer.valueOf(Boolean.valueOf(this.mIsMemoryCacheEnabled).hashCode()));
        map.put("ImageRequest.mImageDecodeOptions", Integer.valueOf(a(this.mImageDecodeOptions)));
        map.put("ImageRequest.mDecodePrefetches", Integer.valueOf(a(this.mDecodePrefetches)));
        map.put("ImageRequest.mSoumResizeOptionsrceUri", Integer.valueOf(a(this.mResizeOptions)));
        map.put("ImageRequest.mRotationOptions", Integer.valueOf(a(this.mRotationOptions)));
        map.put("ImageRequest.postprocessorCacheKey", Integer.valueOf(a(postprocessorCacheKey)));
        map.put("ImageRequest.mResizingAllowedOverride", Integer.valueOf(a(this.mResizingAllowedOverride)));
        map.put("ImageRequest.mDownsampleOverride", Integer.valueOf(a(this.mDownsampleOverride)));
        map.put("ImageRequest.mDelayMs", Integer.valueOf(Integer.valueOf(this.mDelayMs).hashCode()));
        map.put("ImageRequest.mLoadThumbnailOnly", Integer.valueOf(Boolean.valueOf(this.mLoadThumbnailOnly).hashCode()));
    }

    public Boolean shouldDecodePrefetches() {
        return this.mDecodePrefetches;
    }

    public String toString() {
        J j = g.j(this);
        j.f(this.mSourceUri, "uri");
        j.f(this.mCacheChoice, "cacheChoice");
        j.f(this.mImageDecodeOptions, "decodeOptions");
        j.f(this.mPostprocessor, "postprocessor");
        j.f(this.mRequestPriority, "priority");
        j.f(this.mResizeOptions, "resizeOptions");
        j.f(this.mRotationOptions, "rotationOptions");
        j.f(this.mBytesRange, "bytesRange");
        j.f(this.mResizingAllowedOverride, "resizingAllowedOverride");
        j.f(this.mDownsampleOverride, "downsampleOverride");
        j.e("progressiveRenderingEnabled", this.mProgressiveRenderingEnabled);
        j.e("localThumbnailPreviewsEnabled", this.mLocalThumbnailPreviewsEnabled);
        j.e("loadThumbnailOnly", this.mLoadThumbnailOnly);
        j.f(this.mLowestPermittedRequestLevel, "lowestPermittedRequestLevel");
        j.f(String.valueOf(this.mCachesDisabled), "cachesDisabled");
        j.e("isDiskCacheEnabled", this.mIsDiskCacheEnabled);
        j.e("isMemoryCacheEnabled", this.mIsMemoryCacheEnabled);
        j.f(this.mDecodePrefetches, "decodePrefetches");
        j.f(String.valueOf(this.mDelayMs), "delayMs");
        return j.toString();
    }

    public static b fromUri(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return fromUri(Uri.parse(str));
    }
}
