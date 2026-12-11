package com.airbnb.lottie;

import B4.RunnableC0163c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C1029e f14576n = new C1029e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f14577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f14578b;
    public y c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f14580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f14581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14584i;
    public boolean j;
    public final HashSet k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f14585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C f14586m;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public LottieAnimationView(ThemedReactContext themedReactContext) {
        super(themedReactContext, null);
        this.f14577a = new i(this, 1);
        this.f14578b = new i(this, 0);
        this.f14579d = 0;
        this.f14580e = new w();
        this.f14583h = false;
        this.f14584i = false;
        this.j = true;
        this.k = new HashSet();
        this.f14585l = new HashSet();
        f(null);
    }

    private void setCompositionTask(C c) {
        A a2 = c.f14569d;
        w wVar = this.f14580e;
        if (a2 != null && wVar == getDrawable() && wVar.f14692a == a2.f14563a) {
            return;
        }
        this.k.add(UserActionTaken.SET_ANIMATION);
        this.f14580e.d();
        d();
        c.b(this.f14577a);
        c.a(this.f14578b);
        this.f14586m = c;
    }

    public final void c() {
        this.f14584i = false;
        this.k.add(UserActionTaken.PLAY_OPTION);
        w wVar = this.f14580e;
        wVar.f14697g.clear();
        wVar.f14693b.cancel();
        if (wVar.isVisible()) {
            return;
        }
        wVar.f14696f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void d() {
        C c = this.f14586m;
        if (c != null) {
            i iVar = this.f14577a;
            synchronized (c) {
                c.f14567a.remove(iVar);
            }
            C c10 = this.f14586m;
            i iVar2 = this.f14578b;
            synchronized (c10) {
                c10.f14568b.remove(iVar2);
            }
        }
    }

    public final void e(boolean z10) {
        boolean zRemove;
        LottieFeatureFlag lottieFeatureFlag = LottieFeatureFlag.MergePathsApi19;
        w wVar = this.f14580e;
        HashSet hashSet = (HashSet) wVar.f14703o.f234b;
        if (!z10) {
            zRemove = hashSet.remove(lottieFeatureFlag);
        } else if (Build.VERSION.SDK_INT < lottieFeatureFlag.minRequiredSdkVersion) {
            I1.d.b(String.format("%s is not supported pre SDK %d", lottieFeatureFlag.name(), Integer.valueOf(lottieFeatureFlag.minRequiredSdkVersion)));
            zRemove = false;
        } else {
            zRemove = hashSet.add(lottieFeatureFlag);
        }
        if (wVar.f14692a == null || !zRemove) {
            return;
        }
        wVar.c();
    }

    public final void f(AttributeSet attributeSet) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, E.f14572a, R.attr.lottieAnimationViewStyle, 0);
        this.j = typedArrayObtainStyledAttributes.getBoolean(4, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(21);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(16, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(11);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(21)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.f14584i = true;
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(14, false);
        w wVar = this.f14580e;
        if (z10) {
            wVar.f14693b.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(19)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(19, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(18, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(20, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(6, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(5, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(8));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(13));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(15);
        float f10 = typedArrayObtainStyledAttributes.getFloat(15, CropImageView.DEFAULT_ASPECT_RATIO);
        if (zHasValue4) {
            this.k.add(UserActionTaken.SET_PROGRESS);
        }
        wVar.w(f10);
        e(typedArrayObtainStyledAttributes.getBoolean(9, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(1, true));
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            wVar.a(new C1.e("**"), z.f14726I, new A3.a(new G(T4.c.d(typedArrayObtainStyledAttributes.getResourceId(7, -1), getContext()).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(17, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(2, asyncUpdates.ordinal());
            if (iOrdinal2 >= RenderMode.values().length) {
                iOrdinal2 = asyncUpdates.ordinal();
            }
            setAsyncUpdates(AsyncUpdates.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(12, false));
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(22, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void g() {
        this.k.add(UserActionTaken.PLAY_OPTION);
        this.f14580e.m();
    }

    public AsyncUpdates getAsyncUpdates() {
        AsyncUpdates asyncUpdates = this.f14580e.f14686O;
        return asyncUpdates != null ? asyncUpdates : AbstractC1027c.f14587a;
    }

    public boolean getAsyncUpdatesEnabled() {
        AsyncUpdates asyncUpdates = this.f14580e.f14686O;
        if (asyncUpdates == null) {
            asyncUpdates = AbstractC1027c.f14587a;
        }
        return asyncUpdates == AsyncUpdates.ENABLED;
    }

    public boolean getClipTextToBoundingBox() {
        return this.f14580e.x;
    }

    public boolean getClipToCompositionBounds() {
        return this.f14580e.f14705q;
    }

    public j getComposition() {
        Drawable drawable = getDrawable();
        w wVar = this.f14580e;
        if (drawable == wVar) {
            return wVar.f14692a;
        }
        return null;
    }

    public long getDuration() {
        j composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f14580e.f14693b.f2575h;
    }

    public String getImageAssetsFolder() {
        return this.f14580e.f14699i;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f14580e.f14704p;
    }

    public float getMaxFrame() {
        return this.f14580e.f14693b.f();
    }

    public float getMinFrame() {
        return this.f14580e.f14693b.g();
    }

    public D getPerformanceTracker() {
        j jVar = this.f14580e.f14692a;
        if (jVar != null) {
            return jVar.f14604a;
        }
        return null;
    }

    public float getProgress() {
        return this.f14580e.f14693b.e();
    }

    public RenderMode getRenderMode() {
        return this.f14580e.f14712z ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public int getRepeatCount() {
        return this.f14580e.f14693b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f14580e.f14693b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f14580e.f14693b.f2571d;
    }

    public final void h() {
        this.k.add(UserActionTaken.PLAY_OPTION);
        this.f14580e.o();
    }

    public final void i(InputStream inputStream, String str) {
        setCompositionTask(n.a(str, new CallableC1028d(1, inputStream, str), new RunnableC0163c(inputStream, 22)));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof w) {
            if ((((w) drawable).f14712z ? RenderMode.SOFTWARE : RenderMode.HARDWARE) == RenderMode.SOFTWARE) {
                this.f14580e.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        w wVar = this.f14580e;
        if (drawable2 == wVar) {
            super.invalidateDrawable(wVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void j(ZipInputStream zipInputStream, String str) {
        setCompositionTask(n.a(str, new CallableC1028d(2, zipInputStream, str), new RunnableC0163c(zipInputStream, 23)));
    }

    public final void k(String str, String str2) {
        setCompositionTask(n.a(str2, new k(getContext(), str, str2, 0), null));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f14584i) {
            return;
        }
        this.f14580e.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i3;
        if (!(parcelable instanceof C1032h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1032h c1032h = (C1032h) parcelable;
        super.onRestoreInstanceState(c1032h.getSuperState());
        this.f14581f = c1032h.f14596a;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        HashSet hashSet = this.k;
        if (!hashSet.contains(userActionTaken) && !TextUtils.isEmpty(this.f14581f)) {
            setAnimation(this.f14581f);
        }
        this.f14582g = c1032h.f14597b;
        if (!hashSet.contains(userActionTaken) && (i3 = this.f14582g) != 0) {
            setAnimation(i3);
        }
        if (!hashSet.contains(UserActionTaken.SET_PROGRESS)) {
            this.f14580e.w(c1032h.c);
        }
        if (!hashSet.contains(UserActionTaken.PLAY_OPTION) && c1032h.f14598d) {
            g();
        }
        if (!hashSet.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(c1032h.f14599e);
        }
        if (!hashSet.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(c1032h.f14600f);
        }
        if (hashSet.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(c1032h.f14601g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z10;
        C1032h c1032h = new C1032h(super.onSaveInstanceState());
        c1032h.f14596a = this.f14581f;
        c1032h.f14597b = this.f14582g;
        w wVar = this.f14580e;
        I1.f fVar = wVar.f14693b;
        I1.f fVar2 = wVar.f14693b;
        c1032h.c = fVar.e();
        if (wVar.isVisible()) {
            z10 = fVar2.f2578m;
        } else {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = wVar.f14696f;
            z10 = lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY || lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME;
        }
        c1032h.f14598d = z10;
        c1032h.f14599e = wVar.f14699i;
        c1032h.f14600f = fVar2.getRepeatMode();
        c1032h.f14601g = fVar2.getRepeatCount();
        return c1032h;
    }

    public void setAnimation(final int i3) {
        C cA;
        this.f14582g = i3;
        final String str = null;
        this.f14581f = null;
        if (isInEditMode()) {
            cA = new C(new Callable() { // from class: com.airbnb.lottie.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    LottieAnimationView lottieAnimationView = this.f14592a;
                    boolean z10 = lottieAnimationView.j;
                    int i10 = i3;
                    if (!z10) {
                        return n.f(lottieAnimationView.getContext(), i10, null);
                    }
                    Context context = lottieAnimationView.getContext();
                    return n.f(context, i10, n.k(i10, context));
                }
            }, true);
        } else if (this.j) {
            Context context = getContext();
            final String strK = n.k(i3, context);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            cA = n.a(strK, new Callable() { // from class: com.airbnb.lottie.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return n.f(context2, i3, strK);
                }
            }, null);
        } else {
            Context context2 = getContext();
            HashMap map = n.f14625a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            cA = n.a(null, new Callable() { // from class: com.airbnb.lottie.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context3 = (Context) weakReference2.get();
                    if (context3 == null) {
                        context3 = applicationContext2;
                    }
                    return n.f(context3, i3, str);
                }
            }, null);
        }
        setCompositionTask(cA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        i(new ByteArrayInputStream(str.getBytes()), null);
    }

    public void setAnimationFromUrl(String str) {
        C cA;
        int i3 = 0;
        String str2 = null;
        if (this.j) {
            Context context = getContext();
            HashMap map = n.f14625a;
            String strK = D0.c.k("url_", str);
            cA = n.a(strK, new k(context, str, strK, i3), null);
        } else {
            cA = n.a(null, new k(getContext(), str, str2, i3), null);
        }
        setCompositionTask(cA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f14580e.f14710v = z10;
    }

    public void setApplyingShadowToLayersEnabled(boolean z10) {
        this.f14580e.w = z10;
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.f14580e.f14686O = asyncUpdates;
    }

    public void setCacheComposition(boolean z10) {
        this.j = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        w wVar = this.f14580e;
        if (z10 != wVar.x) {
            wVar.x = z10;
            wVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z10) {
        w wVar = this.f14580e;
        if (z10 != wVar.f14705q) {
            wVar.f14705q = z10;
            F1.d dVar = wVar.f14706r;
            if (dVar != null) {
                dVar.f1605L = z10;
            }
            wVar.invalidateSelf();
        }
    }

    public void setComposition(j jVar) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        w wVar = this.f14580e;
        wVar.setCallback(this);
        boolean z10 = true;
        this.f14583h = true;
        ArrayList arrayList = wVar.f14697g;
        I1.f fVar = wVar.f14693b;
        if (wVar.f14692a == jVar) {
            z10 = false;
        } else {
            wVar.f14685N = true;
            wVar.d();
            wVar.f14692a = jVar;
            wVar.c();
            boolean z11 = fVar.f2577l == null;
            fVar.f2577l = jVar;
            if (z11) {
                fVar.k(Math.max(fVar.j, jVar.f14612l), Math.min(fVar.k, jVar.f14613m));
            } else {
                fVar.k((int) jVar.f14612l, (int) jVar.f14613m);
            }
            float f10 = fVar.f2575h;
            fVar.f2575h = CropImageView.DEFAULT_ASPECT_RATIO;
            fVar.f2574g = CropImageView.DEFAULT_ASPECT_RATIO;
            fVar.j((int) f10);
            fVar.d();
            wVar.w(fVar.getAnimatedFraction());
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                v vVar = (v) it.next();
                if (vVar != null) {
                    vVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            jVar.f14604a.f14570a = wVar.f14708t;
            wVar.e();
            Drawable.Callback callback = wVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(wVar);
            }
        }
        if (this.f14584i) {
            wVar.m();
        }
        this.f14583h = false;
        if (getDrawable() != wVar || z10) {
            if (!z10) {
                boolean zJ = wVar.j();
                setImageDrawable(null);
                setImageDrawable(wVar);
                if (zJ) {
                    wVar.o();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f14585l.iterator();
            while (it2.hasNext()) {
                LottieAnimationViewManager.createViewInstance$lambda$1(((w1.b) it2.next()).f38047a, jVar);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        w wVar = this.f14580e;
        wVar.f14700l = str;
        He.d dVarI = wVar.i();
        if (dVarI != null) {
            dVarI.f2556f = str;
        }
    }

    public void setFailureListener(y yVar) {
        this.c = yVar;
    }

    public void setFallbackResource(int i3) {
        this.f14579d = i3;
    }

    public void setFontAssetDelegate(AbstractC1025a abstractC1025a) {
        w wVar = this.f14580e;
        wVar.f14701m = abstractC1025a;
        He.d dVar = wVar.j;
        if (dVar != null) {
            dVar.f2555e = abstractC1025a;
        }
    }

    public void setFontMap(Map<String, Typeface> map) {
        w wVar = this.f14580e;
        if (map == wVar.k) {
            return;
        }
        wVar.k = map;
        wVar.invalidateSelf();
    }

    public void setFrame(int i3) {
        this.f14580e.p(i3);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f14580e.f14694d = z10;
    }

    public void setImageAssetDelegate(InterfaceC1026b interfaceC1026b) {
        B1.a aVar = this.f14580e.f14698h;
    }

    public void setImageAssetsFolder(String str) {
        this.f14580e.f14699i = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f14582g = 0;
        this.f14581f = null;
        d();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f14582g = 0;
        this.f14581f = null;
        d();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i3) {
        this.f14582g = 0;
        this.f14581f = null;
        d();
        super.setImageResource(i3);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f14580e.f14704p = z10;
    }

    public void setMaxFrame(int i3) {
        this.f14580e.q(i3);
    }

    public void setMaxProgress(float f10) {
        w wVar = this.f14580e;
        j jVar = wVar.f14692a;
        if (jVar == null) {
            wVar.f14697g.add(new r(wVar, f10, 0));
            return;
        }
        I1.f fVar = wVar.f14693b;
        fVar.k(fVar.j, I1.h.f(jVar.f14612l, jVar.f14613m, f10));
    }

    public void setMinAndMaxFrame(String str) {
        this.f14580e.t(str);
    }

    public void setMinFrame(int i3) {
        this.f14580e.u(i3);
    }

    public void setMinProgress(float f10) {
        w wVar = this.f14580e;
        j jVar = wVar.f14692a;
        if (jVar == null) {
            wVar.f14697g.add(new r(wVar, f10, 1));
        } else {
            wVar.u((int) I1.h.f(jVar.f14612l, jVar.f14613m, f10));
        }
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        w wVar = this.f14580e;
        if (wVar.f14709u == z10) {
            return;
        }
        wVar.f14709u = z10;
        F1.d dVar = wVar.f14706r;
        if (dVar != null) {
            dVar.p(z10);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        w wVar = this.f14580e;
        wVar.f14708t = z10;
        j jVar = wVar.f14692a;
        if (jVar != null) {
            jVar.f14604a.f14570a = z10;
        }
    }

    public void setProgress(float f10) {
        this.k.add(UserActionTaken.SET_PROGRESS);
        this.f14580e.w(f10);
    }

    public void setRenderMode(RenderMode renderMode) {
        w wVar = this.f14580e;
        wVar.f14711y = renderMode;
        wVar.e();
    }

    public void setRepeatCount(int i3) {
        this.k.add(UserActionTaken.SET_REPEAT_COUNT);
        this.f14580e.f14693b.setRepeatCount(i3);
    }

    public void setRepeatMode(int i3) {
        this.k.add(UserActionTaken.SET_REPEAT_MODE);
        this.f14580e.f14693b.setRepeatMode(i3);
    }

    public void setSafeMode(boolean z10) {
        this.f14580e.f14695e = z10;
    }

    public void setSpeed(float f10) {
        this.f14580e.f14693b.f2571d = f10;
    }

    public void setTextDelegate(H h10) {
        this.f14580e.f14702n = h10;
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f14580e.f14693b.f2579n = z10;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        w wVar;
        if (!this.f14583h && drawable == (wVar = this.f14580e) && wVar.j()) {
            this.f14584i = false;
            wVar.l();
        } else if (!this.f14583h && (drawable instanceof w)) {
            w wVar2 = (w) drawable;
            if (wVar2.j()) {
                wVar2.l();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f14580e.r(str);
    }

    public void setMinFrame(String str) {
        this.f14580e.v(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14577a = new i(this, 1);
        this.f14578b = new i(this, 0);
        this.f14579d = 0;
        this.f14580e = new w();
        this.f14583h = false;
        this.f14584i = false;
        this.j = true;
        this.k = new HashSet();
        this.f14585l = new HashSet();
        f(attributeSet);
    }

    public void setAnimation(String str) {
        C cA;
        this.f14581f = str;
        int i3 = 0;
        this.f14582g = 0;
        int i10 = 1;
        if (isInEditMode()) {
            cA = new C(new CallableC1028d(i3, this, str), true);
        } else {
            String str2 = null;
            if (this.j) {
                Context context = getContext();
                HashMap map = n.f14625a;
                String strK = D0.c.k("asset_", str);
                cA = n.a(strK, new k(context.getApplicationContext(), str, strK, i10), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = n.f14625a;
                cA = n.a(null, new k(context2.getApplicationContext(), str, str2, i10), null);
            }
        }
        setCompositionTask(cA);
    }
}
