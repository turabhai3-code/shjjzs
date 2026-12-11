
package de.robv.android.xposed;
public class XposedHelpers {
    public static Class<?> findClass(String className, ClassLoader classLoader) { return null; }
    public static Class<?> findClassIfExists(String className, ClassLoader classLoader) { return null; }
    public static java.lang.reflect.Method findMethodExact(Class<?> clazz, String methodName, Object... parameterTypes) { return null; }
    public static XC_MethodHook.Unhook findAndHookMethod(Class<?> clazz, String methodName, Object... parameterTypesAndCallback) { return new XC_MethodHook.Unhook(); }
    public static XC_MethodHook.Unhook findAndHookMethod(String className, ClassLoader classLoader, String methodName, Object... parameterTypesAndCallback) { return new XC_MethodHook.Unhook(); }
    public static Object callStaticMethod(Class<?> clazz, String methodName, Object... args) { return null; }
    public static Object callMethod(Object obj, String methodName, Object... args) { return null; }
    public static Object getObjectField(Object obj, String fieldName) { return null; }
    public static void setObjectField(Object obj, String fieldName, Object value) {}
    public static Object getStaticObjectField(Class<?> clazz, String fieldName) { return null; }
    public static void setStaticObjectField(Class<?> clazz, String fieldName, Object value) {}
    public static Object newInstance(Class<?> clazz, Object... args) { return null; }
    public static Object getAdditionalInstanceField(Object obj, String key) { return null; }
    public static Object setAdditionalInstanceField(Object obj, String key, Object value) { return null; }
    public static Object getAdditionalStaticField(Class<?> clazz, String key) { return null; }
    public static Object setAdditionalStaticField(Class<?> clazz, String key, Object value) { return null; }
    public static void removeAdditionalInstanceField(Object obj, String key) {}
    public static void removeAdditionalStaticField(Class<?> clazz, String key) {}
    public static void incrementMethodDepth(String method) {}
    public static void decrementMethodDepth(String method) {}
    public static int getMethodDepth(String method) { return 0; }
    public static void setAdditionalInstanceField(Object obj, String key, Object value, boolean weak) {}
    public static class ClassNotFoundError extends Error { public ClassNotFoundError(String s) { super(s); } }
    public static class InvocationTargetError extends Error { public InvocationTargetError(Throwable t) { super(t); } }
}
