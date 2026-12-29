package org.example.processor;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@SupportedAnnotationTypes("org.example.annotation.Builder")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class BuilderProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        for(var annotation : annotations) {
            var elements = roundEnv.getElementsAnnotatedWith(annotation);
            for(var element : elements) {
                Map<String, TypeMirror> fields = element.getEnclosedElements().stream()
                        .filter(e -> e.getKind()== ElementKind.FIELD)
                        .collect(Collectors.toMap(e -> e.getSimpleName().toString(), e -> e.asType()));
                var packageName = processingEnv.getElementUtils().getPackageOf(element).getQualifiedName().toString();
                var className = element.getSimpleName().toString();
                var builderClassName = className + "Builder";
                var builderClass = BuilderClassGenerator.generateBuilderClass(packageName, builderClassName, fields);
                BuilderClassGenerator.writeBuilderClass(processingEnv.getFiler(), packageName, builderClass
            }
        }
        return true;
    }
}
