package io.micronaut.inject;

import io.micronaut.context.bean.definition.builder.BeanDefinitionBuilderFactory;
import io.micronaut.context.bean.definition.builder.ConstructorDefinition;
import io.micronaut.context.bean.definition.builder.FieldDefinition;
import io.micronaut.context.bean.definition.builder.MethodDefinition;
import io.micronaut.core.annotation.AnnotationMetadata;
import io.micronaut.inject.ast.ClassElement;
import io.micronaut.inject.ast.FieldElement;
import io.micronaut.inject.ast.MethodElement;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Factory for creating {@link ElementBeanDefinitionBuilder} instances.
 *
 * @param <R> The builder result type
 * @author Denis Stepanov
 * @since 5.0
 */
public interface ElementBeanDefinitionBuilderFactory<R> extends BeanDefinitionBuilderFactory<ClassElement, MethodElement, MethodElement, FieldElement, List<R>> {

    ElementBeanDefinitionBuilder<R> ofType(ClassElement classElement);

    ElementBeanDefinitionBuilder<R> factoryMethod(MethodElement methodElement);

    ElementBeanDefinitionBuilder<R> factoryField(FieldElement fieldElement);

    ElementProxyBuilder<R> aroundProxy(ClassElement classElement,
                                       AnnotationMetadata annotationMetadata,
                                       ElementBeanDefinitionBuilder<R> targetBeanDefinitionBuilder);

    ElementProxyBuilder<R> introductionProxy(ClassElement target);

    ElementProxyBuilder<R> introductionProxy(String proxyName,
                                             AnnotationMetadata proxyAnnotationMetadata);

    @Override
    ElementBeanDefinitionBuilder<R> constructor(ConstructorDefinition<ClassElement, MethodElement> constructorDefinition);

    @Override
    ElementBeanDefinitionBuilder<R> constructor(ConstructorDefinition<ClassElement, MethodElement> constructorDefinition,
                                                @Nullable String beanDefinitionName,
                                                @Nullable AnnotationMetadata annotationMetadata);

    @Override
    ElementBeanDefinitionBuilder<R> factoryMethod(MethodDefinition<ClassElement, MethodElement> methodDefinition);

    @Override
    ElementBeanDefinitionBuilder<R> factoryField(FieldDefinition<ClassElement, FieldElement> fieldDefinition);

}
