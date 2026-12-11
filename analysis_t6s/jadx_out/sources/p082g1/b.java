package p082g1;

import Ba.c;
import android.content.Context;
import com.startburst.sdk.api.IVoiceChatCallback;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static b j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f30456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IVoiceChatCallback f30457b;
    public Me.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30458d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f30460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ba.b f30461g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30459e = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30462h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f30463i = new HashMap();

    public static b a() {
        if (j == null) {
            synchronized (b.class) {
                try {
                    if (j == null) {
                        j = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }
}
