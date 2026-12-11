package coil.decode;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;
import coil.p039size.Scale;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f14236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f14237b;
    public final /* synthetic */ Ref$BooleanRef c;

    public t(Ref$ObjectRef ref$ObjectRef, u uVar, Ref$BooleanRef ref$BooleanRef) {
        this.f14236a = ref$ObjectRef;
        this.f14237b = uVar;
        this.c = ref$BooleanRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        this.f14236a.element = imageDecoder;
        Size size = imageInfo.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        coil.request.m mVar = this.f14237b.f14239b;
        coil.p039size.f fVar = mVar.f14416d;
        Scale scale = mVar.f14417e;
        coil.p039size.f fVar2 = coil.p039size.f.c;
        int iE = kotlin.jvm.internal.h.b(fVar, fVar2) ? width : coil.util.a.e(fVar.f14449a, scale);
        coil.request.m mVar2 = this.f14237b.f14239b;
        coil.p039size.f fVar3 = mVar2.f14416d;
        int iE2 = kotlin.jvm.internal.h.b(fVar3, fVar2) ? height : coil.util.a.e(fVar3.f14450b, mVar2.f14417e);
        if (width > 0 && height > 0 && (width != iE || height != iE2)) {
            double dA = w.a(width, height, iE, iE2, this.f14237b.f14239b.f14417e);
            boolean z10 = dA < 1.0d;
            this.c.element = z10;
            if (z10 || !this.f14237b.f14239b.f14418f) {
                imageDecoder.setTargetSize(p078fc.b.W(((double) width) * dA), p078fc.b.W(dA * ((double) height)));
            }
        }
        coil.request.m mVar3 = this.f14237b.f14239b;
        imageDecoder.setAllocator(coil.util.a.c(mVar3.f14415b) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!mVar3.f14419g ? 1 : 0);
        ColorSpace colorSpace = mVar3.c;
        if (colorSpace != null) {
            imageDecoder.setTargetColorSpace(colorSpace);
        }
        imageDecoder.setUnpremultipliedRequired(!mVar3.f14420h);
        if (mVar3.f14422l.f14427a.get("coil#animated_transformation") != null) {
            throw new ClassCastException();
        }
        imageDecoder.setPostProcessor(null);
    }
}
