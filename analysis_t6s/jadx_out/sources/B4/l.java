package B4;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface l extends i {
    void b(D d10);

    void close();

    default Map e() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();

    long h(m mVar);
}
