package Ee;

import com.startburst.sdk.req.VcSpeeker;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return !((VcSpeeker) obj).getType().equals("clone");
    }
}
