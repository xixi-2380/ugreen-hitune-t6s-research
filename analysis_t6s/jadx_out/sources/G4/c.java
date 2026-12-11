package G4;

import android.animation.TimeInterpolator;
import androidx.compose.foundation.text.o;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2130b;
    public TimeInterpolator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2132e;

    public final TimeInterpolator a() {
        TimeInterpolator timeInterpolator = this.c;
        return timeInterpolator != null ? timeInterpolator : a.f2124b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f2129a == cVar.f2129a && this.f2130b == cVar.f2130b && this.f2131d == cVar.f2131d && this.f2132e == cVar.f2132e) {
            return a().getClass().equals(cVar.a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f2129a;
        long j2 = this.f2130b;
        return ((((a().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31)) * 31) + this.f2131d) * 31) + this.f2132e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(c.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f2129a);
        sb2.append(" duration: ");
        sb2.append(this.f2130b);
        sb2.append(" interpolator: ");
        sb2.append(a().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f2131d);
        sb2.append(" repeatMode: ");
        return o.p(sb2, this.f2132e, "}\n");
    }
}
