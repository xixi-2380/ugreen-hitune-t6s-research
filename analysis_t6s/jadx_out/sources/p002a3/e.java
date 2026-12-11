package p002a3;

import com.facebook.imagepipeline.request.b;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface e {
    void onProducerEvent(String str, String str2, String str3);

    void onProducerFinishWithCancellation(String str, String str2, Map map);

    void onProducerFinishWithFailure(String str, String str2, Throwable th, Map map);

    void onProducerFinishWithSuccess(String str, String str2, Map map);

    void onProducerStart(String str, String str2);

    void onRequestCancellation(String str);

    void onRequestFailure(b bVar, String str, Throwable th, boolean z10);

    void onRequestStart(b bVar, Object obj, String str, boolean z10);

    void onRequestSuccess(b bVar, String str, boolean z10);

    void onUltimateProducerReached(String str, String str2, boolean z10);

    boolean requiresExtraMap(String str);
}
