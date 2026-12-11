package androidx.compose.foundation.gestures;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0437s implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0438t f8550a;

    public C0437s(C0438t c0438t) {
        this.f8550a = c0438t;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.foundation.gestures.Q
    public final float a(float f10) {
        return Float.isNaN(f10) ? CropImageView.DEFAULT_ASPECT_RATIO : ((Number) this.f8550a.f8558a.invoke(Float.valueOf(f10))).floatValue();
    }
}
