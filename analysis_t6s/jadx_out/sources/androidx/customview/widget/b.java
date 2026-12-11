package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.collection.E;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0863b;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import o0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends C0863b {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final c NODE_ADAPTER = new p192p2.d(10);
    private static final d SPARSE_VALUES_ADAPTER = new p206q2.a(10);
    private final View mHost;
    private final AccessibilityManager mManager;
    private a mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;

    public b(View view) {
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public final AccessibilityEvent b(int i3, int i10) {
        if (i3 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
            this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i10);
        o0.e eVarObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i3);
        accessibilityEventObtain2.getText().add(eVarObtainAccessibilityNodeInfo.i());
        AccessibilityNodeInfo accessibilityNodeInfo = eVarObtainAccessibilityNodeInfo.f36228a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        onPopulateEventForVirtualView(i3, accessibilityEventObtain2);
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        accessibilityEventObtain2.setSource(this.mHost, i3);
        accessibilityEventObtain2.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final boolean clearKeyboardFocusForVirtualView(int i3) {
        if (this.mKeyboardFocusedVirtualViewId != i3) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
        onVirtualViewKeyboardFocusChanged(i3, false);
        sendEventForVirtualView(i3, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i3;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            int i10 = this.mHoveredVirtualViewId;
            if (i10 != virtualViewAt) {
                this.mHoveredVirtualViewId = virtualViewAt;
                sendEventForVirtualView(virtualViewAt, 128);
                sendEventForVirtualView(i10, 256);
            }
            if (virtualViewAt == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i3 = this.mHoveredVirtualViewId) == Integer.MIN_VALUE) {
                return false;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.mHoveredVirtualViewId = Integer.MIN_VALUE;
                sendEventForVirtualView(Integer.MIN_VALUE, 128);
                sendEventForVirtualView(i3, 256);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i3;
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i11 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i11 = 33;
                                } else if (keyCode == 21) {
                                    i11 = 17;
                                } else if (keyCode != 22) {
                                    i11 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && f(i11, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i3 = this.mKeyboardFocusedVirtualViewId;
                                if (i3 != Integer.MIN_VALUE) {
                                    onPerformActionForVirtualView(i3, 16, null);
                                }
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i3 = this.mKeyboardFocusedVirtualViewId;
                    if (i3 != Integer.MIN_VALUE) {
                        onPerformActionForVirtualView(i3, 16, null);
                    }
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return f(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return f(1, null);
                }
            }
        }
        return false;
    }

    public final o0.e e(int i3) {
        o0.e eVarL = o0.e.l();
        AccessibilityNodeInfo accessibilityNodeInfo = eVarL.f36228a;
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setFocusable(true);
        eVarL.p(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        eVarL.n(rect);
        accessibilityNodeInfo.setBoundsInScreen(rect);
        View view = this.mHost;
        eVarL.f36229b = -1;
        accessibilityNodeInfo.setParent(view);
        onPopulateNodeForVirtualView(i3, eVarL);
        if (eVarL.i() == null && accessibilityNodeInfo.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        eVarL.g(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfo.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfo.setPackageName(this.mHost.getContext().getPackageName());
        View view2 = this.mHost;
        eVarL.c = i3;
        accessibilityNodeInfo.setSource(view2, i3);
        if (this.mAccessibilityFocusedVirtualViewId == i3) {
            accessibilityNodeInfo.setAccessibilityFocused(true);
            eVarL.a(128);
        } else {
            accessibilityNodeInfo.setAccessibilityFocused(false);
            eVarL.a(64);
        }
        boolean z10 = this.mKeyboardFocusedVirtualViewId == i3;
        if (z10) {
            eVarL.a(2);
        } else if (accessibilityNodeInfo.isFocusable()) {
            eVarL.a(1);
        }
        accessibilityNodeInfo.setFocused(z10);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        accessibilityNodeInfo.getBoundsInScreen(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            eVarL.g(this.mTempScreenRect);
            if (eVarL.f36229b != -1) {
                o0.e eVarL2 = o0.e.l();
                for (int i10 = eVarL.f36229b; i10 != -1; i10 = eVarL2.f36229b) {
                    View view3 = this.mHost;
                    eVarL2.f36229b = -1;
                    eVarL2.f36228a.setParent(view3, -1);
                    eVarL2.n(INVALID_PARENT_BOUNDS);
                    onPopulateNodeForVirtualView(i10, eVarL2);
                    eVarL2.g(this.mTempParentRect);
                    Rect rect2 = this.mTempScreenRect;
                    Rect rect3 = this.mTempParentRect;
                    rect2.offset(rect3.left, rect3.top);
                }
            }
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                accessibilityNodeInfo.setBoundsInScreen(this.mTempScreenRect);
                Rect rect4 = this.mTempScreenRect;
                if (rect4 != null && !rect4.isEmpty() && this.mHost.getWindowVisibility() == 0) {
                    Object parent = this.mHost.getParent();
                    while (parent instanceof View) {
                        View view4 = (View) parent;
                        if (view4.getAlpha() > CropImageView.DEFAULT_ASPECT_RATIO && view4.getVisibility() == 0) {
                            parent = view4.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo.setVisibleToUser(true);
                    }
                }
            }
        }
        return eVarL;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0140  */
    /* JADX WARN: Code duplicated, block: B:87:0x0198  */
    public final boolean f(int i3, Rect rect) {
        Object obj;
        o0.e eVar;
        int i10;
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        E e10 = new E(0);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            e10.e(((Integer) arrayList.get(i11)).intValue(), e(((Integer) arrayList.get(i11)).intValue()));
        }
        int i12 = this.mKeyboardFocusedVirtualViewId;
        o0.e eVar2 = i12 == Integer.MIN_VALUE ? null : (o0.e) e10.d(i12);
        int i13 = -1;
        if (i3 == 1 || i3 == 2) {
            View view = this.mHost;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            boolean z10 = view.getLayoutDirection() == 1;
            d dVar = SPARSE_VALUES_ADAPTER;
            c cVar = NODE_ADAPTER;
            ((p206q2.a) dVar).getClass();
            int i14 = e10.c;
            ArrayList arrayList2 = new ArrayList(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                arrayList2.add((o0.e) e10.f8034b[i15]);
            }
            Collections.sort(arrayList2, new e(z10, cVar));
            if (i3 == 1) {
                int size = arrayList2.size();
                if (eVar2 != null) {
                    size = arrayList2.indexOf(eVar2);
                }
                int i16 = size - 1;
                if (i16 >= 0) {
                    obj = arrayList2.get(i16);
                } else {
                    obj = null;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (eVar2 == null ? -1 : arrayList2.lastIndexOf(eVar2)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            eVar = (o0.e) obj;
        } else {
            if (i3 != 17 && i3 != 33 && i3 != 66 && i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i17 = this.mKeyboardFocusedVirtualViewId;
            if (i17 != Integer.MIN_VALUE) {
                obtainAccessibilityNodeInfo(i17).g(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                View view2 = this.mHost;
                int width = view2.getWidth();
                int height = view2.getHeight();
                if (i3 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i3 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i3 == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            d dVar2 = SPARSE_VALUES_ADAPTER;
            c cVar2 = NODE_ADAPTER;
            Rect rect3 = new Rect(rect2);
            if (i3 == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i3 == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i3 == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i3 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            ((p206q2.a) dVar2).getClass();
            int i18 = e10.c;
            Rect rect4 = new Rect();
            eVar = null;
            for (int i19 = 0; i19 < i18; i19++) {
                o0.e eVar3 = (o0.e) e10.f8034b[i19];
                if (eVar3 != eVar2) {
                    ((p192p2.d) cVar2).getClass();
                    eVar3.g(rect4);
                    if (com.facebook.imagepipeline.nativecode.b.L(i3, rect2, rect4)) {
                        if (!com.facebook.imagepipeline.nativecode.b.L(i3, rect2, rect3) || com.facebook.imagepipeline.nativecode.b.i(i3, rect2, rect4, rect3)) {
                            rect3.set(rect4);
                            eVar = eVar3;
                        } else if (!com.facebook.imagepipeline.nativecode.b.i(i3, rect2, rect3, rect4)) {
                            int iQ = com.facebook.imagepipeline.nativecode.b.Q(i3, rect2, rect4);
                            int iS = com.facebook.imagepipeline.nativecode.b.S(i3, rect2, rect4);
                            int i20 = (iS * iS) + (iQ * 13 * iQ);
                            int iQ2 = com.facebook.imagepipeline.nativecode.b.Q(i3, rect2, rect3);
                            int iS2 = com.facebook.imagepipeline.nativecode.b.S(i3, rect2, rect3);
                            if (i20 < (iS2 * iS2) + (iQ2 * 13 * iQ2)) {
                                rect3.set(rect4);
                                eVar = eVar3;
                            }
                        }
                    }
                }
            }
        }
        o0.e eVar4 = eVar;
        if (eVar4 == null) {
            i10 = Integer.MIN_VALUE;
        } else {
            int i21 = e10.c;
            for (int i22 = 0; i22 < i21; i22++) {
                if (e10.f8034b[i22] == eVar4) {
                    i13 = i22;
                    break;
                }
            }
            i10 = e10.f8033a[i13];
        }
        return requestKeyboardFocusForVirtualView(i10);
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // androidx.core.view.C0863b
    public h getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new a(this);
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    public abstract int getVirtualViewAt(float f10, float f11);

    public abstract void getVisibleVirtualViews(List list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i3) {
        invalidateVirtualView(i3, 0);
    }

    public o0.e obtainAccessibilityNodeInfo(int i3) {
        if (i3 != -1) {
            return e(i3);
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.mHost);
        o0.e eVar = new o0.e(accessibilityNodeInfoObtain);
        View view = this.mHost;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            eVar.f36228a.addChild(this.mHost, ((Integer) arrayList.get(i10)).intValue());
        }
        return eVar;
    }

    public final void onFocusChanged(boolean z10, int i3, Rect rect) {
        int i10 = this.mKeyboardFocusedVirtualViewId;
        if (i10 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i10);
        }
        if (z10) {
            f(i3, rect);
        }
    }

    @Override // androidx.core.view.C0863b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // androidx.core.view.C0863b
    public void onInitializeAccessibilityNodeInfo(View view, o0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        onPopulateNodeForHost(eVar);
    }

    public abstract boolean onPerformActionForVirtualView(int i3, int i10, Bundle bundle);

    public abstract void onPopulateNodeForVirtualView(int i3, o0.e eVar);

    public boolean performAction(int i3, int i10, Bundle bundle) {
        int i11;
        if (i3 == -1) {
            View view = this.mHost;
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            return view.performAccessibilityAction(i10, bundle);
        }
        if (i10 == 1) {
            return requestKeyboardFocusForVirtualView(i3);
        }
        if (i10 == 2) {
            return clearKeyboardFocusForVirtualView(i3);
        }
        if (i10 != 64) {
            if (i10 != 128) {
                return onPerformActionForVirtualView(i3, i10, bundle);
            }
            if (this.mAccessibilityFocusedVirtualViewId != i3) {
                return false;
            }
            this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
            this.mHost.invalidate();
            sendEventForVirtualView(i3, DataUtil.SIZE_64K);
            return true;
        }
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled() || (i11 = this.mAccessibilityFocusedVirtualViewId) == i3) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
            this.mHost.invalidate();
            sendEventForVirtualView(i11, DataUtil.SIZE_64K);
        }
        this.mAccessibilityFocusedVirtualViewId = i3;
        this.mHost.invalidate();
        sendEventForVirtualView(i3, 32768);
        return true;
    }

    public final boolean requestKeyboardFocusForVirtualView(int i3) {
        int i10;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i10 = this.mKeyboardFocusedVirtualViewId) == i3) {
            return false;
        }
        if (i10 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i10);
        }
        if (i3 == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i3;
        onVirtualViewKeyboardFocusChanged(i3, true);
        sendEventForVirtualView(i3, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i3, int i10) {
        ViewParent parent;
        if (i3 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, b(i3, i10));
    }

    public final void invalidateVirtualView(int i3, int i10) {
        ViewParent parent;
        if (i3 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventB = b(i3, 2048);
        accessibilityEventB.setContentChangeTypes(i10);
        parent.requestSendAccessibilityEvent(this.mHost, accessibilityEventB);
    }

    public void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateNodeForHost(o0.e eVar) {
    }

    public void onPopulateEventForVirtualView(int i3, AccessibilityEvent accessibilityEvent) {
    }

    public void onVirtualViewKeyboardFocusChanged(int i3, boolean z10) {
    }
}
