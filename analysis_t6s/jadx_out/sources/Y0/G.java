package Y0;

import android.view.View;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f5957b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5956a = new HashMap();
    public final ArrayList c = new ArrayList();

    public G(View view) {
        this.f5957b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof G)) {
            return false;
        }
        G g3 = (G) obj;
        return this.f5957b == g3.f5957b && this.f5956a.equals(g3.f5956a);
    }

    public final int hashCode() {
        return this.f5956a.hashCode() + (this.f5957b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbR = D0.c.r("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbR.append(this.f5957b);
        sbR.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        String strM = androidx.compose.foundation.text.o.m(sbR.toString(), "    values:");
        HashMap map = this.f5956a;
        for (String str : map.keySet()) {
            strM = strM + "    " + str + ": " + map.get(str) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
        }
        return strM;
    }
}
