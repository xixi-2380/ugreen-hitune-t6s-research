package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.appcompat.widget.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0329h0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f7862l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f7863m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7864a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7865b = false;
    public float c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7866d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7867e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f7868f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7869g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f7870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f7871i;
    public final Context j;
    public final C0323e0 k;

    public C0329h0(TextView textView) {
        this.f7871i = textView;
        this.j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.k = new C0325f0();
        } else {
            this.k = new C0323e0();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i3 : iArr) {
                if (i3 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i3)) < 0) {
                    arrayList.add(Integer.valueOf(i3));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i10 = 0; i10 < size; i10++) {
                    iArr2[i10] = ((Integer) arrayList.get(i10)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f7863m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    public static Object e(Object obj, String str, Object obj2) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.f7865b) {
                if (this.f7871i.getMeasuredHeight() <= 0 || this.f7871i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.k.b(this.f7871i) ? 1048576 : (this.f7871i.getMeasuredWidth() - this.f7871i.getTotalPaddingLeft()) - this.f7871i.getTotalPaddingRight();
                int height = (this.f7871i.getHeight() - this.f7871i.getCompoundPaddingBottom()) - this.f7871i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f7862l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f7871i.getTextSize()) {
                            g(fC, 0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f7865b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f7868f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i3 = length - 1;
        int i10 = 0;
        int i11 = 1;
        while (i11 <= i3) {
            int i12 = (i11 + i3) / 2;
            int i13 = this.f7868f[i12];
            TextView textView = this.f7871i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            CharSequence charSequence = (transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null) ? text : transformation;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f7870h;
            if (textPaint == null) {
                this.f7870h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f7870h.set(textView.getPaint());
            this.f7870h.setTextSize(i13);
            StaticLayout staticLayoutA = AbstractC0321d0.a(charSequence, (Layout.Alignment) e(textView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines, this.f7871i, this.f7870h, this.k);
            if ((maxLines == -1 || (staticLayoutA.getLineCount() <= maxLines && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == charSequence.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i14 = i12 + 1;
                i10 = i11;
                i11 = i14;
            } else {
                i10 = i12 - 1;
                i3 = i10;
            }
        }
        return this.f7868f[i10];
    }

    public final boolean f() {
        return j() && this.f7864a != 0;
    }

    public final void g(float f10, int i3) {
        Context context = this.j;
        float fApplyDimension = TypedValue.applyDimension(i3, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f7871i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f7865b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f7864a == 1) {
            if (!this.f7869g || this.f7868f.length == 0) {
                int iFloor = ((int) Math.floor((this.f7867e - this.f7866d) / this.c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i3 = 0; i3 < iFloor; i3++) {
                    iArr[i3] = Math.round((i3 * this.c) + this.f7866d);
                }
                this.f7868f = b(iArr);
            }
            this.f7865b = true;
        } else {
            this.f7865b = false;
        }
        return this.f7865b;
    }

    public final boolean i() {
        int[] iArr = this.f7868f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f7869g = z10;
        if (z10) {
            this.f7864a = 1;
            this.f7866d = iArr[0];
            this.f7867e = iArr[length - 1];
            this.c = -1.0f;
        }
        return z10;
    }

    public final boolean j() {
        return !(this.f7871i instanceof AppCompatEditText);
    }

    public final void k(float f10, float f11, float f12) {
        if (f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f7864a = 1;
        this.f7866d = f10;
        this.f7867e = f11;
        this.c = f12;
        this.f7869g = false;
    }
}
