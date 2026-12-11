package androidx.core.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.AppCompatEditText;
import com.ugreen.iot.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.core.view.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0872f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f12745a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f12746b = null;
    public static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f12747d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final P f12748e = new P();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final S f12749f = new S();

    public static C0882k0 a(View view) {
        if (f12745a == null) {
            f12745a = new WeakHashMap();
        }
        C0882k0 c0882k0 = (C0882k0) f12745a.get(view);
        if (c0882k0 != null) {
            return c0882k0;
        }
        C0882k0 c0882k1 = new C0882k0(view);
        f12745a.put(view, c0882k1);
        return c0882k1;
    }

    public static void b(View view, L0 l3) {
        int i3 = Build.VERSION.SDK_INT;
        WindowInsets windowInsetsF = l3.f();
        if (windowInsetsF != null) {
            WindowInsets windowInsetsA = i3 >= 30 ? AbstractC0866c0.a(view, windowInsetsF) : U.a(view, windowInsetsF);
            if (windowInsetsA.equals(windowInsetsF)) {
                return;
            }
            L0.g(view, windowInsetsA);
        }
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = C0870e0.f12737d;
        C0870e0 c0870e0 = (C0870e0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (c0870e0 == null) {
            c0870e0 = new C0870e0();
            c0870e0.f12738a = null;
            c0870e0.f12739b = null;
            c0870e0.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c0870e0);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = c0870e0.f12738a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = C0870e0.f12737d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (c0870e0.f12738a == null) {
                            c0870e0.f12738a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = C0870e0.f12737d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                c0870e0.f12738a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    c0870e0.f12738a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = c0870e0.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (c0870e0.f12739b == null) {
                    c0870e0.f12739b = new SparseArray();
                }
                c0870e0.f12739b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static C0863b d(View view) {
        View.AccessibilityDelegate accessibilityDelegateE = e(view);
        if (accessibilityDelegateE == null) {
            return null;
        }
        return accessibilityDelegateE instanceof C0861a ? ((C0861a) accessibilityDelegateE).f12734a : new C0863b(accessibilityDelegateE);
    }

    public static View.AccessibilityDelegate e(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0864b0.a(view);
        }
        if (c) {
            return null;
        }
        if (f12746b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f12746b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = f12746b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static CharSequence f(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = AbstractC0862a0.a(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList g(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] h(AppCompatEditText appCompatEditText) {
        return Build.VERSION.SDK_INT >= 31 ? AbstractC0868d0.a(appCompatEditText) : (String[]) appCompatEditText.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void i(int i3, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = f(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i3);
                if (z10) {
                    accessibilityEventObtain.getText().add(f(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i3 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i3);
                        return;
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e10);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i3);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(f(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static L0 j(View view, L0 l3) {
        WindowInsets windowInsetsF = l3.f();
        if (windowInsetsF != null) {
            WindowInsets windowInsetsB = U.b(view, windowInsetsF);
            if (!windowInsetsB.equals(windowInsetsF)) {
                return L0.g(view, windowInsetsB);
            }
        }
        return l3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0875h k(View view, C0875h c0875h) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0875h + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0868d0.b(view, c0875h);
        }
        p204q0.i iVar = (p204q0.i) view.getTag(R.id.tag_on_receive_content_listener);
        C c10 = f12748e;
        if (iVar == null) {
            if (view instanceof C) {
                c10 = (C) view;
            }
            return c10.onReceiveContent(c0875h);
        }
        C0875h c0875hA = p204q0.i.a(view, c0875h);
        if (c0875hA == null) {
            return null;
        }
        if (view instanceof C) {
            c10 = (C) view;
        }
        return c10.onReceiveContent(c0875hA);
    }

    public static void l(int i3, View view) {
        ArrayList arrayListG = g(view);
        for (int i10 = 0; i10 < arrayListG.size(); i10++) {
            if (((o0.d) arrayListG.get(i10)).a() == i3) {
                arrayListG.remove(i10);
                return;
            }
        }
    }

    public static void m(View view, o0.d dVar, o0.q qVar) {
        if (qVar == null) {
            l(dVar.a(), view);
            i(0, view);
            return;
        }
        o0.d dVar2 = new o0.d(null, dVar.f36225b, null, qVar, dVar.c);
        C0863b c0863bD = d(view);
        if (c0863bD == null) {
            c0863bD = new C0863b();
        }
        o(view, c0863bD);
        l(dVar2.a(), view);
        g(view).add(dVar2);
        i(0, view);
    }

    public static void n(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0864b0.b(view, context, iArr, attributeSet, typedArray, i3, i10);
        }
    }

    public static void o(View view, C0863b c0863b) {
        if (c0863b == null && (e(view) instanceof C0861a)) {
            c0863b = new C0863b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c0863b == null ? null : c0863b.getBridge());
    }

    public static void p(View view, CharSequence charSequence) {
        new Q(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).g(view, charSequence);
        S s10 = f12749f;
        if (charSequence == null) {
            s10.f12728a.remove(view);
            view.removeOnAttachStateChangeListener(s10);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(s10);
        } else {
            s10.f12728a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(s10);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(s10);
            }
        }
    }

    public static void q(View view, AbstractC0888n0 abstractC0888n0) {
        if (Build.VERSION.SDK_INT >= 30) {
            u0.g(view, abstractC0888n0);
            return;
        }
        PathInterpolator pathInterpolator = r0.f12785e;
        View.OnApplyWindowInsetsListener viewOnApplyWindowInsetsListenerC0894q0 = abstractC0888n0 != null ? new ViewOnApplyWindowInsetsListenerC0894q0(view, abstractC0888n0) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, viewOnApplyWindowInsetsListenerC0894q0);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC0894q0);
        }
    }
}
