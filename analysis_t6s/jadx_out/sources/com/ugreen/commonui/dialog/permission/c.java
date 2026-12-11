package com.ugreen.commonui.dialog.permission;

import android.os.Bundle;
import android.view.View;
import com.ugreen.common.dialog.BaseDialogFragment;
import com.ugreen.iot.R;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/commonui/dialog/permission/c;", "Lcom/ugreen/common/dialog/BaseDialogFragment;", "Lp9/a;", "", "<init>", "()V", "commonUi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class c extends BaseDialogFragment<p198p9.a, Object> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f27729i = "";
    public CharSequence j = "";
    public CharSequence k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f27730l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f27731m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Lazy f27732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f27733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Lazy f27734p;

    public c() {
        final int i3 = 0;
        this.f27732n = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.commonui.dialog.permission.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27726b;

            {
                this.f27726b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        Bundle arguments = this.f27726b.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("dialogGravity", 80) : 80);
                    case 1:
                        Bundle arguments2 = this.f27726b.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("cancelable", true) : true);
                    default:
                        Bundle arguments3 = this.f27726b.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("cancelOutside", true) : true);
                }
            }
        });
        final int i10 = 1;
        this.f27733o = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.commonui.dialog.permission.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27726b;

            {
                this.f27726b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        Bundle arguments = this.f27726b.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("dialogGravity", 80) : 80);
                    case 1:
                        Bundle arguments2 = this.f27726b.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("cancelable", true) : true);
                    default:
                        Bundle arguments3 = this.f27726b.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("cancelOutside", true) : true);
                }
            }
        });
        final int i11 = 2;
        this.f27734p = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.commonui.dialog.permission.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27726b;

            {
                this.f27726b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        Bundle arguments = this.f27726b.getArguments();
                        return Integer.valueOf(arguments != null ? arguments.getInt("dialogGravity", 80) : 80);
                    case 1:
                        Bundle arguments2 = this.f27726b.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("cancelable", true) : true);
                    default:
                        Bundle arguments3 = this.f27726b.getArguments();
                        return Boolean.valueOf(arguments3 != null ? arguments3.getBoolean("cancelOutside", true) : true);
                }
            }
        });
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    public final Function1 k() {
        return CommonPermissionDialog$bindingBind$1.INSTANCE;
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: m */
    public final boolean getF27611e() {
        return ((Boolean) this.f27734p.getValue()).booleanValue();
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: n */
    public final boolean getF27610d() {
        return ((Boolean) this.f27733o.getValue()).booleanValue();
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: o */
    public final int getC() {
        return ((Number) this.f27732n.getValue()).intValue();
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            CharSequence charSequence = arguments.getCharSequence("title", this.f27729i);
            h.f(charSequence, "getCharSequence(...)");
            this.f27729i = charSequence;
            CharSequence charSequence2 = arguments.getCharSequence("content", this.j);
            h.f(charSequence2, "getCharSequence(...)");
            this.j = charSequence2;
            CharSequence charSequence3 = arguments.getCharSequence("positive", this.k);
            h.f(charSequence3, "getCharSequence(...)");
            this.k = charSequence3;
            CharSequence charSequence4 = arguments.getCharSequence("negative", this.f27730l);
            h.f(charSequence4, "getCharSequence(...)");
            this.f27730l = charSequence4;
            this.f27731m = arguments.getBoolean("showClose", this.f27731m);
        }
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    public final void p(View view, Bundle bundle) {
        ((p198p9.a) l()).f37144d.setVisibility(this.f27731m ? 0 : 8);
        final int i3 = 0;
        ((p198p9.a) l()).f37144d.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.commonui.dialog.permission.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27728b;

            {
                this.f27728b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        com.ugreen.common.dialog.e eVar = new com.ugreen.common.dialog.e();
                        c cVar = this.f27728b;
                        cVar.r(eVar);
                        cVar.dismiss();
                        break;
                    case 1:
                        com.ugreen.common.dialog.f fVar = new com.ugreen.common.dialog.f();
                        c cVar2 = this.f27728b;
                        cVar2.r(fVar);
                        cVar2.dismiss();
                        break;
                    default:
                        com.ugreen.common.dialog.d dVar = new com.ugreen.common.dialog.d();
                        c cVar3 = this.f27728b;
                        cVar3.r(dVar);
                        cVar3.dismiss();
                        break;
                }
            }
        });
        final int i10 = 1;
        ((p198p9.a) l()).c.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.commonui.dialog.permission.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27728b;

            {
                this.f27728b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i10) {
                    case 0:
                        com.ugreen.common.dialog.e eVar = new com.ugreen.common.dialog.e();
                        c cVar = this.f27728b;
                        cVar.r(eVar);
                        cVar.dismiss();
                        break;
                    case 1:
                        com.ugreen.common.dialog.f fVar = new com.ugreen.common.dialog.f();
                        c cVar2 = this.f27728b;
                        cVar2.r(fVar);
                        cVar2.dismiss();
                        break;
                    default:
                        com.ugreen.common.dialog.d dVar = new com.ugreen.common.dialog.d();
                        c cVar3 = this.f27728b;
                        cVar3.r(dVar);
                        cVar3.dismiss();
                        break;
                }
            }
        });
        final int i11 = 2;
        ((p198p9.a) l()).f37143b.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.commonui.dialog.permission.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27728b;

            {
                this.f27728b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i11) {
                    case 0:
                        com.ugreen.common.dialog.e eVar = new com.ugreen.common.dialog.e();
                        c cVar = this.f27728b;
                        cVar.r(eVar);
                        cVar.dismiss();
                        break;
                    case 1:
                        com.ugreen.common.dialog.f fVar = new com.ugreen.common.dialog.f();
                        c cVar2 = this.f27728b;
                        cVar2.r(fVar);
                        cVar2.dismiss();
                        break;
                    default:
                        com.ugreen.common.dialog.d dVar = new com.ugreen.common.dialog.d();
                        c cVar3 = this.f27728b;
                        cVar3.r(dVar);
                        cVar3.dismiss();
                        break;
                }
            }
        });
        CharSequence title = this.f27729i;
        CharSequence content = this.j;
        CharSequence positive = this.k;
        CharSequence negative = this.f27730l;
        h.g(title, "title");
        h.g(content, "content");
        h.g(positive, "positive");
        h.g(negative, "negative");
        ((p198p9.a) l()).c.setText(positive);
        ((p198p9.a) l()).c.setVisibility(positive.length() > 0 ? 0 : 8);
        ((p198p9.a) l()).f37143b.setText(negative);
        ((p198p9.a) l()).f37143b.setVisibility(negative.length() > 0 ? 0 : 8);
        ((p198p9.a) l()).f37146f.setText(title);
        ((p198p9.a) l()).f37146f.setVisibility(title.length() > 0 ? 0 : 8);
        ((p198p9.a) l()).f37145e.setText(content);
        ((p198p9.a) l()).f37145e.setVisibility(content.length() > 0 ? 0 : 8);
    }

    @Override // com.ugreen.common.dialog.BaseDialogFragment
    public final int q() {
        return R.layout.dialog_common_permission;
    }
}
