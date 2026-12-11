package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.ugreen.iot.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static N0 f7691g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f7693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f7694b = new WeakHashMap(0);
    public TypedValue c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public He.d f7696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f7690f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final M0 f7692h = new M0(6);

    public static synchronized N0 b() {
        try {
            if (f7691g == null) {
                f7691g = new N0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7691g;
    }

    public static synchronized PorterDuffColorFilter e(int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        M0 m2 = f7692h;
        m2.getClass();
        int i10 = (31 + i3) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) m2.g(Integer.valueOf(mode.hashCode() + i10));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i3, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(int i3, Context context) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i3, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            androidx.collection.k kVar = (androidx.collection.k) this.f7694b.get(context);
            drawableNewDrawable = null;
            if (kVar != null && (weakReference = (WeakReference) kVar.c(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    kVar.h(j);
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableR = null;
        if (this.f7696e != null) {
            if (i3 == R.drawable.abc_cab_background_top_material) {
                layerDrawableR = new LayerDrawable(new Drawable[]{c(R.drawable.abc_cab_background_internal_bg, context), c(R.drawable.abc_cab_background_top_mtrl_alpha, context)});
            } else if (i3 == R.drawable.abc_ratingbar_material) {
                layerDrawableR = He.d.r(this, context, R.dimen.abc_star_big);
            } else if (i3 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableR = He.d.r(this, context, R.dimen.abc_star_medium);
            } else if (i3 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableR = He.d.r(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableR == null) {
            return layerDrawableR;
        }
        layerDrawableR.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableR.getConstantState();
                if (constantState2 != null) {
                    androidx.collection.k kVar2 = (androidx.collection.k) this.f7694b.get(context);
                    if (kVar2 == null) {
                        kVar2 = new androidx.collection.k((Object) null);
                        this.f7694b.put(context, kVar2);
                    }
                    kVar2.g(j, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableR;
    }

    public final synchronized Drawable c(int i3, Context context) {
        return d(context, i3, false);
    }

    public final synchronized Drawable d(Context context, int i3, boolean z10) {
        Drawable drawableA;
        try {
            if (!this.f7695d) {
                this.f7695d = true;
                Drawable drawableC = c(R.drawable.abc_vector_test, context);
                if (drawableC == null || (!(drawableC instanceof Z0.p) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.f7695d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(i3, context);
            if (drawableA == null) {
                drawableA = context.getDrawable(i3);
            }
            if (drawableA != null) {
                drawableA = g(context, i3, z10, drawableA);
            }
            if (drawableA != null) {
                AbstractC0343o0.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(int i3, Context context) {
        ColorStateList colorStateList;
        androidx.collection.E e10;
        WeakHashMap weakHashMap = this.f7693a;
        ColorStateList colorStateListS = null;
        colorStateList = (weakHashMap == null || (e10 = (androidx.collection.E) weakHashMap.get(context)) == null) ? null : (ColorStateList) e10.d(i3);
        if (colorStateList == null) {
            He.d dVar = this.f7696e;
            if (dVar != null) {
                colorStateListS = dVar.s(i3, context);
            }
            if (colorStateListS != null) {
                if (this.f7693a == null) {
                    this.f7693a = new WeakHashMap();
                }
                androidx.collection.E e11 = (androidx.collection.E) this.f7693a.get(context);
                if (e11 == null) {
                    e11 = new androidx.collection.E(0);
                    this.f7693a.put(context, e11);
                }
                e11.b(i3, colorStateListS);
            }
            colorStateList = colorStateListS;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    public final Drawable g(Context context, int i3, boolean z10, Drawable drawable) {
        int i10;
        boolean z11;
        int iRound;
        Drawable drawableMutate;
        ColorStateList colorStateListF = f(i3, context);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Drawable drawableMutate2 = drawable.mutate();
            drawableMutate2.setTintList(colorStateListF);
            if (this.f7696e != null && i3 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
            return drawableMutate2;
        }
        if (this.f7696e != null) {
            if (i3 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = i1.c(R.attr.colorControlNormal, context);
                PorterDuff.Mode mode2 = C0353u.f7956b;
                He.d.u(drawableFindDrawableByLayerId, iC, mode2);
                He.d.u(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), i1.c(R.attr.colorControlNormal, context), mode2);
                He.d.u(layerDrawable.findDrawableByLayerId(android.R.id.progress), i1.c(R.attr.colorControlActivated, context), mode2);
                return drawable;
            }
            if (i3 == R.drawable.abc_ratingbar_material || i3 == R.drawable.abc_ratingbar_indicator_material || i3 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = i1.b(R.attr.colorControlNormal, context);
                PorterDuff.Mode mode3 = C0353u.f7956b;
                He.d.u(drawableFindDrawableByLayerId2, iB, mode3);
                He.d.u(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), i1.c(R.attr.colorControlActivated, context), mode3);
                He.d.u(layerDrawable2.findDrawableByLayerId(android.R.id.progress), i1.c(R.attr.colorControlActivated, context), mode3);
                return drawable;
            }
        }
        He.d dVar = this.f7696e;
        boolean z12 = false;
        if (dVar != null) {
            PorterDuff.Mode mode4 = C0353u.f7956b;
            if (He.d.m((int[]) dVar.f2552a, i3)) {
                i10 = R.attr.colorControlNormal;
            } else if (He.d.m((int[]) dVar.c, i3)) {
                i10 = R.attr.colorControlActivated;
            } else {
                if (He.d.m((int[]) dVar.f2554d, i3)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i3 == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i10 = 16842800;
                        z11 = true;
                    } else {
                        if (i3 != R.drawable.abc_dialog_material_background) {
                            i10 = 0;
                            z11 = false;
                        }
                        iRound = -1;
                    }
                    if (z11) {
                        drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(C0353u.c(i1.c(i10, context), mode4));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        z12 = true;
                    }
                }
                i10 = 16842801;
            }
            z11 = true;
            iRound = -1;
            if (z11) {
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C0353u.c(i1.c(i10, context), mode4));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                z12 = true;
            }
        }
        if (z12 || !z10) {
            return drawable;
        }
        return null;
    }
}
