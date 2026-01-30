package io.micronaut.context.bean.definition.builder;

import io.micronaut.core.annotation.AnnotationMetadata;

import java.util.List;

/**
 * Builder abstraction for collecting bean definition metadata.
 *
 * @param <C> The class type
 * @param <M> The method element type
 * @param <F> The field type
 * @param <R> The builder result
 * @author Denis Stepanov
 * @since 5.0
 */
public interface BeanDefinitionBuilder<C, M, F, R> extends Builder<R> {

    void addExecutableMethod(M methodElement, boolean requiresReflection);

    void addMethodInjection(MethodDefinition<C, M> methodDefinition);

    void addFieldInjection(FieldDefinition<C, F> fieldDefinition);

    void addPostConstruct(MethodDefinition<C, M> methodDefinition);

    void addPreDestroy(MethodDefinition<C, M> methodDefinition);

    void addFieldConfigurationBuilder(F fieldElement, AnnotationMetadata annotationMetadata, List<MethodDefinition<C, M>> builderMethods);

    void addMethodConfigurationBuilder(M methodElement, AnnotationMetadata annotationMetadata, List<MethodDefinition<C, M>> builderMethods);

}
