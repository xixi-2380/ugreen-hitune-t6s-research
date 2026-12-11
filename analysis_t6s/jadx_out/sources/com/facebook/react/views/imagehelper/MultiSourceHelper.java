package com.facebook.react.views.imagehelper;

import D4.k;
import U2.j;
import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.react.modules.fresco.ImageCacheControl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/views/imagehelper/MultiSourceHelper;", "", "<init>", "()V", "getBestSourceForSize", "Lcom/facebook/react/views/imagehelper/MultiSourceHelper$MultiSourceResult;", "width", "", "height", "sources", "", "Lcom/facebook/react/views/imagehelper/ImageSource;", "multiplier", "", "MultiSourceResult", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiSourceHelper {
    public static final MultiSourceHelper INSTANCE = new MultiSourceHelper();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/facebook/react/views/imagehelper/MultiSourceHelper$MultiSourceResult;", "", "bestResult", "Lcom/facebook/react/views/imagehelper/ImageSource;", "bestResultInCache", "<init>", "(Lcom/facebook/react/views/imagehelper/ImageSource;Lcom/facebook/react/views/imagehelper/ImageSource;)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MultiSourceResult {
        public final ImageSource bestResult;
        public final ImageSource bestResultInCache;

        public MultiSourceResult(ImageSource imageSource, ImageSource imageSource2) {
            this.bestResult = imageSource;
            this.bestResultInCache = imageSource2;
        }
    }

    private MultiSourceHelper() {
    }

    public static final MultiSourceResult getBestSourceForSize(int width, int height, List<? extends ImageSource> sources) {
        h.g(sources, "sources");
        return getBestSourceForSize(width, height, sources, 1.0d);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    public static final MultiSourceResult getBestSourceForSize(int width, int height, List<? extends ImageSource> sources, double multiplier) {
        h.g(sources, "sources");
        if (sources.isEmpty()) {
            return new MultiSourceResult(null, null);
        }
        if (sources.size() == 1) {
            return new MultiSourceResult(sources.get(0), null);
        }
        if (width <= 0 || height <= 0) {
            return new MultiSourceResult(null, null);
        }
        j jVar = j.f5130o;
        g.d(jVar, "ImagePipelineFactory was not initialized!");
        U2.g gVarE = jVar.e();
        h.f(gVarE, "getImagePipeline(...)");
        double d10 = ((double) (width * height)) * multiplier;
        double d11 = Double.MAX_VALUE;
        ImageSource imageSource = null;
        ImageSource imageSource2 = null;
        double d12 = Double.MAX_VALUE;
        for (ImageSource imageSource3 : sources) {
            double dAbs = Math.abs(1.0d - (imageSource3.getSize() / d10));
            if (dAbs < d11) {
                imageSource2 = imageSource3;
                d11 = dAbs;
            }
            if (dAbs < d12 && imageSource3.getCacheControl() != ImageCacheControl.RELOAD) {
                Uri uri = imageSource3.getUri();
                if (uri == null ? false : gVarE.f5099f.c(new k(uri, 6))) {
                    imageSource = imageSource3;
                    d12 = dAbs;
                } else {
                    Uri uri2 = imageSource3.getUri();
                    if (gVarE.c(uri2, ImageRequest$CacheChoice.SMALL) || gVarE.c(uri2, ImageRequest$CacheChoice.DEFAULT) || gVarE.c(uri2, ImageRequest$CacheChoice.DYNAMIC)) {
                        imageSource = imageSource3;
                        d12 = dAbs;
                    }
                }
            }
        }
        return new MultiSourceResult(imageSource2, (imageSource == null || imageSource2 == null || !h.b(imageSource.getSource(), imageSource2.getSource())) ? imageSource : null);
    }
}
