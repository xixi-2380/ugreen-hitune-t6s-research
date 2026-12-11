package io.mimi.sdk.testflow.hte;

import androidx.fragment.app.M;
import io.mimi.hte.EarSideType;
import io.mimi.hte.TestScriptType;
import io.mimi.hte.TestStatusType;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface c {
    Object a(ContinuationImpl continuationImpl);

    TestStatusType b();

    double c();

    void d(Function1 function1);

    JSONObject e();

    Object f();

    void g(io.mimi.hte.e eVar);

    String getVersion();

    void h(boolean z10);

    float i();

    void j(M m2, TestScriptType testScriptType, EarSideType earSideType);

    void reset();

    void shutdown();
}
