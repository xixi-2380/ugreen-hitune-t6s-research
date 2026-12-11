package p192p2;

import Nb.o;
import Nb.r;
import Nb.s;
import Ob.g;
import Ob.i;
import Z1.m;
import android.bluetooth.BluetoothGattDescriptor;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.core.view.F;
import bleshadow.dagger.internal.b;
import com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.common.base.p;
import com.ugreen.common.base.f;
import com.ugreen.iot.adapter.V;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.logging.Level;
import kotlin.jvm.internal.h;
import p022b9.j;
import p169n2.a;
import p276x2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ISend2BtCallback, d, m, b, F, androidx.profileinstaller.c, p, f, s, i, g, org.bouncycastle.jcajce.provider.asymmetric.x509.b, we.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static c f36969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f36970b;
    public static c c;

    public static void b(Bitmap bitmap, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.RGB_565, true);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCopy.getHeight() * bitmapCopy.getWidth() * 2);
        bitmapCopy.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArrH = p078fc.b.h(width, 2);
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b10 : bArrH) {
            stringBuffer.append(p078fc.b.p(b10));
        }
        a.b("getBinHeader", "wSb--" + ((Object) stringBuffer));
        StringBuffer stringBufferReverse = new StringBuffer(stringBuffer.substring(5, stringBuffer.length())).reverse();
        a.b("getBinHeader", "wStr--" + ((Object) stringBufferReverse));
        byte[] bArrH2 = p078fc.b.h(height, 2);
        StringBuffer stringBuffer2 = new StringBuffer();
        for (byte b11 : bArrH2) {
            stringBuffer2.append(p078fc.b.p(b11));
        }
        a.b("getBinHeader", "hSb--" + ((Object) stringBuffer2));
        StringBuffer stringBufferReverse2 = new StringBuffer(stringBuffer2.substring(5, stringBuffer2.length())).reverse();
        a.b("getBinHeader", "hStr--" + ((Object) stringBufferReverse2));
        StringBuffer stringBuffer3 = new StringBuffer("00");
        stringBuffer3.append(stringBufferReverse);
        stringBuffer3.append(stringBufferReverse2);
        a.b("getBinHeader", "head2--" + ((Object) stringBuffer3));
        byte[] bArr = {4, p078fc.b.d(new StringBuffer(stringBuffer3.substring(0, 8)).reverse().toString()), p078fc.b.d(new StringBuffer(stringBuffer3.substring(8, 16)).reverse().toString()), p078fc.b.d(new StringBuffer(stringBuffer3.substring(16, 24)).reverse().toString())};
        a.b("getBinHeader", "head--" + p078fc.b.f(bArr));
        byte[] bArrI = p078fc.b.i(bArr, bArrArray);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    fileOutputStream.write(bArrI);
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream2 = fileOutputStream;
                    e.printStackTrace();
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th) {
                    th = th;
                    try {
                        fileOutputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
            }
            try {
                fileOutputStream.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
        }
    }

    public static final int e(com.facebook.imagepipeline.request.b bVar) {
        String path = bVar.getSourceUri().getPath();
        if (path == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String strSubstring = path.substring(1);
        h.f(strSubstring, "substring(...)");
        return Integer.parseInt(strSubstring);
    }

    public static G1.a f(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new G1.a(httpURLConnection);
    }

    public static c g() {
        if (c == null) {
            c = new c();
        }
        return c;
    }

    public static com.facebook.imagepipeline.nativecode.b k(String str) {
        return !androidx.core.util.c.f12684a.matcher(str).matches() ? La.a.f3225b : La.b.f3226b;
    }

    public static int m(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // com.ugreen.common.base.f
    public boolean a(Object oldItem, Object newItem) {
        h.g(oldItem, "oldItem");
        h.g(newItem, "newItem");
        if ((oldItem instanceof j) && (newItem instanceof j)) {
            return h.b(((j) oldItem).f13916a, ((j) newItem).f13916a);
        }
        if ((oldItem instanceof V) && (newItem instanceof V)) {
            return true;
        }
        return oldItem.equals(newItem);
    }

    @Override // Ob.g
    public void accept(Object obj) {
        com.ugreen.unisdk.h6magic.custom.ota.a.V((Throwable) obj);
    }

    @Override // com.google.common.base.p
    public Object apply(Object obj) {
        return Collections.unmodifiableMap((Map) obj);
    }

    @Override // com.ugreen.common.base.f
    public boolean c(Object oldItem, Object newItem) {
        h.g(oldItem, "oldItem");
        h.g(newItem, "newItem");
        return oldItem.equals(newItem);
    }

    @Override // p123j1.a
    public Object get() {
        byte[] bArr = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
        p289y3.a.n(bArr);
        return bArr;
    }

    @Override // we.g
    public void i(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int iM = m(level);
            StringBuilder sbR = D0.c.r(str, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sbR.append(Log.getStackTraceString(th));
            Log.println(iM, "EventBus", sbR.toString());
        }
    }

    @Override // we.g
    public void j(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(m(level), "EventBus", str);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendFailed(String str, int i3) {
        a.b("StbAgentImpl", "发送飞鸟盾失败.  msg ==> " + str + " errorCode ==> " + i3);
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ISend2BtCallback
    public void onSendSuccess() {
        a.b("StbAgentImpl", "发送飞鸟盾成功.");
    }

    @Override // p276x2.d
    public void release(Object obj) {
        ((Bitmap) obj).recycle();
    }

    @Override // Ob.i
    public boolean test(Object obj) {
        return ((Boolean) obj).booleanValue();
    }

    @Override // androidx.profileinstaller.c
    public void d() {
    }

    @Override // Nb.s
    public r l(o oVar) {
        return oVar;
    }

    @Override // androidx.profileinstaller.c
    public void h(int i3, Object obj) {
    }

    @Override // androidx.core.view.F
    public void onScrollLimit(int i3, int i10, int i11, boolean z10) {
    }

    @Override // androidx.core.view.F
    public void onScrollProgress(int i3, int i10, int i11, int i12) {
    }
}
