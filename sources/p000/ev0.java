package p000;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ev0 implements nn1, bp1, Serializable {

    /* JADX INFO: renamed from: i */
    public final nn1 f8435i;

    public ev0(nn1 nn1Var) {
        this.f8435i = nn1Var;
    }

    @Override // p000.bp1
    /* JADX INFO: renamed from: e */
    public bp1 mo1232e() {
        nn1 nn1Var = this.f8435i;
        if (nn1Var instanceof bp1) {
            return (bp1) nn1Var;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        ?? r2 = this;
        while (true) {
            ev0 ev0Var = (ev0) r2;
            nn1 nn1Var = ev0Var.f8435i;
            nn1Var.getClass();
            try {
                obj = ev0Var.mo7w(obj);
                if (obj == ap1.f1423i) {
                    return;
                }
            } catch (Throwable th) {
                obj = new oq7(th);
            }
            ev0Var.mo3172x();
            if (!(nn1Var instanceof ev0)) {
                nn1Var.mo913k(obj);
                return;
            }
            r2 = nn1Var;
        }
    }

    /* JADX INFO: renamed from: t */
    public nn1 mo38t(nn1 nn1Var) {
        nf1 nf1Var = fy5.f10216a;
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objMo3171v = mo3171v();
        if (objMo3171v == null) {
            objMo3171v = getClass().getName();
        }
        sb.append(objMo3171v);
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public nn1 mo6u(nn1 nn1Var, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    /* JADX INFO: renamed from: v */
    public StackTraceElement mo3171v() {
        int iIntValue;
        String strM3860c;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        fz1 fz1Var = (fz1) getClass().getAnnotation(fz1.class);
        String str = null;
        if (fz1Var == null || fz1Var.m3864v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? fz1Var.m3862l()[iIntValue] : -1;
        j05 j05Var = a25.f70f;
        j05 j05Var2 = a25.f71g;
        if (j05Var2 == null) {
            try {
                j05 j05Var3 = new j05(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), (byte) 4);
                a25.f71g = j05Var3;
                j05Var2 = j05Var3;
            } catch (Exception unused2) {
                a25.f71g = j05Var;
                j05Var2 = j05Var;
            }
        }
        if (j05Var2 != j05Var && (method = (Method) j05Var2.f15462j) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) j05Var2.f15463k) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) j05Var2.f15464l;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strM3860c = fz1Var.m3860c();
        } else {
            strM3860c = str + '/' + fz1Var.m3860c();
        }
        return new StackTraceElement(strM3860c, fz1Var.m3863m(), fz1Var.m3861f(), i);
    }

    /* JADX INFO: renamed from: w */
    public Object mo7w(Object obj) {
        yy4.m12769w(obj);
        return obj;
    }

    /* JADX INFO: renamed from: x */
    public void mo3172x() {
    }
}
