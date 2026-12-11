package com.jieli.component.audio;

import android.content.Context;
import android.os.Environment;
import androidx.appcompat.widget.d1;
import com.jieli.component.utils.FileUtil;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AudioConfig {
    public static final String AUDIO_PCM_FILENAME = "test_data.pcm";
    public static final String DIR_AUDIO = "audio";
    private int audioInput = 1;
    private int audioSampleRate = 16000;
    private int channelConfig = 16;
    private int audioFormat = 2;
    private int outputChannel = 4;
    private int streamType = 3;

    public static long getFileSize(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    public static String getRawFilePath(Context context) {
        if (context == null) {
            return "";
        }
        return d1.p(FileUtil.createFilePath(context, context.getPackageName(), "audio"), "/test_data.pcm", new StringBuilder());
    }

    public static boolean isSdcardExit() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public int getAudioFormat() {
        return this.audioFormat;
    }

    public int getAudioInputWay() {
        return this.audioInput;
    }

    public int getAudioSampleRate() {
        return this.audioSampleRate;
    }

    public int getChannelConfig() {
        return this.channelConfig;
    }

    public int getOutputChannel() {
        return this.outputChannel;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public void setAudioFormat(int i3) {
        this.audioFormat = i3;
    }

    public void setAudioInputWay(int i3) {
        this.audioInput = i3;
    }

    public void setAudioSampleRate(int i3) {
        this.audioSampleRate = i3;
    }

    public void setChannelConfig(int i3) {
        this.channelConfig = i3;
    }

    public void setOutputChannel(int i3) {
        this.outputChannel = i3;
    }

    public void setStreamType(int i3) {
        this.streamType = i3;
    }
}
