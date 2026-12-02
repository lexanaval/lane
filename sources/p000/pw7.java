package p000;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pw7 {

    /* JADX INFO: renamed from: a */
    public static final List f28029a = zl5.m13005E(Application.class, ew7.class);

    /* JADX INFO: renamed from: b */
    public static final List f28030b = zl5.m13004D(ew7.class);

    /* JADX INFO: renamed from: a */
    public static final Constructor m8562a(Class cls, List list) {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listM9104o0 = r00.m9104o0(parameterTypes);
            if (list.equals(listM9104o0)) {
                return constructor;
            }
            if (list.size() == listM9104o0.size() && listM9104o0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final gk9 m8563b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (gk9) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            b85.m942l("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            b85.m943m("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }
}
