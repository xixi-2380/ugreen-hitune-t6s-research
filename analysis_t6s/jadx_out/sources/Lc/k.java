package Lc;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.L;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f3257b = new k(0);
    public static final k c = new k(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f3258d = new k(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f3259e = new k(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3260a;

    public /* synthetic */ k(int i3) {
        this.f3260a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3260a) {
            case 0:
                kotlin.reflect.jvm.internal.impl.name.h it = (kotlin.reflect.jvm.internal.impl.name.h) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.TRUE;
            case 1:
                L selectMostSpecificInEachOverridableGroup = (L) obj;
                kotlin.jvm.internal.h.g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            case 2:
                J selectMostSpecificInEachOverridableGroup2 = (J) obj;
                kotlin.jvm.internal.h.g(selectMostSpecificInEachOverridableGroup2, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup2;
            default:
                InterfaceC1961b selectMostSpecificInEachOverridableGroup3 = (InterfaceC1961b) obj;
                kotlin.jvm.internal.h.g(selectMostSpecificInEachOverridableGroup3, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup3;
        }
    }
}
