package Z5;

import Nb.y;
import com.polidea.rxandroidble3.exceptions.BleServiceNotFoundException;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1888w;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6648a;

    public s(List list) {
        this.f6648a = list;
    }

    public final io.reactivex.rxjava3.internal.operators.maybe.j a(UUID uuid) {
        List list = this.f6648a;
        Objects.requireNonNull(list, "source is null");
        return new io.reactivex.rxjava3.internal.operators.maybe.j(new C1888w(new C1891z(new C1869c(list, 5), new Y3.n(uuid), 0)), y.b(new BleServiceNotFoundException(uuid)));
    }
}
