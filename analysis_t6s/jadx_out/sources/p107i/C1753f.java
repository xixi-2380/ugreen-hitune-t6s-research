package p107i;

import A4.m;
import M5.c;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.ugreen.iot.R;
import java.lang.ref.WeakReference;
import p092h.a;

/* JADX INFO: renamed from: i.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1753f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f30930A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f30931B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f30932C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f30933D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final c f30934E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DialogInterfaceC1755h f30937b;
    public final Window c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f30938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f30939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f30940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f30941g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f30943i;
    public CharSequence j;
    public Message k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Button f30944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f30945m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Message f30946n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f30947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f30948p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f30949q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public NestedScrollView f30950r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f30951s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f30952t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f30953u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextView f30954v;
    public View w;
    public ListAdapter x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f30956z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30942h = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f30955y = -1;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final m f30935F = new m(this, 7);

    public C1753f(Context context, DialogInterfaceC1755h dialogInterfaceC1755h, Window window) {
        this.f30936a = context;
        this.f30937b = dialogInterfaceC1755h;
        this.c = window;
        c cVar = new c();
        cVar.f3394b = new WeakReference(dialogInterfaceC1755h);
        this.f30934E = cVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, a.f30694e, R.attr.alertDialogStyle, 0);
        this.f30956z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f30930A = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f30931B = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f30932C = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f30933D = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC1755h.c().k(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i3, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.f30934E.obtainMessage(i3, onClickListener) : null;
        if (i3 == -3) {
            this.f30948p = charSequence;
            this.f30949q = messageObtainMessage;
        } else if (i3 == -2) {
            this.f30945m = charSequence;
            this.f30946n = messageObtainMessage;
        } else {
            if (i3 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.j = charSequence;
            this.k = messageObtainMessage;
        }
    }
}
