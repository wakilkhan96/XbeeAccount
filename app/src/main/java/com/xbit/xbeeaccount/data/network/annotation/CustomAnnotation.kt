/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network.annotation

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class TestAnnotation

enum class ConverterFormat {
    JSON, XML
}

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class ResponseFormat(val value: ConverterFormat)

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class RequestFormat(val value: ConverterFormat)


/*
    Ref. https://kotlinlang.org/docs/reference/annotations.html
    'Annotations' are means of attaching metadata to code. To declare an annotation, put the
    annotation modifier in front of a class:
        e.g.
        annotation class Fancy

    Additional attributes of the annotation can be specified by annotating the annotation class
    with meta-annotations:
    > @Target - specifies the possible kinds of elements which can be annotated with the annotation
        (such as classes, functions, properties, and expressions);
    > @Retention - specifies whether the annotation is stored in the compiled class files and
        whether it's visible through reflection at runtime (by default, both are true)
    > @Repeatable - allows using the same annotation on a single element multiple times;
    > @MustBeDocumented - specifies that the annotation is part of the public API and should be
        included in the class or method signature shown in the generated API documentation.

      e.g.
        @Target(AnnotationTarget.CLASS, AnnotationTarget.FUNCTION,
            AnnotationTarget.TYPE_PARAMETER, AnnotationTarget.VALUE_PARAMETER,
            AnnotationTarget.EXPRESSION)
        @Retention(AnnotationRetention.SOURCE)
        @MustBeDocumented
        annotation class Fancy

    Annotations can have constructors that take parameters.
      e.g.
        annotation class Special(val why: String)
      usage:
        @Special("example") class Foo {}

    Ref. https://medium.com/@juan.arciniegas13/android-retrofit2-multi-converter-request-and-response-format-fdd2c7833abe
    We used this annotations to specify the
    following attributes in the API call:
        Request Format
        Response Format


    Note: @Retention
    It's needed to have retention policy on your annotations so it can be read with reflection later

    e.g. in java:
        @Retention(RetentionPolicy.RUNTIME)
        @Target(ElementType.TYPE)
        public static @interface CustomAnnotation

    > Understanding Java Annotations and Creating Custom Annotations
    Ref. https://naveen-metta.medium.com/understanding-java-annotations-and-creating-custom-annotations-e87cb77072ed


    > Others
    Method Class | getAnnotation() method in Java
    https://www.geeksforgeeks.org/method-class-getannotation-method-in-java/

    Retrieve method annotations on interceptor
    https://github.com/square/retrofit/issues/2832
*/