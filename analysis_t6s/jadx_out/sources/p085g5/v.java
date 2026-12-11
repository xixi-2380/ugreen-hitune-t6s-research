package p085g5;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.k;
import com.google.android.material.textfield.TextInputLayout;
import com.ugreen.iot.R;
import com.ugreen.unisdk.h6magic.custom.ota.a;
import com.ugreen.unisdk.h6magic.jl.operate.c;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f30582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatTextView f30583b;
    public CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f30584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f30585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f30586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView.ScaleType f30588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View.OnLongClickListener f30589i;
    public boolean j;

    public v(TextInputLayout textInputLayout, c cVar) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f30582a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f30584d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.f30583b = appCompatTextView;
        if (a.N(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f30589i;
        checkableImageButton.setOnClickListener(null);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
        this.f30589i = null;
        checkableImageButton.setOnLongClickListener(null);
        com.bumptech.glide.c.S(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) cVar.c;
        if (typedArray.hasValue(69)) {
            this.f30585e = a.v(getContext(), cVar, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f30586f = k.j(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(cVar.p(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f30587g) {
            this.f30587g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeJ = com.bumptech.glide.c.j(typedArray.getInt(68, -1));
            this.f30588h = scaleTypeJ;
            checkableImageButton.setScaleType(scaleTypeJ);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            appCompatTextView.setTextColor(cVar.o(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.c = TextUtils.isEmpty(text2) ? null : text2;
        appCompatTextView.setText(text2);
        e();
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.f30584d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return this.f30583b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f30584d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f30585e;
            PorterDuff.Mode mode = this.f30586f;
            TextInputLayout textInputLayout = this.f30582a;
            com.bumptech.glide.c.b(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            com.bumptech.glide.c.N(textInputLayout, checkableImageButton, this.f30585e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f30589i;
        checkableImageButton.setOnClickListener(null);
        com.bumptech.glide.c.S(checkableImageButton, onLongClickListener);
        this.f30589i = null;
        checkableImageButton.setOnLongClickListener(null);
        com.bumptech.glide.c.S(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z10) {
        CheckableImageButton checkableImageButton = this.f30584d;
        if ((checkableImageButton.getVisibility() == 0) != z10) {
            checkableImageButton.setVisibility(z10 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f30582a.f21426d;
        if (editText == null) {
            return;
        }
        if (this.f30584d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
        this.f30583b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i3 = (this.c == null || this.j) ? 8 : 0;
        setVisibility((this.f30584d.getVisibility() == 0 || i3 == 0) ? 0 : 8);
        this.f30583b.setVisibility(i3);
        this.f30582a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        d();
    }
}
