package o0;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.activity.AbstractC0298a;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f36209e = new d(1, (String) null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f36210f = new d(2, (String) null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f36211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f36212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f36213i;
    public static final d j;
    public static final d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f36214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f36215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f36216n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f36217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f36218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f36219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f36220r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f36221s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f36222t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f36223u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36225b;
    public final Class c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f36226d;

    static {
        new d(4, (String) null);
        new d(8, (String) null);
        f36211g = new d(16, (String) null);
        f36212h = new d(32, (String) null);
        f36213i = new d(64, (String) null);
        j = new d(128, (String) null);
        new d(256, j.class);
        new d(512, j.class);
        new d(1024, k.class);
        new d(2048, k.class);
        k = new d(4096, (String) null);
        f36214l = new d(8192, (String) null);
        new d(16384, (String) null);
        new d(32768, (String) null);
        new d(DataUtil.SIZE_64K, (String) null);
        new d(131072, o.class);
        f36215m = new d(262144, (String) null);
        f36216n = new d(524288, (String) null);
        f36217o = new d(1048576, (String) null);
        new d(2097152, p.class);
        int i3 = Build.VERSION.SDK_INT;
        new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        f36218p = new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, m.class);
        f36219q = new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        f36220r = new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f36221s = new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        f36222t = new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new d(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new d(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new d(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new d(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, n.class);
        new d(i3 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, l.class);
        new d(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new d(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new d(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new d(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new d(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new d(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new d(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new d(i3 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        f36223u = new d(i3 >= 34 ? AbstractC0298a.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public d(int i3, String str) {
        this(null, i3, str, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f36224a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d)) {
            return false;
        }
        Object obj2 = ((d) obj).f36224a;
        Object obj3 = this.f36224a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f36224a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccessibilityActionCompat: ");
        String strE = e.e(this.f36225b);
        if (strE.equals("ACTION_UNKNOWN")) {
            Object obj = this.f36224a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strE = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb2.append(strE);
        return sb2.toString();
    }

    public d(int i3, Class cls) {
        this(null, i3, null, null, cls);
    }

    public d(Object obj, int i3, CharSequence charSequence, q qVar, Class cls) {
        this.f36225b = i3;
        this.f36226d = qVar;
        if (obj == null) {
            this.f36224a = new AccessibilityNodeInfo.AccessibilityAction(i3, charSequence);
        } else {
            this.f36224a = obj;
        }
        this.c = cls;
    }
}
