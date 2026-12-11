package com.aliyun.linksdk.alcs;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.api.server.AlcsServer;
import com.aliyun.alink.linksdk.alcs.api.server.AlcsServerConfig;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPContext;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPRequest;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPResponse;
import com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPResHandler;
import com.aliyun.alink.linksdk.alcs.coap.resources.AlcsCoAPResource;
import com.aliyun.alink.linksdk.tools.ALog;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AlcsServerWrapper implements IAlcsServer {
    private static final String TAG = "AlcsServerWrapper";
    private AlcsServer alcsServer;
    private IServerMessageDeliver messageDeliver = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ServerMessageDeleverWrapper implements IAlcsCoAPResHandler {
        private IAlcsCoAPResHandler handler;
        private boolean isSecurity;

        public ServerMessageDeleverWrapper(boolean z10, IAlcsCoAPResHandler iAlcsCoAPResHandler) {
            this.isSecurity = z10;
            this.handler = iAlcsCoAPResHandler;
        }

        @Override // com.aliyun.alink.linksdk.alcs.coap.IAlcsCoAPResHandler
        public void onRecRequest(AlcsCoAPContext alcsCoAPContext, AlcsCoAPRequest alcsCoAPRequest) {
            ALog.d(AlcsServerWrapper.TAG, "onRecRequest()");
            IAlcsCoAPResHandler iAlcsCoAPResHandler = this.handler;
            if (iAlcsCoAPResHandler != null) {
                iAlcsCoAPResHandler.onRecRequest(alcsCoAPContext, alcsCoAPRequest);
            }
            if (AlcsServerWrapper.this.messageDeliver != null) {
                if (this.isSecurity) {
                    AlcsServerWrapper.this.messageDeliver.onRecSecurityRequest(alcsCoAPContext, alcsCoAPRequest);
                } else {
                    AlcsServerWrapper.this.messageDeliver.onRecRequest(alcsCoAPContext, alcsCoAPRequest);
                }
            }
        }
    }

    public AlcsServerWrapper(AlcsServerConfig alcsServerConfig) {
        ALog.d(TAG, "AlcsServerWrapper()，constructor");
        this.alcsServer = new AlcsServer(alcsServerConfig);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void addSvrAccessKey(String str, String str2) {
        AlcsServer alcsServer = this.alcsServer;
        if (alcsServer == null) {
            return;
        }
        alcsServer.addSvrAccessKey(str, str2);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public boolean publishResoucre(String str, Object obj) {
        byte[] byteArray;
        ALog.d(TAG, "publishResoucre()");
        if (this.alcsServer == null) {
            return false;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(obj);
            objectOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            ALog.e(TAG, "publishResoucre(): convert payload Obj to byte array error");
            e10.printStackTrace();
            byteArray = null;
        }
        if (byteArray != null) {
            return this.alcsServer.notifyRes(str, byteArray);
        }
        ALog.d(TAG, "publishResoucre(): payload is empty");
        return false;
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public boolean registerAllResource(boolean z10, AlcsCoAPResource alcsCoAPResource) {
        ALog.d(TAG, "registerAllResource()");
        if (this.alcsServer == null || alcsCoAPResource == null) {
            return false;
        }
        alcsCoAPResource.setNeedAuth(z10 ? 1 : 0);
        alcsCoAPResource.setHandler(new ServerMessageDeleverWrapper(z10, alcsCoAPResource.getHandler()));
        return this.alcsServer.registerAllResource(alcsCoAPResource);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void removeSvrKey(String str) {
        AlcsServer alcsServer = this.alcsServer;
        if (alcsServer == null) {
            return;
        }
        alcsServer.removeSvrKey(str);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public boolean sendResponse(boolean z10, AlcsCoAPResponse alcsCoAPResponse) {
        ALog.d(TAG, "sendResponse(), isSec = " + z10);
        AlcsServer alcsServer = this.alcsServer;
        if (alcsServer == null) {
            return false;
        }
        return z10 ? alcsServer.sendResponseSecure(alcsCoAPResponse) : alcsServer.sendResponse(alcsCoAPResponse);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void setServerMessageDeliver(IServerMessageDeliver iServerMessageDeliver) {
        ALog.d(TAG, "setServerMessageDeliverer()");
        this.messageDeliver = iServerMessageDeliver;
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void startServer() {
        ALog.d(TAG, "startServer()");
        AlcsServer alcsServer = this.alcsServer;
        if (alcsServer == null) {
            return;
        }
        alcsServer.start();
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void stopServer() {
        ALog.d(TAG, "stopServer()");
        AlcsServer alcsServer = this.alcsServer;
        if (alcsServer == null) {
            return;
        }
        alcsServer.stop();
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void unRegisterResource(String str) {
        d.y("unRegisterResource(), path = ", str, TAG);
        if (this.alcsServer == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.alcsServer.unRegisterResource(str);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void updateBlackList(String str) {
        ALog.d(TAG, "updateBlackList()");
        AlcsServer alcsServer = this.alcsServer;
        if (alcsServer == null) {
            return;
        }
        alcsServer.updateBlackList(str);
    }

    @Override // com.aliyun.linksdk.alcs.IAlcsServer
    public void updateSvrPrefix(String str) {
        ALog.d(TAG, "updatePrefixSecret()");
        AlcsServer alcsServer = this.alcsServer;
        if (alcsServer == null) {
            return;
        }
        alcsServer.updateSvrPrefix(str);
    }
}
