package io.mimi.sdk.core.internal.analytics;

import T5.n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LT5/n;", "Lio/mimi/sdk/core/internal/analytics/e;", "it", "Lkotlin/m;", "invoke", "(LT5/n;Lio/mimi/sdk/core/internal/analytics/e;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnalyticsServiceImpl$flushEvents$1 extends Lambda implements Function2 {
    public static final AnalyticsServiceImpl$flushEvents$1 INSTANCE = new AnalyticsServiceImpl$flushEvents$1();

    public AnalyticsServiceImpl$flushEvents$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((n) obj, (e) obj2);
        return m.f33901a;
    }

    public final void invoke(n analytics, e it) {
        kotlin.jvm.internal.h.g(analytics, "$this$analytics");
        kotlin.jvm.internal.h.g(it, "it");
        analytics.c();
    }
}
