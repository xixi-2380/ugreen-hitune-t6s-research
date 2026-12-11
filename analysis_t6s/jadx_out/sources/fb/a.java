package fb;

import Sa.e;
import com.swmansion.rnscreens.Y;
import com.ugreen.unisdk.h6magic.utlis.g;
import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.internal.usecase.F;
import io.mimi.sdk.core.internal.usecase.G;
import io.mimi.sdk.core.internal.usecase.s;
import io.mimi.sdk.core.internal.usecase.v;
import io.mimi.sdk.core.internal.usecase.w;
import kotlin.jvm.internal.h;
import p095h3.c;
import p103hb.d;
import p103hb.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f30391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f30392b;
    public final v c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f30393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f30394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f30395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.mimi.sdk.common.observable.c f30396g;

    public a(TestsApiClient testsApiClient, b testsRepository, w loadLatestTestResultsUseCase, p082g1.c cVar) {
        h.g(testsApiClient, "testsApiClient");
        h.g(testsRepository, "testsRepository");
        h.g(loadLatestTestResultsUseCase, "loadLatestTestResultsUseCase");
        G g3 = new G(testsApiClient, testsRepository, new j(), new d(new j()));
        new s(testsApiClient, testsRepository, new d(new j()));
        v vVar = new v(testsApiClient, cVar);
        Y y6 = new Y(testsRepository);
        g gVar = new g(testsRepository);
        c cVar2 = new c(testsApiClient);
        new F(testsApiClient, testsRepository, new d(new j()));
        this.f30391a = loadLatestTestResultsUseCase;
        this.f30392b = g3;
        this.c = vVar;
        this.f30393d = y6;
        this.f30394e = gVar;
        this.f30395f = cVar2;
        this.f30396g = testsRepository.f30398b;
    }
}
