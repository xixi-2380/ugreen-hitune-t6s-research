package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/FileDescriptorSetKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet;", "-initializefileDescriptorSet", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet;", "fileDescriptorSet", "copy", "(Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FileDescriptorSetKtKt {
    /* JADX INFO: renamed from: -initializefileDescriptorSet, reason: not valid java name */
    public static final DescriptorProtos.FileDescriptorSet m447initializefileDescriptorSet(Function1 block) {
        h.g(block, "block");
        FileDescriptorSetKt.Dsl.Companion companion = FileDescriptorSetKt.Dsl.INSTANCE;
        DescriptorProtos.FileDescriptorSet.Builder builderNewBuilder = DescriptorProtos.FileDescriptorSet.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        FileDescriptorSetKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final DescriptorProtos.FileDescriptorSet copy(DescriptorProtos.FileDescriptorSet fileDescriptorSet, Function1 block) {
        h.g(fileDescriptorSet, "<this>");
        h.g(block, "block");
        FileDescriptorSetKt.Dsl.Companion companion = FileDescriptorSetKt.Dsl.INSTANCE;
        BuilderType builder = fileDescriptorSet.toBuilder();
        h.f(builder, "toBuilder(...)");
        FileDescriptorSetKt.Dsl dsl_create = companion._create((DescriptorProtos.FileDescriptorSet.Builder) builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
