package k7;

import io.mimi.sdk.profile.results.model.TestResultIssueUiData;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33770a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f33770a) {
            case 0:
                P6.a aVar = (P6.a) obj;
                P6.a aVar2 = (P6.a) obj2;
                int i3 = aVar2.f4072B;
                int i10 = aVar.f4072B;
                return i3 != i10 ? i3 - i10 : aVar.f4071A - aVar2.f4071A;
            case 1:
                return ((S6.a) obj).c - ((S6.a) obj2).c;
            case 2:
                return ((P6.a) obj).f4102z - ((P6.a) obj2).f4102z;
            case 3:
                return ((P6.a) obj).f4102z - ((P6.a) obj2).f4102z;
            case 4:
                return ((P6.a) obj).f4102z - ((P6.a) obj2).f4102z;
            default:
                return R5.a.l(Boolean.valueOf(((TestResultIssueUiData) obj).getIsError()), Boolean.valueOf(((TestResultIssueUiData) obj2).getIsError()));
        }
    }
}
