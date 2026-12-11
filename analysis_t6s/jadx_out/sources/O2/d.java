package O2;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import com.facebook.drawee.generic.RoundingParams$RoundingMethod;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends c {
    /* JADX WARN: Code duplicated, block: B:172:0x0323 A[PHI: r0 r2 r3
  0x0323: PHI (r0v21 boolean) = (r0v16 boolean), (r0v23 boolean) binds: [B:188:0x0343, B:171:0x0321] A[DONT_GENERATE, DONT_INLINE]
  0x0323: PHI (r2v15 boolean) = (r2v11 boolean), (r2v17 boolean) binds: [B:188:0x0343, B:171:0x0321] A[DONT_GENERATE, DONT_INLINE]
  0x0323: PHI (r3v16 boolean) = (r3v11 boolean), (r3v18 boolean) binds: [B:188:0x0343, B:171:0x0321] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:173:0x0325 A[PHI: r0 r2 r3
  0x0325: PHI (r0v18 boolean) = (r0v16 boolean), (r0v16 boolean), (r0v23 boolean), (r0v23 boolean) binds: [B:187:0x0341, B:188:0x0343, B:170:0x031f, B:171:0x0321] A[DONT_GENERATE, DONT_INLINE]
  0x0325: PHI (r2v13 boolean) = (r2v11 boolean), (r2v11 boolean), (r2v17 boolean), (r2v17 boolean) binds: [B:187:0x0341, B:188:0x0343, B:170:0x031f, B:171:0x0321] A[DONT_GENERATE, DONT_INLINE]
  0x0325: PHI (r3v13 boolean) = (r3v11 boolean), (r3v11 boolean), (r3v18 boolean), (r3v18 boolean) binds: [B:187:0x0341, B:188:0x0343, B:170:0x031f, B:171:0x0321] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    public void inflateHierarchy(Context context, AttributeSet attributeSet) throws Throwable {
        int i3;
        int i10;
        int i11;
        int i12;
        int i13;
        float f10;
        boolean z10;
        boolean z11;
        boolean z12;
        int integer;
        boolean z13;
        int i14;
        boolean z14;
        boolean z15;
        int i15;
        int i16;
        int i17;
        int i18;
        float f11;
        int i19;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        int i20;
        Context context2 = context;
        p058e3.a.s();
        p058e3.a.s();
        M2.b bVar = new M2.b(context2.getResources());
        int i21 = 8;
        int i22 = 4;
        int i23 = 3;
        int i24 = 7;
        int i25 = 2;
        int i26 = 6;
        float f12 = CropImageView.DEFAULT_ASPECT_RATIO;
        ?? r12 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, F2.a.f1680a);
            try {
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                integer = 0;
                int i27 = 0;
                int dimensionPixelSize = 0;
                boolean z23 = true;
                boolean z24 = true;
                boolean z25 = true;
                boolean z26 = true;
                boolean z27 = true;
                boolean z28 = true;
                boolean z29 = true;
                boolean z30 = true;
                while (i27 < indexCount) {
                    try {
                        int index = typedArrayObtainStyledAttributes.getIndex(i27);
                        if (index == 0) {
                            try {
                                bVar.f3330l = p095h3.d.A(typedArrayObtainStyledAttributes, index);
                                i15 = i26;
                                z17 = z23;
                                z22 = z30;
                                i20 = dimensionPixelSize;
                                i19 = i22;
                                z21 = z25;
                                i18 = i23;
                                z20 = z29;
                                i16 = i24;
                                z19 = z27;
                                i17 = i25;
                                z18 = z24;
                                f11 = f12;
                                z16 = z26;
                                dimensionPixelSize = i20;
                                z30 = z22;
                            } catch (Throwable th) {
                                th = th;
                            }
                        } else if (index == i26) {
                            bVar.f3324d = p095h3.d.v(context2, typedArrayObtainStyledAttributes, index);
                            i15 = i26;
                            z17 = z23;
                            z22 = z30;
                            i20 = dimensionPixelSize;
                            i19 = i22;
                            z21 = z25;
                            i18 = i23;
                            z20 = z29;
                            i16 = i24;
                            z19 = z27;
                            i17 = i25;
                            z18 = z24;
                            f11 = f12;
                            z16 = z26;
                            dimensionPixelSize = i20;
                            z30 = z22;
                        } else {
                            i15 = i26;
                            if (index == i21) {
                                Drawable drawableV = p095h3.d.v(context2, typedArrayObtainStyledAttributes, index);
                                if (drawableV == null) {
                                    bVar.f3333o = null;
                                } else {
                                    StateListDrawable stateListDrawable = new StateListDrawable();
                                    stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableV);
                                    bVar.f3333o = stateListDrawable;
                                }
                            } else if (index == 10) {
                                bVar.j = p095h3.d.v(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == i25) {
                                bVar.f3323b = typedArrayObtainStyledAttributes.getInt(index, r12);
                            } else if (index == 28) {
                                bVar.c = typedArrayObtainStyledAttributes.getFloat(index, f12);
                            } else if (index == i24) {
                                bVar.f3325e = p095h3.d.A(typedArrayObtainStyledAttributes, index);
                            } else if (index == 12) {
                                bVar.f3326f = p095h3.d.v(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == 13) {
                                bVar.f3327g = p095h3.d.A(typedArrayObtainStyledAttributes, index);
                            } else if (index == i23) {
                                bVar.f3328h = p095h3.d.v(context2, typedArrayObtainStyledAttributes, index);
                            } else if (index == i22) {
                                bVar.f3329i = p095h3.d.A(typedArrayObtainStyledAttributes, index);
                            } else if (index == 11) {
                                bVar.k = p095h3.d.A(typedArrayObtainStyledAttributes, index);
                            } else {
                                if (index == 9) {
                                    integer = typedArrayObtainStyledAttributes.getInteger(index, integer);
                                } else if (index == 1) {
                                    bVar.f3331m = p095h3.d.v(context2, typedArrayObtainStyledAttributes, index);
                                } else if (index == 5) {
                                    Drawable drawableV2 = p095h3.d.v(context2, typedArrayObtainStyledAttributes, index);
                                    if (drawableV2 == null) {
                                        bVar.f3332n = null;
                                    } else {
                                        bVar.f3332n = Arrays.asList(drawableV2);
                                    }
                                } else if (index == 14) {
                                    p095h3.d.z(bVar).f3338b = typedArrayObtainStyledAttributes.getBoolean(index, r12);
                                } else {
                                    if (index != 24) {
                                        int i28 = dimensionPixelSize;
                                        if (index == 20) {
                                            z17 = z23;
                                            try {
                                                z23 = typedArrayObtainStyledAttributes.getBoolean(index, z17);
                                                dimensionPixelSize = i28;
                                                z17 = z23;
                                                i19 = i22;
                                                z21 = z25;
                                                i18 = i23;
                                                z20 = z29;
                                                i16 = i24;
                                                z19 = z27;
                                                i17 = i25;
                                                z18 = z24;
                                                f11 = f12;
                                                z16 = z26;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } else {
                                            z17 = z23;
                                            i19 = i22;
                                            if (index == 21) {
                                                try {
                                                    z25 = typedArrayObtainStyledAttributes.getBoolean(index, z25);
                                                    indexCount = indexCount;
                                                    dimensionPixelSize = i28;
                                                    z21 = z25;
                                                    i18 = i23;
                                                    z20 = z29;
                                                    i16 = i24;
                                                    z19 = z27;
                                                    i17 = i25;
                                                    z18 = z24;
                                                    f11 = f12;
                                                    z16 = z26;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            } else {
                                                z21 = z25;
                                                i18 = i23;
                                                if (index == 16) {
                                                    try {
                                                        z29 = typedArrayObtainStyledAttributes.getBoolean(index, z29);
                                                        indexCount = indexCount;
                                                        dimensionPixelSize = i28;
                                                        z20 = z29;
                                                        i16 = i24;
                                                        z19 = z27;
                                                        i17 = i25;
                                                        z18 = z24;
                                                        f11 = f12;
                                                        z16 = z26;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                    }
                                                } else {
                                                    z20 = z29;
                                                    i16 = i24;
                                                    if (index == 17) {
                                                        try {
                                                            z27 = typedArrayObtainStyledAttributes.getBoolean(index, z27);
                                                            indexCount = indexCount;
                                                            dimensionPixelSize = i28;
                                                            z19 = z27;
                                                            i17 = i25;
                                                            z18 = z24;
                                                            f11 = f12;
                                                            z16 = z26;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                        }
                                                    } else {
                                                        z19 = z27;
                                                        i17 = i25;
                                                        if (index != 22) {
                                                            z18 = z24;
                                                            f11 = f12;
                                                            if (index == 19) {
                                                                try {
                                                                    z26 = typedArrayObtainStyledAttributes.getBoolean(index, z26);
                                                                    indexCount = indexCount;
                                                                    dimensionPixelSize = i28;
                                                                    z16 = z26;
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                }
                                                            } else {
                                                                z16 = z26;
                                                                if (index == 18) {
                                                                    z22 = z30;
                                                                    try {
                                                                        z30 = typedArrayObtainStyledAttributes.getBoolean(index, z22);
                                                                        indexCount = indexCount;
                                                                        dimensionPixelSize = i28;
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                    }
                                                                } else {
                                                                    indexCount = indexCount;
                                                                    z22 = z30;
                                                                    if (index == 15) {
                                                                        try {
                                                                            z28 = typedArrayObtainStyledAttributes.getBoolean(index, z28);
                                                                            dimensionPixelSize = i28;
                                                                        } catch (Throwable th8) {
                                                                            th = th8;
                                                                        }
                                                                    } else {
                                                                        boolean z31 = z28;
                                                                        if (index == 23) {
                                                                            M2.d dVarZ = p095h3.d.z(bVar);
                                                                            z28 = z31;
                                                                            dVarZ.f3339d = typedArrayObtainStyledAttributes.getColor(index, 0);
                                                                            dVarZ.f3337a = RoundingParams$RoundingMethod.OVERLAY_COLOR;
                                                                            i20 = i28;
                                                                        } else {
                                                                            z28 = z31;
                                                                            if (index == 27) {
                                                                                M2.d dVarZ2 = p095h3.d.z(bVar);
                                                                                float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                                                dVarZ2.getClass();
                                                                                i20 = i28;
                                                                                g.b(dimensionPixelSize2 >= f11, "the border width cannot be < 0");
                                                                                dVarZ2.f3340e = dimensionPixelSize2;
                                                                            } else {
                                                                                i20 = i28;
                                                                                if (index == 25) {
                                                                                    p095h3.d.z(bVar).f3341f = typedArrayObtainStyledAttributes.getColor(index, 0);
                                                                                } else if (index == 26) {
                                                                                    M2.d dVarZ3 = p095h3.d.z(bVar);
                                                                                    float dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                                                    dVarZ3.getClass();
                                                                                    g.b(dimensionPixelSize3 >= f11, "the padding cannot be < 0");
                                                                                    dVarZ3.f3342g = dimensionPixelSize3;
                                                                                }
                                                                            }
                                                                        }
                                                                        dimensionPixelSize = i20;
                                                                    }
                                                                    z30 = z22;
                                                                }
                                                            }
                                                            typedArrayObtainStyledAttributes.recycle();
                                                            context.getResources().getConfiguration().getLayoutDirection();
                                                            throw th;
                                                        }
                                                        try {
                                                            z24 = typedArrayObtainStyledAttributes.getBoolean(index, z24);
                                                            indexCount = indexCount;
                                                            dimensionPixelSize = i28;
                                                            z18 = z24;
                                                            f11 = f12;
                                                            z16 = z26;
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        typedArrayObtainStyledAttributes.recycle();
                                        context.getResources().getConfiguration().getLayoutDirection();
                                        throw th;
                                    }
                                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize);
                                }
                                z17 = z23;
                                i19 = i22;
                                z21 = z25;
                                i18 = i23;
                                z20 = z29;
                                i16 = i24;
                                z19 = z27;
                                i17 = i25;
                                z18 = z24;
                                f11 = f12;
                                z16 = z26;
                            }
                            z17 = z23;
                            z22 = z30;
                            i20 = dimensionPixelSize;
                            i19 = i22;
                            z21 = z25;
                            i18 = i23;
                            z20 = z29;
                            i16 = i24;
                            z19 = z27;
                            i17 = i25;
                            z18 = z24;
                            f11 = f12;
                            z16 = z26;
                            dimensionPixelSize = i20;
                            z30 = z22;
                        }
                        i27++;
                        context2 = context;
                        indexCount = indexCount;
                        z26 = z16;
                        f12 = f11;
                        i21 = 8;
                        r12 = 0;
                        z24 = z18;
                        i25 = i17;
                        z27 = z19;
                        i24 = i16;
                        z29 = z20;
                        i23 = i18;
                        z25 = z21;
                        i22 = i19;
                        z23 = z17;
                        i26 = i15;
                    } catch (Throwable th10) {
                        th = th10;
                    }
                }
                i13 = i26;
                boolean z32 = z23;
                boolean z33 = z30;
                int i29 = dimensionPixelSize;
                i3 = i22;
                boolean z34 = z25;
                i10 = i23;
                boolean z35 = z29;
                i11 = i24;
                boolean z36 = z27;
                i12 = i25;
                boolean z37 = z24;
                f10 = f12;
                boolean z38 = z26;
                typedArrayObtainStyledAttributes.recycle();
                if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
                    z14 = z32 && z38;
                    z11 = z34 && z37;
                    z15 = z36 && z33;
                    if (z35 && z28) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else {
                    z14 = z32 && z37;
                    z11 = z34 && z38;
                    z15 = z36 && z28;
                    if (z35 && z33) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                }
                boolean z39 = z15;
                z12 = z14;
                z10 = z39;
                i14 = i29;
            } catch (Throwable th11) {
                th = th11;
            }
        } else {
            i3 = 4;
            i10 = 3;
            i11 = 7;
            i12 = 2;
            i13 = 6;
            f10 = 0.0f;
            z10 = true;
            z11 = true;
            z12 = true;
            integer = 0;
            z13 = true;
            i14 = 0;
        }
        if (bVar.j != null && integer > 0) {
            bVar.j = new com.facebook.drawee.drawable.b(bVar.j, integer);
        }
        if (i14 > 0) {
            M2.d dVarZ4 = p095h3.d.z(bVar);
            float f13 = z12 ? i14 : f10;
            float f14 = z11 ? i14 : f10;
            float f15 = z10 ? i14 : f10;
            float f16 = z13 ? i14 : f10;
            if (dVarZ4.c == null) {
                dVarZ4.c = new float[8];
            }
            float[] fArr = dVarZ4.c;
            fArr[1] = f13;
            fArr[0] = f13;
            fArr[i10] = f14;
            fArr[i12] = f14;
            fArr[5] = f15;
            fArr[i3] = f15;
            fArr[i11] = f16;
            fArr[i13] = f16;
        }
        p058e3.a.s();
        setAspectRatio(bVar.c);
        setHierarchy(bVar.a());
        p058e3.a.s();
    }
}
