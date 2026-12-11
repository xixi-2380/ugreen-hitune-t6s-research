package Y3;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends O3.a {
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f6059e;

    public a(int i3, long j) {
        super(i3, 2);
        this.c = j;
        this.f6058d = new ArrayList();
        this.f6059e = new ArrayList();
    }

    public final a k(int i3) {
        ArrayList arrayList = this.f6059e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            if (aVar.f3874b == i3) {
                return aVar;
            }
        }
        return null;
    }

    public final b l(int i3) {
        ArrayList arrayList = this.f6058d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) arrayList.get(i10);
            if (bVar.f3874b == i3) {
                return bVar;
            }
        }
        return null;
    }

    @Override // O3.a
    public final String toString() {
        String strA = O3.a.a(this.f3874b);
        String string = Arrays.toString(this.f6058d.toArray());
        String string2 = Arrays.toString(this.f6059e.toArray());
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(AbstractC1141j.b(22, strA), string), string2));
        sb2.append(strA);
        sb2.append(" leaves: ");
        sb2.append(string);
        sb2.append(" containers: ");
        sb2.append(string2);
        return sb2.toString();
    }
}
