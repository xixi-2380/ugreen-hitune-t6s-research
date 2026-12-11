package kotlin.text;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f35027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f35028b;
    public final A.m c = new A.m(this, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G f35029d;

    public n(Matcher matcher, CharSequence charSequence) {
        this.f35027a = matcher;
        this.f35028b = charSequence;
    }

    public final List a() {
        if (this.f35029d == null) {
            this.f35029d = new G(this);
        }
        G g3 = this.f35029d;
        kotlin.jvm.internal.h.d(g3);
        return g3;
    }

    public final p119ic.i b() {
        Matcher matcher = this.f35027a;
        return p000a.a.D0(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.f35027a.group();
        kotlin.jvm.internal.h.f(strGroup, "group(...)");
        return strGroup;
    }

    public final n d() {
        Matcher matcher = this.f35027a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f35028b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        kotlin.jvm.internal.h.f(matcher2, "matcher(...)");
        if (matcher2.find(iEnd)) {
            return new n(matcher2, charSequence);
        }
        return null;
    }
}
