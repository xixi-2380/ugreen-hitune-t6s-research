package p107i;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.A;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.C0326g;
import androidx.appcompat.widget.C0331i0;
import androidx.appcompat.widget.C0338m;
import androidx.appcompat.widget.C0349s;
import androidx.appcompat.widget.C0353u;
import androidx.appcompat.widget.C0361y;
import androidx.appcompat.widget.C1;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.E;
import androidx.appcompat.widget.InterfaceC0335k0;
import androidx.appcompat.widget.S;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.u1;
import androidx.appcompat.widget.z1;
import androidx.collection.D;
import androidx.core.os.c;
import androidx.core.os.d;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.C0882k0;
import androidx.core.view.InterfaceC0887n;
import androidx.core.view.Q;
import androidx.core.view.U;
import androidx.core.view.W;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.Lifecycle$State;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.P;
import com.jieli.lib.gif.GifError;
import com.quick.qt.analytics.pro.u;
import com.swmansion.rnscreens.Y;
import com.ugreen.unisdk.h6magic.utlis.g;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import p055e0.e;
import p092h.a;
import p154m.b;
import p154m.i;
import p167n.f;
import p167n.h;
import p167n.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends o implements h, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final D f30999h0 = new D(0);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f31000i0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final boolean f31001j0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ViewGroup f31002A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public TextView f31003B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public View f31004C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f31005D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f31006E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f31007F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f31008G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f31009H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f31010I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f31011J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f31012K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public x[] f31013L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public x f31014M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f31015N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f31016O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f31017P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f31018Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Configuration f31019R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final int f31020S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f31021T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f31022U;
    public boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public v f31023W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public v f31024X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f31025Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f31026Z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f31028b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Rect f31029c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Rect f31030d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public D f31031e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public OnBackInvokedDispatcher f31032f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public OnBackInvokedCallback f31033g0;
    public final Object j;
    public final Context k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window f31034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u f31035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f31036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AbstractC1748a f31037o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i f31038p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f31039q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InterfaceC0335k0 f31040r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Y f31041s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public P f31042t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f31043u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContextView f31044v;
    public PopupWindow w;
    public p x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f31046z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0882k0 f31045y = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p f31027a0 = new p(this, 0);

    public y(Context context, Window window, InterfaceC1758k interfaceC1758k, Object obj) {
        AbstractActivityC1757j abstractActivityC1757j = null;
        this.f31020S = -100;
        this.k = context;
        this.f31036n = interfaceC1758k;
        this.j = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AbstractActivityC1757j)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    abstractActivityC1757j = (AbstractActivityC1757j) context;
                    break;
                }
            }
            if (abstractActivityC1757j != null) {
                this.f31020S = ((y) abstractActivityC1757j.getDelegate()).f31020S;
            }
        }
        if (this.f31020S == -100) {
            String name = this.j.getClass().getName();
            D d10 = f30999h0;
            Integer num = (Integer) d10.get(name);
            if (num != null) {
                this.f31020S = num.intValue();
                d10.remove(this.j.getClass().getName());
            }
        }
        if (window != null) {
            v(window);
        }
        C0353u.d();
    }

    public static Configuration A(Context context, int i3, c cVar, Configuration configuration, boolean z10) {
        int i10;
        if (i3 == 1) {
            i10 = 16;
        } else if (i3 != 2) {
            i10 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i10 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = CropImageView.DEFAULT_ASPECT_RATIO;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i10 | (configuration2.uiMode & (-49));
        if (cVar != null) {
            s.d(configuration2, cVar);
        }
        return configuration2;
    }

    public static c w(Context context) {
        c cVar;
        c cVar2;
        if (Build.VERSION.SDK_INT >= 33 || (cVar = o.c) == null) {
            return null;
        }
        d dVar = cVar.f12677a;
        c cVarB = s.b(context.getApplicationContext().getResources().getConfiguration());
        if (dVar.f12678a.isEmpty()) {
            cVar2 = c.f12676b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i3 = 0;
            while (i3 < cVarB.f12677a.f12678a.size() + dVar.f12678a.size()) {
                Locale locale = i3 < dVar.f12678a.size() ? dVar.f12678a.get(i3) : cVarB.f12677a.f12678a.get(i3 - dVar.f12678a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i3++;
            }
            cVar2 = new c(new d(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return cVar2.f12677a.f12678a.isEmpty() ? cVarB : cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0129  */
    /* JADX WARN: Code duplicated, block: B:89:0x012d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Code duplicated, block: B:94:0x013c A[RETURN] */
    public final boolean B(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        x xVarG;
        InterfaceC0335k0 interfaceC0335k0;
        Context context;
        boolean z10;
        boolean zV;
        boolean zN;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        C0338m c0338m;
        x xVarG2;
        Object obj = this.j;
        if ((!(obj instanceof InterfaceC0887n) && !(obj instanceof A)) || (decorView = this.f31034l.getDecorView()) == null || !AbstractC0880j0.a(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                u uVar = this.f31035m;
                Window.Callback callback = this.f31034l.getCallback();
                uVar.getClass();
                try {
                    uVar.f30980d = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    uVar.f30980d = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.f31015N = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    xVarG2 = G(0);
                                    if (!xVarG2.f30995m) {
                                        N(xVarG2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.f31043u == null) {
                                    xVarG = G(0);
                                    interfaceC0335k0 = this.f31040r;
                                    context = this.k;
                                    if (interfaceC0335k0 != null) {
                                        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0335k0;
                                        actionBarOverlayLayout.e();
                                        toolbar = ((u1) actionBarOverlayLayout.f7574e).f7967a;
                                        if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.f7748a) == null || !actionMenuView.f7596s || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                            z10 = xVarG.f30995m;
                                            if (!z10 || xVarG.f30994l) {
                                                z(xVarG, true);
                                                zV = z10;
                                            } else {
                                                if (xVarG.k) {
                                                    if (xVarG.f30997o) {
                                                        xVarG.k = false;
                                                        zN = N(xVarG, keyEvent);
                                                    } else {
                                                        zN = true;
                                                    }
                                                    if (zN) {
                                                        L(xVarG, keyEvent);
                                                        zV = true;
                                                    }
                                                }
                                                zV = false;
                                            }
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f31040r;
                                            actionBarOverlayLayout2.e();
                                            if (((u1) actionBarOverlayLayout2.f7574e).f7967a.p()) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f31040r;
                                                actionBarOverlayLayout3.e();
                                                ActionMenuView actionMenuView2 = ((u1) actionBarOverlayLayout3.f7574e).f7967a.f7748a;
                                                if (actionMenuView2 != null && (c0338m = actionMenuView2.f7597t) != null && c0338m.l()) {
                                                    zV = true;
                                                }
                                            } else if (!this.f31018Q && N(xVarG, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f31040r;
                                                actionBarOverlayLayout4.e();
                                                zV = ((u1) actionBarOverlayLayout4.f7574e).f7967a.v();
                                            }
                                            zV = false;
                                        }
                                    } else {
                                        z10 = xVarG.f30995m;
                                        if (z10) {
                                        }
                                        z(xVarG, true);
                                        zV = z10;
                                    }
                                    if (zV) {
                                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                        if (audioManager != null) {
                                            audioManager.playSoundEffect(0);
                                            return true;
                                        }
                                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (K()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    uVar.f30980d = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.f31015N = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            xVarG2 = G(0);
                            if (!xVarG2.f30995m) {
                                N(xVarG2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.f31043u == null) {
                            xVarG = G(0);
                            interfaceC0335k0 = this.f31040r;
                            context = this.k;
                            if (interfaceC0335k0 != null) {
                                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) interfaceC0335k0;
                                actionBarOverlayLayout5.e();
                                toolbar = ((u1) actionBarOverlayLayout5.f7574e).f7967a;
                                if (toolbar.getVisibility() == 0) {
                                    z10 = xVarG.f30995m;
                                    if (z10) {
                                    }
                                    z(xVarG, true);
                                    zV = z10;
                                } else {
                                    z10 = xVarG.f30995m;
                                    if (z10) {
                                    }
                                    z(xVarG, true);
                                    zV = z10;
                                }
                            } else {
                                z10 = xVarG.f30995m;
                                if (z10) {
                                }
                                z(xVarG, true);
                                zV = z10;
                            }
                            if (zV) {
                                audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                if (audioManager != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (K()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void C(int i3) {
        x xVarG = G(i3);
        if (xVarG.f30992h != null) {
            Bundle bundle = new Bundle();
            xVarG.f30992h.t(bundle);
            if (bundle.size() > 0) {
                xVarG.f30998p = bundle;
            }
            xVarG.f30992h.w();
            xVarG.f30992h.clear();
        }
        xVarG.f30997o = true;
        xVarG.f30996n = true;
        if ((i3 == 108 || i3 == 0) && this.f31040r != null) {
            x xVarG2 = G(0);
            xVarG2.k = false;
            N(xVarG2, null);
        }
    }

    public final void D() {
        ViewGroup viewGroup;
        if (this.f31046z) {
            return;
        }
        Context context = this.k;
        int[] iArr = a.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            k(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            k(GifError.ERR_D_DATA_TOO_BIG);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            k(GifError.ERR_D_NOT_ENOUGH_MEM);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            k(10);
        }
        this.f31010I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        E();
        this.f31034l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i3 = 5;
        if (this.f31011J) {
            viewGroup = this.f31009H ? (ViewGroup) layoutInflaterFrom.inflate(com.ugreen.iot.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.ugreen.iot.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f31010I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.ugreen.iot.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f31008G = false;
            this.f31007F = false;
        } else if (this.f31007F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.ugreen.iot.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new p154m.d(context, typedValue.resourceId) : context).inflate(com.ugreen.iot.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC0335k0 interfaceC0335k0 = (InterfaceC0335k0) viewGroup.findViewById(com.ugreen.iot.R.id.decor_content_parent);
            this.f31040r = interfaceC0335k0;
            interfaceC0335k0.setWindowCallback(this.f31034l.getCallback());
            if (this.f31008G) {
                ((ActionBarOverlayLayout) this.f31040r).d(GifError.ERR_D_NOT_ENOUGH_MEM);
            }
            if (this.f31005D) {
                ((ActionBarOverlayLayout) this.f31040r).d(2);
            }
            if (this.f31006E) {
                ((ActionBarOverlayLayout) this.f31040r).d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb2 = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb2.append(this.f31007F);
            sb2.append(", windowActionBarOverlay: ");
            sb2.append(this.f31008G);
            sb2.append(", android:windowIsFloating: ");
            sb2.append(this.f31010I);
            sb2.append(", windowActionModeOverlay: ");
            sb2.append(this.f31009H);
            sb2.append(", windowNoTitle: ");
            throw new IllegalArgumentException(AbstractC1141j.q(sb2, this.f31011J, " }"));
        }
        H4.c cVar = new H4.c(this, i3);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(viewGroup, cVar);
        if (this.f31040r == null) {
            this.f31003B = (TextView) viewGroup.findViewById(com.ugreen.iot.R.id.title);
        }
        boolean z10 = C1.f7615a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e10) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e10);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e11) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e11);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.ugreen.iot.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f31034l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f31034l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new g(this, i3));
        this.f31002A = viewGroup;
        Object obj = this.j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f31039q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC0335k0 interfaceC0335k1 = this.f31040r;
            if (interfaceC0335k1 != null) {
                interfaceC0335k1.setWindowTitle(title);
            } else {
                AbstractC1748a abstractC1748a = this.f31037o;
                if (abstractC1748a != null) {
                    abstractC1748a.r(title);
                } else {
                    TextView textView = this.f31003B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f31002A.findViewById(R.id.content);
        View decorView = this.f31034l.getDecorView();
        contentFrameLayout2.f7622g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL)) {
            typedArrayObtainStyledAttributes2.getValue(LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING)) {
            typedArrayObtainStyledAttributes2.getValue(LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f31046z = true;
        x xVarG = G(0);
        if (this.f31018Q || xVarG.f30992h != null) {
            return;
        }
        I(GifError.ERR_D_DATA_TOO_BIG);
    }

    public final void E() {
        if (this.f31034l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                v(((Activity) obj).getWindow());
            }
        }
        if (this.f31034l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final S1.c F(Context context) {
        if (this.f31023W == null) {
            if (J.f30878e == null) {
                Context applicationContext = context.getApplicationContext();
                J.f30878e = new J(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f31023W = new v(this, J.f30878e);
        }
        return this.f31023W;
    }

    public final x G(int i3) {
        x[] xVarArr = this.f31013L;
        if (xVarArr == null || xVarArr.length <= i3) {
            x[] xVarArr2 = new x[i3 + 1];
            if (xVarArr != null) {
                System.arraycopy(xVarArr, 0, xVarArr2, 0, xVarArr.length);
            }
            this.f31013L = xVarArr2;
            xVarArr = xVarArr2;
        }
        x xVar = xVarArr[i3];
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x();
        xVar2.f30986a = i3;
        xVar2.f30996n = false;
        xVarArr[i3] = xVar2;
        return xVar2;
    }

    public final void H() {
        D();
        if (this.f31007F && this.f31037o == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.f31037o = new M((Activity) obj, this.f31008G);
            } else if (obj instanceof Dialog) {
                this.f31037o = new M((Dialog) obj);
            }
            AbstractC1748a abstractC1748a = this.f31037o;
            if (abstractC1748a != null) {
                abstractC1748a.l(this.f31028b0);
            }
        }
    }

    public final void I(int i3) {
        this.f31026Z = (1 << i3) | this.f31026Z;
        if (this.f31025Y) {
            return;
        }
        View decorView = this.f31034l.getDecorView();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        decorView.postOnAnimation(this.f31027a0);
        this.f31025Y = true;
    }

    public final int J(int i3, Context context) {
        if (i3 != -100) {
            if (i3 == -1) {
                return i3;
            }
            if (i3 != 0) {
                if (i3 == 1 || i3 == 2) {
                    return i3;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.f31024X == null) {
                    this.f31024X = new v(this, context);
                }
                return this.f31024X.g();
            }
            if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                return F(context).g();
            }
        }
        return -1;
    }

    public final boolean K() {
        boolean z10 = this.f31015N;
        this.f31015N = false;
        x xVarG = G(0);
        if (!xVarG.f30995m) {
            b bVar = this.f31043u;
            if (bVar != null) {
                bVar.a();
                return true;
            }
            H();
            AbstractC1748a abstractC1748a = this.f31037o;
            if (abstractC1748a == null || !abstractC1748a.b()) {
                return false;
            }
        } else if (!z10) {
            z(xVarG, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0177, code lost:
    
        if (r2.f36021f.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L(p107i.x r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p107i.y.L(i.x, android.view.KeyEvent):void");
    }

    public final boolean M(x xVar, int i3, KeyEvent keyEvent) {
        j jVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((xVar.k || N(xVar, keyEvent)) && (jVar = xVar.f30992h) != null) {
            return jVar.performShortcut(i3, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0101  */
    /* JADX WARN: Code duplicated, block: B:74:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:82:0x011d  */
    public final boolean N(x xVar, KeyEvent keyEvent) {
        j jVar;
        InterfaceC0335k0 interfaceC0335k0;
        InterfaceC0335k0 interfaceC0335k1;
        Resources.Theme themeNewTheme;
        InterfaceC0335k0 interfaceC0335k2;
        InterfaceC0335k0 interfaceC0335k3;
        if (!this.f31018Q) {
            boolean z10 = xVar.k;
            int i3 = xVar.f30986a;
            if (z10) {
                return true;
            }
            x xVar2 = this.f31014M;
            if (xVar2 != null && xVar2 != xVar) {
                z(xVar2, false);
            }
            Window.Callback callback = this.f31034l.getCallback();
            if (callback != null) {
                xVar.f30991g = callback.onCreatePanelView(i3);
            }
            boolean z11 = i3 == 0 || i3 == 108;
            if (z11 && (interfaceC0335k3 = this.f31040r) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0335k3;
                actionBarOverlayLayout.e();
                ((u1) actionBarOverlayLayout.f7574e).f7975l = true;
            }
            if (xVar.f30991g == null && (!z11 || !(this.f31037o instanceof H))) {
                j jVar2 = xVar.f30992h;
                if (jVar2 == null || xVar.f30997o) {
                    if (jVar2 == null) {
                        Context context = this.k;
                        if ((i3 == 0 || i3 == 108) && this.f31040r != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.ugreen.iot.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.ugreen.iot.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.ugreen.iot.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                p154m.d dVar = new p154m.d(context, 0);
                                dVar.getTheme().setTo(themeNewTheme);
                                context = dVar;
                            }
                        }
                        j jVar3 = new j(context);
                        jVar3.f36031e = this;
                        j jVar4 = xVar.f30992h;
                        if (jVar3 != jVar4) {
                            if (jVar4 != null) {
                                jVar4.r(xVar.f30993i);
                            }
                            xVar.f30992h = jVar3;
                            f fVar = xVar.f30993i;
                            if (fVar != null) {
                                jVar3.b(fVar, jVar3.f36028a);
                            }
                        }
                        if (xVar.f30992h != null) {
                            if (z11 && (interfaceC0335k1 = this.f31040r) != null) {
                                if (this.f31041s == null) {
                                    this.f31041s = new Y(this, 12);
                                }
                                ((ActionBarOverlayLayout) interfaceC0335k1).f(xVar.f30992h, this.f31041s);
                            }
                            xVar.f30992h.w();
                            if (callback.onCreatePanelMenu(i3, xVar.f30992h)) {
                                xVar.f30997o = false;
                            } else {
                                jVar = xVar.f30992h;
                                if (jVar != null) {
                                    if (jVar != null) {
                                        jVar.r(xVar.f30993i);
                                    }
                                    xVar.f30992h = null;
                                }
                                if (z11 && (interfaceC0335k0 = this.f31040r) != null) {
                                    ((ActionBarOverlayLayout) interfaceC0335k0).f(null, this.f31041s);
                                }
                            }
                        }
                    } else {
                        if (z11) {
                            if (this.f31041s == null) {
                                this.f31041s = new Y(this, 12);
                            }
                            ((ActionBarOverlayLayout) interfaceC0335k1).f(xVar.f30992h, this.f31041s);
                        }
                        xVar.f30992h.w();
                        if (callback.onCreatePanelMenu(i3, xVar.f30992h)) {
                            jVar = xVar.f30992h;
                            if (jVar != null) {
                                if (jVar != null) {
                                    jVar.r(xVar.f30993i);
                                }
                                xVar.f30992h = null;
                            }
                            if (z11) {
                                ((ActionBarOverlayLayout) interfaceC0335k0).f(null, this.f31041s);
                            }
                        } else {
                            xVar.f30997o = false;
                        }
                    }
                }
                xVar.f30992h.w();
                Bundle bundle = xVar.f30998p;
                if (bundle != null) {
                    xVar.f30992h.s(bundle);
                    xVar.f30998p = null;
                }
                if (!callback.onPreparePanel(0, xVar.f30991g, xVar.f30992h)) {
                    if (z11 && (interfaceC0335k2 = this.f31040r) != null) {
                        ((ActionBarOverlayLayout) interfaceC0335k2).f(null, this.f31041s);
                    }
                    xVar.f30992h.v();
                    return false;
                }
                xVar.f30992h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                xVar.f30992h.v();
            }
            xVar.k = true;
            xVar.f30994l = false;
            this.f31014M = xVar;
            return true;
        }
        return false;
    }

    public final void O() {
        if (this.f31046z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void P() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z10 = false;
            if (this.f31032f0 != null && (G(0).f30995m || this.f31043u != null)) {
                z10 = true;
            }
            if (z10 && this.f31033g0 == null) {
                this.f31033g0 = t.b(this.f31032f0, this);
            } else {
                if (z10 || (onBackInvokedCallback = this.f31033g0) == null) {
                    return;
                }
                t.c(this.f31032f0, onBackInvokedCallback);
                this.f31033g0 = null;
            }
        }
    }

    @Override // p107i.o
    public final void d() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof y) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // p107i.o
    public final void e() {
        if (this.f31037o != null) {
            H();
            if (this.f31037o.f()) {
                return;
            }
            I(0);
        }
    }

    @Override // p107i.o
    public final void g() throws IllegalAccessException {
        String strC;
        this.f31016O = true;
        u(false, true);
        E();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = e.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                AbstractC1748a abstractC1748a = this.f31037o;
                if (abstractC1748a == null) {
                    this.f31028b0 = true;
                } else {
                    abstractC1748a.l(true);
                }
            }
            synchronized (o.f30972h) {
                o.j(this);
                o.f30971g.add(new WeakReference(this));
            }
        }
        this.f31019R = new Configuration(this.k.getResources().getConfiguration());
        this.f31017P = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // p107i.o
    public final void h() {
        if (this.j instanceof Activity) {
            synchronized (o.f30972h) {
                o.j(this);
            }
        }
        if (this.f31025Y) {
            this.f31034l.getDecorView().removeCallbacks(this.f31027a0);
        }
        this.f31018Q = true;
        if (this.f31020S != -100) {
            Object obj = this.j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f30999h0.put(this.j.getClass().getName(), Integer.valueOf(this.f31020S));
            } else {
                f30999h0.remove(this.j.getClass().getName());
            }
        } else {
            f30999h0.remove(this.j.getClass().getName());
        }
        AbstractC1748a abstractC1748a = this.f31037o;
        if (abstractC1748a != null) {
            abstractC1748a.h();
        }
        v vVar = this.f31023W;
        if (vVar != null) {
            vVar.d();
        }
        v vVar2 = this.f31024X;
        if (vVar2 != null) {
            vVar2.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // p167n.h
    public final boolean i(j jVar, MenuItem menuItem) {
        x xVar;
        Window.Callback callback = this.f31034l.getCallback();
        if (callback != null && !this.f31018Q) {
            j jVarK = jVar.k();
            x[] xVarArr = this.f31013L;
            int length = xVarArr != null ? xVarArr.length : 0;
            for (int i3 = 0; i3 < length; i3++) {
                xVar = xVarArr[i3];
                if (xVar != null && xVar.f30992h == jVarK) {
                    if (xVar != null) {
                        return callback.onMenuItemSelected(xVar.f30986a, menuItem);
                    }
                }
            }
            xVar = null;
            if (xVar != null) {
                return callback.onMenuItemSelected(xVar.f30986a, menuItem);
            }
        }
        return false;
    }

    @Override // p107i.o
    public final boolean k(int i3) {
        if (i3 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i3 = 108;
        } else if (i3 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i3 = 109;
        }
        if (this.f31011J && i3 == 108) {
            return false;
        }
        if (this.f31007F && i3 == 1) {
            this.f31007F = false;
        }
        if (i3 == 1) {
            O();
            this.f31011J = true;
            return true;
        }
        if (i3 == 2) {
            O();
            this.f31005D = true;
            return true;
        }
        if (i3 == 5) {
            O();
            this.f31006E = true;
            return true;
        }
        if (i3 == 10) {
            O();
            this.f31009H = true;
            return true;
        }
        if (i3 == 108) {
            O();
            this.f31007F = true;
            return true;
        }
        if (i3 != 109) {
            return this.f31034l.requestFeature(i3);
        }
        O();
        this.f31008G = true;
        return true;
    }

    @Override // p107i.o
    public final void m(int i3) {
        D();
        ViewGroup viewGroup = (ViewGroup) this.f31002A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i3, viewGroup);
        this.f31035m.a(this.f31034l.getCallback());
    }

    @Override // p107i.o
    public final void n(View view) {
        D();
        ViewGroup viewGroup = (ViewGroup) this.f31002A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f31035m.a(this.f31034l.getCallback());
    }

    @Override // p107i.o
    public final void o(View view, ViewGroup.LayoutParams layoutParams) {
        D();
        ViewGroup viewGroup = (ViewGroup) this.f31002A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f31035m.a(this.f31034l.getCallback());
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View e10;
        View view2 = null;
        if (this.f31031e0 == null) {
            int[] iArr = a.j;
            Context context2 = this.k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f31031e0 = new D();
            } else {
                try {
                    this.f31031e0 = (D) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f31031e0 = new D();
                }
            }
        }
        D d10 = this.f31031e0;
        int i3 = z1.f8017a;
        d10.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.f30711z, 0, 0);
        byte b10 = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context dVar = (resourceId == 0 || ((context instanceof p154m.d) && ((p154m.d) context).f35777a == resourceId)) ? context : new p154m.d(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b10 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b10 = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b10 = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b10 = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b10 = -1;
                }
                break;
            case -658531749:
                b10 = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b10 = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b10 = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b10 = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b10 = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b10 = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b10 = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b10 = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b10 = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                e10 = new E(dVar, attributeSet);
                break;
            case 1:
                e10 = new C0349s(dVar, attributeSet);
                break;
            case 2:
                e10 = new A(dVar, attributeSet);
                break;
            case 3:
                e10 = d10.e(dVar, attributeSet);
                break;
            case 4:
                e10 = new C0361y(dVar, attributeSet, com.ugreen.iot.R.attr.imageButtonStyle);
                break;
            case 5:
                e10 = new AppCompatSeekBar(dVar, attributeSet);
                break;
            case 6:
                e10 = new S(dVar, attributeSet);
                break;
            case 7:
                e10 = d10.d(dVar, attributeSet);
                break;
            case 8:
                e10 = new C0331i0(dVar, attributeSet);
                break;
            case 9:
                e10 = new AppCompatImageView(dVar, attributeSet);
                break;
            case 10:
                e10 = d10.a(dVar, attributeSet);
                break;
            case 11:
                e10 = d10.c(dVar, attributeSet);
                break;
            case 12:
                e10 = new AppCompatEditText(dVar, attributeSet);
                break;
            case 13:
                e10 = d10.b(dVar, attributeSet);
                break;
            default:
                e10 = null;
                break;
        }
        if (e10 != null || context == dVar) {
            view2 = e10;
        } else {
            Object[] objArr = d10.f30864a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = dVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i10 = 0;
                    while (true) {
                        String[] strArr = D.f30862g;
                        if (i10 < 3) {
                            View viewF = d10.f(dVar, str, strArr[i10]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i10++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = d10.f(dVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = view2;
                objArr[1] = view2;
            } catch (Throwable th2) {
                objArr[0] = view2;
                objArr[1] = view2;
                throw th2;
            }
        }
        if (view2 != null) {
            Context context3 = view2.getContext();
            if ((context3 instanceof ContextWrapper) && view2.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, D.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    view2.setOnClickListener(new C(view2, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = dVar.obtainStyledAttributes(attributeSet, D.f30859d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z10 = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    new Q(com.ugreen.iot.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).g(view2, Boolean.valueOf(z10));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = dVar.obtainStyledAttributes(attributeSet, D.f30860e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    AbstractC0872f0.p(view2, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = dVar.obtainStyledAttributes(attributeSet, D.f30861f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z11 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                    new Q(com.ugreen.iot.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).g(view2, Boolean.valueOf(z11));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return view2;
    }

    @Override // p107i.o
    public final void q(CharSequence charSequence) {
        this.f31039q = charSequence;
        InterfaceC0335k0 interfaceC0335k0 = this.f31040r;
        if (interfaceC0335k0 != null) {
            interfaceC0335k0.setWindowTitle(charSequence);
            return;
        }
        AbstractC1748a abstractC1748a = this.f31037o;
        if (abstractC1748a != null) {
            abstractC1748a.r(charSequence);
            return;
        }
        TextView textView = this.f31003B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [i.k, java.lang.Object] */
    @Override // p107i.o
    public final b r(p154m.a aVar) {
        b bVarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        b bVar = this.f31043u;
        if (bVar != null) {
            bVar.a();
        }
        p095h3.c cVar = new p095h3.c(3, this, aVar);
        H();
        AbstractC1748a abstractC1748a = this.f31037o;
        ?? r3 = this.f31036n;
        if (abstractC1748a != null) {
            b bVarS = abstractC1748a.s(cVar);
            this.f31043u = bVarS;
            if (bVarS != null) {
                r3.onSupportActionModeStarted(bVarS);
            }
        }
        if (this.f31043u == null) {
            C0882k0 c0882k0 = this.f31045y;
            if (c0882k0 != null) {
                c0882k0.b();
            }
            b bVar2 = this.f31043u;
            if (bVar2 != null) {
                bVar2.a();
            }
            if (this.f31018Q) {
                bVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    bVarOnWindowStartingSupportActionMode = r3.onWindowStartingSupportActionMode(cVar);
                } catch (AbstractMethodError unused) {
                    bVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (bVarOnWindowStartingSupportActionMode != null) {
                this.f31043u = bVarOnWindowStartingSupportActionMode;
            } else {
                int i3 = 1;
                if (this.f31044v == null) {
                    boolean z10 = this.f31010I;
                    Context context = this.k;
                    if (z10) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.ugreen.iot.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            p154m.d dVar = new p154m.d(context, 0);
                            dVar.getTheme().setTo(themeNewTheme);
                            context = dVar;
                        }
                        this.f31044v = new ActionBarContextView(context, null);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.ugreen.iot.R.attr.actionModePopupWindowStyle);
                        this.w = popupWindow;
                        popupWindow.setWindowLayoutType(2);
                        this.w.setContentView(this.f31044v);
                        this.w.setWidth(-1);
                        context.getTheme().resolveAttribute(com.ugreen.iot.R.attr.actionBarSize, typedValue, true);
                        this.f31044v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.w.setHeight(-2);
                        this.x = new p(this, i3);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.f31002A.findViewById(com.ugreen.iot.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            H();
                            AbstractC1748a abstractC1748a2 = this.f31037o;
                            Context contextE = abstractC1748a2 != null ? abstractC1748a2.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.f31044v = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.f31044v != null) {
                    C0882k0 c0882k1 = this.f31045y;
                    if (c0882k1 != null) {
                        c0882k1.b();
                    }
                    this.f31044v.e();
                    Context context2 = this.f31044v.getContext();
                    ActionBarContextView actionBarContextView = this.f31044v;
                    p154m.e eVar = new p154m.e();
                    eVar.c = context2;
                    eVar.f35781d = actionBarContextView;
                    eVar.f35782e = cVar;
                    j jVar = new j(actionBarContextView.getContext());
                    jVar.f36036l = 1;
                    eVar.f35785h = jVar;
                    jVar.f36031e = eVar;
                    if (((p154m.a) cVar.f30783b).d(eVar, jVar)) {
                        eVar.g();
                        this.f31044v.c(eVar);
                        this.f31043u = eVar;
                        if (this.f31046z && (viewGroup = this.f31002A) != null && viewGroup.isLaidOut()) {
                            this.f31044v.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                            C0882k0 c0882k0A = AbstractC0872f0.a(this.f31044v);
                            c0882k0A.a(1.0f);
                            this.f31045y = c0882k0A;
                            c0882k0A.d(new q(this, i3));
                        } else {
                            this.f31044v.setAlpha(1.0f);
                            this.f31044v.setVisibility(0);
                            if (this.f31044v.getParent() instanceof View) {
                                View view = (View) this.f31044v.getParent();
                                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                                U.c(view);
                            }
                        }
                        if (this.w != null) {
                            this.f31034l.getDecorView().post(this.x);
                        }
                    } else {
                        this.f31043u = null;
                    }
                }
            }
            b bVar3 = this.f31043u;
            if (bVar3 != null) {
                r3.onSupportActionModeStarted(bVar3);
            }
            P();
            this.f31043u = this.f31043u;
        }
        P();
        return this.f31043u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.m() != false) goto L20;
     */
    @Override // p167n.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(p167n.j r6) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p107i.y.s(n.j):void");
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00fa  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean u(boolean z10, boolean z11) throws IllegalAccessException {
        int i3;
        boolean z12;
        boolean z13;
        boolean z14;
        Object obj;
        Object obj2;
        if (this.f31018Q) {
            return false;
        }
        int i10 = this.f31020S;
        if (i10 == -100) {
            i10 = o.f30967b;
        }
        Context context = this.k;
        int iJ = J(i10, context);
        int i11 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        c cVarW = i11 < 33 ? w(context) : null;
        if (!z11 && cVarW != null) {
            cVarW = s.b(context.getResources().getConfiguration());
        }
        Configuration configurationA = A(context, iJ, cVarW, null, false);
        boolean z15 = this.V;
        Object obj3 = this.j;
        if (z15 || !(obj3 instanceof Activity)) {
            this.V = true;
            i3 = this.f31022U;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i3 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i11 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.f31022U = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                    this.f31022U = 0;
                }
                this.V = true;
                i3 = this.f31022U;
            }
        }
        Configuration configuration = this.f31019R;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i12 = configuration.uiMode & 48;
        int i13 = configurationA.uiMode & 48;
        c cVarB = s.b(configuration);
        c cVarB2 = cVarW == null ? null : s.b(configurationA);
        int i14 = i12 != i13 ? 512 : 0;
        if (cVarB2 != null && !cVarB.equals(cVarB2)) {
            i14 |= u.a.f24540y;
        }
        if (((~i3) & i14) != 0 && z10 && this.f31016O && ((f31001j0 || this.f31017P) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (activity.isChild()) {
                z12 = false;
            } else {
                int i15 = Build.VERSION.SDK_INT;
                if (i15 >= 31 && (i14 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationA.getLayoutDirection());
                }
                if (i15 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new com.ugreen.rnmodule.communication.e(activity, 2));
                }
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12 || i14 == 0) {
            z13 = z12;
        } else {
            boolean z16 = (i3 & i14) == i14;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i13;
            if (cVarB2 != null) {
                s.d(configuration2, cVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i16 = Build.VERSION.SDK_INT;
            if (i16 < 26 && i16 < 28) {
                if (!G2.a.f2114l) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        G2.a.k = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e11) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e11);
                    }
                    G2.a.f2114l = true;
                }
                Field field = G2.a.k;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException e12) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e12);
                        obj = null;
                    }
                    if (obj != null) {
                        if (!G2.a.f2110f) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                G2.a.f2109e = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e13) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e13);
                            }
                            G2.a.f2110f = true;
                        }
                        Field field2 = G2.a.f2109e;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException e14) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e14);
                                obj2 = null;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!G2.a.f2112h) {
                                try {
                                    G2.a.f2111g = Class.forName("android.content.res.ThemedResourceCache");
                                } catch (ClassNotFoundException e15) {
                                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e15);
                                }
                                G2.a.f2112h = true;
                            }
                            Class cls = G2.a.f2111g;
                            if (cls != null) {
                                if (!G2.a.j) {
                                    try {
                                        Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                        G2.a.f2113i = declaredField3;
                                        declaredField3.setAccessible(true);
                                    } catch (NoSuchFieldException e16) {
                                        Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e16);
                                    }
                                    G2.a.j = true;
                                }
                                Field field3 = G2.a.f2113i;
                                if (field3 != null) {
                                    try {
                                        longSparseArray = (LongSparseArray) field3.get(obj2);
                                    } catch (IllegalAccessException e17) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e17);
                                    }
                                    if (longSparseArray != null) {
                                        longSparseArray.clear();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i17 = this.f31021T;
            if (i17 != 0) {
                context.setTheme(i17);
                z14 = true;
                context.getTheme().applyStyle(this.f31021T, true);
            } else {
                z14 = true;
            }
            if (z16 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof C) {
                    if (((C) activity2).getLifecycle().b().isAtLeast(Lifecycle$State.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.f31017P && !this.f31018Q) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
            z13 = z14;
        }
        if (z13 && (obj3 instanceof AbstractActivityC1757j)) {
            if ((i14 & 512) != 0) {
                ((AbstractActivityC1757j) obj3).onNightModeChanged(iJ);
            }
            if ((i14 & 4) != 0) {
                ((AbstractActivityC1757j) obj3).onLocalesChanged(cVarW);
            }
        }
        if (cVarB2 != null) {
            s.c(s.b(context.getResources().getConfiguration()));
        }
        if (i10 == 0) {
            F(context).u();
        } else {
            v vVar = this.f31023W;
            if (vVar != null) {
                vVar.d();
            }
        }
        if (i10 == 3) {
            if (this.f31024X == null) {
                this.f31024X = new v(this, context);
            }
            this.f31024X.u();
        } else {
            v vVar2 = this.f31024X;
            if (vVar2 != null) {
                vVar2.d();
            }
        }
        return z13;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    public final void v(Window window) {
        Drawable drawableD;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f31034l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof u) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        u uVar = new u(this, callback);
        this.f31035m = uVar;
        window.setCallback(uVar);
        Context context = this.k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, f31000i0);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableD = null;
        } else {
            C0353u c0353uA = C0353u.a();
            synchronized (c0353uA) {
                drawableD = c0353uA.f7957a.d(context, resourceId, true);
            }
        }
        if (drawableD != null) {
            window.setBackgroundDrawable(drawableD);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f31034l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f31032f0) != null) {
            return;
        }
        Object obj = this.j;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f31033g0) != null) {
            t.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f31033g0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f31032f0 = t.a(activity);
            } else {
                this.f31032f0 = null;
            }
        } else {
            this.f31032f0 = null;
        }
        P();
    }

    public final void x(int i3, x xVar, j jVar) {
        if (jVar == null) {
            if (xVar == null && i3 >= 0) {
                x[] xVarArr = this.f31013L;
                if (i3 < xVarArr.length) {
                    xVar = xVarArr[i3];
                }
            }
            if (xVar != null) {
                jVar = xVar.f30992h;
            }
        }
        if ((xVar == null || xVar.f30995m) && !this.f31018Q) {
            u uVar = this.f31035m;
            Window.Callback callback = this.f31034l.getCallback();
            uVar.getClass();
            try {
                uVar.f30981e = true;
                callback.onPanelClosed(i3, jVar);
            } finally {
                uVar.f30981e = false;
            }
        }
    }

    public final void y(j jVar) {
        C0338m c0338m;
        if (this.f31012K) {
            return;
        }
        this.f31012K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f31040r;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((u1) actionBarOverlayLayout.f7574e).f7967a.f7748a;
        if (actionMenuView != null && (c0338m = actionMenuView.f7597t) != null) {
            c0338m.l();
            C0326g c0326g = c0338m.f7906u;
            if (c0326g != null && c0326g.b()) {
                c0326g.f36090i.dismiss();
            }
        }
        Window.Callback callback = this.f31034l.getCallback();
        if (callback != null && !this.f31018Q) {
            callback.onPanelClosed(GifError.ERR_D_DATA_TOO_BIG, jVar);
        }
        this.f31012K = false;
    }

    public final void z(x xVar, boolean z10) {
        w wVar;
        InterfaceC0335k0 interfaceC0335k0;
        if (z10 && xVar.f30986a == 0 && (interfaceC0335k0 = this.f31040r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0335k0;
            actionBarOverlayLayout.e();
            if (((u1) actionBarOverlayLayout.f7574e).f7967a.p()) {
                y(xVar.f30992h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && xVar.f30995m && (wVar = xVar.f30989e) != null) {
            windowManager.removeView(wVar);
            if (z10) {
                x(xVar.f30986a, xVar, null);
            }
        }
        xVar.k = false;
        xVar.f30994l = false;
        xVar.f30995m = false;
        xVar.f30990f = null;
        xVar.f30996n = true;
        if (this.f31014M == xVar) {
            this.f31014M = null;
        }
        if (xVar.f30986a == 0) {
            P();
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
