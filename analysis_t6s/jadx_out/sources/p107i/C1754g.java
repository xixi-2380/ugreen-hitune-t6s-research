package p107i;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import p167n.k;

/* JADX INFO: renamed from: i.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C1754g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1751d f30957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30958b;

    public C1754g(Context context) {
        this(context, DialogInterfaceC1755h.f(0, context));
    }

    public final void a(int i3) {
        C1751d c1751d = this.f30957a;
        c1751d.f30915f = c1751d.f30911a.getText(i3);
    }

    public final void b(int i3) {
        C1751d c1751d = this.f30957a;
        c1751d.f30913d = c1751d.f30911a.getText(i3);
    }

    public final DialogInterfaceC1755h c() {
        DialogInterfaceC1755h dialogInterfaceC1755hCreate = create();
        dialogInterfaceC1755hCreate.show();
        return dialogInterfaceC1755hCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public DialogInterfaceC1755h create() {
        C1751d c1751d = this.f30957a;
        DialogInterfaceC1755h dialogInterfaceC1755h = new DialogInterfaceC1755h(c1751d.f30911a, this.f30958b);
        View view = c1751d.f30914e;
        C1753f c1753f = dialogInterfaceC1755h.f30960f;
        if (view != null) {
            c1753f.w = view;
        } else {
            CharSequence charSequence = c1751d.f30913d;
            if (charSequence != null) {
                c1753f.f30938d = charSequence;
                TextView textView = c1753f.f30953u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c1751d.c;
            if (drawable != null) {
                c1753f.f30951s = drawable;
                ImageView imageView = c1753f.f30952t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c1753f.f30952t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = c1751d.f30915f;
        if (charSequence2 != null) {
            c1753f.f30939e = charSequence2;
            TextView textView2 = c1753f.f30954v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = c1751d.f30916g;
        if (charSequence3 != null) {
            c1753f.c(-1, charSequence3, c1751d.f30917h);
        }
        CharSequence charSequence4 = c1751d.f30918i;
        if (charSequence4 != null) {
            c1753f.c(-2, charSequence4, c1751d.j);
        }
        String str = c1751d.k;
        if (str != null) {
            c1753f.c(-3, str, c1751d.f30919l);
        }
        if (c1751d.f30924q != null || c1751d.f30925r != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c1751d.f30912b.inflate(c1753f.f30930A, (ViewGroup) null);
            int i3 = c1751d.f30928u ? c1753f.f30931B : c1753f.f30932C;
            Object obj = c1751d.f30925r;
            ?? c1752e = obj;
            if (obj == null) {
                c1752e = new C1752e(c1751d.f30911a, i3, R.id.text1, c1751d.f30924q);
            }
            c1753f.x = c1752e;
            c1753f.f30955y = c1751d.f30929v;
            if (c1751d.f30926s != null) {
                alertController$RecycleListView.setOnItemClickListener(new C1750c(c1751d, c1753f));
            }
            if (c1751d.f30928u) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c1753f.f30940f = alertController$RecycleListView;
        }
        View view2 = c1751d.f30927t;
        if (view2 != null) {
            c1753f.f30941g = view2;
            c1753f.f30942h = false;
        }
        dialogInterfaceC1755h.setCancelable(c1751d.f30920m);
        if (c1751d.f30920m) {
            dialogInterfaceC1755h.setCanceledOnTouchOutside(true);
        }
        dialogInterfaceC1755h.setOnCancelListener(c1751d.f30921n);
        dialogInterfaceC1755h.setOnDismissListener(c1751d.f30922o);
        k kVar = c1751d.f30923p;
        if (kVar != null) {
            dialogInterfaceC1755h.setOnKeyListener(kVar);
        }
        return dialogInterfaceC1755h;
    }

    public Context getContext() {
        return this.f30957a.f30911a;
    }

    public C1754g setNegativeButton(int i3, DialogInterface.OnClickListener onClickListener) {
        C1751d c1751d = this.f30957a;
        c1751d.f30918i = c1751d.f30911a.getText(i3);
        c1751d.j = onClickListener;
        return this;
    }

    public C1754g setPositiveButton(int i3, DialogInterface.OnClickListener onClickListener) {
        C1751d c1751d = this.f30957a;
        c1751d.f30916g = c1751d.f30911a.getText(i3);
        c1751d.f30917h = onClickListener;
        return this;
    }

    public C1754g setTitle(CharSequence charSequence) {
        this.f30957a.f30913d = charSequence;
        return this;
    }

    public C1754g setView(View view) {
        this.f30957a.f30927t = view;
        return this;
    }

    public C1754g(Context context, int i3) {
        this.f30957a = new C1751d(new ContextThemeWrapper(context, DialogInterfaceC1755h.f(i3, context)));
        this.f30958b = i3;
    }
}
