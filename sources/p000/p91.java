package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p91 implements n91, p94, r64 {

    /* JADX INFO: renamed from: j */
    public static final Map f26966j;

    /* JADX INFO: renamed from: i */
    public final Class f26967i;

    static {
        List listM13005E = zl5.m13005E(w73.class, y73.class, m83.class, n83.class, o83.class, p83.class, q83.class, r83.class, s83.class, t83.class, x73.class, z73.class, a83.class, b83.class, c83.class, d83.class, e83.class, f83.class, g83.class, h83.class, j83.class, k83.class, l83.class);
        ArrayList arrayList = new ArrayList(yb1.m12566V(listM13005E, 10));
        int i = 0;
        for (Object obj : listM13005E) {
            int i2 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            arrayList.add(new ox5((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f26966j = s05.m9496K(arrayList);
    }

    public p91(Class cls) {
        cls.getClass();
        this.f26967i = cls;
    }

    @Override // p000.p94
    /* JADX INFO: renamed from: a */
    public final GenericDeclaration mo8336a() {
        return this.f26967i;
    }

    @Override // p000.n91
    /* JADX INFO: renamed from: b */
    public final Class mo2152b() {
        return this.f26967i;
    }

    /* JADX INFO: renamed from: c */
    public final String m8337c() {
        String strM5367q;
        Class cls = this.f26967i;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strM5367q2 = iz1.m5367q(cls.getName());
            return strM5367q2 == null ? cls.getCanonicalName() : strM5367q2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strM5367q = iz1.m5367q(componentType.getName())) != null) {
            strConcat = strM5367q.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    /* JADX INFO: renamed from: d */
    public final String m8338d() {
        String strM5344N;
        Class cls = this.f26967i;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strM5344N2 = iz1.m5344N(cls.getName());
                return strM5344N2 == null ? cls.getSimpleName() : strM5344N2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strM5344N = iz1.m5344N(componentType.getName())) != null) {
                strConcat = strM5344N.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return nl8.m7631D0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return nl8.m7632E0(simpleName, '$');
        }
        return nl8.m7631D0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8339e(Object obj) {
        Class clsM60n = this.f26967i;
        clsM60n.getClass();
        Map map = f26966j;
        map.getClass();
        Integer num = (Integer) map.get(clsM60n);
        if (num != null) {
            return o99.m7838I(num.intValue(), obj);
        }
        if (clsM60n.isPrimitive()) {
            clsM60n = a25.m60n(fk7.m3566a(clsM60n));
        }
        return clsM60n.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p91) && a25.m60n(this).equals(a25.m60n((p91) obj));
    }

    public final int hashCode() {
        return a25.m60n(this).hashCode();
    }

    public final String toString() {
        return this.f26967i.toString() + " (Kotlin reflection is not available)";
    }
}
