package com.aliyun.alink.linksdk.tmp.devicemodel.loader;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.utils.LogCat;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SingleExtendSerializer extends DeviceModelSerializer {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeserializeTask extends AsyncTask<String, String, String> {
        protected String mChildThingId;
        protected DeviceModel mDevcieModel;
        protected LoaderWrapperHandler mListener;
        protected DeviceModelSerializer mSerializer;
        protected String mTaskThingId;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static class Builder {
            DeserializeTask mTask = new DeserializeTask();

            public static Builder create() {
                return new Builder();
            }

            public Builder setChildThingId(String str) {
                this.mTask.mChildThingId = str;
                return this;
            }

            public Builder setCurTaskThingId(String str) {
                this.mTask.mTaskThingId = str;
                return this;
            }

            public Builder setDeviceModel(DeviceModel deviceModel) {
                this.mTask.mDevcieModel = deviceModel;
                return this;
            }

            public Builder setListener(LoaderWrapperHandler loaderWrapperHandler) {
                this.mTask.mListener = loaderWrapperHandler;
                return this;
            }

            public Builder setSerializer(DeviceModelSerializer deviceModelSerializer) {
                this.mTask.mSerializer = deviceModelSerializer;
                return this;
            }

            public void start() {
                LoaderWrapperHandler loaderWrapperHandler = this.mTask.mListener;
                if (loaderWrapperHandler != null) {
                    loaderWrapperHandler.increaseTaskCount();
                }
                this.mTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
            }
        }

        public DeserializeTask() {
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
            LogCat.d("[Tmp]DeviceModelSerializer", "onPreExecute mTaskThingId:" + this.mTaskThingId + " mChildThingId:" + this.mChildThingId);
        }

        public void onTaskEnd() {
            this.mListener.decreaseTaskCount();
            this.mListener.onDeserialize(this.mDevcieModel);
        }

        public void onTaskError(String str) {
            this.mListener.decreaseTaskCount();
            this.mListener.onDeserializeError(str);
        }

        public DeserializeTask(DeviceModelSerializer deviceModelSerializer, DeviceModel deviceModel, String str, String str2, LoaderWrapperHandler loaderWrapperHandler) {
            this.mSerializer = deviceModelSerializer;
            this.mDevcieModel = deviceModel;
            this.mListener = loaderWrapperHandler;
            this.mChildThingId = str2;
            this.mTaskThingId = str;
        }

        @Override // android.os.AsyncTask
        public String doInBackground(String... strArr) {
            LogCat.d("[Tmp]DeviceModelSerializer", "doInBackground mTaskThingId:" + this.mTaskThingId + " mChildThingId:" + this.mChildThingId);
            if (TextUtils.isEmpty(this.mTaskThingId)) {
                return null;
            }
            String deviceModel = RootDeviceModelSerializer.getInstance().getDeviceModel(this.mTaskThingId);
            return TextUtils.isEmpty(deviceModel) ? DeviceModelSerializer.requestDeviceModel(this.mDevcieModel.getSchema(), this.mTaskThingId) : deviceModel;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            LogCat.d("[Tmp]DeviceModelSerializer", "onPostExecute mTaskThingId:" + this.mTaskThingId + " mChildThingId:" + this.mChildThingId);
            if (TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(this.mTaskThingId)) {
                    onTaskEnd();
                    return;
                } else {
                    onTaskError("request thingid null");
                    return;
                }
            }
            DeviceModel deviceModelDeserializeInner = this.mSerializer.deserializeInner(str);
            if (deviceModelDeserializeInner == null) {
                LogCat.e("[Tmp]DeviceModelSerializer", "onPostExecute deserializeInner return null error s:" + str);
                onTaskError("deserialize null");
                return;
            }
            RootDeviceModelSerializer.getInstance().insertDeviceModel(this.mTaskThingId, str);
            DeviceModelSerializer.addChildModel(this.mDevcieModel, deviceModelDeserializeInner);
            if (deviceModelDeserializeInner.getExtend() != null && !deviceModelDeserializeInner.getExtend().isEmpty()) {
                for (int i3 = 0; i3 < deviceModelDeserializeInner.getExtend().size(); i3++) {
                    String str2 = deviceModelDeserializeInner.getExtend().get(i3);
                    if (!TextUtils.isEmpty(str2)) {
                        Builder.create().setSerializer(this.mSerializer).setDeviceModel(this.mDevcieModel).setCurTaskThingId(str2).setChildThingId(DeviceModelSerializer.expand(this.mChildThingId, str2)).setListener(this.mListener).start();
                    }
                }
            }
            onTaskEnd();
        }
    }

    public SingleExtendSerializer(String str) {
        super(str);
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.DeviceModelSerializer
    public boolean deserialize(String str, String str2, ILoaderHandler iLoaderHandler) {
        DeviceModel deviceModelDeserializeInner = deserializeInner(str2);
        LoaderWrapperHandler loaderWrapperHandler = new LoaderWrapperHandler(iLoaderHandler);
        if (deviceModelDeserializeInner == null || deviceModelDeserializeInner.getExtend() == null || deviceModelDeserializeInner.getExtend().isEmpty()) {
            DeserializeTask.Builder.create().setSerializer(this).setDeviceModel(deviceModelDeserializeInner).setCurTaskThingId(null).setChildThingId(null).setListener(loaderWrapperHandler).start();
        } else {
            for (int i3 = 0; i3 < deviceModelDeserializeInner.getExtend().size(); i3++) {
                String str3 = deviceModelDeserializeInner.getExtend().get(i3);
                if (!TextUtils.isEmpty(str3)) {
                    DeserializeTask.Builder.create().setSerializer(this).setDeviceModel(deviceModelDeserializeInner).setCurTaskThingId(str3).setChildThingId(DeviceModelSerializer.expand(deviceModelDeserializeInner.getId(), str3)).setListener(loaderWrapperHandler).start();
                }
            }
        }
        return deviceModelDeserializeInner != null;
    }

    @Override // com.aliyun.alink.linksdk.tmp.devicemodel.loader.DeviceModelSerializer
    public String serialize(String str, DeviceModel deviceModel) {
        return serializeInner(deviceModel);
    }

    public SingleExtendSerializer() {
        this(RootDeviceModelSerializer.SINGLEEXTEND_DEVICEMODELSERIALIZER_ID);
    }
}
