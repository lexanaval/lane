package p000;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u36 {

    /* JADX INFO: renamed from: a */
    public static final Method f35052a;

    /* JADX INFO: renamed from: b */
    public static final Method f35053b;

    static {
        Method method;
        Method method2;
        Method[] methods = Throwable.class.getMethods();
        methods.getClass();
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i];
            if (z14.m12812k(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                if (z14.m12812k(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    break;
                }
            }
            i++;
        }
        f35052a = method2;
        for (Method method3 : methods) {
            if (z14.m12812k(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
        }
        f35053b = method;
    }
}
