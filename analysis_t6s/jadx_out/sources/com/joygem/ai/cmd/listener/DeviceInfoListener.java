package com.joygem.ai.cmd.listener;

import com.facebook.react.uimanager.ViewProps;
import com.joygem.ai.cmd.down.DownstreamCommand;
import com.joygem.ai.cmd.up.DeviceButtonEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/joygem/ai/cmd/listener/DeviceInfoListener;", "", "", ViewProps.LEFT, ViewProps.RIGHT, "Lkotlin/m;", "onDeviceBatteryLevel", "(II)V", "", "isBtConnected", "twsMode", "onBtConnected", "(ZI)V", "Lcom/joygem/ai/cmd/up/DeviceButtonEvent;", "event", "onDeviceButtonEvent", "(Lcom/joygem/ai/cmd/up/DeviceButtonEvent;)V", "Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode;", "eqMode", "onDeviceEQMode", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$EqMode;)V", "", "customEQ", "onDeviceCustomEQ", "(Ljava/util/List;)V", "Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;", "noiseControl", "onDeviceNoiseMode", "(Lcom/joygem/ai/cmd/down/DownstreamCommand$NoiseMode;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DeviceInfoListener {
    void onBtConnected(boolean isBtConnected, int twsMode);

    void onDeviceBatteryLevel(int left, int right);

    void onDeviceButtonEvent(DeviceButtonEvent event);

    void onDeviceCustomEQ(List<Integer> customEQ);

    void onDeviceEQMode(DownstreamCommand.EqMode eqMode);

    void onDeviceNoiseMode(DownstreamCommand.NoiseMode noiseControl);
}
