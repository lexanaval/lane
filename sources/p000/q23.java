package p000;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q23 {

    /* JADX INFO: renamed from: b */
    public static final fa8 f28259b = new fa8(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ w23 f28260a;

    public q23(w23 w23Var) {
        this.f28260a = w23Var;
    }

    /* JADX INFO: renamed from: b */
    public static Class m8629b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        fa8 fa8Var = f28259b;
        fa8 fa8Var2 = (fa8) fa8Var.get(classLoader);
        if (fa8Var2 == null) {
            fa8Var2 = new fa8(0);
            fa8Var.put(classLoader, fa8Var2);
        }
        Class cls = (Class) fa8Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        fa8Var2.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: c */
    public static Class m8630c(ClassLoader classLoader, String str) {
        try {
            return m8629b(classLoader, str);
        } catch (ClassCastException e) {
            throw new sf1(ml1.m7224l("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new sf1(ml1.m7224l("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final j23 m8631a(String str) {
        try {
            return (j23) m8630c(this.f28260a.f38025w.f18990w.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new sf1(ml1.m7224l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new sf1(ml1.m7224l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new sf1(ml1.m7224l("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new sf1(ml1.m7224l("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
