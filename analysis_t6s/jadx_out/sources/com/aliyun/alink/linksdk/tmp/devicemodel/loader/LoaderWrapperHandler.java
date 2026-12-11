package com.aliyun.alink.linksdk.tmp.devicemodel.loader;

import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LoaderWrapperHandler implements ILoaderHandler {
    protected static final String TAG = "[Tmp]SerWrapperListener";
    protected ILoaderHandler mListener;
    protected volatile int taskCount = 0;

    public LoaderWrapperHandler(ILoaderHandler iLoaderHandler) {
        this.mListener = iLoaderHandler;
    }

    public void decreaseTaskCount() {
        this.taskCount--;
        LogCat.d(TAG, "decreaseTaskCount taskCount:" + this.taskCount);
    }

    public void increaseTaskCount() {
        this.taskCount++;
        LogCat.d(TAG, "increaseTaskCount taskCount:" + this.taskCount);
    }

    public boolean isAllTaskFinished() {
        LogCat.d(TAG, "isAllTaskFinished taskCount:" + this.taskCount);
        return this.taskCount == 0;
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.ILoaderHandler
    public void onDeserialize(DeviceModel deviceModel) {
        if (this.mListener == null) {
            LogCat.e(TAG, "onDeserialize listener error");
        } else if (isAllTaskFinished()) {
            this.mListener.onDeserialize(deviceModel);
        }
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.ILoaderHandler
    public void onDeserializeError(String str) {
        ILoaderHandler iLoaderHandler = this.mListener;
        if (iLoaderHandler == null) {
            LogCat.e(TAG, "onDeserializeError listener error");
            return;
        }
        iLoaderHandler.onDeserializeError(str);
        this.mListener = null;
        LogCat.d(TAG, "onDeserializeError callback empty listener");
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.ILoaderHandler
    public void onSerialize(String str) {
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.ILoaderHandler
    public void onSerializeError(String str) {
    }
}
