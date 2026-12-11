package com.facebook.yoga;

import C3.b;
import C3.c;
import C3.f;
import C3.g;
import D3.a;
import com.facebook.react.views.text.ReactTextShadowNode;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@a
public abstract class YogaNodeJNIBase extends g implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public YogaNodeJNIBase f20446a;

    @a
    private float[] arr;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f20447b;
    public ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f20448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f20449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20451g;

    @a
    private int mLayoutDirection;

    public YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f20451g = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f20450f = j;
    }

    public static YogaValue l(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) j);
        YogaUnit yogaUnitFromInt = YogaUnit.fromInt((int) (j >> 32));
        h.f(yogaUnitFromInt, "fromInt(...)");
        return new YogaValue(fIntBitsToFloat, yogaUnitFromInt);
    }

    @a
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i3) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        arrayList.remove(i3);
        this.c.add(i3, yogaNodeJNIBase);
        yogaNodeJNIBase.f20446a = this;
        return yogaNodeJNIBase.f20450f;
    }

    @Override // C3.g
    public final YogaDirection b() {
        float[] fArr = this.arr;
        return YogaDirection.fromInt(fArr != null ? (int) fArr[5] : this.mLayoutDirection);
    }

    @a
    public final float baseline(float f10, float f11) {
        return ReactTextShadowNode.textBaselineFunction$lambda$4(((com.facebook.react.views.text.a) this.f20449e).f20393a, this, f10, f11);
    }

    @Override // C3.g
    public final float c() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[2] : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // C3.g
    public final float d(YogaEdge yogaEdge) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        int i3 = (int) fArr[0];
        if ((i3 & 2) != 2) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        int i10 = (i3 & 1) != 1 ? 4 : 0;
        int i11 = 10 - i10;
        switch (C3.h.f560a[yogaEdge.ordinal()]) {
            case 1:
                return this.arr[i11];
            case 2:
                return this.arr[11 - i10];
            case 3:
                return this.arr[12 - i10];
            case 4:
                return this.arr[13 - i10];
            case 5:
                return b() == YogaDirection.RTL ? this.arr[12 - i10] : this.arr[i11];
            case 6:
                return b() == YogaDirection.RTL ? this.arr[i11] : this.arr[12 - i10];
            default:
                throw new IllegalArgumentException("Cannot get layout paddings of multi-edge shorthands");
        }
    }

    @Override // C3.g
    public final float e() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[1] : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // C3.g
    public final float f() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[3] : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // C3.g
    public final float g() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[4] : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // C3.g
    public final boolean h() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return (((int) fArr[0]) & 16) == 16;
        }
        return this.f20451g;
    }

    @Override // C3.g
    public final void i() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.f20451g = false;
    }

    @Override // C3.g
    public final YogaNodeJNIBase j(int i3) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.remove(i3);
        yogaNodeJNIBase.f20446a = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f20450f, yogaNodeJNIBase.f20450f);
        return yogaNodeJNIBase;
    }

    @Override // C3.g
    public final void k() {
        this.f20448d = null;
        this.f20449e = null;
        this.arr = null;
        this.f20451g = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f20450f);
    }

    @a
    public final long measure(float f10, int i3, float f11, int i10) {
        f fVar = this.f20448d;
        if (fVar != null) {
            return fVar.measure(this, f10, YogaMeasureMode.fromInt(i3), f11, YogaMeasureMode.fromInt(i10));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }
}
