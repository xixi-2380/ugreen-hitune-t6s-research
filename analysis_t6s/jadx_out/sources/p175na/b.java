package p175na;

import D1.e;
import W8.a;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.d;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.bbpro.params.StatusIndex;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.p;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import p095h3.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f36125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f36126b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f36129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f36131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f36132i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f36133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f36135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f36136o;

    public b(e otaCallBack, c taskManager) {
        h.g(otaCallBack, "otaCallBack");
        h.g(taskManager, "taskManager");
        this.f36125a = otaCallBack;
        this.f36126b = taskManager;
        this.f36135n = new Handler(Looper.getMainLooper());
        this.f36136o = new a(this, 0);
    }

    public static int a(byte[] bArr) {
        int i3 = 65535;
        for (byte b10 : bArr) {
            int i10 = ((i3 << 8) | (i3 >>> 8)) ^ (b10 & 255);
            int i11 = i10 ^ ((i10 & 255) >>> 4);
            int i12 = i11 ^ (i11 << 12);
            i3 = (i12 ^ ((i12 & 255) << 5)) & 65535;
        }
        return i3;
    }

    public static void d(int i3, int i10, byte[] bArr) {
        bArr[i3] = (byte) ((i10 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i10 & 255);
    }

    public static long l(int i3, byte[] bArr) {
        return (((long) bArr[i3 + 3]) & 255) | ((((long) bArr[i3]) & 255) << 24) | ((((long) bArr[i3 + 1]) & 255) << 16) | ((((long) bArr[i3 + 2]) & 255) << 8);
    }

    public final void b(boolean z10) {
        this.c = false;
        this.f36127d = false;
        this.f36135n.removeCallbacks(this.f36136o);
        this.f36129f = null;
        this.f36131h = null;
        this.f36132i = 0;
        this.j = 0;
        this.k = 0;
        this.f36126b.k(new N3.h(this, z10, 11));
        if (z10) {
            boolean z11 = l.f27667a;
            Log.i("UGStandardOtaManager", "[Standard OTA] 完成");
        } else {
            boolean z12 = l.f27667a;
            Log.e("UGStandardOtaManager", "[Standard OTA] 失败");
        }
    }

    @Override // W8.a
    public final void c() {
        if (this.f36128e) {
            return;
        }
        boolean z10 = l.f27667a;
        Log.i("UGStandardOtaManager", "[Standard OTA] 取消");
        i();
        b(false);
    }

    @Override // W8.a
    public final void e(byte[] bArr) {
        if (this.c) {
            k();
            if (bArr.length < 8) {
                boolean z10 = l.f27667a;
                Log.w("UGStandardOtaManager", "[Standard OTA] 收到数据长度不足: " + bArr.length + " bytes");
                return;
            }
            byte b10 = bArr[0];
            if (b10 != -86) {
                boolean z11 = l.f27667a;
                Log.w("UGStandardOtaManager", "[Standard OTA] SOF 验证失败: 0x".concat(String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1))));
                return;
            }
            byte b11 = bArr[2];
            byte b12 = bArr[3];
            int i3 = ((bArr[4] & 255) << 8) | (bArr[5] & 255);
            int i10 = i3 + 6;
            int i11 = i3 + 8;
            if (bArr.length < i11) {
                boolean z12 = l.f27667a;
                Log.w("UGStandardOtaManager", "[Standard OTA] 数据长度不匹配: 期望 " + i11 + ", 实际 " + bArr.length);
                return;
            }
            byte[] bArrM0 = p.m0(6, i10, bArr);
            int i12 = (bArr[i3 + 7] & 255) | ((bArr[i10] & 255) << 8);
            int iA = a(bArrM0);
            if (i12 != iA) {
                boolean z13 = l.f27667a;
                Log.e("UGStandardOtaManager", "[Standard OTA] CRC 验证失败: 收到 0x" + String.format("%04X", Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1)) + ", 计算 0x" + String.format("%04X", Arrays.copyOf(new Object[]{Integer.valueOf(iA)}, 1)));
                i();
                b(false);
                return;
            }
            boolean z14 = l.f27667a;
            StringBuilder sbQ = D0.c.q("[Standard OTA] 收到响应: type=0x", b11, String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b12)}, 1)), ", FSN=", ", 长度=");
            sbQ.append(i3);
            Log.d("UGStandardOtaManager", sbQ.toString());
            if (b12 == -96) {
                if (bArrM0.length == 0) {
                    Log.e("UGStandardOtaManager", "[Standard OTA] 请求响应数据不足");
                    b(false);
                    return;
                }
                byte b13 = bArrM0[0];
                if (b13 != 0) {
                    if (b13 == 1) {
                        Log.e("UGStandardOtaManager", "[Standard OTA] 请求被拒绝: 电量不足");
                        b(false);
                        return;
                    }
                    if (b13 == 2) {
                        Log.e("UGStandardOtaManager", "[Standard OTA] 请求被拒绝: 存储空间不足");
                        b(false);
                        return;
                    }
                    if (b13 == 3) {
                        Log.i("UGStandardOtaManager", "[Standard OTA] 请求被拒绝: 版本一致，无需升级");
                        b(true);
                        return;
                    } else if (b13 == 4) {
                        Log.e("UGStandardOtaManager", "[Standard OTA] 请求被拒绝: 版本不匹配");
                        b(false);
                        return;
                    } else if (b13 == 5) {
                        Log.e("UGStandardOtaManager", "[Standard OTA] 请求被拒绝: TWS 主副耳未连接");
                        b(false);
                        return;
                    } else {
                        Log.e("UGStandardOtaManager", "[Standard OTA] 请求被拒绝: 未知状态 0x".concat(String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b13)}, 1))));
                        b(false);
                        return;
                    }
                }
                Log.i("UGStandardOtaManager", "[Standard OTA] 请求被允许, payload.size: " + bArrM0.length);
                if (bArrM0.length < 9) {
                    Log.e("UGStandardOtaManager", "[Standard OTA] 请求响应参数长度错误");
                    i();
                    b(false);
                    return;
                }
                this.f36132i = (int) l(1, bArrM0);
                int iL = (int) l(5, bArrM0);
                this.j = iL;
                Log.i("UGStandardOtaManager", "[Standard OTA] 每次传输的数据块长度 blockSize: " + iL);
                Log.i("UGStandardOtaManager", "[Standard OTA] 起始地址: " + this.f36132i + ", 数据块大小: " + this.j);
                h();
                return;
            }
            if (b12 != -92) {
                Log.d("UGStandardOtaManager", "[Standard OTA] 收到其他类型响应: 0x".concat(String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b12)}, 1))));
                return;
            }
            if (bArrM0.length == 0) {
                Log.w("UGStandardOtaManager", "[Standard OTA] 状态通知数据不足");
                return;
            }
            byte b14 = bArrM0[0];
            Log.i("UGStandardOtaManager", "[Standard OTA] 收到状态通知: 0x".concat(String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b14)}, 1))));
            if (b14 == 0) {
                Log.i("UGStandardOtaManager", "[Standard OTA] 升级完成，设备准备重启");
                new Handler(Looper.getMainLooper()).postDelayed(new a(this, 2), 1000L);
                return;
            }
            if (b14 == 1) {
                Log.d("UGStandardOtaManager", "[Standard OTA] 继续发送数据块");
                this.f36134m = 0;
                h();
                return;
            }
            if (b14 == 2) {
                Log.i("UGStandardOtaManager", "[Standard OTA] 暂停");
                this.f36127d = true;
                this.f36135n.removeCallbacks(this.f36136o);
                return;
            }
            if (b14 == 3) {
                if (this.f36127d) {
                    Log.i("UGStandardOtaManager", "[Standard OTA] 恢复");
                    this.f36127d = false;
                    k();
                    j();
                    return;
                }
                return;
            }
            if (b14 != 4 && b14 != 5 && b14 != -1) {
                if (b14 == 6) {
                    Log.e("UGStandardOtaManager", "[Standard OTA] 设备端超时");
                    b(false);
                    return;
                } else {
                    Log.w("UGStandardOtaManager", "[Standard OTA] 未知状态码: 0x".concat(String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b14)}, 1))));
                    b(false);
                    return;
                }
            }
            Log.w("UGStandardOtaManager", "[Standard OTA] 数据错误或失败，尝试重试");
            int i13 = this.f36134m + 1;
            this.f36134m = i13;
            if (i13 > 3) {
                Log.e("UGStandardOtaManager", "[Standard OTA] 重试次数超过上限，结束 OTA");
                i();
                b(false);
            } else {
                Log.i("UGStandardOtaManager", "[Standard OTA] 重试第 " + i13 + " 次");
                j();
            }
        }
    }

    public final void f(byte b10, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 8];
        bArr2[0] = -86;
        bArr2[1] = 0;
        byte b11 = this.f36133l;
        bArr2[2] = b11;
        this.f36133l = (byte) (b11 + 1);
        bArr2[3] = b10;
        int length = bArr.length;
        bArr2[4] = (byte) ((length >> 8) & 255);
        bArr2[5] = (byte) (length & 255);
        System.arraycopy(bArr, 0, bArr2, 6, bArr.length);
        int length2 = bArr.length;
        int iA = a(bArr);
        bArr2[6 + length2] = (byte) ((iA >> 8) & 255);
        bArr2[length2 + 7] = (byte) (iA & 255);
        V8.b bVar = (V8.b) this.f36125a.c;
        if (bVar != null ? bVar.g(bArr2) : false) {
            return;
        }
        boolean z10 = l.f27667a;
        Log.e("UGStandardOtaManager", "[Standard OTA] 发送命令失败，sendOtaPacket 返回 false");
        b(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0039  */
    @Override // W8.a
    public final void g(W8.b bVar) {
        Integer numValueOf;
        byte[] bArrD;
        String str = bVar.c;
        String str2 = bVar.f5572b;
        String str3 = bVar.f5571a;
        if (this.c) {
            return;
        }
        boolean z10 = l.f27667a;
        StringBuilder sbO = d.o("[Standard OTA] startOta, file=", str3, ", md5=", str2, ", version=");
        sbO.append(str);
        Log.i("UGStandardOtaManager", sbO.toString());
        List listY0 = q.Y0(str, new String[]{"."});
        byte[] bArr = null;
        if (listY0.size() != 3) {
            numValueOf = null;
        } else {
            try {
                int i3 = Integer.parseInt((String) listY0.get(0));
                int i10 = Integer.parseInt((String) listY0.get(1));
                int i11 = Integer.parseInt((String) listY0.get(2));
                if (i3 < 0 || i3 >= 256 || i10 < 0 || i10 >= 256 || i11 < 0 || i11 >= 256) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(i11 | (i3 << 16) | (i10 << 8));
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (numValueOf == null) {
            boolean z11 = l.f27667a;
            Log.e("UGStandardOtaManager", "[Standard OTA] 版本号格式错误: " + str + "，应为三段格式如 1.5.0");
            b(false);
            return;
        }
        this.f36128e = false;
        this.f36130g = numValueOf.intValue();
        try {
            bArrD = Q3.l.D(str2);
        } catch (Exception e10) {
            boolean z12 = l.f27667a;
            AbstractC1141j.z("[Standard OTA] MD5 解析异常: ", e10.getMessage(), "UGStandardOtaManager");
            bArrD = new byte[0];
        }
        if (bArrD.length != 16) {
            boolean z13 = l.f27667a;
            Log.e("UGStandardOtaManager", "[Standard OTA] MD5 长度错误: 期望 16 字节，实际 " + bArrD.length);
            b(false);
            return;
        }
        this.f36131h = bArrD;
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str3));
            byte[] bArr2 = new byte[fileInputStream.available()];
            fileInputStream.read(bArr2);
            fileInputStream.close();
            bArr = bArr2;
        } catch (Exception e11) {
            boolean z14 = l.f27667a;
            AbstractC1141j.z("[Standard OTA] 加载固件文件失败: ", e11.getMessage(), "UGStandardOtaManager");
        }
        if (bArr == null) {
            b(false);
            return;
        }
        this.f36129f = bArr;
        int length = bArr.length;
        this.k = length;
        boolean z15 = l.f27667a;
        Log.i("UGStandardOtaManager", "[Standard OTA] 固件大小: " + length + " bytes, MTU: 512");
        this.c = true;
        this.f36127d = false;
        this.f36132i = 0;
        this.f36133l = (byte) 0;
        this.f36134m = 0;
        this.f36126b.k(new a(this, 1));
        j();
    }

    public final void h() {
        byte[] bArr = this.f36129f;
        if (bArr != null && this.c) {
            int i3 = this.f36132i;
            int i10 = this.k;
            if (i3 >= i10) {
                boolean z10 = l.f27667a;
                Log.i("UGStandardOtaManager", "[Standard OTA] 数据传输完成，等待设备确认");
                return;
            }
            int iMin = Math.min(this.j, i10 - i3);
            int i11 = this.f36132i;
            byte[] bArrM0 = p.m0(i11, i11 + iMin, bArr);
            int iA = a(bArrM0);
            int i12 = this.f36132i;
            boolean z11 = l.f27667a;
            Log.d("UGStandardOtaManager", "发送 A1 指令");
            byte[] bArr2 = new byte[10];
            d(0, i12, bArr2);
            d(4, iMin, bArr2);
            bArr2[8] = (byte) ((iA >>> 8) & 255);
            bArr2[9] = (byte) (iA & 255);
            f((byte) -95, bArr2);
            try {
                Thread.sleep(10L);
            } catch (InterruptedException unused) {
            }
            int i13 = this.f36132i;
            boolean z12 = l.f27667a;
            Log.d("UGStandardOtaManager", "发送 A2 指令 blockData size: " + bArrM0.length);
            int i14 = 0;
            while (i14 < bArrM0.length) {
                int iMin2 = Math.min(488, bArrM0.length - i14);
                int i15 = i14 + iMin2;
                byte[] bArrM1 = p.m0(i14, i15, bArrM0);
                byte[] bArr3 = new byte[bArrM1.length + 8];
                d(0, i14 + i13, bArr3);
                d(4, bArrM1.length, bArr3);
                System.arraycopy(bArrM1, 0, bArr3, 8, bArrM1.length);
                f((byte) -94, bArr3);
                try {
                    boolean z13 = l.f27667a;
                    Log.d("UGStandardOtaManager", "发送 A2 blockData 延时...packetSize:" + iMin2);
                    Thread.sleep(50L);
                } catch (InterruptedException unused2) {
                }
                i14 = i15;
            }
            int i16 = this.f36132i + iMin;
            int i17 = this.k;
            int i18 = i17 > 0 ? (i16 * 100) / i17 : 0;
            boolean z14 = l.f27667a;
            Log.d("UGStandardOtaManager", "[Standard OTA] 进度: " + i18 + "%");
            this.f36126b.k(new E5.h(this, i18, 13));
            StringBuilder sbL = d.l(this.f36132i, iMin, "[Standard OTA] 发送数据块: offset=", ", size=", ", progress=");
            sbL.append(i18);
            sbL.append("%");
            Log.d("UGStandardOtaManager", sbL.toString());
            this.f36132i += iMin;
            k();
        }
    }

    public final void i() {
        f(StatusIndex.STATUS_INDEX_LIGHT_SENSOR, new byte[]{0});
        boolean z10 = l.f27667a;
        Log.i("UGStandardOtaManager", "[Standard OTA] 发送结束命令");
    }

    public final void j() {
        byte[] bArr = this.f36129f;
        byte[] bArr2 = this.f36131h;
        if (bArr == null || bArr2 == null) {
            boolean z10 = l.f27667a;
            Log.e("UGStandardOtaManager", "[Standard OTA] 固件数据或 MD5 为空");
            b(false);
            return;
        }
        byte[] bArr3 = new byte[23];
        int i3 = this.f36130g;
        byte b10 = (byte) ((i3 >> 16) & 255);
        byte b11 = (byte) ((i3 >> 8) & 255);
        byte b12 = (byte) (i3 & 255);
        bArr3[0] = b10;
        bArr3[1] = b11;
        bArr3[2] = b12;
        int i10 = this.k;
        bArr3[3] = (byte) ((i10 >> 24) & 255);
        bArr3[4] = (byte) ((i10 >> 16) & 255);
        bArr3[5] = (byte) ((i10 >> 8) & 255);
        bArr3[6] = (byte) (i10 & 255);
        System.arraycopy(bArr2, 0, bArr3, 7, 16);
        f((byte) -96, bArr3);
        k();
        boolean z11 = l.f27667a;
        int i11 = this.k;
        StringBuilder sbL = d.l(b10, b11, "[Standard OTA] 发送升级请求: 版本=", ".", ".");
        sbL.append((int) b12);
        sbL.append(", 大小=");
        sbL.append(i11);
        Log.i("UGStandardOtaManager", sbL.toString());
    }

    public final void k() {
        Handler handler = this.f36135n;
        a aVar = this.f36136o;
        handler.removeCallbacks(aVar);
        handler.postDelayed(aVar, 30000L);
    }
}
