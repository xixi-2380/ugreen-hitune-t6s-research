package com.ugreen.uikit.widget;

import Eb.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.uimanager.ViewProps;
import com.ugreen.iot.R;
import ga.j;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R*\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/ugreen/uikit/widget/UStateView;", "Landroid/widget/FrameLayout;", "", "show", "Lkotlin/m;", "setReloadShow", "(Z)V", "", "text", "setReloadText", "(Ljava/lang/CharSequence;)V", "", ViewProps.COLOR, "setMessageTextColor", "(I)V", "Lga/j;", "listener", "setOnReloadClickListener", "(Lga/j;)V", TmpConstant.PROPERTY_VALUE, LinkFormat.HOST, "I", "getStateType", "()I", "setStateType", "stateType", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UStateView extends FrameLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f29855i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f29856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f29857b;
    public CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f29858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f29859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f29860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f29861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int stateType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.uikit_view_state, (ViewGroup) this, false);
        addView(viewInflate);
        int i3 = R.id.iv_state;
        ImageView imageView = (ImageView) d.t(R.id.iv_state, viewInflate);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            i3 = R.id.tv_message;
            TextView textView = (TextView) d.t(R.id.tv_message, viewInflate);
            if (textView != null) {
                i3 = R.id.tv_reload;
                UButton uButton = (UButton) d.t(R.id.tv_reload, viewInflate);
                if (uButton != null) {
                    this.f29856a = new a(linearLayout, imageView, textView, uButton, 11);
                    this.c = context.getText(R.string.uikit_state_no_network);
                    this.f29858d = context.getText(R.string.uikit_state_load_failed);
                    this.f29859e = context.getText(R.string.uikit_state_server_error);
                    this.f29860f = context.getText(R.string.uikit_state_timeout);
                    this.f29861g = context.getText(R.string.uikit_state_empty);
                    TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p023ba.a.f13925h);
                    h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                    try {
                        a(typedArrayObtainStyledAttributes);
                        this.f29857b = typedArrayObtainStyledAttributes.getText(2);
                        if (typedArrayObtainStyledAttributes.hasValue(3)) {
                            setMessageTextColor(typedArrayObtainStyledAttributes.getColor(3, 0));
                        }
                        setStateType(typedArrayObtainStyledAttributes.getInt(9, 0));
                        setReloadShow(typedArrayObtainStyledAttributes.getBoolean(5, true));
                        CharSequence text = typedArrayObtainStyledAttributes.getText(6);
                        if (text == null) {
                            text = getContext().getText(R.string.uikit_state_reload);
                            h.f(text, "getText(...)");
                        }
                        setReloadText(text);
                        typedArrayObtainStyledAttributes.recycle();
                        uButton.setOnClickListener(new H7.a(this));
                        return;
                    } catch (Throwable th) {
                        typedArrayObtainStyledAttributes.recycle();
                        throw th;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    public final void a(TypedArray typedArray) {
        CharSequence text = typedArray.getText(4);
        if (text == null) {
            text = this.c;
        }
        this.c = text;
        CharSequence text2 = typedArray.getText(1);
        if (text2 == null) {
            text2 = this.f29858d;
        }
        this.f29858d = text2;
        CharSequence text3 = typedArray.getText(7);
        if (text3 == null) {
            text3 = this.f29859e;
        }
        this.f29859e = text3;
        CharSequence text4 = typedArray.getText(8);
        if (text4 == null) {
            text4 = this.f29860f;
        }
        this.f29860f = text4;
        CharSequence text5 = typedArray.getText(0);
        if (text5 == null) {
            text5 = this.f29861g;
        }
        this.f29861g = text5;
    }

    public final int getStateType() {
        return this.stateType;
    }

    public final void setMessageTextColor(int color) {
        ((TextView) this.f29856a.f1355d).setTextColor(color);
    }

    public final void setReloadShow(boolean show) {
        ((UButton) this.f29856a.f1356e).setVisibility(show ? 0 : 8);
    }

    public final void setReloadText(CharSequence text) {
        UButton uButton = (UButton) this.f29856a.f1356e;
        if (text == null) {
            text = "";
        }
        uButton.setText(text);
    }

    public final void setStateType(int i3) {
        int i10;
        CharSequence charSequence;
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            i3 = 0;
        }
        this.stateType = i3;
        a aVar = this.f29856a;
        ImageView imageView = (ImageView) aVar.c;
        Context context = getContext();
        int i11 = this.stateType;
        if (i11 == 1) {
            i10 = R.drawable.ic_uikit_state_load_failed;
        } else if (i11 == 2) {
            i10 = R.drawable.ic_uikit_state_server_error;
        } else if (i11 != 3) {
            i10 = i11 != 4 ? R.drawable.ic_uikit_state_no_network : R.drawable.ic_uikit_state_empty;
        } else {
            i10 = R.drawable.ic_uikit_state_timeout;
        }
        imageView.setImageDrawable(kotlin.reflect.full.a.v(i10, context));
        TextView textView = (TextView) aVar.f1355d;
        CharSequence charSequence2 = this.f29857b;
        if (charSequence2 == null) {
            int i12 = this.stateType;
            if (i12 == 1) {
                charSequence = this.f29858d;
            } else if (i12 == 2) {
                charSequence = this.f29859e;
            } else if (i12 != 3) {
                charSequence = i12 != 4 ? this.c : this.f29861g;
            } else {
                charSequence = this.f29860f;
            }
            charSequence2 = charSequence;
            if (charSequence2 == null) {
                charSequence2 = "";
            }
        }
        textView.setText(charSequence2);
    }

    public final void setOnReloadClickListener(j listener) {
    }
}
