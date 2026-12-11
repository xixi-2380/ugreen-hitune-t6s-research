package org.apache.commons.lang3.time;

import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import java.io.IOException;
import java.util.Calendar;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f36492b = new v(true);
    public static final v c = new v(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36493a;

    public v(boolean z10) {
        this.f36493a = z10;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        return 5;
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        int i3 = calendar.get(16) + calendar.get(15);
        if (i3 < 0) {
            appendable.append(Soundex.SILENT_MARKER);
            i3 = -i3;
        } else {
            appendable.append('+');
        }
        int i10 = i3 / 3600000;
        FastDatePrinter.appendDigits(appendable, i10);
        if (this.f36493a) {
            appendable.append(':');
        }
        FastDatePrinter.appendDigits(appendable, (i3 / AlcsConstUtils.HEARTBEAT_DEFAULT_TIME) - (i10 * 60));
    }
}
