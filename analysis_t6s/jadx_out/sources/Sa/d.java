package Sa;

import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.internal.usecase.v;
import io.mimi.sdk.core.model.headphones.Headphone;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static Object a(e eVar, Continuation continuation) {
        Headphone.ConnectionType connectionType = Headphone.ConnectionType.ALL;
        v vVar = ((fb.a) eVar).c;
        TestsApiClient testsApiClient = vVar.f31614a;
        String type = connectionType.getType();
        p082g1.c cVar = vVar.f31615b;
        return testsApiClient.loadHeadphones(type, (String) cVar.f30464a, (String) cVar.f30465b, (String) cVar.c, continuation);
    }
}
