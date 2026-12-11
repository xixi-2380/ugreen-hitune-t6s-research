package com.jieli.jl_rcsp.task;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class GetFileByNameTask extends GetFileTask {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Param f23150n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f23151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f23152b;
        public int c;
        public int devHandler;
        public String name;

        public Param(int i3, String str, String str2) {
            this(i3, str, str2, false);
        }

        public Param(int i3, String str, String str2, boolean z10) {
            this.devHandler = i3;
            this.name = str;
            this.f23151a = str2;
            this.f23152b = z10;
        }
    }

    public GetFileByNameTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl, a(param));
        this.f23150n = param;
    }

    public static String a(Param param) throws RuntimeException {
        if (param != null) {
            return param.f23151a;
        }
        throw new RuntimeException("GetFileByNameTask.Param can not be null");
    }

    @Override // com.jieli.jl_rcsp.task.GetFileTask
    public ReadFileFromDeviceCmd.Param createParam(BluetoothDevice bluetoothDevice) {
        if (this.mRcspOp.getDeviceInfo(bluetoothDevice) != null && !this.mRcspOp.getDeviceInfo(bluetoothDevice).isGetFileByNameWithDev()) {
            this.useCrc = false;
            int i3 = this.f23150n.c;
            Param param = this.f23150n;
            return new ReadFileFromDeviceCmd.StartWithNameParam(i3, param.name, param.f23152b);
        }
        Param param2 = this.f23150n;
        int i10 = param2.devHandler;
        if (i10 == -1) {
            throw new RuntimeException("please set devHandler");
        }
        int i11 = param2.c;
        Param param3 = this.f23150n;
        return new ReadFileFromDeviceCmd.StartWithDevAndNameParam(i10, i11, param3.name, param3.f23152b);
    }

    public void setName(String str) {
        Param param = this.f23150n;
        if (param != null) {
            param.name = str;
        }
    }
}
