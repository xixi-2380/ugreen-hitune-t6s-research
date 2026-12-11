package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.y;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f34553b = new c(0);
    public static final c c = new c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f34554d = new c(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f34555e = new c(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f34556f = new c(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f34557g = new c(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f34558h = new c(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f34559i = new c(7);
    public static final c j = new c(8);
    public static final c k = new c(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f34560l = new c(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f34561m = new c(11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f34562n = new c(12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f34563o = new c(13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f34564p = new c(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34565a;

    public /* synthetic */ c(int i3) {
        this.f34565a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f34565a;
        kotlin.m mVar = kotlin.m.f33901a;
        switch (i3) {
            case 0:
                k withOptions = (k) obj;
                i iVar = i.c;
                kotlin.jvm.internal.h.g(withOptions, "$this$withOptions");
                withOptions.j(EmptySet.INSTANCE);
                return mVar;
            case 1:
                k withOptions2 = (k) obj;
                i iVar2 = i.c;
                kotlin.jvm.internal.h.g(withOptions2, "$this$withOptions");
                withOptions2.e(RenderingFormat.HTML);
                withOptions2.j(DescriptorRendererModifier.ALL);
                return mVar;
            case 2:
                k withOptions3 = (k) obj;
                i iVar3 = i.c;
                kotlin.jvm.internal.h.g(withOptions3, "$this$withOptions");
                withOptions3.m();
                return mVar;
            case 3:
                k withOptions4 = (k) obj;
                i iVar4 = i.c;
                kotlin.jvm.internal.h.g(withOptions4, "$this$withOptions");
                withOptions4.m();
                withOptions4.j(EmptySet.INSTANCE);
                return mVar;
            case 4:
                k withOptions5 = (k) obj;
                i iVar5 = i.c;
                kotlin.jvm.internal.h.g(withOptions5, "$this$withOptions");
                withOptions5.m();
                withOptions5.j(EmptySet.INSTANCE);
                withOptions5.h();
                return mVar;
            case 5:
                k withOptions6 = (k) obj;
                i iVar6 = i.c;
                kotlin.jvm.internal.h.g(withOptions6, "$this$withOptions");
                withOptions6.j(EmptySet.INSTANCE);
                withOptions6.l(a.c);
                withOptions6.c(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
                return mVar;
            case 6:
                k withOptions7 = (k) obj;
                i iVar7 = i.c;
                kotlin.jvm.internal.h.g(withOptions7, "$this$withOptions");
                withOptions7.m();
                withOptions7.j(EmptySet.INSTANCE);
                withOptions7.l(a.c);
                withOptions7.d();
                withOptions7.c(ParameterNameRenderingPolicy.NONE);
                withOptions7.a();
                withOptions7.b();
                withOptions7.h();
                withOptions7.f();
                return mVar;
            case 7:
                k withOptions8 = (k) obj;
                i iVar8 = i.c;
                kotlin.jvm.internal.h.g(withOptions8, "$this$withOptions");
                withOptions8.j(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS);
                return mVar;
            case 8:
                k withOptions9 = (k) obj;
                i iVar9 = i.c;
                kotlin.jvm.internal.h.g(withOptions9, "$this$withOptions");
                withOptions9.j(DescriptorRendererModifier.ALL);
                return mVar;
            case 9:
                k withOptions10 = (k) obj;
                i iVar10 = i.c;
                kotlin.jvm.internal.h.g(withOptions10, "$this$withOptions");
                withOptions10.l(a.c);
                withOptions10.c(ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED);
                return mVar;
            case 10:
                k withOptions11 = (k) obj;
                i iVar11 = i.c;
                kotlin.jvm.internal.h.g(withOptions11, "$this$withOptions");
                withOptions11.i();
                withOptions11.l(a.f34550b);
                withOptions11.j(DescriptorRendererModifier.ALL);
                return mVar;
            case 11:
                AbstractC2037w it = (AbstractC2037w) obj;
                i iVar12 = i.c;
                kotlin.jvm.internal.h.g(it, "it");
                return it;
            case 12:
                i iVar13 = i.c;
                return "";
            case 13:
                AbstractC2037w it2 = (AbstractC2037w) obj;
                y[] yVarArr = l.f34577Y;
                kotlin.jvm.internal.h.g(it2, "it");
                return it2;
            default:
                y[] yVarArr2 = l.f34577Y;
                kotlin.jvm.internal.h.g((U) obj, "it");
                return "...";
        }
    }
}
