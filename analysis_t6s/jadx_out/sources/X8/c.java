package X8;

import D1.e;
import androidx.appcompat.widget.d1;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.collections.p;
import kotlin.d;
import kotlin.jvm.internal.h;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements W8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p095h3.c f5754b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f5755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f5757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5760i;
    public volatile boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f5761l;

    public c(e listener, p095h3.c taskManager) {
        h.g(listener, "listener");
        h.g(taskManager, "taskManager");
        this.f5753a = listener;
        this.f5754b = taskManager;
        this.f5755d = new byte[0];
        this.f5757f = new byte[0];
        this.f5759h = -1;
        this.k = 250;
        this.f5761l = d.b(new S8.a(this, 2));
    }

    public final b a() {
        return (b) this.f5761l.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c7 A[LOOP:0: B:17:0x0091->B:66:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x015d A[SYNTHETIC] */
    public final void b() {
        int iMin;
        byte[] bArr;
        int length;
        int iMin2;
        int i3;
        int i10;
        int i11;
        byte[] bArr2;
        byte[] bArr3;
        int i12;
        int i13;
        a().sendEmptyMessageDelayed(102, 3000L);
        boolean z10 = l.f27667a;
        Log.i("T6MagicOtaManager", "sendBlock: ");
        this.j = true;
        int i14 = this.f5759h;
        if (i14 == -1) {
            iMin = this.f5757f.length - this.f5758g;
        } else {
            iMin = (int) Math.min(this.f5757f.length - this.f5758g, i14);
            this.f5760i = this.f5758g;
        }
        int i15 = this.f5758g;
        int length2 = this.f5759h;
        if (length2 == -1) {
            length2 = this.f5757f.length;
        }
        int iMin3 = (int) Math.min(length2, this.k - 8);
        int i16 = this.f5758g;
        int i17 = i16 + iMin3;
        byte[] bArr4 = this.f5757f;
        if (i17 > bArr4.length) {
            iMin3 = bArr4.length - i16;
        }
        if (iMin3 > 0) {
            bArr = new byte[iMin3];
            System.arraycopy(bArr4, i16, bArr, 0, iMin3);
            this.f5758g += iMin3;
        } else {
            bArr = new byte[0];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(bArr.length + 8).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(i15);
        byteBufferOrder.putInt(iMin);
        byteBufferOrder.put(bArr);
        byte[] bArrArray = byteBufferOrder.array();
        h.f(bArrArray, "array(...)");
        d(p.H0(new byte[]{2, -95, 1, 0, -6}, bArrArray));
        this.j = false;
        while (true) {
            byte[] bArr5 = this.f5757f;
            int length3 = bArr5.length;
            if (length3 <= 0) {
                break;
            }
            if (this.f5759h != -1) {
                int iP = p000a.a.p(this.f5760i, 0, length3);
                int i18 = this.f5759h;
                if (i18 < 0) {
                    i18 = 0;
                }
                long j = ((long) iP) + ((long) i18);
                long j2 = length3;
                if (j > j2) {
                    j = j2;
                }
                int i19 = (int) j;
                int i20 = this.f5758g;
                if (i20 >= iP) {
                    if (i20 < i19) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    boolean z11 = l.f27667a;
                    Log.w("T6MagicOtaManager", d1.l(i20, iP, "isBlockSentFinish: fileOffset(", ") < blockOffset(", "), state may be inconsistent"));
                }
                if (this.j) {
                    if (this.j) {
                        boolean z12 = l.f27667a;
                        int i21 = this.f5758g;
                        int i22 = this.f5760i;
                        int i23 = this.f5759h;
                        int length4 = this.f5757f.length;
                        StringBuilder sbL = androidx.media3.common.d.l(i21, i22, "sendOtaData: paused, skip. fileOffset=", " blockOffset=", " blockSize=");
                        sbL.append(i23);
                        sbL.append(" total=");
                        sbL.append(length4);
                        Log.d("T6MagicOtaManager", sbL.toString());
                    } else {
                        length = this.f5759h;
                        if (length == -1) {
                            length = this.f5757f.length;
                        }
                        iMin2 = (int) Math.min(length, this.k);
                        i3 = this.f5759h;
                        if (i3 != -1) {
                            i13 = this.f5758g - this.f5760i;
                            if (i13 + iMin2 > i3) {
                                iMin2 = i3 - i13;
                            }
                        }
                        i10 = this.f5758g;
                        i11 = i10 + iMin2;
                        bArr2 = this.f5757f;
                        if (i11 > bArr2.length) {
                            iMin2 = bArr2.length - i10;
                        }
                        bArr3 = new byte[iMin2];
                        System.arraycopy(bArr2, i10, bArr3, 0, iMin2);
                        i12 = this.f5758g + iMin2;
                        this.f5758g = i12;
                        if (iMin2 == 0) {
                            boolean z13 = l.f27667a;
                            int i24 = this.f5760i;
                            int i25 = this.f5759h;
                            int length5 = this.f5757f.length;
                            StringBuilder sbL2 = androidx.media3.common.d.l(i12, i24, "sendOtaData: empty payload, skip. fileOffset=", " blockOffset=", " blockSize=");
                            sbL2.append(i25);
                            sbL2.append(" total=");
                            sbL2.append(length5);
                            Log.w("T6MagicOtaManager", sbL2.toString());
                        } else {
                            d(p.H0(new byte[]{2, -94, 1, 0, -6}, bArr3));
                        }
                    }
                    int i26 = this.f5758g;
                    int i27 = this.f5760i;
                    int i28 = this.f5759h;
                    int length6 = this.f5757f.length;
                    StringBuilder sbL3 = androidx.media3.common.d.l(i26, i27, "doSendData: sendOtaData returned false, break to avoid spin. fileOffset=", " blockOffset=", " blockSize=");
                    sbL3.append(i28);
                    sbL3.append(" total=");
                    sbL3.append(length6);
                    Log.w("T6MagicOtaManager", sbL3.toString());
                    break;
                }
                boolean z14 = l.f27667a;
                int i29 = this.f5758g;
                int i30 = this.f5760i;
                int i31 = this.f5759h;
                int length7 = this.f5757f.length;
                StringBuilder sbL4 = androidx.media3.common.d.l(i29, i30, "doSendData: paused, break. fileOffset=", " blockOffset=", " blockSize=");
                sbL4.append(i31);
                sbL4.append(" total=");
                sbL4.append(length7);
                Log.d("T6MagicOtaManager", sbL4.toString());
                break;
            }
            int length8 = bArr5.length;
            if (length8 <= 0 || this.f5758g >= length8) {
                break;
            }
            if (this.j) {
                if (this.j) {
                    boolean z15 = l.f27667a;
                    int i210 = this.f5758g;
                    int i211 = this.f5760i;
                    int i212 = this.f5759h;
                    int length9 = this.f5757f.length;
                    StringBuilder sbL5 = androidx.media3.common.d.l(i210, i211, "sendOtaData: paused, skip. fileOffset=", " blockOffset=", " blockSize=");
                    sbL5.append(i212);
                    sbL5.append(" total=");
                    sbL5.append(length9);
                    Log.d("T6MagicOtaManager", sbL5.toString());
                } else {
                    length = this.f5759h;
                    if (length == -1) {
                        length = this.f5757f.length;
                    }
                    iMin2 = (int) Math.min(length, this.k);
                    i3 = this.f5759h;
                    if (i3 != -1) {
                        i13 = this.f5758g - this.f5760i;
                        if (i13 + iMin2 > i3) {
                            iMin2 = i3 - i13;
                        }
                    }
                    i10 = this.f5758g;
                    i11 = i10 + iMin2;
                    bArr2 = this.f5757f;
                    if (i11 > bArr2.length) {
                        iMin2 = bArr2.length - i10;
                    }
                    bArr3 = new byte[iMin2];
                    System.arraycopy(bArr2, i10, bArr3, 0, iMin2);
                    i12 = this.f5758g + iMin2;
                    this.f5758g = i12;
                    if (iMin2 == 0) {
                        boolean z16 = l.f27667a;
                        int i213 = this.f5760i;
                        int i214 = this.f5759h;
                        int length10 = this.f5757f.length;
                        StringBuilder sbL6 = androidx.media3.common.d.l(i12, i213, "sendOtaData: empty payload, skip. fileOffset=", " blockOffset=", " blockSize=");
                        sbL6.append(i214);
                        sbL6.append(" total=");
                        sbL6.append(length10);
                        Log.w("T6MagicOtaManager", sbL6.toString());
                    } else {
                        d(p.H0(new byte[]{2, -94, 1, 0, -6}, bArr3));
                    }
                }
                int i215 = this.f5758g;
                int i216 = this.f5760i;
                int i217 = this.f5759h;
                int length11 = this.f5757f.length;
                StringBuilder sbL7 = androidx.media3.common.d.l(i215, i216, "doSendData: sendOtaData returned false, break to avoid spin. fileOffset=", " blockOffset=", " blockSize=");
                sbL7.append(i217);
                sbL7.append(" total=");
                sbL7.append(length11);
                Log.w("T6MagicOtaManager", sbL7.toString());
                break;
            }
            boolean z17 = l.f27667a;
            int i218 = this.f5758g;
            int i32 = this.f5760i;
            int i33 = this.f5759h;
            int length12 = this.f5757f.length;
            StringBuilder sbL8 = androidx.media3.common.d.l(i218, i32, "doSendData: paused, break. fileOffset=", " blockOffset=", " blockSize=");
            sbL8.append(i33);
            sbL8.append(" total=");
            sbL8.append(length12);
            Log.d("T6MagicOtaManager", sbL8.toString());
            break;
        }
        byte[] bArr6 = this.f5757f;
        int length13 = bArr6.length != 0 ? (this.f5758g * 100) / bArr6.length : 0;
        boolean z18 = l.f27667a;
        Log.d("T6MagicOtaManager", "ota updateProgress " + length13);
        this.f5754b.k(new E5.h(this, length13, 2));
    }

    public final synchronized void d(byte[] bArr) {
        try {
            int length = bArr.length;
            bArr[0] = (byte) (this.c % 16);
            int length2 = p.m0(5, length, bArr).length;
            bArr[4] = (byte) length2;
            boolean z10 = l.f27667a;
            Log.i("sendOtaPacket", "seq= " + ((int) bArr[0]) + ",len=" + length2);
            if (bArr.length == 13 && bArr[bArr.length - 1] == 0) {
                this.f5753a.S(-1);
            } else {
                V8.b bVar = (V8.b) this.f5753a.c;
                if (bVar != null) {
                    bVar.g(bArr);
                }
            }
            Thread.sleep(50L);
            this.c++;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // W8.a
    public final void e(byte[] bArr) {
        boolean z10 = l.f27667a;
        byte b10 = bArr[0];
        Log.d("parseOtaResponse", "seq:" + ((int) b10) + ",len:" + bArr.length);
        byte b11 = bArr[0];
        byte b12 = bArr[1];
        byte[] bArrM0 = p.m0(5, bArr.length, bArr);
        if (b12 == 39) {
            a().removeMessages(100);
            this.k = (bArrM0[2] & 255) - 5;
            byte[] bArr2 = this.f5755d;
            int i3 = this.f5756e;
            a().sendEmptyMessageDelayed(101, 3000L);
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.putInt(-1);
            byteBufferOrder.put(bArr2);
            byteBufferOrder.putInt(i3);
            byte[] bArrArray = byteBufferOrder.array();
            h.f(bArrArray, "array(...)");
            d(p.H0(new byte[]{2, -96, 1, 0, 12}, bArrArray));
            return;
        }
        if (b12 == -96) {
            a().removeMessages(101);
            Y8.a aVar = new Y8.a(bArrM0);
            Log.i("T6MagicOtaManager", "parseOtaInfo: " + aVar);
            this.f5758g = aVar.f6364b;
            this.f5759h = aVar.c;
            b();
            return;
        }
        if (b12 == -93) {
            Log.i("T6MagicOtaManager", "parseA3: " + J.c.e0(bArrM0, true));
            a().removeMessages(102);
            byte b13 = bArrM0[0];
            if (b13 == 0) {
                b();
                return;
            }
            p095h3.c cVar = this.f5754b;
            if (b13 == -1) {
                cVar.k(new a(this, 1));
            } else {
                cVar.k(new a(this, 2));
            }
        }
    }

    public final void f(byte[] bArr) {
        byte[] bArrDigest;
        this.f5757f = bArr;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            messageDigest.update(bArr);
            bArrDigest = messageDigest.digest();
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            bArrDigest = null;
        }
        if (bArrDigest != null) {
            byteBufferAllocate.put(bArrDigest, 0, 4);
        } else {
            byteBufferAllocate.putInt(-1);
        }
        byte[] bArrArray = byteBufferAllocate.array();
        h.f(bArrArray, "array(...)");
        this.f5755d = bArrArray;
        this.f5756e = bArr.length;
    }

    @Override // W8.a
    public final void g(W8.b bVar) {
        a().sendEmptyMessageDelayed(100, 3000L);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(new byte[0], 0, 0);
        byteArrayOutputStream.write(-1);
        byteArrayOutputStream.write(0);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        h.f(byteArray, "toByteArray(...)");
        d(p.H0(new byte[]{0, 39, 1, 0, 2}, byteArray));
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(bVar.f5571a));
            int iAvailable = fileInputStream.available();
            byte[] bArr = new byte[iAvailable];
            fileInputStream.read(bArr);
            fileInputStream.close();
            f(bArr);
            if (iAvailable >= 60) {
                J.c.e0(new byte[]{bArr[59], bArr[58], bArr[57], bArr[56]}, true);
                boolean z10 = l.f27667a;
                Log.i("T6MagicOtaManager", "readOtaFile: ");
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // W8.a
    public final void c() {
    }
}
