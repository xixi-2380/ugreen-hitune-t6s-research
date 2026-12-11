package p107i;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.ugreen.unisdk.h6magic.utlis.f;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import p154m.b;
import p154m.k;
import p154m.l;
import p154m.m;
import p167n.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f30978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f30979b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f30982f;

    public u(y yVar, Window.Callback callback) {
        this.f30982f = yVar;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f30978a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.c = true;
            callback.onContentChanged();
        } finally {
            this.c = false;
        }
    }

    public final boolean b(int i3, Menu menu) {
        return this.f30978a.onMenuOpened(i3, menu);
    }

    public final void c(int i3, Menu menu) {
        this.f30978a.onPanelClosed(i3, menu);
    }

    public final void d(List list, Menu menu, int i3) {
        l.a(this.f30978a, list, menu, i3);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f30978a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f30980d;
        Window.Callback callback = this.f30978a;
        if (z10) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f30982f.B(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.f30978a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            y yVar = this.f30982f;
            yVar.H();
            AbstractC1748a abstractC1748a = yVar.f31037o;
            if (abstractC1748a == null || !abstractC1748a.i(keyCode, keyEvent)) {
                x xVar = yVar.f31014M;
                if (xVar == null || !yVar.M(xVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (yVar.f31014M == null) {
                        x xVarG = yVar.G(0);
                        yVar.N(xVarG, keyEvent);
                        boolean zM = yVar.M(xVarG, keyEvent.getKeyCode(), keyEvent);
                        xVarG.k = false;
                        if (zM) {
                        }
                    }
                    return false;
                }
                x xVar2 = yVar.f31014M;
                if (xVar2 != null) {
                    xVar2.f30994l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f30978a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f30978a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f30978a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f30978a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f30978a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f30978a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.c) {
            this.f30978a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i3, Menu menu) {
        if (i3 != 0 || (menu instanceof j)) {
            return this.f30978a.onCreatePanelMenu(i3, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i3) {
        f fVar = this.f30979b;
        if (fVar != null) {
            View view = i3 == 0 ? new View(((H) fVar.f29946b).f30868a.f7967a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f30978a.onCreatePanelView(i3);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f30978a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        return this.f30978a.onMenuItemSelected(i3, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i3, Menu menu) {
        b(i3, menu);
        y yVar = this.f30982f;
        if (i3 == 108) {
            yVar.H();
            AbstractC1748a abstractC1748a = yVar.f31037o;
            if (abstractC1748a != null) {
                abstractC1748a.c(true);
            }
        } else {
            yVar.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i3, Menu menu) {
        if (this.f30981e) {
            this.f30978a.onPanelClosed(i3, menu);
            return;
        }
        c(i3, menu);
        y yVar = this.f30982f;
        if (i3 == 108) {
            yVar.H();
            AbstractC1748a abstractC1748a = yVar.f31037o;
            if (abstractC1748a != null) {
                abstractC1748a.c(false);
                return;
            }
            return;
        }
        if (i3 == 0) {
            x xVarG = yVar.G(i3);
            if (xVarG.f30995m) {
                yVar.z(xVarG, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z10) {
        m.a(this.f30978a, z10);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i3, View view, Menu menu) {
        j jVar = menu instanceof j ? (j) menu : null;
        if (i3 == 0 && jVar == null) {
            return false;
        }
        if (jVar != null) {
            jVar.x = true;
        }
        f fVar = this.f30979b;
        if (fVar != null && i3 == 0) {
            H h10 = (H) fVar.f29946b;
            if (!h10.f30870d) {
                h10.f30868a.f7975l = true;
                h10.f30870d = true;
            }
        }
        boolean zOnPreparePanel = this.f30978a.onPreparePanel(i3, view, menu);
        if (jVar != null) {
            jVar.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i3) {
        j jVar = this.f30982f.G(0).f30992h;
        if (jVar != null) {
            d(list, jVar, i3);
        } else {
            d(list, menu, i3);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return k.a(this.f30978a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f30978a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        this.f30978a.onWindowFocusChanged(z10);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return k.b(this.f30978a, callback, i3);
        }
        y yVar = this.f30982f;
        i iVar = new i(yVar.k, callback);
        b bVarR = yVar.r(iVar);
        if (bVarR != null) {
            return iVar.i(bVarR);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f30978a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
