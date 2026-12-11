package p275x0;

import N1.e;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38356a;

    public g(TextView textView) {
        this.f38356a = new f(textView);
    }

    @Override // N1.e
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f38356a)) {
            ((ByteBuffer) this.f38356a).position(0);
            messageDigest.update(((ByteBuffer) this.f38356a).putInt(num.intValue()).array());
        }
    }

    public g() {
        this.f38356a = ByteBuffer.allocate(4);
    }
}
