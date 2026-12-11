package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import com.jieli.jl_rcsp.BuildConfig;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O f20689d = new O(1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f20690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20691b;
    public final int c;

    public O(float f10, float f11) {
        AbstractC0166a.e(f10 > CropImageView.DEFAULT_ASPECT_RATIO);
        AbstractC0166a.e(f11 > CropImageView.DEFAULT_ASPECT_RATIO);
        this.f20690a = f10;
        this.f20691b = f11;
        this.c = Math.round(f10 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O.class == obj.getClass()) {
            O o3 = (O) obj;
            if (this.f20690a == o3.f20690a && this.f20691b == o3.f20691b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f20691b) + ((Float.floatToRawIntBits(this.f20690a) + BuildConfig.VERSION_CODE) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20690a), Float.valueOf(this.f20691b)};
        int i3 = C4.G.f575a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
