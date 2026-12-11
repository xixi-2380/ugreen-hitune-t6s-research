package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/MethodOptionsKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$MethodOptions;", "-initializemethodOptions", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$MethodOptions;", "methodOptions", "copy", "(Lcom/google/protobuf/DescriptorProtos$MethodOptions;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$MethodOptions;", "Lcom/google/protobuf/DescriptorProtos$MethodOptionsOrBuilder;", "Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "getFeaturesOrNull", "(Lcom/google/protobuf/DescriptorProtos$MethodOptionsOrBuilder;)Lcom/google/protobuf/DescriptorProtos$FeatureSet;", "featuresOrNull", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MethodOptionsKtKt {
    /* JADX INFO: renamed from: -initializemethodOptions, reason: not valid java name */
    public static final DescriptorProtos.MethodOptions m462initializemethodOptions(Function1 block) {
        h.g(block, "block");
        MethodOptionsKt.Dsl.Companion companion = MethodOptionsKt.Dsl.INSTANCE;
        DescriptorProtos.MethodOptions.Builder builderNewBuilder = DescriptorProtos.MethodOptions.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        MethodOptionsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final DescriptorProtos.MethodOptions copy(DescriptorProtos.MethodOptions methodOptions, Function1 block) {
        h.g(methodOptions, "<this>");
        h.g(block, "block");
        MethodOptionsKt.Dsl.Companion companion = MethodOptionsKt.Dsl.INSTANCE;
        BuilderType builder = methodOptions.toBuilder();
        h.f(builder, "toBuilder(...)");
        MethodOptionsKt.Dsl dsl_create = companion._create((DescriptorProtos.MethodOptions.Builder) builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.FeatureSet getFeaturesOrNull(DescriptorProtos.MethodOptionsOrBuilder methodOptionsOrBuilder) {
        h.g(methodOptionsOrBuilder, "<this>");
        if (methodOptionsOrBuilder.hasFeatures()) {
            return methodOptionsOrBuilder.getFeatures();
        }
        return null;
    }
}
