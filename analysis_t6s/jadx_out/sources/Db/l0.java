package Db;

import io.mimi.hte.EarSideType;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l0 {
    public static final LinkedHashMap a(LinkedHashMap linkedHashMap, EarSideType earSideType) {
        kotlin.jvm.internal.h.g(earSideType, "earSideType");
        return kotlin.collections.E.Q(linkedHashMap, kotlin.collections.E.N(new Pair("ear", earSideType)));
    }

    public static LinkedHashMap b(LinkedHashMap linkedHashMap) {
        return kotlin.collections.E.Q(linkedHashMap, kotlin.collections.E.N(new Pair("frequency", 4000)));
    }

    public static final LinkedHashMap c(LinkedHashMap linkedHashMap, Reason reason) {
        return kotlin.collections.E.Q(linkedHashMap, kotlin.collections.E.N(new Pair("interruption", reason.getPropertyName())));
    }

    public static final LinkedHashMap d(Map map, int i3) {
        return kotlin.collections.E.Q(map, kotlin.collections.E.N(new Pair("test_runs", Integer.valueOf(i3))));
    }

    public static final LinkedHashMap e(Map map, TestType testType) {
        kotlin.jvm.internal.h.g(testType, "testType");
        return kotlin.collections.E.Q(map, kotlin.collections.E.N(new Pair("test_type", testType.name())));
    }
}
