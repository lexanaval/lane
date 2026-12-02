package p000;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc9 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f35429a;

    /* JADX INFO: renamed from: b */
    public static final Class f35430b;

    /* JADX INFO: renamed from: c */
    public static final iv0 f35431c;

    /* JADX INFO: renamed from: d */
    public static final boolean f35432d;

    /* JADX INFO: renamed from: e */
    public static final boolean f35433e;

    /* JADX INFO: renamed from: f */
    public static final long f35434f;

    /* JADX INFO: renamed from: g */
    public static final boolean f35435g;

    static {
        Unsafe unsafe;
        tc9 tc9Var = null;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C0670s0((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        f35429a = unsafe;
        f35430b = AbstractC0908yg.f41826a;
        boolean zM10676d = m10676d(Long.TYPE);
        boolean zM10676d2 = m10676d(Integer.TYPE);
        if (unsafe != null) {
            if (!AbstractC0908yg.m12635a()) {
                tc9Var = new tc9(unsafe, (byte) 2);
            } else if (zM10676d) {
                tc9Var = new tc9(unsafe, (byte) 1);
            } else if (zM10676d2) {
                tc9Var = new tc9(unsafe, (byte) 0);
            }
        }
        f35431c = tc9Var;
        f35432d = tc9Var == null ? false : tc9Var.mo5279B1();
        f35433e = tc9Var == null ? false : tc9Var.mo5278A1();
        f35434f = m10673a(byte[].class);
        m10673a(boolean[].class);
        m10674b(boolean[].class);
        m10673a(int[].class);
        m10674b(int[].class);
        m10673a(long[].class);
        m10674b(long[].class);
        m10673a(float[].class);
        m10674b(float[].class);
        m10673a(double[].class);
        m10674b(double[].class);
        m10673a(Object[].class);
        m10674b(Object[].class);
        Field fieldM10675c = m10675c();
        if (fieldM10675c != null && tc9Var != null) {
            ((Unsafe) tc9Var.f15247i).objectFieldOffset(fieldM10675c);
        }
        f35435g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static int m10673a(Class cls) {
        if (f35433e) {
            return ((Unsafe) f35431c.f15247i).arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static void m10674b(Class cls) {
        if (f35433e) {
            ((Unsafe) f35431c.f15247i).arrayIndexScale(cls);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Field m10675c() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC0908yg.m12635a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10676d(Class cls) {
        if (!AbstractC0908yg.m12635a()) {
            return false;
        }
        try {
            Class cls2 = f35430b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10677e(long j, Object obj) {
        return ((byte) ((m10678f((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: f */
    public static int m10678f(long j, Object obj) {
        return ((Unsafe) f35431c.f15247i).getInt(obj, j);
    }

    /* JADX INFO: renamed from: g */
    public static long m10679g(long j, Object obj) {
        return ((Unsafe) f35431c.f15247i).getLong(obj, j);
    }

    /* JADX INFO: renamed from: h */
    public static Object m10680h(long j, Object obj) {
        return ((Unsafe) f35431c.f15247i).getObject(obj, j);
    }

    /* JADX INFO: renamed from: i */
    public static void m10681i(Throwable th) {
        Logger.getLogger(uc9.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: j */
    public static void m10682j(byte[] bArr, long j, byte b) {
        f35431c.mo5305q1(f35434f + j, bArr, b);
    }

    /* JADX INFO: renamed from: k */
    public static void m10683k(long j, Object obj, byte b) {
        long j2 = (-4) & j;
        int iM10678f = m10678f(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        m10685m((iM10678f & (~(255 << i))) | ((b & 255) << i), j2, obj);
    }

    /* JADX INFO: renamed from: l */
    public static void m10684l(long j, Object obj, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m10685m((m10678f(j2, obj) & (~(255 << i))) | ((b & 255) << i), j2, obj);
    }

    /* JADX INFO: renamed from: m */
    public static void m10685m(int i, long j, Object obj) {
        ((Unsafe) f35431c.f15247i).putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: n */
    public static void m10686n(long j, Object obj, long j2) {
        ((Unsafe) f35431c.f15247i).putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: o */
    public static void m10687o(long j, Object obj, Object obj2) {
        ((Unsafe) f35431c.f15247i).putObject(obj, j, obj2);
    }
}
