package Y9;

import b3.s;
import com.ugreen.track.adapter.TrackAdapterType;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6367a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile TrackAdapterType f6368b = TrackAdapterType.NO_OP;
    public static volatile Z9.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f6369d;

    public static final a a() {
        a aVar;
        Z9.a aVar2 = c;
        if (aVar2 != null) {
            return aVar2;
        }
        a aVar3 = f6369d;
        if (aVar3 != null) {
            return aVar3;
        }
        synchronized (f6367a) {
            aVar = f6369d;
            if (aVar == null) {
                int i3 = b.f6366a[f6368b.ordinal()];
                if (i3 != 1 && i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                s sVar = new s(9);
                Z9.a aVar4 = new Z9.a(sVar);
                f6369d = aVar4;
                aVar = aVar4;
            }
        }
        return aVar;
    }
}
