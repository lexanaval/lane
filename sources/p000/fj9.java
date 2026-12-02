package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fj9 {

    /* JADX INFO: renamed from: a */
    public final n00 f9520a;

    /* JADX INFO: renamed from: b */
    public final n00 f9521b;

    /* JADX INFO: renamed from: c */
    public final n00 f9522c;

    public fj9(n00 n00Var, n00 n00Var2, n00 n00Var3) {
        this.f9520a = n00Var;
        this.f9521b = n00Var2;
        this.f9522c = n00Var3;
    }

    /* JADX INFO: renamed from: a */
    public abstract gj9 mo3546a();

    /* JADX INFO: renamed from: b */
    public final Class m3547b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        n00 n00Var = this.f9522c;
        Class cls2 = (Class) n00Var.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        n00Var.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: c */
    public final Method m3548c(String str) throws NoSuchMethodException {
        n00 n00Var = this.f9520a;
        Method method = (Method) n00Var.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, fj9.class.getClassLoader()).getDeclaredMethod("read", fj9.class);
        n00Var.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: d */
    public final Method m3549d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        n00 n00Var = this.f9521b;
        Method method = (Method) n00Var.get(name);
        if (method != null) {
            return method;
        }
        Class clsM3547b = m3547b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM3547b.getDeclaredMethod("write", cls, fj9.class);
        n00Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo3550e(int i);

    /* JADX INFO: renamed from: f */
    public final int m3551f(int i, int i2) {
        return !mo3550e(i2) ? i : ((gj9) this).f11305e.readInt();
    }

    /* JADX INFO: renamed from: g */
    public final Parcelable m3552g(Parcelable parcelable, int i) {
        if (!mo3550e(i)) {
            return parcelable;
        }
        return ((gj9) this).f11305e.readParcelable(gj9.class.getClassLoader());
    }

    /* JADX INFO: renamed from: h */
    public final hj9 m3553h() {
        String string = ((gj9) this).f11305e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (hj9) m3548c(string).invoke(null, mo3546a());
        } catch (ClassNotFoundException e) {
            b85.m943m("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            b85.m943m("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            b85.m943m("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            b85.m943m("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo3554i(int i);

    /* JADX INFO: renamed from: j */
    public final void m3555j(int i, int i2) {
        mo3554i(i2);
        ((gj9) this).f11305e.writeInt(i);
    }

    /* JADX INFO: renamed from: k */
    public final void m3556k(Parcelable parcelable, int i) {
        mo3554i(i);
        ((gj9) this).f11305e.writeParcelable(parcelable, 0);
    }

    /* JADX INFO: renamed from: l */
    public final void m3557l(hj9 hj9Var) {
        if (hj9Var == null) {
            ((gj9) this).f11305e.writeString(null);
            return;
        }
        try {
            ((gj9) this).f11305e.writeString(m3547b(hj9Var.getClass()).getName());
            gj9 gj9VarMo3546a = mo3546a();
            try {
                m3549d(hj9Var.getClass()).invoke(null, hj9Var, gj9VarMo3546a);
                Parcel parcel = gj9VarMo3546a.f11305e;
                int i = gj9VarMo3546a.f11309i;
                if (i >= 0) {
                    int i2 = gj9VarMo3546a.f11304d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                b85.m943m("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                b85.m943m("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                b85.m943m("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                b85.m943m("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            b85.m943m(hj9Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
