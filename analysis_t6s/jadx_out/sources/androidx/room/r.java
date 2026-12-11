package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends RemoteCallbackList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f13632a;

    public r(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f13632a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object cookie) {
        m callback = (m) iInterface;
        kotlin.jvm.internal.h.g(callback, "callback");
        kotlin.jvm.internal.h.g(cookie, "cookie");
        this.f13632a.f13596b.remove((Integer) cookie);
    }
}
