package io.micronaut.context.bean.definition.builder;

import io.micronaut.core.annotation.AnnotationMetadata;

import java.util.function.Function;

/**
 * Builder abstraction for proxy-oriented bean definitions.
 *
 * @param <M> The method element type
 * @param <R> The builder result
 * @author Denis Stepanov
 * @since 5.0
 */
public interface ProxyBuilder<C, M, R> extends Builder<R> {

    void implementInterface(C interfaceElement, Function<M, AnnotationMetadata> annotationMetadataProvider);

    void addProxyMethod(M methodElement);

    void addIntroductionMethod(M methodElement);

    void addAroundMethod(M methodElement);

}
