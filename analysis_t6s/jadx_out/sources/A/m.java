package A;

import androidx.compose.ui.graphics.vector.t;
import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.collections.AbstractC1931a;
import kotlin.collections.AbstractC1938h;
import kotlin.collections.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends AbstractC1931a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30b;

    public /* synthetic */ m(Object obj, int i3) {
        this.f29a = i3;
        this.f30b = obj;
    }

    public kotlin.text.l a(int i3) {
        Matcher matcher = ((kotlin.text.n) this.f30b).f35027a;
        p119ic.i iVarD0 = p000a.a.D0(matcher.start(i3), matcher.end(i3));
        if (iVarD0.f31153a < 0) {
            return null;
        }
        String strGroup = matcher.group(i3);
        kotlin.jvm.internal.h.f(strGroup, "group(...)");
        return new kotlin.text.l(strGroup, iVarD0);
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f29a) {
            case 0:
                return ((c) this.f30b).containsValue(obj);
            case 1:
                return ((AbstractC1938h) this.f30b).containsValue(obj);
            default:
                if (obj == null ? true : obj instanceof kotlin.text.l) {
                    return super.contains((kotlin.text.l) obj);
                }
                return false;
        }
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        switch (this.f29a) {
            case 0:
                return ((c) this.f30b).d();
            case 1:
                return ((AbstractC1938h) this.f30b).d();
            default:
                return ((kotlin.text.n) this.f30b).f35027a.groupCount() + 1;
        }
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection
    public boolean isEmpty() {
        switch (this.f29a) {
            case 2:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f29a) {
            case 0:
                o oVar = ((c) this.f30b).c;
                p[] pVarArr = new p[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    pVarArr[i3] = new q(2);
                }
                return new l(oVar, pVarArr);
            case 1:
                return new t(((AbstractC1938h) this.f30b).a().iterator(), 2);
            default:
                return new kotlin.sequences.p(kotlin.sequences.m.a0(s.u0(kotlin.collections.t.Z(this)), new p128ja.c(this, 4)));
        }
    }
}
