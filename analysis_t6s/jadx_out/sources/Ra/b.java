package Ra;

import io.mimi.sdk.core.model.tests.response.MimiMtTestResultResponse;
import io.mimi.sdk.core.model.tests.response.MimiPttTestResultResponse;
import io.mimi.sdk.core.model.tests.response.MimiTestResultResponse;
import io.mimi.sdk.core.model.tests.response.MimiTestResultResponseType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A7.d f4585a;

    static {
        List list = Collections.EMPTY_LIST;
        String strV = p195p6.a.v(MimiTestResultResponseType.MT);
        if (strV == null) {
            throw new NullPointerException("label == null");
        }
        if (list.contains(strV)) {
            throw new IllegalArgumentException("Labels must be unique.");
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(strV);
        ArrayList arrayList2 = new ArrayList(list);
        arrayList2.add(MimiMtTestResultResponse.class);
        A7.d dVarB = new A7.d(MimiTestResultResponse.class, arrayList, arrayList2, false).b(MimiPttTestResultResponse.class, p195p6.a.v(MimiTestResultResponseType.PTT));
        f4585a = new A7.d(dVarB.f131a, dVarB.f132b, dVarB.c, true);
    }
}
