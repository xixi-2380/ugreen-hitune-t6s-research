package Ra;

import io.mimi.sdk.core.model.config.TestParadigm;
import io.mimi.sdk.core.model.tests.MimiTestResult;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A7.d f4584a;

    static {
        List list = Collections.EMPTY_LIST;
        String strV = p195p6.a.v(TestParadigm.MT);
        if (strV == null) {
            throw new NullPointerException("label == null");
        }
        if (list.contains(strV)) {
            throw new IllegalArgumentException("Labels must be unique.");
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(strV);
        ArrayList arrayList2 = new ArrayList(list);
        arrayList2.add(MimiTestResults.MimiMTTestResult.class);
        A7.d dVarB = new A7.d(MimiTestResult.class, arrayList, arrayList2, false).b(MimiTestResults.MimiPTTTestResult.class, p195p6.a.v(TestParadigm.PTT));
        f4584a = new A7.d(dVarB.f131a, dVarB.f132b, dVarB.c, true);
    }
}
