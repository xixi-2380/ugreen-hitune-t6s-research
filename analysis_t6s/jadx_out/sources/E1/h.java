package E1;

import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import com.airbnb.lottie.w;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MergePaths$MergePathsMode f1197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1198b;

    public h(String str, MergePaths$MergePathsMode mergePaths$MergePathsMode, boolean z10) {
        this.f1197a = mergePaths$MergePathsMode;
        this.f1198b = z10;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        if (((HashSet) wVar.f14703o.f234b).contains(LottieFeatureFlag.MergePathsApi19)) {
            return new p287y1.m(this);
        }
        I1.d.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f1197a + '}';
    }
}
