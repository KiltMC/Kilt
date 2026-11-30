package xyz.bluspring.kilt.helpers;

/**
 * An annotation to locate which class's static methods are reimplemented in mixin directly.
 */
public @interface FabricImplemented {
    Class<?> value();
}
