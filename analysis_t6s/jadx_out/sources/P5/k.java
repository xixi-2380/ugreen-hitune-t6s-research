package P5;

import androidx.compose.ui.semantics.p;
import com.journeyapps.barcodescanner.r;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4068a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4069b;
    public final /* synthetic */ Object c;

    public k(Comparator comparator, Comparator comparator2) {
        this.f4069b = comparator;
        this.c = comparator2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4068a) {
            case 0:
                l lVar = (l) this.c;
                r rVar = (r) this.f4069b;
                return Float.compare(lVar.a((r) obj2, rVar), lVar.a((r) obj, rVar));
            default:
                int iCompare = ((Comparator) this.f4069b).compare(obj, obj2);
                return iCompare != 0 ? iCompare : ((Comparator) this.c).compare(((p) obj).c, ((p) obj2).c);
        }
    }

    public k(l lVar, r rVar) {
        this.c = lVar;
        this.f4069b = rVar;
    }
}
