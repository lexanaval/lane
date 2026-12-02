package p000;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y51 implements p64, Serializable, p94 {

    /* JADX INFO: renamed from: i */
    public transient p64 f41329i;

    /* JADX INFO: renamed from: j */
    public final Object f41330j;

    /* JADX INFO: renamed from: k */
    public final Class f41331k;

    /* JADX INFO: renamed from: l */
    public final String f41332l;

    /* JADX INFO: renamed from: m */
    public final String f41333m;

    /* JADX INFO: renamed from: n */
    public final boolean f41334n;

    public y51(Object obj, Class cls, String str, String str2, boolean z) {
        this.f41330j = obj;
        this.f41331k = cls;
        this.f41332l = str;
        this.f41333m = str2;
        this.f41334n = z;
    }

    @Override // p000.p94
    /* JADX INFO: renamed from: a */
    public final GenericDeclaration mo8336a() {
        n91 n91VarM12435h = m12435h();
        String str = this.f41333m;
        String strM7634G0 = nl8.m7634G0(str, '(');
        if (strM7634G0.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + n91VarM12435h + '/' + str);
        }
        Method[] declaredMethods = n91VarM12435h.mo2152b().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (z14.m12812k(method.getName(), strM7634G0)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    C0860x5.m11855h(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                C0860x5.m11855h(sb, returnType);
                if (sb.toString().equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public p64 mo8688e() {
        fk7.f9542a.getClass();
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final n91 m12435h() {
        boolean z = this.f41334n;
        Class cls = this.f41331k;
        if (!z) {
            return fk7.m3566a(cls);
        }
        fk7.f9542a.getClass();
        return new cw5(cls);
    }
}
