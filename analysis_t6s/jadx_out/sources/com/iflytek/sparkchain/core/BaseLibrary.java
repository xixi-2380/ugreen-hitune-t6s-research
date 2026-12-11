package com.iflytek.sparkchain.core;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.iflytek.sparkchain.media.PcmPlayerHelper;
import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.SimplePlayerHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseLibrary {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum AuthType implements Const {
        DEVICE(0),
        APP(1);

        private final int value;

        AuthType(int i3) {
            this.value = i3;
        }

        public static AuthType valueOf(int i3) {
            if (i3 == 0) {
                return DEVICE;
            }
            if (i3 == 1) {
                return APP;
            }
            throw new IllegalArgumentException("type not supported");
        }

        @Override // com.iflytek.sparkchain.core.Const
        public int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class BaseParams {
        protected String ability;
        protected String apiKey;
        protected String apiSecret;
        protected String appId;
        protected String cfgFile;
        protected String licenseFile;
        protected String workDir;
        protected int authType = AuthType.DEVICE.getValue();
        protected boolean logOpen = false;
        protected boolean iLogOpen = true;
        protected int iLogMaxCount = 20;
        protected int iLogMaxSize = 1048576;
        protected boolean recordOpen = false;
        protected String customDeviceId = "";
        protected String batchID = "";
        protected String resDir = "";
        protected int authInterval = 300;
        protected int apiType = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Params extends BaseParams {

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static class Builder extends BaseParams {
            public Builder ability(String str) {
                this.ability = str;
                return this;
            }

            public Builder apiKey(String str) {
                this.apiKey = str;
                return this;
            }

            public Builder apiSecret(String str) {
                this.apiSecret = str;
                return this;
            }

            public Builder apiType(int i3) {
                this.apiType = i3;
                return this;
            }

            public Builder appId(String str) {
                this.appId = str;
                return this;
            }

            public Builder authInterval(int i3) {
                this.authInterval = i3;
                return this;
            }

            public Builder authType(AuthType authType) {
                this.authType = authType.getValue();
                return this;
            }

            public Builder batchID(String str) {
                this.batchID = str;
                return this;
            }

            public Params build() {
                return new Params(this);
            }

            public Builder cfgFile(String str) {
                this.cfgFile = str;
                return this;
            }

            public Builder customDeviceId(String str) {
                this.customDeviceId = str;
                return this;
            }

            public Builder iLogMaxCount(int i3) {
                this.iLogMaxCount = i3;
                return this;
            }

            public Builder iLogMaxSize(int i3) {
                this.iLogMaxSize = i3;
                return this;
            }

            public Builder iLogOpen(boolean z10) {
                this.iLogOpen = z10;
                return this;
            }

            public Builder licenseFile(String str) {
                this.licenseFile = str;
                return this;
            }

            @Deprecated
            public Builder logOpen(boolean z10) {
                this.logOpen = z10;
                return this;
            }

            public Builder recordOpen(boolean z10) {
                this.recordOpen = z10;
                return this;
            }

            public Builder resDir(String str) {
                this.resDir = str;
                return this;
            }

            public Builder workDir(String str) {
                this.workDir = str;
                return this;
            }
        }

        private Params(Builder builder) {
            this.appId = builder.appId;
            this.apiKey = builder.apiKey;
            this.apiSecret = builder.apiSecret;
            this.authType = builder.authType;
            this.licenseFile = builder.licenseFile;
            this.workDir = builder.workDir;
            this.logOpen = builder.logOpen;
            this.iLogOpen = builder.iLogOpen;
            this.iLogMaxCount = builder.iLogMaxCount;
            this.iLogMaxSize = builder.iLogMaxSize;
            this.customDeviceId = builder.customDeviceId;
            this.batchID = builder.batchID;
            this.resDir = builder.resDir;
            this.cfgFile = builder.cfgFile;
            this.authInterval = builder.authInterval;
            this.recordOpen = builder.recordOpen;
            this.ability = builder.ability;
            this.apiType = builder.apiType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public String getAbility() {
            return this.ability;
        }

        public String getApiKey() {
            return this.apiKey;
        }

        public String getApiSecret() {
            return this.apiSecret;
        }

        public int getApiType() {
            return this.apiType;
        }

        public String getAppId() {
            return this.appId;
        }

        public int getAuthInterval() {
            return this.authInterval;
        }

        public int getAuthType() {
            return this.authType;
        }

        public String getBatchID() {
            return this.batchID;
        }

        public String getCfgFile() {
            return this.cfgFile;
        }

        public String getCustomDeviceId() {
            return this.customDeviceId;
        }

        public String getLicenseFile() {
            return this.licenseFile;
        }

        public String getResDir() {
            return this.resDir;
        }

        public String getWorkDir() {
            return this.workDir;
        }

        public int getiLogMaxCount() {
            return this.iLogMaxCount;
        }

        public long getiLogMaxSize() {
            return this.iLogMaxSize;
        }

        public boolean isLogOpen() {
            return this.logOpen;
        }

        public boolean isRecordOpen() {
            return this.recordOpen;
        }

        public boolean isiLogOpen() {
            return this.iLogOpen;
        }
    }

    public Context getContext() {
        return Auth.c().a();
    }

    public String getDeviceId() {
        return Auth.c().b();
    }

    public void init(Activity activity, Params params) {
        init(activity.getBaseContext(), params);
    }

    @Deprecated
    public void initEntry(Activity activity, Params params) {
        Auth.c().a(activity);
        Auth.c().a(activity.getApplicationContext(), params);
    }

    public abstract void registerListener(AiResponseListener aiResponseListener);

    public void unInit() {
        RecorderHelper.getInst().stop();
        PcmPlayerHelper.getInst().release();
        SimplePlayerHelper.getInst().release();
        Auth.c().a((Context) null);
        Auth.c().release();
    }

    public void init(Context context, Params params) {
        Auth.c().a(context);
        if (Build.VERSION.SDK_INT >= 29) {
            Auth.c().b(context, params);
        } else {
            Auth.c().a(context, params);
        }
    }

    @Deprecated
    public void initEntry(Context context, Params params) {
        init(context, params);
    }
}
