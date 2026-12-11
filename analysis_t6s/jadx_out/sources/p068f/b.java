package p068f;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public abstract Intent createIntent(Context context, Object obj);

    public a getSynchronousResult(Context context, Object obj) {
        h.g(context, "context");
        return null;
    }

    public abstract Object parseResult(int i3, Intent intent);
}
