package com.jieli.jl_rcsp.interfaces.data;

import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.data.DataParams;
import com.jieli.jl_rcsp.model.data.SendParams;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IDataTransferOp {
    void addListener(OnDataTransferListener onDataTransferListener);

    void cancelDataTransfer(OnOperationCallback<Boolean> onOperationCallback);

    boolean isDataTransfer();

    void readLargeData(DataParams dataParams, OnDataEventCallback onDataEventCallback);

    void removeListener(OnDataTransferListener onDataTransferListener);

    void sendLargeData(SendParams sendParams, OnDataEventCallback onDataEventCallback);
}
