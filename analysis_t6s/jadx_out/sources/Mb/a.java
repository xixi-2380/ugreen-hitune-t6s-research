package Mb;

import Nb.x;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f3473a;

    static {
        Looper mainLooper = Looper.getMainLooper();
        x xVar = b.f3474a;
        f3473a = new e(new Handler(mainLooper));
    }
}
