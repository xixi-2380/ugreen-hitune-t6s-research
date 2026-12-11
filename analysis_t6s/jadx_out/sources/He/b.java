package He;

import D1.e;
import F8.m;
import Nb.o;
import Nb.r;
import Nb.s;
import Nb.x;
import androidx.appcompat.widget.d1;
import io.reactivex.rxjava3.internal.operators.observable.V;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2548b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2549d;

    public /* synthetic */ b(int i3) {
        this.f2547a = i3;
    }

    @Override // Nb.s
    public r l(o oVar) {
        return new V(oVar.r(o.s(this.f2548b, TimeUnit.MILLISECONDS, (x) ((e) this.f2549d).f801b)), new m(this, 10));
    }

    public String toString() {
        switch (this.f2547a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("ValueData{value='");
                sb2.append((String) this.f2549d);
                sb2.append("', code=");
                sb2.append(this.f2548b);
                sb2.append(", expired=");
                return d1.s(sb2, this.c, '}');
            default:
                return super.toString();
        }
    }

    public b(e eVar, int i3, long j) {
        this.f2547a = 2;
        this.f2549d = eVar;
        this.f2548b = i3;
        this.c = j;
    }
}
