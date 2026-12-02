package p000;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u91 {

    /* JADX INFO: renamed from: c */
    public static final u91 f35299c = new u91();

    /* JADX INFO: renamed from: a */
    public final HashMap f35300a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f35301b = new HashMap();

    /* JADX INFO: renamed from: b */
    public static void m10660b(HashMap map, t91 t91Var, dn4 dn4Var, Class cls) {
        dn4 dn4Var2 = (dn4) map.get(t91Var);
        if (dn4Var2 == null) {
            map.put(t91Var, dn4Var);
            return;
        }
        if (dn4Var == dn4Var2) {
            return;
        }
        throw new IllegalArgumentException("Method " + t91Var.f33571b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + dn4Var2 + ", new value " + dn4Var);
    }

    /* JADX INFO: renamed from: a */
    public final s91 m10661a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f35300a;
        if (superclass != null) {
            s91 s91VarM10661a = (s91) map2.get(superclass);
            if (s91VarM10661a == null) {
                s91VarM10661a = m10661a(superclass, null);
            }
            map.putAll(s91VarM10661a.f31811b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            s91 s91VarM10661a2 = (s91) map2.get(cls2);
            if (s91VarM10661a2 == null) {
                s91VarM10661a2 = m10661a(cls2, null);
            }
            for (Map.Entry entry : s91VarM10661a2.f31811b.entrySet()) {
                m10660b(map, (t91) entry.getKey(), (dn4) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            bs5 bs5Var = (bs5) method.getAnnotation(bs5.class);
            if (bs5Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!mn4.class.isAssignableFrom(parameterTypes[0])) {
                        fr2.m3618q("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                dn4 dn4VarValue = bs5Var.value();
                if (parameterTypes.length > 1) {
                    if (!dn4.class.isAssignableFrom(parameterTypes[1])) {
                        fr2.m3618q("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (dn4VarValue != dn4.ON_ANY) {
                        fr2.m3618q("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    fr2.m3618q("cannot have more than 2 params");
                    return null;
                }
                m10660b(map, new t91(i, method), dn4VarValue, cls);
                z = true;
            }
        }
        s91 s91Var = new s91(map);
        map2.put(cls, s91Var);
        this.f35301b.put(cls, Boolean.valueOf(z));
        return s91Var;
    }
}
