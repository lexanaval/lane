package p000;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gz0 implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final jl9 f11965a;

    public gz0(jl9 jl9Var) {
        this.f11965a = jl9Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        boolean z = obj instanceof gz0;
        jl9 jl9Var = this.f11965a;
        if (z) {
            return jl9Var == ((gz0) obj).f11965a;
        }
        return jl9Var == obj;
    }

    public final int hashCode() {
        return this.f11965a.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
            return Class.forName(method.getDeclaringClass().getName(), true, jl9.class.getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke(this.f11965a, objArr);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        } catch (ReflectiveOperationException e2) {
            b85.m942l("Reflection failed for method ", method, e2);
            return null;
        }
    }
}
