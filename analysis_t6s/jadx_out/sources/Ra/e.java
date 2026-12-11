package Ra;

import com.squareup.moshi.k;
import com.squareup.moshi.p;
import com.squareup.moshi.r;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import okio.BufferedSink;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends k {
    @Override // com.squareup.moshi.k
    public final void f(r writer, Object obj) throws IOException {
        h.g(writer, "writer");
        BigDecimal scale = new BigDecimal(String.valueOf((Number) obj)).setScale(3, RoundingMode.HALF_DOWN);
        B7.a aVar = f.f4590a;
        String plainString = scale.toPlainString();
        h.f(plainString, "scaledDecimalValue.toPlainString()");
        List listZ0 = q.Z0(plainString, 2, new char[]{'.'});
        if (listZ0.size() != 1) {
            String strM1 = q.m1((String) listZ0.get(1), '0');
            if (strM1.length() == 0) {
                plainString = (String) listZ0.get(0);
            } else {
                plainString = ((String) listZ0.get(0)) + '.' + strM1;
            }
        }
        com.squareup.moshi.q qVar = (com.squareup.moshi.q) writer;
        if (qVar.f26013g) {
            throw new IllegalStateException("BufferedSink cannot be used as a map key in JSON at path " + qVar.getPath());
        }
        qVar.J();
        qVar.w();
        int[] iArr = qVar.f26009b;
        int i3 = qVar.f26008a;
        qVar.f26008a = i3 + 1;
        iArr[i3] = 9;
        BufferedSink bufferedSinkBuffer = Okio.buffer(new p(qVar));
        bufferedSinkBuffer.writeUtf8(plainString);
        bufferedSinkBuffer.close();
    }
}
