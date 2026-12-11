package p177nc;

import com.facebook.imagepipeline.nativecode.b;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.reflect.jvm.internal.impl.descriptors.D;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.sequences.f;
import kotlin.sequences.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36176b;

    public h(List delegates, int i3) {
        this.f36175a = i3;
        switch (i3) {
            case 1:
                kotlin.jvm.internal.h.g(delegates, "delegates");
                this.f36176b = delegates;
                break;
            default:
                this.f36176b = delegates;
                break;
        }
    }

    @Override // p177nc.g
    public final b c(c fqName) {
        switch (this.f36175a) {
            case 0:
                return b.y(this, fqName);
            case 1:
                kotlin.jvm.internal.h.g(fqName, "fqName");
                return (b) m.V(m.b0(s.u0((List) this.f36176b), new D(fqName, 1)));
            default:
                kotlin.jvm.internal.h.g(fqName, "fqName");
                if (fqName.equals((c) this.f36176b)) {
                    return p307zc.b.f39612a;
                }
                return null;
        }
    }

    @Override // p177nc.g
    public final boolean isEmpty() {
        switch (this.f36175a) {
            case 0:
                return ((List) this.f36176b).isEmpty();
            case 1:
                List list = (List) this.f36176b;
                if (list != null && list.isEmpty()) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((g) it.next()).isEmpty()) {
                        return false;
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f36175a) {
            case 0:
                return ((List) this.f36176b).iterator();
            case 1:
                return new f(m.W(s.u0((List) this.f36176b), j.f36180a));
            default:
                return EmptyList.INSTANCE.iterator();
        }
    }

    @Override // p177nc.g
    public final boolean m(c fqName) {
        switch (this.f36175a) {
            case 0:
                return b.G(this, fqName);
            case 1:
                kotlin.jvm.internal.h.g(fqName, "fqName");
                Iterator it = ((Iterable) s.u0((List) this.f36176b).f12761b).iterator();
                while (it.hasNext()) {
                    if (((g) it.next()).m(fqName)) {
                        return true;
                    }
                }
                return false;
            default:
                return b.G(this, fqName);
        }
    }

    public String toString() {
        switch (this.f36175a) {
            case 0:
                return ((List) this.f36176b).toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(g[] gVarArr) {
        this(p.Q0(gVarArr), 1);
        this.f36175a = 1;
    }

    public h(c fqNameToMatch) {
        this.f36175a = 2;
        kotlin.jvm.internal.h.g(fqNameToMatch, "fqNameToMatch");
        this.f36176b = fqNameToMatch;
    }
}
