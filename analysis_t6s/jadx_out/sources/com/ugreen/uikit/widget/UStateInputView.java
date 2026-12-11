package com.ugreen.uikit.widget;

import J7.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.R0;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.iot.R;
import ga.i;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001EJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00042\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u000bJ\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u000bJ\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u000bJ\u0017\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001c\u0010\u0012J\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010\u0012J\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u0006J\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0006J\u0017\u0010#\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010\u000bJ\u0019\u0010$\u001a\u00020\u00042\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b$\u0010\u000eJ\u0015\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\u0006J\u0015\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b'\u0010\u0006J\u0017\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b)\u0010\u0012J%\u0010,\u001a\u00020\u00042\u0016\u0010+\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u001d\u0010/\u001a\u00020\u00042\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u000101¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u000101¢\u0006\u0004\b4\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R*\u0010A\u001a\u00020\b2\u0006\u0010;\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u000bR(\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\u0010;\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010\u0012¨\u0006F"}, d2 = {"Lcom/ugreen/uikit/widget/UStateInputView;", "Landroid/widget/LinearLayout;", "", "show", "Lkotlin/m;", "setRequiredShow", "(Z)V", "setLeftIconShow", "", "resId", "setLeftIconRes", "(I)V", "tintColor", "setLeftIconTint", "(Ljava/lang/Integer;)V", "", "hint", "setHint", "(Ljava/lang/CharSequence;)V", "imeOptions", "setImeOptions", "inputType", "setInputType", "hide", "setPasswordHide", "maxLength", "setInputMaxLength", "errorText", "setErrorText", "setRightShow", "text", "setRightText", "disabled", "setRightTextDisabled", "setRightIconShow", "setRightIconRes", "setRightIconTint", "setClearIconShow", "follow", "setErrorTextHighlight", "tipText", "setInputTipText", "Lkotlin/Function1;", "listener", "setOnTextChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "setOnInputClearListener", "(Ldc/a;)V", "Landroid/view/View$OnClickListener;", "setOnRightTextClickListener", "(Landroid/view/View$OnClickListener;)V", "setOnRightIconClickListener", "Landroid/widget/EditText;", LinkFormat.DOMAIN, "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "editText", TmpConstant.PROPERTY_VALUE, "j", "I", "getInputState", "()I", "setInputState", "inputState", "getText", "()Ljava/lang/CharSequence;", "setText", "ga/i", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UStateInputView extends LinearLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Function1 f29830A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public a f29831B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public View.OnClickListener f29832C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public View.OnClickListener f29833D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f29834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f29835b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final EditText editText;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f29837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageButton f29838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageButton f29839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f29840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f29841i;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int inputState;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f29842l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29843m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f29844n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f29845o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f29846p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f29847q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f29848r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29849s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f29850t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f29851u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f29852v;
    public int w;
    public InputFilter.LengthFilter x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29853y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f29854z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UStateInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        this.f29834a = linearLayout;
        ImageView imageView = new ImageView(context);
        this.f29835b = imageView;
        TextView textView = new TextView(context);
        this.c = textView;
        EditText editText = new EditText(context);
        this.editText = editText;
        TextView textView2 = new TextView(context);
        this.f29837e = textView2;
        ImageButton imageButton = new ImageButton(context);
        this.f29838f = imageButton;
        ImageButton imageButton2 = new ImageButton(context);
        this.f29839g = imageButton2;
        TextView textView3 = new TextView(context);
        this.f29840h = textView3;
        TextView textView4 = new TextView(context);
        this.f29841i = textView4;
        this.f29850t = true;
        this.f29851u = true;
        this.w = -1;
        setOrientation(1);
        setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setMinimumHeight(p195p6.a.n(R.dimen.dp_54, this));
        linearLayout.setPaddingRelative(p195p6.a.n(R.dimen.dp_16, this), 0, p195p6.a.n(R.dimen.dp_16, this), 0);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(p195p6.a.n(R.dimen.dp_22, this), p195p6.a.n(R.dimen.dp_22, this));
        layoutParams.setMarginEnd(p195p6.a.n(R.dimen.dp_4, this));
        linearLayout.addView(imageView, layoutParams);
        textView.setText(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD);
        textView.setTextDirection(5);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setTextAppearance(R.style.text_body_1_regular);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        editText.setTextDirection(5);
        editText.setTextAlignment(5);
        editText.setBackground(null);
        editText.setSingleLine(true);
        editText.setPadding(0, 0, 0, 0);
        editText.setMinWidth(0);
        editText.setMinHeight(0);
        editText.setGravity(16);
        editText.setInputType(1);
        editText.setImeOptions(6);
        editText.setTextAppearance(R.style.text_body_1_regular);
        editText.addTextChangedListener(new R0(this, 3));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginStart(p195p6.a.n(R.dimen.dp_4, this));
        linearLayout.addView(editText, layoutParams2);
        textView2.setSingleLine(true);
        textView2.setTextDirection(5);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(8388629);
        textView2.setMaxWidth(p195p6.a.n(R.dimen.dp_220, this));
        textView2.setTextAppearance(R.style.text_body_1_regular);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginStart(p195p6.a.n(R.dimen.dp_16, this));
        linearLayout.addView(textView2, layoutParams3);
        imageButton.setBackgroundColor(0);
        imageButton.setPadding(0, 0, 0, 0);
        imageButton.setScaleType(scaleType);
        imageButton.setOnClickListener(new b(this, 19));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(p195p6.a.n(R.dimen.dp_22, this), p195p6.a.n(R.dimen.dp_22, this));
        layoutParams4.setMarginStart(p195p6.a.n(R.dimen.dp_16, this));
        linearLayout.addView(imageButton, layoutParams4);
        imageButton2.setBackgroundColor(0);
        imageButton2.setPadding(0, 0, 0, 0);
        imageButton2.setScaleType(scaleType);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(p195p6.a.n(R.dimen.dp_22, this), p195p6.a.n(R.dimen.dp_22, this));
        layoutParams5.setMarginStart(p195p6.a.n(R.dimen.dp_16, this));
        linearLayout.addView(imageButton2, layoutParams5);
        textView3.setTextDirection(5);
        textView3.setTextAppearance(R.style.text_body_2_regular);
        textView3.setTextColor(p195p6.a.h(R.color.color_font_weak, this));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = p195p6.a.n(R.dimen.dp_8, this);
        addView(textView3, layoutParams6);
        textView4.setTextDirection(5);
        textView4.setTextAppearance(R.style.text_body_2_regular);
        textView4.setTextColor(p195p6.a.h(R.color.color_font_alert, this));
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = p195p6.a.n(R.dimen.dp_8, this);
        addView(textView4, layoutParams7);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p023ba.a.f13924g);
            h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                setInputState(typedArrayObtainStyledAttributes.getInt(18, 0));
                this.k = typedArrayObtainStyledAttributes.getBoolean(12, false);
                this.f29842l = typedArrayObtainStyledAttributes.getBoolean(8, false);
                this.f29843m = typedArrayObtainStyledAttributes.getResourceId(7, 0);
                this.f29844n = typedArrayObtainStyledAttributes.hasValue(9) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(9, 0)) : null;
                this.f29845o = typedArrayObtainStyledAttributes.getBoolean(16, false);
                this.f29846p = typedArrayObtainStyledAttributes.getBoolean(14, false);
                this.f29847q = typedArrayObtainStyledAttributes.getResourceId(13, 0);
                this.f29848r = typedArrayObtainStyledAttributes.hasValue(15) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(15, 0)) : null;
                this.f29850t = typedArrayObtainStyledAttributes.getBoolean(4, true);
                this.f29851u = typedArrayObtainStyledAttributes.getBoolean(6, true);
                setHint(typedArrayObtainStyledAttributes.getText(1));
                setText(typedArrayObtainStyledAttributes.getText(0));
                if (typedArrayObtainStyledAttributes.hasValue(2)) {
                    setInputType(typedArrayObtainStyledAttributes.getInt(2, 1));
                }
                setPasswordHide(typedArrayObtainStyledAttributes.getBoolean(11, false));
                setImeOptions(typedArrayObtainStyledAttributes.getInt(3, 6));
                setInputMaxLength(typedArrayObtainStyledAttributes.getInt(10, -1));
                setRightText(typedArrayObtainStyledAttributes.getText(17));
                setInputTipText(typedArrayObtainStyledAttributes.getText(19));
                setErrorText(typedArrayObtainStyledAttributes.getText(5));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        b();
    }

    public final void a() {
        PasswordTransformationMethod passwordTransformationMethod = this.f29852v ? PasswordTransformationMethod.getInstance() : null;
        EditText editText = this.editText;
        editText.setTransformationMethod(passwordTransformationMethod);
        Editable text = editText.getText();
        editText.setSelection(text != null ? text.length() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    public final void b() {
        int i3;
        int i10;
        int i11;
        int i12 = this.inputState;
        boolean z10 = i12 == 2;
        boolean z11 = i12 == 1;
        int i13 = R.color.color_font_primary;
        if (z10) {
            i3 = R.color.color_font_disabled;
        } else {
            i3 = (z11 && this.f29851u) ? R.color.color_font_alert : R.color.color_font_primary;
        }
        int iH = p195p6.a.h(i3, this);
        int iH2 = p195p6.a.h(z10 ? R.color.color_font_disabled : R.color.color_font_weak, this);
        if (z10 || this.f29849s) {
            i13 = R.color.color_font_disabled;
        }
        int iH3 = p195p6.a.h(i13, this);
        int iH4 = p195p6.a.h(R.color.color_font_alert, this);
        int i14 = z11 ? R.drawable.uikit_input_bg_error : R.drawable.uikit_card_opacity_round_12;
        LinearLayout linearLayout = this.f29834a;
        linearLayout.setBackgroundResource(i14);
        linearLayout.setEnabled(!z10);
        EditText editText = this.editText;
        editText.setEnabled(!z10);
        editText.setTextColor(iH);
        editText.setHintTextColor(iH2);
        this.f29837e.setTextColor(iH3);
        TextView textView = this.c;
        textView.setTextColor(iH4);
        textView.setAlpha(z10 ? 0.4f : 1.0f);
        textView.setVisibility(this.k ? 0 : 8);
        TextView textView2 = this.f29840h;
        if (z11) {
            i10 = 8;
        } else {
            CharSequence text = textView2.getText();
            h.f(text, "getText(...)");
            if (text.length() > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        textView2.setVisibility(i10);
        TextView textView3 = this.f29841i;
        if (z11) {
            CharSequence text2 = textView3.getText();
            h.f(text2, "getText(...)");
            if (text2.length() > 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        } else {
            i11 = 8;
        }
        textView3.setVisibility(i11);
        boolean z12 = this.f29842l && this.f29843m != 0;
        int i15 = z12 ? 0 : 8;
        ImageView imageView = this.f29835b;
        imageView.setVisibility(i15);
        if (z12) {
            imageView.setImageDrawable(c(this.f29843m, this.f29844n));
        }
        d();
        e();
    }

    public final Drawable c(int i3, Integer num) {
        Drawable drawableMutate;
        Drawable drawableV = kotlin.reflect.full.a.v(i3, getContext());
        if (drawableV == null || (drawableMutate = drawableV.mutate()) == null) {
            return null;
        }
        if (num != null) {
            drawableMutate.setTint(num.intValue());
        }
        return drawableMutate;
    }

    public final void d() {
        Editable text;
        boolean z10 = (!this.f29850t || this.inputState == 2 || (text = this.editText.getText()) == null || text.length() == 0) ? false : true;
        int i3 = z10 ? 0 : 8;
        ImageButton imageButton = this.f29838f;
        imageButton.setVisibility(i3);
        if (z10) {
            imageButton.setImageDrawable(c(R.drawable.ic_uikit_remove_solid, Integer.valueOf(p195p6.a.h(R.color.color_icon_disabled, this))));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void e() {
        boolean z10;
        boolean z11 = this.inputState == 2;
        boolean z12 = this.f29845o;
        TextView textView = this.f29837e;
        if (z12) {
            CharSequence text = textView.getText();
            h.f(text, "getText(...)");
            if (text.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        boolean z13 = this.f29846p && this.f29847q != 0;
        textView.setVisibility(z10 ? 0 : 8);
        textView.setEnabled((z11 || this.f29849s) ? false : true);
        textView.setOnClickListener((z11 || this.f29849s) ? null : this.f29832C);
        int i3 = z13 ? 0 : 8;
        ImageButton imageButton = this.f29839g;
        imageButton.setVisibility(i3);
        if (z13) {
            imageButton.setImageDrawable(c(this.f29847q, this.f29848r));
        }
        imageButton.setOnClickListener(this.f29833D);
    }

    public final EditText getEditText() {
        return this.editText;
    }

    public final int getInputState() {
        return this.inputState;
    }

    public final CharSequence getText() {
        return this.editText.getText();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        setInputState(iVar.f30653d);
        this.k = iVar.f30654e;
        this.f29842l = iVar.f30655f;
        this.f29843m = iVar.f30656g;
        this.f29844n = iVar.f30657h;
        this.f29845o = iVar.f30658i;
        this.f29837e.setText(iVar.j);
        this.f29849s = iVar.k;
        this.f29846p = iVar.f30659l;
        this.f29847q = iVar.f30660m;
        this.f29848r = iVar.f30661n;
        this.f29850t = iVar.f30662o;
        this.f29840h.setText(iVar.f30663p);
        this.f29841i.setText(iVar.f30664q);
        this.f29851u = iVar.f30665r;
        String str = iVar.f30666s;
        EditText editText = this.editText;
        editText.setHint(str);
        editText.setInputType(iVar.f30667t);
        this.f29852v = iVar.f30668u;
        editText.setImeOptions(iVar.f30669v);
        setInputMaxLength(iVar.w);
        this.f29854z = true;
        try {
            String str2 = ((i) parcelable).f30651a;
            if (str2 == null) {
                str2 = "";
            }
            editText.setText(str2);
            this.f29854z = false;
            a();
            b();
            Editable text = editText.getText();
            int length = text != null ? text.length() : 0;
            editText.setSelection(p000a.a.p(iVar.f30652b, 0, length), p000a.a.p(iVar.c, 0, length));
        } catch (Throwable th) {
            this.f29854z = false;
            throw th;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        iVar.f30662o = true;
        iVar.f30665r = true;
        iVar.f30667t = 1;
        iVar.f30669v = 6;
        iVar.w = -1;
        EditText editText = this.editText;
        Editable text = editText.getText();
        iVar.f30651a = text != null ? text.toString() : null;
        iVar.f30652b = editText.getSelectionStart();
        iVar.c = editText.getSelectionEnd();
        iVar.f30653d = this.inputState;
        iVar.f30654e = this.k;
        iVar.f30655f = this.f29842l;
        iVar.f30656g = this.f29843m;
        iVar.f30657h = this.f29844n;
        iVar.f30658i = this.f29845o;
        CharSequence text2 = this.f29837e.getText();
        iVar.j = text2 != null ? text2.toString() : null;
        iVar.k = this.f29849s;
        iVar.f30659l = this.f29846p;
        iVar.f30660m = this.f29847q;
        iVar.f30661n = this.f29848r;
        iVar.f30662o = this.f29850t;
        CharSequence text3 = this.f29840h.getText();
        iVar.f30663p = text3 != null ? text3.toString() : null;
        CharSequence text4 = this.f29841i.getText();
        iVar.f30664q = text4 != null ? text4.toString() : null;
        iVar.f30665r = this.f29851u;
        CharSequence hint = editText.getHint();
        iVar.f30666s = hint != null ? hint.toString() : null;
        iVar.f30667t = editText.getInputType();
        iVar.f30668u = this.f29852v;
        iVar.f30669v = editText.getImeOptions();
        iVar.w = this.w;
        return iVar;
    }

    public final void setClearIconShow(boolean show) {
        this.f29850t = show;
        d();
    }

    public final void setErrorText(CharSequence errorText) {
        TextView textView = this.f29841i;
        if (h.b(textView.getText(), errorText)) {
            return;
        }
        textView.setText(errorText);
        b();
    }

    public final void setErrorTextHighlight(boolean follow) {
        this.f29851u = follow;
        b();
    }

    public final void setHint(CharSequence hint) {
        this.editText.setHint(hint);
    }

    public final void setImeOptions(int imeOptions) {
        this.editText.setImeOptions(imeOptions);
    }

    public final void setInputMaxLength(int maxLength) {
        Integer numValueOf = Integer.valueOf(maxLength);
        if (maxLength < 0) {
            numValueOf = null;
        }
        this.w = numValueOf != null ? numValueOf.intValue() : -1;
        InputFilter.LengthFilter lengthFilter = this.x;
        EditText editText = this.editText;
        InputFilter[] filters = editText.getFilters();
        h.f(filters, "getFilters(...)");
        ArrayList arrayList = new ArrayList();
        for (InputFilter inputFilter : filters) {
            if (lengthFilter == null || inputFilter != lengthFilter) {
                arrayList.add(inputFilter);
            }
        }
        InputFilter.LengthFilter lengthFilter2 = this.w != -1 ? new InputFilter.LengthFilter(this.w) : null;
        this.x = lengthFilter2;
        editText.setFilters((InputFilter[]) s.P0(t.c0(lengthFilter2), arrayList).toArray(new InputFilter[0]));
        int i3 = this.w;
        Editable text = editText.getText();
        if (text == null || i3 == -1 || text.length() <= i3) {
            return;
        }
        editText.setText(text.subSequence(0, i3));
        Editable text2 = editText.getText();
        editText.setSelection(text2 != null ? text2.length() : 0);
    }

    public final void setInputState(int i3) {
        int i10 = 1;
        if (i3 != 1) {
            i10 = 2;
            if (i3 != 2) {
                i10 = 0;
            }
        }
        if (this.inputState == i10) {
            return;
        }
        this.inputState = i10;
        b();
    }

    public final void setInputTipText(CharSequence tipText) {
        this.f29840h.setText(tipText);
        b();
    }

    public final void setInputType(int inputType) {
        this.editText.setInputType(inputType);
        a();
    }

    public final void setLeftIconRes(int resId) {
        this.f29843m = resId;
        b();
    }

    public final void setLeftIconShow(boolean show) {
        this.f29842l = show;
        b();
    }

    public final void setLeftIconTint(Integer tintColor) {
        this.f29844n = tintColor;
        b();
    }

    public final void setOnInputClearListener(a listener) {
        this.f29831B = listener;
    }

    public final void setOnRightIconClickListener(View.OnClickListener listener) {
        this.f29833D = listener;
        e();
    }

    public final void setOnRightTextClickListener(View.OnClickListener listener) {
        this.f29832C = listener;
        e();
    }

    public final void setOnTextChangedListener(Function1 listener) {
        this.f29830A = listener;
    }

    public final void setPasswordHide(boolean hide) {
        this.f29852v = hide;
        a();
    }

    public final void setRequiredShow(boolean show) {
        this.k = show;
        b();
    }

    public final void setRightIconRes(int resId) {
        this.f29847q = resId;
        b();
    }

    public final void setRightIconShow(boolean show) {
        this.f29846p = show;
        b();
    }

    public final void setRightIconTint(Integer tintColor) {
        this.f29848r = tintColor;
        b();
    }

    public final void setRightShow(boolean show) {
        this.f29845o = show;
        b();
    }

    public final void setRightText(CharSequence text) {
        this.f29837e.setText(text);
        b();
    }

    public final void setRightTextDisabled(boolean disabled) {
        if (this.f29849s == disabled) {
            return;
        }
        this.f29849s = disabled;
        b();
    }

    public final void setText(CharSequence charSequence) {
        this.editText.setText(charSequence);
    }
}
