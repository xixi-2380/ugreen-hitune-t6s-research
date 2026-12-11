package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements V0.b {
    @Override // V0.b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // V0.b
    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new N7.h(this, context.getApplicationContext()));
        return new p206q2.a(11);
    }
}
