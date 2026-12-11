package p118ib;

import io.mimi.sdk.processing.d;
import io.mimi.sdk.processing.internal.b;
import io.mimi.sdk.processing.internal.suspension.c;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f31140b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f31141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f31142e;

    public a(c cVar, d dVar, b applicators, jb.b bVar, String str) {
        h.g(applicators, "applicators");
        c cVar2 = new c(cVar.f31143a, applicators.isEnabled(), applicators.a(), bVar != null ? ((io.mimi.sdk.core.internal.processing.basic.features.a) bVar).f31448a : null, "isEnabledProcessingParameter|".concat(str));
        this.f31139a = cVar2;
        this.f31140b = cVar2;
        this.c = new b(Double.valueOf(cVar.f31144b), applicators.getIntensity(), applicators.a(), bVar != null ? ((io.mimi.sdk.core.internal.processing.basic.features.a) bVar).f31449b : null, null, "intensityProcessingParameter|".concat(str));
        this.f31141d = new b(cVar.c, applicators.getPreset(), applicators.a(), bVar != null ? ((io.mimi.sdk.core.internal.processing.basic.features.a) bVar).c : null, dVar, "presetProcessingParameter|".concat(str));
        this.f31142e = dVar;
    }
}
