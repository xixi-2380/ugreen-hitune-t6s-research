package com.jieli.bluetooth_connect.data;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.command.file_op.LargeFileTransferOpCmd;
import com.jieli.jl_rcsp.task.TransferTask;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22631a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22632b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f22635f;

    public /* synthetic */ a(HistoryRecordDbHelper historyRecordDbHelper, BluetoothDevice bluetoothDevice, int i3, int i10, int i11) {
        this.f22634e = historyRecordDbHelper;
        this.f22635f = bluetoothDevice;
        this.f22632b = i3;
        this.c = i10;
        this.f22633d = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22631a) {
            case 0:
                ((HistoryRecordDbHelper) this.f22634e).lambda$updateDeviceIDs$1((BluetoothDevice) this.f22635f, this.f22632b, this.c, this.f22633d);
                break;
            default:
                ((TransferTask) this.f22634e).a(this.f22632b, this.c, this.f22633d, (LargeFileTransferOpCmd) this.f22635f);
                break;
        }
    }

    public /* synthetic */ a(TransferTask transferTask, int i3, int i10, int i11, LargeFileTransferOpCmd largeFileTransferOpCmd) {
        this.f22634e = transferTask;
        this.f22632b = i3;
        this.c = i10;
        this.f22633d = i11;
        this.f22635f = largeFileTransferOpCmd;
    }
}
