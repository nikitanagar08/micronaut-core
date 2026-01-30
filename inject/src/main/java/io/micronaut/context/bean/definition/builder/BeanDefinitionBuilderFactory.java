package io.micronaut.context.bean.definition.builder;

import io.micronaut.core.annotation.AnnotationMetadata;
import org.jspecify.annotations.Nullable;

/**
 * Factory for creating {@link BeanDefinitionBuilder} instances.
 *
 * @param <C>   The class type
 * @param <Ctr> The constructor element type
 * @param <M>   The method element type
 * @param <F>   The field type
 * @param <R>   The builder result
 * @author Denis Stepanov
 * @since 5.0
 */
public interface BeanDefinitionBuilderFactory<C, Ctr, M, F, R> {

    BeanDefinitionBuilder<C, M, F, R> constructor(ConstructorDefinition<C, Ctr> constructorDefinition);

    BeanDefinitionBuilder<C, M, F, R> constructor(ConstructorDefinition<C, Ctr> constructorDefinition,
                                               @Nullable String beanDefinitionName,
                                               @Nullable AnnotationMetadata annotationMetadata);

    BeanDefinitionBuilder<C, M, F, R> factoryMethod(MethodDefinition<C, M> methodDefinition);

    BeanDefinitionBuilder<C, M, F, R> factoryField(FieldDefinition<C, F> fieldDefinition);

}
