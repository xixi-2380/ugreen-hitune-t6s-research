package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.I;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f8899b;

    public /* synthetic */ j(I i3, int i10) {
        this.f8898a = i10;
        this.f8899b = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f8898a) {
            case 0:
                Object obj3 = ((n) obj).j;
                I i3 = this.f8899b;
                return R5.a.l(Integer.valueOf(i3.b(obj3)), Integer.valueOf(i3.b(((n) obj2).j)));
            default:
                Object obj4 = ((n) obj2).j;
                I i10 = this.f8899b;
                return R5.a.l(Integer.valueOf(i10.b(obj4)), Integer.valueOf(i10.b(((n) obj).j)));
        }
    }
}
