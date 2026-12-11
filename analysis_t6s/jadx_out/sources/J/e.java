package J;

import android.view.KeyEvent;
import androidx.compose.ui.o;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends o implements d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f2844n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function1 f2845o;

    @Override // J.d
    public final boolean P(KeyEvent keyEvent) {
        Function1 function1 = this.f2845o;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // J.d
    public final boolean W(KeyEvent keyEvent) {
        Function1 function1 = this.f2844n;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }
}
