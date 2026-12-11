package com.ugreen.uikit.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.facebook.react.uimanager.ViewProps;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UBottomNavigationView;
import com.yalantis.ucrop.view.CropImageView;
import ga.c;
import ga.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import p023ba.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ugreen/uikit/widget/UBottomNavigationView;", "Landroid/widget/FrameLayout;", "", "Lca/a;", "tabs", "Lkotlin/m;", "setTabs", "(Ljava/util/List;)V", "", ViewProps.COLOR, "setIndicatorColor", "(I)V", "Lkotlin/Function2;", "listener", "setOnTabSelectedListener", "(Lkotlin/jvm/functions/Function2;)V", "getCurrentTab", "()Lca/a;", "position", "setupIndicator", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UBottomNavigationView extends FrameLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f29795t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f29796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f29797b;
    public final LinkedHashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function2 f29798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f29800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f29801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f29802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f29803i;
    public Integer j;
    public final PathInterpolator k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f29804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f29805m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f29806n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f29807o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f29808p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f29809q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f29810r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f29811s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UBottomNavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        this.f29796a = new ArrayList();
        this.f29797b = new ArrayList();
        this.c = new LinkedHashMap();
        this.k = new PathInterpolator(0.34f, 1.56f, 0.64f, 1.0f);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_4);
        this.f29804l = dimensionPixelSize;
        this.f29810r = -1;
        this.f29811s = ViewConfiguration.get(context).getScaledTouchSlop();
        setMinimumHeight(getResources().getDimensionPixelSize(R.dimen.dp_52));
        if (getBackground() == null) {
            setBackgroundResource(R.drawable.uikit_segmented_tab_bg);
        }
        View view = new View(context);
        view.setBackgroundResource(R.drawable.uikit_segmented_tab_selected_pill);
        view.setVisibility(4);
        this.f29800f = view;
        addView(view, new FrameLayout.LayoutParams(0, 0));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f13919a, 0, 0);
        h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f29802h = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(1, 0));
            }
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.f29803i = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(2, 0));
            }
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                view.setBackgroundTintList(ColorStateList.valueOf(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(0, 0)).intValue()));
            }
            typedArrayObtainStyledAttributes.recycle();
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            this.f29801g = linearLayout;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            addView(linearLayout, layoutParams);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void a(UBottomNavigationView uBottomNavigationView, int i3) {
        uBottomNavigationView.setupIndicator(i3);
    }

    public static void b(UBottomNavigationView uBottomNavigationView, int i3) {
        uBottomNavigationView.setupIndicator(i3);
    }

    public static final void c(UBottomNavigationView uBottomNavigationView) {
        LinearLayout linearLayout = uBottomNavigationView.f29801g;
        ArrayList arrayList = uBottomNavigationView.f29797b;
        if (arrayList.isEmpty()) {
            uBottomNavigationView.f29800f.setVisibility(4);
            return;
        }
        ViewGroup.LayoutParams layoutParams = uBottomNavigationView.getLayoutParams();
        boolean z10 = (layoutParams == null || layoutParams.width == -2) ? false : true;
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int measuredWidth = ((View) it.next()).getMeasuredWidth();
        while (it.hasNext()) {
            int measuredWidth2 = ((View) it.next()).getMeasuredWidth();
            if (measuredWidth < measuredWidth2) {
                measuredWidth = measuredWidth2;
            }
        }
        int width = uBottomNavigationView.getWidth() - (uBottomNavigationView.f29804l * 2);
        if (width < 0) {
            width = 0;
        }
        int size = (!z10 || width <= 0) ? measuredWidth : width / arrayList.size();
        int size2 = (!z10 || width <= 0) ? 0 : width % arrayList.size();
        int i3 = 0;
        for (Object obj : arrayList) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            View view = (View) obj;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.width = (i3 < size2 ? 1 : 0) + size;
            view.setLayoutParams(layoutParams2);
            i3 = i10;
        }
        ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
        if (!z10 || width <= 0) {
            width = arrayList.size() * measuredWidth;
        }
        layoutParams3.width = width;
        linearLayout.setLayoutParams(layoutParams3);
        if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
            linearLayout.addOnLayoutChangeListener(new d(uBottomNavigationView, 1));
        } else {
            uBottomNavigationView.setupIndicator(uBottomNavigationView.f29799e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupIndicator(int position) {
        View view = this.f29800f;
        if (position >= 0) {
            ArrayList arrayList = this.f29797b;
            if (position < arrayList.size()) {
                View view2 = (View) arrayList.get(position);
                if (!view2.isLaidOut()) {
                    view2.post(new c(this, position, 1));
                    return;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                h.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.leftMargin = 0;
                layoutParams2.gravity = 51;
                layoutParams2.width = view2.getWidth();
                layoutParams2.height = view2.getHeight();
                layoutParams2.topMargin = this.f29801g.getTop();
                view.setLayoutParams(layoutParams2);
                view.setTranslationX(i(position));
                view.setVisibility(0);
                return;
            }
        }
        view.setVisibility(4);
    }

    public final void e(int i3) {
        ValueAnimator valueAnimator = this.f29809q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View view = (View) this.f29797b.get(i3);
        View view2 = this.f29800f;
        final float translationX = view2.getTranslationX();
        final float fI = i(i3);
        final int width = view2.getWidth();
        final int width2 = view.getWidth();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(this.k);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ga.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator anim) {
                int i10 = UBottomNavigationView.f29795t;
                kotlin.jvm.internal.h.g(anim, "anim");
                Object animatedValue = anim.getAnimatedValue();
                kotlin.jvm.internal.h.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                UBottomNavigationView uBottomNavigationView = this.f30637a;
                View view3 = uBottomNavigationView.f29800f;
                float f10 = fI;
                float f11 = translationX;
                view3.setTranslationX(((f10 - f11) * fFloatValue) + f11);
                View view4 = uBottomNavigationView.f29800f;
                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                kotlin.jvm.internal.h.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int i11 = width;
                layoutParams2.width = (int) (((width2 - i11) * fFloatValue) + i11);
                view4.setLayoutParams(layoutParams2);
            }
        });
        valueAnimatorOfFloat.start();
        this.f29809q = valueAnimatorOfFloat;
    }

    public final void f(View view, ca.a aVar) {
        p049da.a aVar2 = (p049da.a) this.c.get(view);
        if (aVar2 != null) {
            aVar2.f30117b.setImageResource(aVar.f14190d.intValue());
            TextView textView = aVar2.c;
            Integer num = this.f29802h;
            if (num != null) {
                textView.setTextColor(num.intValue());
                return;
            }
            Integer num2 = this.j;
            if (num2 != null) {
                textView.setTextColor(num2.intValue());
            }
        }
    }

    public final void g(View view, ca.a aVar) {
        p049da.a aVar2 = (p049da.a) this.c.get(view);
        if (aVar2 != null) {
            aVar2.f30117b.setImageResource(aVar.c);
            TextView textView = aVar2.c;
            Integer num = this.f29803i;
            if (num != null) {
                textView.setTextColor(num.intValue());
                return;
            }
            Integer num2 = this.j;
            if (num2 != null) {
                textView.setTextColor(num2.intValue());
            }
        }
    }

    public final ca.a getCurrentTab() {
        int i3 = this.f29799e;
        ArrayList arrayList = this.f29796a;
        if (i3 < arrayList.size()) {
            return (ca.a) arrayList.get(this.f29799e);
        }
        return null;
    }

    public final int h(float f10) {
        ArrayList arrayList = this.f29797b;
        int size = arrayList.size();
        float f11 = Float.MAX_VALUE;
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            float fAbs = Math.abs(f10 - ((((View) arrayList.get(i10)).getWidth() / 2.0f) + (((View) arrayList.get(i10)).getLeft() + this.f29801g.getLeft())));
            if (fAbs < f11) {
                i3 = i10;
                f11 = fAbs;
            }
        }
        return i3;
    }

    public final float i(int i3) {
        return ((View) this.f29797b.get(i3)).getLeft() + this.f29801g.getLeft();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        h.g(ev, "ev");
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        if (r1 != 3) goto L84;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.uikit.widget.UBottomNavigationView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setIndicatorColor(int color) {
        this.f29800f.setBackgroundTintList(ColorStateList.valueOf(Integer.valueOf(color).intValue()));
    }

    public final void setOnTabSelectedListener(Function2 listener) {
        h.g(listener, "listener");
        this.f29798d = listener;
    }

    public final void setTabs(List<ca.a> tabs) {
        h.g(tabs, "tabs");
        ArrayList arrayList = this.f29796a;
        arrayList.clear();
        arrayList.addAll(tabs);
        this.f29799e = 0;
        this.f29810r = -1;
        LinearLayout linearLayout = this.f29801g;
        linearLayout.removeAllViews();
        ArrayList arrayList2 = this.f29797b;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.c;
        linkedHashMap.clear();
        int i3 = 0;
        for (Object obj : arrayList) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            ca.a aVar = (ca.a) obj;
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.uikit_bottom_tab, (ViewGroup) linearLayout, false);
            int i11 = R.id.ivTabIcon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) p095h3.d.t(R.id.ivTabIcon, viewInflate);
            if (appCompatImageView != null) {
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) viewInflate;
                TextView textView = (TextView) p095h3.d.t(R.id.tvTabTitle, viewInflate);
                if (textView != null) {
                    p049da.a aVar2 = new p049da.a(linearLayoutCompat, appCompatImageView, textView);
                    h.f(linearLayoutCompat, "getRoot(...)");
                    appCompatImageView.setImageResource(aVar.c);
                    textView.setText(getContext().getString(aVar.f14189b));
                    if (this.j == null) {
                        this.j = Integer.valueOf(textView.getCurrentTextColor());
                    }
                    arrayList2.add(linearLayoutCompat);
                    linkedHashMap.put(linearLayoutCompat, aVar2);
                    linearLayout.addView(linearLayoutCompat);
                    if (i3 == 0) {
                        f(linearLayoutCompat, aVar);
                    } else {
                        g(linearLayoutCompat, aVar);
                    }
                    i3 = i10;
                } else {
                    i11 = R.id.tvTabTitle;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
        }
        if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
            linearLayout.addOnLayoutChangeListener(new d(this, 0));
        } else {
            c(this);
        }
    }
}
