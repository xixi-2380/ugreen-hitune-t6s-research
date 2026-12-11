package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Memory {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class TokenMemory extends Memory {
        int maxTokens;

        public TokenMemory(int i3) {
            this.maxTokens = i3;
        }

        @Override // com.iflytek.sparkchain.core.Memory
        public String getType() {
            return "TokenMemory";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class WindowMemory extends Memory {
        int maxWindows;

        public WindowMemory(int i3) {
            this.maxWindows = i3;
        }

        @Override // com.iflytek.sparkchain.core.Memory
        public String getType() {
            return "WindowMemory";
        }
    }

    public static Memory tokenMemory(int i3) {
        return new TokenMemory(i3);
    }

    public static Memory windowMemory(int i3) {
        return new WindowMemory(i3);
    }

    public String getType() {
        return "Memory";
    }
}
