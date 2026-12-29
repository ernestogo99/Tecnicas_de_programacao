package org.example.processor;

import org.example.annotation.SerializerMethod;
import org.example.annotation.SerializerType;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SerializerProcessor {

    public String serializer(final Object object){
        Objects.requireNonNull(object, "Object cannot be null");

        var clazz = object.getClass();
        var typeAnnotation= Stream.of(clazz.getAnnotations())
                .filter(SerializerType.class::isInstance)
                .map(SerializerType.class::cast)
                .findFirst()
                .orElseThrow(()-> new NoSuchElementException("For serialize the object, it is necessary to have the @SerializerType annotation"));

        var fieldNameFormatter=typeAnnotation.fieldFormat().getFormat();
        var prettify=typeAnnotation.prettify();

        Map<String,Object> elements= new HashMap<>();
        for(var field: clazz.getDeclaredFields()){
            field.setAccessible(true);
            try {
                elements.put(fieldNameFormatter.apply(field.getName()),field.get(object));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        var annotatedMethods= Stream.of(clazz.getDeclaredMethods())
                .filter(method -> method.isAnnotationPresent(SerializerMethod.class))
                .toList();

        for(var method: annotatedMethods){
            method.setAccessible(true);
            var customName= method.getAnnotation(SerializerMethod.class).value();
            try {
                elements.put(customName.isEmpty()?fieldNameFormatter.apply(method.getName()):customName,method.invoke(object));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        var jsonFields= elements.entrySet().stream()
                .map(entry-> String.format("\"%s\": \"%s\"",fieldNameFormatter.apply(entry.getKey()),formatValue(entry.getValue())))
                .collect(Collectors.joining(String.format(",%s",System.lineSeparator())));


        var json= String.format("{%s%s%s}",System.lineSeparator(),jsonFields,System.lineSeparator());



        return prettify ? json : json.replaceAll(System.lineSeparator(),"")
                .replaceAll("    ", "");
    }


    private String formatValue(final Object value) {
        return value instanceof String ? "\"" + value + "\"" : value.toString();
    }

}
