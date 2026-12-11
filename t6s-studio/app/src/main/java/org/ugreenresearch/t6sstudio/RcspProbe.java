package org.ugreenresearch.t6sstudio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/** The two read-only commands traced to the JieLi SDK included in the stock APK. */
public enum RcspProbe {
    EQ(0x07, "rcspEq", new byte[]{(byte) 0xff, 0, 0, 0x10, 0x10}),
    KEYS(0xc1, "rcspKeys", new byte[]{-1, -1, -1, -1});

    final String field;
    private final int opcode;
    private final byte[] parameters;

    RcspProbe(int opcode, String field, byte[] parameters) {
        this.opcode = opcode;
        this.field = field;
        this.parameters = parameters;
    }

    public byte[] request(int sequence) {
        byte[] frame = {(byte) 0xfe, (byte) 0xdc, (byte) 0xba, (byte) 0xc0,
                (byte) opcode, 0, (byte) (parameters.length + 1), (byte) sequence};
        byte[] packet = java.util.Arrays.copyOf(frame, frame.length + parameters.length + 1);
        System.arraycopy(parameters, 0, packet, frame.length, parameters.length);
        packet[packet.length - 1] = (byte) 0xef;
        return packet;
    }

    public boolean matches(byte[] frame, int sequence) {
        return frame.length >= 10 && frame[0] == (byte) 0xfe && frame[1] == (byte) 0xdc
                && frame[2] == (byte) 0xba && (frame[3] & 0x80) == 0
                && (frame[4] & 255) == opcode && (frame[8] & 255) == sequence
                && (((frame[5] & 255) << 8) | (frame[6] & 255)) == frame.length - 8
                && frame[frame.length - 1] == (byte) 0xef;
    }

    public static final class Result {
        final String message;
        public final List<Map<String,Object>> bands;

        Result(String message) {
            this(message, Collections.emptyList());
        }

        Result(String message, List<Map<String,Object>> bands) {
            this.message = message;
            this.bands = bands;
        }
    }

    public String describe(byte[] frame) {
        return parse(frame).message;
    }

    public Result parse(byte[] frame) {
        int status = frame[7] & 255;
        if (status == 2) return new Result("耳机返回未知命令（RCSP 状态 2）");
        if (status != 0) return new Result("耳机返回 RCSP 状态 " + status);
        int end = frame.length - 1;
        int offset = 9;
        if (this == EQ) {
            if (offset >= end || frame[offset++] != (byte) 0xff) return new Result("回复未包含公共 EQ 属性");
        }
        List<String> details = new ArrayList<>();
        List<Integer> frequencies = new ArrayList<>();
        byte[] dynamicGains = new byte[0];
        boolean sawCurrent = false;
        boolean sawPresets = false;
        while (offset < end) {
            int length = frame[offset++] & 255;
            if (length == 0 || length > end - offset) return new Result("RCSP 属性长度无效");
            int type = frame[offset] & 255;
            int start = offset + 1;
            int size = length - 1;
            if (this == EQ && type == 4 && size >= 1) {
                if (sawCurrent) return new Result("RCSP EQ 回复重复包含当前模式");
                sawCurrent = true;
                details.add("当前模式 " + (frame[start] & 127));
                if ((frame[start] & 0x80) != 0 && size > 1) {
                    int count = frame[start + 1] & 255;
                    if (count == 0 || size != count + 2) return new Result("RCSP EQ 当前增益长度无效");
                    dynamicGains = Arrays.copyOfRange(frame, start + 2, start + size);
                    details.add("当前增益 " + Arrays.toString(dynamicGains));
                }
            }
            if (this == EQ && type == 12 && size >= 1) {
                if (sawPresets) return new Result("RCSP EQ 回复重复包含预设表");
                sawPresets = true;
                int count = frame[start] & 255;
                // The SDK describes a frequency table followed by seven preset records.
                if (count == 0 || size < 1 + 2 * count + 7 * (count + 1)) {
                    return new Result("RCSP EQ 预设表不完整");
                }
                for (int i = start + 1; i < start + 1 + 2 * count; i += 2) {
                    int hz = ((frame[i] & 255) << 8) | (frame[i + 1] & 255);
                    if (hz == 0) return new Result("RCSP EQ 频率无效");
                    frequencies.add(hz);
                }
                details.add("预设频段 " + frequencies + " Hz");
            }
            if (this == KEYS && type == 2 && size > 0) {
                if (size % 3 != 0) return new Result("RCSP 按键记录不完整");
                for (int i = start; i < start + size; i += 3) {
                    details.add((frame[i] & 255) + "/" + (frame[i + 1] & 255) + "/" + (frame[i + 2] & 255));
                }
            }
            offset += length;
        }
        if (details.isEmpty()) return new Result("已收到 RCSP 回复，未包含所查属性");
        if (this == KEYS) return new Result("键号/动作/功能 " + String.join("，", details));

        List<Map<String,Object>> bands = new ArrayList<>();
        if (dynamicGains.length > 0 && dynamicGains.length == frequencies.size()) {
            for (int i = 0; i < dynamicGains.length; i++) {
                bands.add(DeviceState.eqBand(frequencies.get(i), dynamicGains[i]));
            }
        }
        return new Result(String.join(" · ", details), bands);
    }
}
