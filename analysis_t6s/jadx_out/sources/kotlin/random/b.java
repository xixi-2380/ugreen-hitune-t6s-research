package kotlin.random;

import I1.k;
import java.util.Random;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f33905a = new k(5);

    @Override // kotlin.random.a
    public final Random getImpl() {
        Object obj = this.f33905a.get();
        h.f(obj, "get(...)");
        return (Random) obj;
    }
}
