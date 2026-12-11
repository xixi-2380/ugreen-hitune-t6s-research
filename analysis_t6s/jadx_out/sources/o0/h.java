package o0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeProvider f36231a;

    public h() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f36231a = new g(this);
        } else {
            this.f36231a = new f(this);
        }
    }

    public e a(int i3) {
        return null;
    }

    public e b(int i3) {
        return null;
    }

    public boolean c(int i3, int i10, Bundle bundle) {
        return false;
    }

    public h(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f36231a = accessibilityNodeProvider;
    }
}
