package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tc9 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f33726j;

    public tc9(Unsafe unsafe, byte b) {
        this.f33726j = b;
        this.f15247i = unsafe;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: A1 */
    public final boolean mo5278A1() {
        switch (this.f33726j) {
            case 2:
                if (!super.mo5278A1()) {
                    return false;
                }
                try {
                    Class<?> cls = ((Unsafe) this.f15247i).getClass();
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getByte", Object.class, cls2);
                    cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                    cls.getMethod("getBoolean", Object.class, cls2);
                    cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                    cls.getMethod("getFloat", Object.class, cls2);
                    cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                    cls.getMethod("getDouble", Object.class, cls2);
                    cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                    return true;
                } catch (Throwable th) {
                    uc9.m10681i(th);
                    return false;
                }
            default:
                return super.mo5278A1();
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: B1 */
    public final boolean mo5279B1() {
        switch (this.f33726j) {
            case 0:
            case 1:
                return false;
            default:
                Unsafe unsafe = (Unsafe) this.f15247i;
                if (unsafe == null) {
                    return false;
                }
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (uc9.m10675c() == null) {
                        return false;
                    }
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        uc9.m10681i(th);
                        return false;
                    }
                } catch (Throwable th2) {
                    uc9.m10681i(th2);
                    return false;
                }
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: f1 */
    public final boolean mo5294f1(long j, Object obj) {
        switch (this.f33726j) {
            case 0:
                if (uc9.f35435g) {
                    return uc9.m10677e(j, obj);
                }
                return ((byte) ((uc9.m10678f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
            case 1:
                if (uc9.f35435g) {
                    return uc9.m10677e(j, obj);
                }
                return ((byte) ((uc9.m10678f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
            default:
                return ((Unsafe) this.f15247i).getBoolean(obj, j);
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: i1 */
    public final double mo5296i1(long j, Object obj) {
        switch (this.f33726j) {
            case 0:
                return Double.longBitsToDouble(((Unsafe) this.f15247i).getLong(obj, j));
            case 1:
                return Double.longBitsToDouble(((Unsafe) this.f15247i).getLong(obj, j));
            default:
                return ((Unsafe) this.f15247i).getDouble(obj, j);
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: j1 */
    public final float mo5298j1(long j, Object obj) {
        switch (this.f33726j) {
            case 0:
                return Float.intBitsToFloat(((Unsafe) this.f15247i).getInt(obj, j));
            case 1:
                return Float.intBitsToFloat(((Unsafe) this.f15247i).getInt(obj, j));
            default:
                return ((Unsafe) this.f15247i).getFloat(obj, j);
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: p1 */
    public final void mo5304p1(Object obj, long j, boolean z) {
        switch (this.f33726j) {
            case 0:
                if (!uc9.f35435g) {
                    uc9.m10684l(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    uc9.m10683k(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            case 1:
                if (!uc9.f35435g) {
                    uc9.m10684l(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    uc9.m10683k(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                ((Unsafe) this.f15247i).putBoolean(obj, j, z);
                break;
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: q1 */
    public final void mo5305q1(long j, Object obj, byte b) {
        switch (this.f33726j) {
            case 0:
                if (!uc9.f35435g) {
                    uc9.m10684l(j, obj, b);
                } else {
                    uc9.m10683k(j, obj, b);
                }
                break;
            case 1:
                if (!uc9.f35435g) {
                    uc9.m10684l(j, obj, b);
                } else {
                    uc9.m10683k(j, obj, b);
                }
                break;
            default:
                ((Unsafe) this.f15247i).putByte(obj, j, b);
                break;
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: r1 */
    public final void mo5306r1(Object obj, long j, double d) {
        switch (this.f33726j) {
            case 0:
                ((Unsafe) this.f15247i).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            case 1:
                ((Unsafe) this.f15247i).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                ((Unsafe) this.f15247i).putDouble(obj, j, d);
                break;
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: s1 */
    public final void mo5307s1(Object obj, long j, float f) {
        switch (this.f33726j) {
            case 0:
                ((Unsafe) this.f15247i).putInt(obj, j, Float.floatToIntBits(f));
                break;
            case 1:
                ((Unsafe) this.f15247i).putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                ((Unsafe) this.f15247i).putFloat(obj, j, f);
                break;
        }
    }
}
