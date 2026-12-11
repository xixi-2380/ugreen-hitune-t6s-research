package com.realsil.sdk.bbpro.vendor;

import com.realsil.sdk.bbpro.authentication.AuthenticationState;
import com.realsil.sdk.bbpro.internal.ModelClientCallback;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.model.KeyMmiSettings;
import com.realsil.sdk.bbpro.multilink.MultiLinkInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class VendorModelCallback extends ModelClientCallback {
    public void onMultiLinkInfoChanged(MultiLinkInfo multiLinkInfo) {
        onMultilinkInfoChanged(multiLinkInfo);
    }

    public void onAuthenticationStateChanged(AuthenticationState authenticationState) {
    }

    public void onCreateConnectionResponse(byte b10) {
    }

    public void onDisconnectResponse(byte b10) {
    }

    public void onKeyMapSettingsReported(List<KeyMmiSettings> list) {
    }

    public void onKeyeventReported(int i3) {
    }

    public void onListeningModeCycleReported(int i3) {
    }

    @Deprecated
    public void onMultilinkInfoChanged(MultiLinkInfo multiLinkInfo) {
    }

    public void onPlayRingtongResponse(byte b10) {
    }

    public void onPlayRingtongResult(byte b10) {
    }

    public void onRwsKeyMapSettingsReported(List<KeyMmiSettings> list) {
    }

    public void onDeviceInfoChanged(int i3, DeviceInfo deviceInfo) {
    }

    public void onProfileConnected(byte b10, byte[] bArr) {
    }

    public void onProfileDisconnected(byte b10, byte[] bArr) {
    }
}
