package p307zc;

import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39623b;
    public final String c;

    public /* synthetic */ h(String str, String str2, int i3) {
        this.f39622a = i3;
        this.f39623b = str;
        this.c = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        l function = (l) obj;
        switch (this.f39622a) {
            case 0:
                kotlin.jvm.internal.h.g(function, "$this$function");
                d dVar = i.f39625b;
                String str = this.f39623b;
                function.a(str, dVar);
                d dVar2 = i.f39624a;
                function.a(this.c, dVar, dVar, dVar2, dVar2);
                function.b(str, dVar2);
                break;
            case 1:
                kotlin.jvm.internal.h.g(function, "$this$function");
                d dVar3 = i.f39625b;
                String str2 = this.f39623b;
                function.a(str2, dVar3);
                function.a(this.c, dVar3, dVar3, dVar3);
                function.b(str2, dVar3);
                break;
            case 2:
                kotlin.jvm.internal.h.g(function, "$this$function");
                d dVar4 = i.f39625b;
                String str3 = this.f39623b;
                function.a(str3, dVar4);
                d dVar5 = i.c;
                d dVar6 = i.f39624a;
                function.a(this.c, dVar4, dVar4, dVar5, dVar6);
                function.b(str3, dVar6);
                break;
            case 3:
                kotlin.jvm.internal.h.g(function, "$this$function");
                d dVar7 = i.f39625b;
                String str4 = this.f39623b;
                function.a(str4, dVar7);
                d dVar8 = i.c;
                function.a(str4, dVar8);
                d dVar9 = i.f39624a;
                function.a(this.c, dVar7, dVar8, dVar8, dVar9);
                function.b(str4, dVar9);
                break;
            case 4:
                kotlin.jvm.internal.h.g(function, "$this$function");
                d dVar10 = i.c;
                function.a(this.f39623b, dVar10);
                function.b(this.c, i.f39625b, dVar10);
                break;
            default:
                kotlin.jvm.internal.h.g(function, "$this$function");
                function.a(this.f39623b, i.f39624a);
                function.b(this.c, i.f39625b, i.c);
                break;
        }
        return m.f33901a;
    }
}
