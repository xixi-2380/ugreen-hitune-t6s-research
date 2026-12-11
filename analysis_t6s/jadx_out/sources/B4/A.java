package B4;

import C4.F;
import C4.G;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f202d = new w(2, -9223372036854775807L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f203e = new w(3, -9223372036854775807L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f205b;
    public IOException c;

    public A() {
        String strConcat = "ProgressiveMediaPeriod".length() != 0 ? "ExoPlayer:Loader:".concat("ProgressiveMediaPeriod") : new String("ExoPlayer:Loader:");
        int i3 = G.f575a;
        this.f204a = Executors.newSingleThreadExecutor(new F(strConcat, 0));
    }
}
