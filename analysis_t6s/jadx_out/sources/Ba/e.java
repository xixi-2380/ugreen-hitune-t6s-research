package Ba;

import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static e j;
    public static e k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f388i;
    public Object c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f383d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f381a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f382b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f384e = new HashMap();

    public static e a() {
        if (j == null) {
            synchronized (e.class) {
                try {
                    if (j == null) {
                        e eVar = new e();
                        eVar.f381a = false;
                        eVar.f382b = 0;
                        j = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public static void b(e eVar, int i3, int i10) {
        eVar.getClass();
        int i11 = i10 + 1;
        int i12 = i11 % 8;
        int i13 = i12 != 0 ? (8 - i12) + i11 : i11;
        String[] strArr = new String[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            if (i14 == 0) {
                strArr[i14] = "1";
            } else {
                strArr[i14] = "0";
            }
        }
        F0.a.c(i13, "新建ackflag--", "MsgPackageManage");
        ((HashMap) eVar.f383d).put(Integer.valueOf(i3), strArr);
        ((HashMap) eVar.f384e).put(Integer.valueOf(i3), Integer.valueOf(i11));
    }

    public static void c(e eVar, int i3, String[] strArr, int i10) {
        b bVar;
        eVar.getClass();
        p169n2.a.b("MsgPackageManage", "sendAck--sendAck--" + i3 + "-ackFlag-" + strArr.length + "--id--" + i10);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(p078fc.b.f(p078fc.b.h(i3, 1)));
        stringBuffer.append("0000");
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            stringBuffer2.append(strArr[i11]);
            if (i11 != 0 && (i11 + 1) % 8 == 0) {
                stringBuffer2.reverse();
                p169n2.a.b("MsgPackageManage", "distributeBleData--，进行ackFlag赋值--" + stringBuffer2.toString());
                stringBuffer.append(String.format("%02x", Byte.valueOf(p078fc.b.d(stringBuffer2.toString()))).toUpperCase());
                stringBuffer2.delete(0, stringBuffer2.length());
            }
        }
        if (B9.b.f359h == null) {
            B9.b.f359h = new B9.b();
        }
        B9.b bVar2 = B9.b.f359h;
        String string = stringBuffer.toString();
        synchronized (bVar2.f363e) {
            try {
                ((HashMap) bVar2.c).put(string, Integer.valueOf(i10));
                ((ArrayList) bVar2.f362d).add(string);
                p169n2.a.b("AckQueue", "addAck--" + bVar2.f361b);
                if (!bVar2.f361b && (bVar = (b) bVar2.f364f) != null) {
                    bVar2.f360a = 0;
                    bVar2.f361b = true;
                    bVar.sendEmptyMessage(101);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void d(i iVar) {
        if (((b) this.f384e) == null) {
            return;
        }
        Message message = new Message();
        message.what = iVar.f392a;
        message.obj = iVar;
        ((b) this.f384e).sendMessage(message);
    }
}
