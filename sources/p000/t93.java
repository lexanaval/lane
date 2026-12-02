package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t93 extends AbstractC0190f1 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, t93> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected gc9 unknownFields;

    public t93() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = gc9.f10873f;
    }

    /* JADX INFO: renamed from: d */
    public static t93 m10118d(Class cls) {
        t93 t93Var = defaultInstanceMap.get(cls);
        if (t93Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t93Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t93Var != null) {
            return t93Var;
        }
        try {
            t93 t93Var2 = (t93) ((t93) uc9.f35429a.allocateInstance(cls)).mo6406c(6);
            if (t93Var2 == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, t93Var2);
            return t93Var2;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m10119e(Method method, t93 t93Var, Object... objArr) {
        try {
            return method.invoke(t93Var, objArr);
        } catch (IllegalAccessException e) {
            b85.m943m("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            b85.m943m("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m10120f(t93 t93Var, boolean z) {
        byte bByteValue = ((Byte) t93Var.mo6406c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        xa7 xa7Var = xa7.f40023c;
        xa7Var.getClass();
        boolean zMo7005d = xa7Var.m12010a(t93Var.getClass()).mo7005d(t93Var);
        if (z) {
            t93Var.mo6406c(2);
        }
        return zMo7005d;
    }

    /* JADX INFO: renamed from: j */
    public static void m10121j(Class cls, t93 t93Var) {
        t93Var.m10123h();
        defaultInstanceMap.put(cls, t93Var);
    }

    @Override // p000.AbstractC0190f1
    /* JADX INFO: renamed from: a */
    public final int mo3231a(lx7 lx7Var) {
        int iMo7009h;
        int iMo7009h2;
        if (m10122g()) {
            if (lx7Var == null) {
                xa7 xa7Var = xa7.f40023c;
                xa7Var.getClass();
                iMo7009h2 = xa7Var.m12010a(getClass()).mo7009h(this);
            } else {
                iMo7009h2 = lx7Var.mo7009h(this);
            }
            if (iMo7009h2 >= 0) {
                return iMo7009h2;
            }
            fr2.m3619r(ov6.m8185m(iMo7009h2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (lx7Var == null) {
            xa7 xa7Var2 = xa7.f40023c;
            xa7Var2.getClass();
            iMo7009h = xa7Var2.m12010a(getClass()).mo7009h(this);
        } else {
            iMo7009h = lx7Var.mo7009h(this);
        }
        m10125k(iMo7009h);
        return iMo7009h;
    }

    @Override // p000.AbstractC0190f1
    /* JADX INFO: renamed from: b */
    public final void mo3232b(pb1 pb1Var) {
        xa7 xa7Var = xa7.f40023c;
        xa7Var.getClass();
        lx7 lx7VarM12010a = xa7Var.m12010a(getClass());
        rg2 rg2Var = pb1Var.f27058a;
        if (rg2Var == null) {
            rg2Var = new rg2(pb1Var);
        }
        lx7VarM12010a.mo7003b(this, rg2Var);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo6406c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        xa7 xa7Var = xa7.f40023c;
        xa7Var.getClass();
        return xa7Var.m12010a(getClass()).mo7006e(this, (t93) obj);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10122g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m10123h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m10122g()) {
            xa7 xa7Var = xa7.f40023c;
            xa7Var.getClass();
            return xa7Var.m12010a(getClass()).mo7008g(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        xa7 xa7Var2 = xa7.f40023c;
        xa7Var2.getClass();
        int iMo7008g = xa7Var2.m12010a(getClass()).mo7008g(this);
        this.memoizedHashCode = iMo7008g;
        return iMo7008g;
    }

    /* JADX INFO: renamed from: i */
    public final t93 m10124i() {
        return (t93) mo6406c(4);
    }

    /* JADX INFO: renamed from: k */
    public final void m10125k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) | (i & Integer.MAX_VALUE);
        } else {
            fr2.m3619r(ov6.m8185m(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = v95.f36798a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        v95.m10981c(this, sb, 0);
        return sb.toString();
    }
}
