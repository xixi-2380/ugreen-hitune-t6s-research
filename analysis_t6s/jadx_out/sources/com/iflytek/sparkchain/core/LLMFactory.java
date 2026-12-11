package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LLMFactory {
    public static LLM imageGeneration() {
        return imageGeneration(512, 512, null);
    }

    public static LLM imageUnderstanding() {
        return imageUnderstanding(null, null);
    }

    public static LLM textGeneration() {
        return textGeneration(null, null);
    }

    public static LLM imageGeneration(int i3, int i10) {
        return imageGeneration(i3, i10, null);
    }

    public static LLM imageUnderstanding(LLMConfig lLMConfig) {
        return imageUnderstanding(lLMConfig, null);
    }

    public static LLM textGeneration(LLMConfig lLMConfig) {
        return textGeneration(lLMConfig, null);
    }

    public static LLM imageGeneration(int i3, int i10, LLMConfig lLMConfig) {
        if (lLMConfig == null) {
            lLMConfig = LLMConfig.builder();
        }
        lLMConfig.param("width", i3);
        lLMConfig.param("height", i10);
        return new LLM(d.IMAGE_GENERATION, lLMConfig, null);
    }

    public static LLM imageUnderstanding(LLMConfig lLMConfig, Memory memory) {
        return new LLM(d.IMAGE_UNDERSTANDING, lLMConfig, memory);
    }

    public static LLM textGeneration(LLMConfig lLMConfig, Memory memory) {
        return new LLM(d.TEXT_GENERATION, lLMConfig, memory);
    }

    public static LLM imageGeneration(LLMConfig lLMConfig) {
        return imageGeneration(512, 512, lLMConfig);
    }

    public static LLM imageUnderstanding(Memory memory) {
        return imageUnderstanding(null, memory);
    }

    public static LLM textGeneration(Memory memory) {
        return textGeneration(null, memory);
    }
}
