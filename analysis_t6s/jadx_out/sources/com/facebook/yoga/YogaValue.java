package com.facebook.yoga;

import C3.j;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class YogaValue {
    public static final YogaValue c = new YogaValue(Float.NaN, YogaUnit.UNDEFINED);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final YogaValue f20452d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f20453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final YogaUnit f20454b;

    static {
        new YogaValue(CropImageView.DEFAULT_ASPECT_RATIO, YogaUnit.POINT);
        f20452d = new YogaValue(Float.NaN, YogaUnit.AUTO);
    }

    public YogaValue(float f10, YogaUnit unit) {
        h.g(unit, "unit");
        this.f20453a = f10;
        this.f20454b = unit;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof YogaValue) {
            YogaValue yogaValue = (YogaValue) obj;
            YogaUnit yogaUnit = yogaValue.f20454b;
            YogaUnit yogaUnit2 = this.f20454b;
            if (yogaUnit2 == yogaUnit) {
                return yogaUnit2 == YogaUnit.UNDEFINED || yogaUnit2 == YogaUnit.AUTO || Float.compare(this.f20453a, yogaValue.f20453a) == 0;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f20454b.intValue() + Float.floatToIntBits(this.f20453a);
    }

    public final String toString() {
        int i3 = j.f561a[this.f20454b.ordinal()];
        if (i3 == 1) {
            return "undefined";
        }
        float f10 = this.f20453a;
        if (i3 == 2) {
            return String.valueOf(f10);
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return "auto";
            }
            throw new IllegalStateException();
        }
        return f10 + "%";
    }
}
