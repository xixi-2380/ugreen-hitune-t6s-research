package p212qa;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import com.facebook.react.runtime.j;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.custom.CustomCmd;
import com.jieli.jl_rcsp.model.parameter.CustomParam;
import com.ugreen.common.l;
import com.ugreen.unisdk.h6magic.jl.operate.d;
import com.ugreen.webview.refactor.g;
import kotlin.jvm.internal.h;
import p265va.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends OnRcspCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f37471e;

    public a(c cVar) {
        this.f37471e = cVar;
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public final void onRcspCommand(BluetoothDevice device, CommandBase command) {
        h.g(device, "device");
        h.g(command, "command");
        Log.d("FatFileHelper", "onRcspCommand start...");
        if (command.getId() != 255) {
            return;
        }
        CustomCmd customCmd = (CustomCmd) command;
        boolean z10 = customCmd.getType() == 2 || customCmd.getType() == 3;
        CustomParam param = customCmd.getParam();
        c cVar = this.f37471e;
        if (param == null) {
            if (z10) {
                customCmd.setParam(null);
                customCmd.setStatus(0);
                cVar.sendCommandResponse(device, customCmd, null);
                return;
            }
            return;
        }
        byte[] data = param.getData();
        h.f(data, "getData(...)");
        if (z10) {
            customCmd.setStatus(0);
            customCmd.setParam(null);
            cVar.sendCommandResponse(device, customCmd, null);
        }
        if (b.f37472a != null) {
            String log = "registerCustomDataCallback 设备：" + device.getAddress() + " == 收到数据：" + J.c.e0(data, true);
            h.g(log, "log");
            boolean z11 = l.f27667a;
            com.tencent.mars.xlog.Log.e("FatFileHelper", log);
            if (data.length == 0) {
                com.tencent.mars.xlog.Log.e("FatFileHelper", "registerCustomDataCallback:返回数据为空");
                return;
            }
            c cVarY = p195p6.a.y(data);
            Byte b10 = cVarY.c;
            Byte b11 = cVarY.f37476e;
            byte b12 = cVarY.f37473a;
            if (b12 == -95) {
                j jVar = com.ugreen.unisdk.h6magic.utlis.a.f29938i;
                if (jVar != null) {
                    Byte b13 = cVarY.j;
                    jVar.invoke(Integer.valueOf(b13 != null ? b13.byteValue() : (byte) 0));
                    return;
                }
                return;
            }
            if (b12 == 65) {
                Byte b14 = cVarY.f37479h;
                h.d(b14);
                String log2 = "电量：" + b14;
                h.g(log2, "log");
                com.tencent.mars.xlog.Log.e("FatFileHelper", log2);
                return;
            }
            if (b12 == 32) {
                d dVar = com.ugreen.unisdk.h6magic.utlis.a.f29937h;
                if (dVar != null) {
                    Byte b15 = cVarY.f37480i;
                    dVar.invoke(Integer.valueOf(b15 != null ? b15.byteValue() : (byte) 0));
                    return;
                }
                return;
            }
            if (b12 != 33) {
                return;
            }
            String log3 = "壁纸：" + b10 + " " + b11;
            h.g(log3, "log");
            com.tencent.mars.xlog.Log.e("FatFileHelper", log3);
            if ((b10 != null ? b10.byteValue() : (byte) 1) != 1) {
                g gVar = com.ugreen.unisdk.h6magic.utlis.a.f29934e;
                if (gVar != null) {
                    gVar.invoke(0, Integer.valueOf(com.ugreen.unisdk.h6magic.utlis.a.a(b11)));
                    return;
                }
                return;
            }
            if (b11 != null) {
                byte bByteValue = b11.byteValue();
                g gVar2 = com.ugreen.unisdk.h6magic.utlis.a.f29934e;
                if (gVar2 != null) {
                    gVar2.invoke(1, Integer.valueOf(bByteValue + 30000));
                }
            }
        }
    }
}
