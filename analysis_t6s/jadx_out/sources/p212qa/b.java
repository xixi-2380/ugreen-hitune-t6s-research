package p212qa;

import android.util.Log;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.ugreen.unisdk.h6magic.utlis.a;
import com.ugreen.unisdk.h6magic.utlis.f;
import p265va.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f37472a;

    static {
        Log.d("FatFileHelper", "BaseCmdOperate init...");
        c cVarE = c.e();
        cVarE.registerOnRcspCallback(new a(cVarE));
    }

    public static void a(d dVar, boolean z10, byte[] bArr) {
        c cVarE = c.e();
        CommandBase commandBaseBuildCustomCmd = CommandBuilder.buildCustomCmd(bArr);
        if (z10) {
            commandBaseBuildCustomCmd = CommandBuilder.buildCustomCmdWithoutResponse(bArr);
        }
        cVarE.sendRcspCommand(cVarE.getTargetDevice(), commandBaseBuildCustomCmd, new f(dVar, 19));
    }
}
