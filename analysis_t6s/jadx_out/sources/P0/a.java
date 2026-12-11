package P0;

import android.view.View;
import androidx.compose.ui.text.C0849e;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import com.ugreen.aiaudio.contract.K;
import java.io.File;
import java.util.Comparator;
import java.util.WeakHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3960a;

    public /* synthetic */ a(int i3) {
        this.f3960a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3960a) {
            case 0:
                return ((b) obj2).b() - ((b) obj).b();
            case 1:
                return ((S6.a) obj).c - ((S6.a) obj2).c;
            case 2:
                return ((W.e) obj).f5429b - ((W.e) obj2).f5429b;
            case 3:
                P6.a aVar = (P6.a) obj;
                P6.a aVar2 = (P6.a) obj2;
                int i3 = aVar2.f4072B;
                int i10 = aVar.f4072B;
                return i3 != i10 ? i3 - i10 : aVar.f4071A - aVar2.f4071A;
            case 4:
                return R5.a.l(Integer.valueOf(((C0849e) obj).f12235b), Integer.valueOf(((C0849e) obj2).f12235b));
            case 5:
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                float fG = W.g((View) obj);
                float fG2 = W.g((View) obj2);
                if (fG > fG2) {
                    return -1;
                }
                return fG < fG2 ? 1 : 0;
            case 6:
                return ((S6.a) obj).c - ((S6.a) obj2).c;
            case 7:
                P6.a aVar3 = (P6.a) obj;
                P6.a aVar4 = (P6.a) obj2;
                int i11 = aVar4.f4072B;
                int i12 = aVar3.f4072B;
                return i11 != i12 ? i11 - i12 : aVar3.f4071A - aVar4.f4071A;
            case 8:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 9:
                long jA = ((com.facebook.cache.disk.a) obj).a();
                long jA2 = ((com.facebook.cache.disk.a) obj2).a();
                if (jA < jA2) {
                    return -1;
                }
                return jA2 == jA ? 0 : 1;
            case 10:
                int i13 = ((H3.b) obj).f2415e;
                int i14 = ((H3.b) obj2).f2415e;
                if (i13 == i14) {
                    return 0;
                }
                return i13 > i14 ? 1 : -1;
            case 11:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 12:
                com.jmesh.blebase.bluetooth.c cVar = (com.jmesh.blebase.bluetooth.c) obj;
                com.jmesh.blebase.bluetooth.c cVar2 = (com.jmesh.blebase.bluetooth.c) obj2;
                if (cVar.f().intValue() > cVar2.f().intValue()) {
                    return 1;
                }
                return cVar.f().intValue() == cVar2.f().intValue() ? 0 : -1;
            case 13:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 14:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 15:
                return R5.a.l((String) ((Pair) obj).getFirst(), (String) ((Pair) obj2).getFirst());
            case 16:
                return R5.a.l((String) ((Pair) obj).getFirst(), (String) ((Pair) obj2).getFirst());
            case 17:
                return R5.a.l(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 18:
                return R5.a.l(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case 19:
                return R5.a.l(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case 20:
                return R5.a.l(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case 21:
                return R5.a.l(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case 22:
                return R5.a.l(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 23:
                return R5.a.l(Integer.valueOf(((K) obj).f27001d), Integer.valueOf(((K) obj2).f27001d));
            case 24:
                return ((S6.a) obj).c - ((S6.a) obj2).c;
            case 25:
                P6.a aVar5 = (P6.a) obj;
                P6.a aVar6 = (P6.a) obj2;
                int i15 = aVar6.f4072B;
                int i16 = aVar5.f4072B;
                return i15 != i16 ? i15 - i16 : aVar5.f4071A - aVar6.f4071A;
            case 26:
                return ((S6.a) obj).c - ((S6.a) obj2).c;
            case 27:
                return ((P6.a) obj).f4102z - ((P6.a) obj2).f4102z;
            case 28:
                return ((p144l1.a) obj).f35445a.f13867f - ((p144l1.a) obj2).f35445a.f13867f;
            default:
                return ((S6.a) obj).c - ((S6.a) obj2).c;
        }
    }
}
