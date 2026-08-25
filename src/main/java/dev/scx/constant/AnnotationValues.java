package dev.scx.constant;

/// AnnotationValues
///
/// @author scx567888
/// @version 0.0.1
public final class AnnotationValues {

    public static final String NULL_STRING = "THIS IS A SPECIAL NULL STRING VALUE FOR ANNOTATION - DO NOT USE";

    public static String getRealValue(String value) {
        return NULL_STRING.equals(value) ? null : value;
    }

    public static Class<?> getRealValue(Class<?> value) {
        return NULL_CLASS.class == value ? null : value;
    }

    public static final class NULL_CLASS {

    }

}
