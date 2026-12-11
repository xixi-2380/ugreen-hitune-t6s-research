package B4;

import C4.AbstractC0166a;
import android.net.Uri;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f248b;
    public final byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f252g;

    public m(Uri uri, int i3, byte[] bArr, Map map, long j, long j2, int i10) {
        AbstractC0166a.e(j >= 0);
        AbstractC0166a.e(j >= 0);
        AbstractC0166a.e(j2 > 0 || j2 == -1);
        this.f247a = uri;
        this.f248b = i3;
        this.c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f249d = Collections.unmodifiableMap(new HashMap(map));
        this.f250e = j;
        this.f251f = j2;
        this.f252g = i10;
    }

    public final String toString() {
        String str;
        int i3 = this.f248b;
        if (i3 == 1) {
            str = "GET";
        } else if (i3 == 2) {
            str = "POST";
        } else {
            if (i3 != 3) {
                throw new IllegalStateException();
            }
            str = OkHttpUtils.METHOD.HEAD;
        }
        String strValueOf = String.valueOf(this.f247a);
        StringBuilder sb2 = new StringBuilder(TmpConstant.GROUP_ROLE_UNKNOWN.length() + strValueOf.length() + str.length() + 70);
        sb2.append("DataSpec[");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(strValueOf);
        d1.C(sb2, ", ", this.f250e, ", ");
        sb2.append(this.f251f);
        sb2.append(", null, ");
        sb2.append(this.f252g);
        sb2.append("]");
        return sb2.toString();
    }
}
