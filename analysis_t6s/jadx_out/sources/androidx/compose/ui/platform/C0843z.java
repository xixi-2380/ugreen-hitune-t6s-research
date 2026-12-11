package androidx.compose.ui.platform;

import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: renamed from: androidx.compose.ui.platform.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0843z implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0843z f12080b = new C0843z(0);
    public static final C0843z c = new C0843z(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0843z f12081d = new C0843z(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12082a;

    public /* synthetic */ C0843z(int i3) {
        this.f12082a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12082a) {
            case 0:
                F.d dVarF = ((androidx.compose.ui.semantics.p) obj).f();
                F.d dVarF2 = ((androidx.compose.ui.semantics.p) obj2).f();
                int iCompare = Float.compare(dVarF.f1555a, dVarF2.f1555a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(dVarF.f1556b, dVarF2.f1556b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(dVarF.f1557d, dVarF2.f1557d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(dVarF.c, dVarF2.c);
            case 1:
                F.d dVarF3 = ((androidx.compose.ui.semantics.p) obj).f();
                F.d dVarF4 = ((androidx.compose.ui.semantics.p) obj2).f();
                int iCompare4 = Float.compare(dVarF4.c, dVarF3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(dVarF3.f1556b, dVarF4.f1556b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(dVarF3.f1557d, dVarF4.f1557d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(dVarF4.f1555a, dVarF3.f1555a);
            default:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                int iCompare7 = Float.compare(((F.d) pair.getFirst()).f1556b, ((F.d) pair2.getFirst()).f1556b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((F.d) pair.getFirst()).f1557d, ((F.d) pair2.getFirst()).f1557d);
        }
    }
}
