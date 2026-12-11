package com.ugreen.iot.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28606b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f28610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p051dc.a f28611h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, String str, String str2, String str3, String str4) {
        super(context);
        kotlin.jvm.internal.h.g(context, "context");
        this.f28605a = str;
        this.f28606b = str2;
        this.c = str3;
        this.f28607d = str4;
        this.f28608e = 4;
        this.f28609f = true;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_bottom_common);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window3 = getWindow();
        kotlin.jvm.internal.h.d(window3);
        WindowManager.LayoutParams attributes = window3.getAttributes();
        attributes.gravity = 80;
        Window window4 = getWindow();
        kotlin.jvm.internal.h.d(window4);
        window4.setAttributes(attributes);
        TextView textView = (TextView) findViewById(R.id.tvTitle);
        this.f28610g = (TextView) findViewById(R.id.tvContent);
        Button button = (Button) findViewById(R.id.btn_positive);
        Button button2 = (Button) findViewById(R.id.btn_negative);
        ImageView imageView = (ImageView) findViewById(R.id.iv_close);
        final int i3 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f28604b;

            {
                this.f28604b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f28604b.dismiss();
                        break;
                    case 1:
                        g gVar = this.f28604b;
                        p051dc.a aVar = gVar.f28611h;
                        if (aVar == null) {
                            gVar.dismiss();
                        } else {
                            aVar.invoke();
                        }
                        break;
                    default:
                        g gVar2 = this.f28604b;
                        gVar2.getClass();
                        gVar2.dismiss();
                        break;
                }
            }
        });
        button.setText(this.c);
        button2.setText(this.f28607d);
        if (!this.f28609f) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            button2.setVisibility(8);
            imageView.setVisibility(4);
        }
        textView.setText(this.f28605a);
        TextView textView2 = this.f28610g;
        if (textView2 != null) {
            textView2.setText(this.f28606b);
        }
        TextView textView3 = this.f28610g;
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView4 = this.f28610g;
        if (textView4 != null) {
            textView4.setTextAlignment(this.f28608e);
        }
        final int i10 = 1;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f28604b;

            {
                this.f28604b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        this.f28604b.dismiss();
                        break;
                    case 1:
                        g gVar = this.f28604b;
                        p051dc.a aVar = gVar.f28611h;
                        if (aVar == null) {
                            gVar.dismiss();
                        } else {
                            aVar.invoke();
                        }
                        break;
                    default:
                        g gVar2 = this.f28604b;
                        gVar2.getClass();
                        gVar2.dismiss();
                        break;
                }
            }
        });
        final int i11 = 2;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f28604b;

            {
                this.f28604b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        this.f28604b.dismiss();
                        break;
                    case 1:
                        g gVar = this.f28604b;
                        p051dc.a aVar = gVar.f28611h;
                        if (aVar == null) {
                            gVar.dismiss();
                        } else {
                            aVar.invoke();
                        }
                        break;
                    default:
                        g gVar2 = this.f28604b;
                        gVar2.getClass();
                        gVar2.dismiss();
                        break;
                }
            }
        });
    }
}
