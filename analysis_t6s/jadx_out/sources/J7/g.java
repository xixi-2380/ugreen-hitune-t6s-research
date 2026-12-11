package J7;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.d1;
import androidx.core.view.L0;
import androidx.fragment.app.H;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.C1395n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends M4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f2950b;

    public /* synthetic */ g(i iVar, int i3) {
        this.f2949a = i3;
        this.f2950b = iVar;
    }

    @Override // M4.a
    public final void b(View view, float f10) {
        int i3 = this.f2949a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    @Override // M4.a
    public final void c(int i3, View view) {
        switch (this.f2949a) {
            case 0:
                if (i3 == 4 && L0.g(null, view.getRootWindowInsets()).f12715a.q(8)) {
                    view.requestFocus();
                    ((InputMethodManager) this.f2950b.f2952a.getReactContext().getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                return;
            default:
                i iVar = this.f2950b;
                C1395n c1395n = iVar.f2952a;
                int i10 = 1;
                boolean z10 = i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6;
                if (z10) {
                    int size = c1395n.getSheetDetents().size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size != 3) {
                                throw new IllegalArgumentException(d1.k(i3, size, "[RNScreens] Invalid state ", " for detentCount "));
                            }
                            if (i3 == 3) {
                                i10 = 2;
                            } else if (i3 == 4) {
                                i10 = 0;
                            } else if (i3 == 5) {
                                i10 = -1;
                            } else if (i3 != 6) {
                                throw new IllegalArgumentException(d1.k(i3, size, "[RNScreens] Invalid state ", " for detentCount "));
                            }
                        } else if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 != 5) {
                                    throw new IllegalArgumentException(d1.k(i3, size, "[RNScreens] Invalid state ", " for detentCount "));
                                }
                                i10 = -1;
                            } else {
                                i10 = 0;
                            }
                        }
                    } else if (i3 != 3) {
                        if (i3 != 5) {
                            throw new IllegalArgumentException(d1.k(i3, size, "[RNScreens] Invalid state ", " for detentCount "));
                        }
                        i10 = -1;
                    } else {
                        i10 = 0;
                    }
                    iVar.f2954d = i10;
                }
                int i11 = iVar.f2954d;
                int surfaceId = UIManagerHelper.getSurfaceId(c1395n.f26176e);
                EventDispatcher reactEventDispatcher = c1395n.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.dispatchEvent(new com.swmansion.rnscreens.events.f(surfaceId, c1395n.getId(), i11, z10));
                }
                if (z10) {
                    c1395n.a(c1395n.getWidth(), c1395n.getHeight(), c1395n.getTop());
                }
                if (i3 == 5) {
                    H fragment = c1395n.getFragment();
                    kotlin.jvm.internal.h.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
                    ((com.swmansion.rnscreens.H) fragment).s();
                    return;
                }
                return;
        }
    }

    private final void d(View view, float f10) {
    }

    private final void e(View view, float f10) {
    }
}
