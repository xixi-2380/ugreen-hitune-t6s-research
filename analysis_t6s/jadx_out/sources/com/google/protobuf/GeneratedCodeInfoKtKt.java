package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/GeneratedCodeInfoKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$GeneratedCodeInfo;", "-initializegeneratedCodeInfo", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$GeneratedCodeInfo;", "generatedCodeInfo", "copy", "(Lcom/google/protobuf/DescriptorProtos$GeneratedCodeInfo;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$GeneratedCodeInfo;", "Lcom/google/protobuf/DescriptorProtos$GeneratedCodeInfo$Annotation;", "Lcom/google/protobuf/GeneratedCodeInfoKt$AnnotationKt$Dsl;", "(Lcom/google/protobuf/DescriptorProtos$GeneratedCodeInfo$Annotation;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$GeneratedCodeInfo$Annotation;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class GeneratedCodeInfoKtKt {
    /* JADX INFO: renamed from: -initializegeneratedCodeInfo, reason: not valid java name */
    public static final DescriptorProtos.GeneratedCodeInfo m452initializegeneratedCodeInfo(Function1 block) {
        h.g(block, "block");
        GeneratedCodeInfoKt.Dsl.Companion companion = GeneratedCodeInfoKt.Dsl.INSTANCE;
        DescriptorProtos.GeneratedCodeInfo.Builder builderNewBuilder = DescriptorProtos.GeneratedCodeInfo.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        GeneratedCodeInfoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.GeneratedCodeInfo copy(DescriptorProtos.GeneratedCodeInfo generatedCodeInfo, Function1 block) {
        h.g(generatedCodeInfo, "<this>");
        h.g(block, "block");
        GeneratedCodeInfoKt.Dsl.Companion companion = GeneratedCodeInfoKt.Dsl.INSTANCE;
        DescriptorProtos.GeneratedCodeInfo.Builder builder = generatedCodeInfo.toBuilder();
        h.f(builder, "toBuilder(...)");
        GeneratedCodeInfoKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.GeneratedCodeInfo.Annotation copy(DescriptorProtos.GeneratedCodeInfo.Annotation annotation, Function1 block) {
        h.g(annotation, "<this>");
        h.g(block, "block");
        GeneratedCodeInfoKt.AnnotationKt.Dsl.Companion companion = GeneratedCodeInfoKt.AnnotationKt.Dsl.INSTANCE;
        DescriptorProtos.GeneratedCodeInfo.Annotation.Builder builder = annotation.toBuilder();
        h.f(builder, "toBuilder(...)");
        GeneratedCodeInfoKt.AnnotationKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
