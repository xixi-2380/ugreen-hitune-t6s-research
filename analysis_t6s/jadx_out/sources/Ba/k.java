package Ba;

import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f398a = AiAgentSdk.getInstance().getSdkPath() + "alibtsdk/download/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static j f399b;

    public static String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                String string = byteArrayOutputStream.toString();
                inputStream.close();
                byteArrayOutputStream.close();
                return string;
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }
}
