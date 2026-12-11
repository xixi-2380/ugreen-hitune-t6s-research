package com.ugreen.uikit.widget;

import Eb.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.uimanager.ViewProps;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UTermsView;
import ga.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import p095h3.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0010J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0015\u001a\u00020\u00042\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0006¨\u0006\u001c"}, d2 = {"Lcom/ugreen/uikit/widget/UTermsView;", "Landroid/widget/LinearLayout;", "", "checked", "Lkotlin/m;", "setTermsChecked", "(Z)V", "allow", "setAllowUncheckedAction", "", "text", "setActionText", "(Ljava/lang/CharSequence;)V", ViewProps.ENABLED, "setActionEnabled", "setTermsText", "Lga/l;", "listener", "setOnTermsCheckedChangeListener", "(Lga/l;)V", "Lkotlin/Function2;", "setOnActionClickListener", "(Lkotlin/jvm/functions/Function2;)V", TmpConstant.PROPERTY_VALUE, "f", "Z", "setInternalChecked", "internalChecked", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UTermsView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f29863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f29864b;
    public Function2 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean internalChecked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UTermsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        this.f29866e = true;
        setOrientation(1);
        setPaddingRelative(p195p6.a.n(R.dimen.dp_16, this), p195p6.a.n(R.dimen.dp_0, this), p195p6.a.n(R.dimen.dp_16, this), p195p6.a.n(R.dimen.dp_24, this));
        LayoutInflater.from(context).inflate(R.layout.uikit_view_terms, this);
        int i3 = R.id.btn_terms_action;
        Button button = (Button) d.t(R.id.btn_terms_action, this);
        if (button != null) {
            i3 = R.id.cb_terms;
            UCheckBox uCheckBox = (UCheckBox) d.t(R.id.cb_terms, this);
            if (uCheckBox != null) {
                i3 = R.id.ll_terms_text_row;
                LinearLayout linearLayout = (LinearLayout) d.t(R.id.ll_terms_text_row, this);
                if (linearLayout != null) {
                    i3 = R.id.tv_terms_text;
                    TextView textView = (TextView) d.t(R.id.tv_terms_text, this);
                    if (textView != null) {
                        this.f29863a = new a(this, button, uCheckBox, linearLayout, textView);
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        textView.setHighlightColor(0);
                        final int i10 = 0;
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ga.k

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ UTermsView f30671b;

                            {
                                this.f30671b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i10) {
                                    case 0:
                                        UTermsView.a(this.f30671b);
                                        break;
                                    case 1:
                                        UTermsView.b(this.f30671b);
                                        break;
                                    default:
                                        UTermsView uTermsView = this.f30671b;
                                        Function2 function2 = uTermsView.c;
                                        if (function2 != null) {
                                            function2.invoke(uTermsView, Boolean.valueOf(uTermsView.internalChecked));
                                        }
                                        break;
                                }
                            }
                        });
                        final int i11 = 1;
                        uCheckBox.setOnClickListener(new View.OnClickListener(this) { // from class: ga.k

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ UTermsView f30671b;

                            {
                                this.f30671b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i11) {
                                    case 0:
                                        UTermsView.a(this.f30671b);
                                        break;
                                    case 1:
                                        UTermsView.b(this.f30671b);
                                        break;
                                    default:
                                        UTermsView uTermsView = this.f30671b;
                                        Function2 function2 = uTermsView.c;
                                        if (function2 != null) {
                                            function2.invoke(uTermsView, Boolean.valueOf(uTermsView.internalChecked));
                                        }
                                        break;
                                }
                            }
                        });
                        final int i12 = 2;
                        button.setOnClickListener(new View.OnClickListener(this) { // from class: ga.k

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ UTermsView f30671b;

                            {
                                this.f30671b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i12) {
                                    case 0:
                                        UTermsView.a(this.f30671b);
                                        break;
                                    case 1:
                                        UTermsView.b(this.f30671b);
                                        break;
                                    default:
                                        UTermsView uTermsView = this.f30671b;
                                        Function2 function2 = uTermsView.c;
                                        if (function2 != null) {
                                            function2.invoke(uTermsView, Boolean.valueOf(uTermsView.internalChecked));
                                        }
                                        break;
                                }
                            }
                        });
                        if (attributeSet != null) {
                            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p023ba.a.f13926i);
                            h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                            try {
                                setTermsText(typedArrayObtainStyledAttributes.getText(3));
                                button.setText(typedArrayObtainStyledAttributes.getText(1));
                                setInternalChecked(typedArrayObtainStyledAttributes.getBoolean(2, false));
                                this.f29865d = typedArrayObtainStyledAttributes.getBoolean(0, false);
                                typedArrayObtainStyledAttributes.recycle();
                            } catch (Throwable th) {
                                typedArrayObtainStyledAttributes.recycle();
                                throw th;
                            }
                        }
                        c();
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
    }

    public static void a(UTermsView uTermsView) {
        uTermsView.setInternalChecked(!uTermsView.internalChecked);
    }

    public static void b(UTermsView uTermsView) {
        uTermsView.setInternalChecked(((UCheckBox) uTermsView.f29863a.f1355d).isChecked());
    }

    private final void setInternalChecked(boolean z10) {
        if (this.internalChecked == z10) {
            return;
        }
        this.internalChecked = z10;
        c();
        l lVar = this.f29864b;
        if (lVar != null) {
            lVar.b(this, z10);
        }
        sendAccessibilityEvent(1);
    }

    public final void c() {
        a aVar = this.f29863a;
        ((UCheckBox) aVar.f1355d).setChecked(this.internalChecked);
        ((Button) aVar.c).setEnabled(this.f29866e && (this.internalChecked || this.f29865d));
        setSelected(this.internalChecked);
    }

    public final void setActionEnabled(boolean enabled) {
        if (this.f29866e == enabled) {
            return;
        }
        this.f29866e = enabled;
        c();
    }

    public final void setActionText(CharSequence text) {
        ((Button) this.f29863a.c).setText(text);
    }

    public final void setAllowUncheckedAction(boolean allow) {
        if (this.f29865d == allow) {
            return;
        }
        this.f29865d = allow;
        c();
    }

    public final void setOnActionClickListener(Function2 listener) {
        this.c = listener;
    }

    public final void setOnTermsCheckedChangeListener(l listener) {
        this.f29864b = listener;
    }

    public final void setTermsChecked(boolean checked) {
        setInternalChecked(checked);
    }

    public final void setTermsText(CharSequence text) {
        TextView textView = (TextView) this.f29863a.f1356e;
        TextPaint paint = textView.getPaint();
        h.f(paint, "getPaint(...)");
        textView.setText(p064ea.a.a(text, paint));
    }
}
