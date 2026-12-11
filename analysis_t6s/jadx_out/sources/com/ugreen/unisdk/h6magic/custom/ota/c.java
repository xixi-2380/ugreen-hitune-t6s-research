package com.ugreen.unisdk.h6magic.custom.ota;

import android.bluetooth.BluetoothDevice;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jieli.jl_rcsp.model.base.BaseError;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29878a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f29879b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f29880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29881e;

    public /* synthetic */ c(g gVar, int i3, y yVar, String str) {
        this.f29879b = gVar;
        this.f29881e = i3;
        this.f29880d = yVar;
        this.c = str;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        BaseError baseError;
        int i3 = this.f29878a;
        g gVar = this.f29879b;
        switch (i3) {
            case 0:
                int i10 = this.f29881e;
                y yVar = this.f29880d;
                String str = this.c;
                FileInputStream fileInputStream = gVar.f29893g;
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(26, gVar, str, yVar);
                byte[] bArr = new byte[i10 - 36];
                while (true) {
                    BluetoothDevice bluetoothDevice = null;
                    try {
                        try {
                            if (gVar.f29892f) {
                                int i11 = fileInputStream != null ? fileInputStream.read(bArr) : 0;
                                if (i11 == -1) {
                                    gVar.f29892f = false;
                                    g.c("发送完成...");
                                    byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).put((byte) -94).put((byte) 0).putShort((short) 0).put(new byte[0]).array();
                                    h.f(bArrArray, "array(...)");
                                    gVar.b(null, true, bArrArray);
                                    Thread.sleep(20L);
                                    cVar.k(null, null);
                                    if (!gVar.f29892f) {
                                        return;
                                    } else {
                                        baseError = new BaseError(1012, "OTA 停止发送文件");
                                    }
                                } else {
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
                                    h.f(bArrCopyOf, "copyOf(...)");
                                    byte b10 = (byte) gVar.c;
                                    if (bArrCopyOf.length > 65535) {
                                        throw new IllegalArgumentException("单包数据长度不能超过65535字节");
                                    }
                                    byte[] bArrArray2 = ByteBuffer.allocate(bArrCopyOf.length + 4).order(ByteOrder.BIG_ENDIAN).put((byte) -94).put(b10).putShort((short) bArrCopyOf.length).put(bArrCopyOf).array();
                                    h.f(bArrArray2, "array(...)");
                                    gVar.b(null, true, bArrArray2);
                                    gVar.f29891e += (long) i11;
                                    if (gVar.f29892f) {
                                        D.A(gVar.f29895i, null, null, new OTACmdOperate$updateProgress$1(gVar, yVar, null), 3);
                                    }
                                    gVar.c = (gVar.c + 1) % 256;
                                    Thread.sleep(20L);
                                }
                            } else {
                                if (!gVar.f29892f) {
                                    return;
                                }
                                baseError = new BaseError(1012, "OTA 停止发送文件");
                                bluetoothDevice = null;
                            }
                        } catch (IOException e10) {
                            g.c("读取文件错误：" + e10.getMessage());
                            bluetoothDevice = null;
                            cVar.onError(null, new BaseError(1012, "读取文件错误"));
                            if (!gVar.f29892f) {
                                return;
                            } else {
                                baseError = new BaseError(1012, "OTA 停止发送文件");
                            }
                        }
                        cVar.onError(bluetoothDevice, baseError);
                        return;
                    } catch (Throwable th) {
                        if (gVar.f29892f) {
                            cVar.onError(null, new BaseError(1012, "OTA 停止发送文件"));
                        }
                        throw th;
                    }
                }
            default:
                String str2 = this.c;
                y yVar2 = this.f29880d;
                int i12 = this.f29881e;
                try {
                    try {
                        gVar.c = 0;
                        gVar.f29891e = 0L;
                        File file = new File(str2);
                        gVar.f29890d = file.length();
                        g.c("发送开始命令...... " + J.c.e0(a.p(gVar.f29890d), true) + " " + str2);
                        byte[] bArrB0 = a.b0();
                        Y6.a aVar = new Y6.a();
                        aVar.f6287b = gVar;
                        aVar.f6288d = yVar2;
                        aVar.f6289e = file;
                        aVar.f6286a = i12;
                        aVar.c = str2;
                        gVar.b(aVar, false, bArrB0);
                    } finally {
                        gVar.a(yVar2);
                    }
                    break;
                } catch (Exception e11) {
                    yVar2.y(1003, "File transfer failed: " + e11.getMessage());
                }
                return;
        }
    }

    public /* synthetic */ c(g gVar, String str, y yVar, int i3) {
        this.f29879b = gVar;
        this.c = str;
        this.f29880d = yVar;
        this.f29881e = i3;
    }
}
