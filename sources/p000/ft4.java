package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ft4 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ long f9979i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ long f9980j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ long f9981k;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f9979i = unsafe.objectFieldOffset(ft4.class.getDeclaredField("_next$volatile"));
        f9980j = unsafe.objectFieldOffset(ft4.class.getDeclaredField("_prev$volatile"));
        f9981k = unsafe.objectFieldOffset(ft4.class.getDeclaredField("_removedRef$volatile"));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3656c(ft4 ft4Var, int i) {
        ft4 ft4Var2;
        ft4 ft4Var3;
        while (true) {
            ft4 ft4VarM3661j = this.m3661j();
            if (ft4VarM3661j instanceof dp4) {
                return (((dp4) ft4VarM3661j).f6490l & i) == 0 && ft4VarM3661j.m3656c(ft4Var, i);
            }
            Unsafe unsafe = t00.f33165a;
            unsafe.putObjectVolatile(ft4Var, f9980j, ft4VarM3661j);
            long j = f9979i;
            unsafe.putObjectVolatile(ft4Var, j, this);
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                ft4Var2 = this;
                ft4Var3 = ft4Var;
                if (unsafe2.compareAndSwapObject(ft4VarM3661j, f9979i, ft4Var2, ft4Var3)) {
                    ft4Var3.m3658e(ft4Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(ft4VarM3661j, j) != ft4Var2) {
                    break;
                }
                this = ft4Var2;
                ft4Var = ft4Var3;
            }
            this = ft4Var2;
            ft4Var = ft4Var3;
        }
    }

    /* JADX INFO: renamed from: d */
    public final ft4 m3657d() {
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f9980j;
            ft4 ft4Var = (ft4) unsafe.getObjectVolatile(this, j);
            ft4 ft4Var2 = null;
            ft4 ft4Var3 = ft4Var;
            while (true) {
                if (ft4Var3 == null) {
                    px7.m8567c();
                    return null;
                }
                Unsafe unsafe2 = t00.f33165a;
                long j2 = f9979i;
                Object objectVolatile = unsafe2.getObjectVolatile(ft4Var3, j2);
                if (objectVolatile == this) {
                    if (ft4Var != ft4Var3) {
                        while (true) {
                            Unsafe unsafe3 = t00.f33165a;
                            ft4 ft4Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(ft4Var4, f9980j, ft4Var, ft4Var3);
                            ft4 ft4Var5 = ft4Var;
                            this = ft4Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != ft4Var5) {
                                    break;
                                }
                                this = this;
                                ft4Var = ft4Var5;
                            }
                        }
                    }
                    return ft4Var3;
                }
                ft4Var = ft4Var;
                this = this;
                if (this.mo3662k()) {
                    return null;
                }
                if (!(objectVolatile instanceof im7)) {
                    objectVolatile.getClass();
                    ft4Var2 = ft4Var3;
                    ft4Var3 = (ft4) objectVolatile;
                } else if (ft4Var2 != null) {
                    ft4 ft4Var6 = ((im7) objectVolatile).f14820a;
                    while (true) {
                        ft4 ft4Var7 = ft4Var3;
                        Unsafe unsafe4 = t00.f33165a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(ft4Var2, f9979i, ft4Var7, ft4Var6);
                        ft4Var3 = ft4Var7;
                        if (zCompareAndSwapObject2) {
                            ft4Var3 = ft4Var2;
                            ft4Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(ft4Var2, j2) != ft4Var3) {
                            break;
                        }
                    }
                } else {
                    if (ft4Var3 == null) {
                        px7.m8567c();
                        return null;
                    }
                    ft4Var3 = (ft4) unsafe2.getObjectVolatile(ft4Var3, j);
                }
            }
            this = this;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3658e(ft4 ft4Var) {
        ft4 ft4Var2;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f9980j;
            ft4 ft4Var3 = (ft4) unsafe.getObjectVolatile(ft4Var, j);
            if (this.m3659f() != ft4Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                ft4Var2 = this;
                ft4 ft4Var4 = ft4Var;
                if (unsafe2.compareAndSwapObject(ft4Var4, f9980j, ft4Var3, ft4Var2)) {
                    if (ft4Var2.mo3662k()) {
                        ft4Var4.m3657d();
                        return;
                    }
                    return;
                } else {
                    ft4Var = ft4Var4;
                    if (unsafe2.getObjectVolatile(ft4Var4, j) != ft4Var3) {
                        break;
                    } else {
                        this = ft4Var2;
                    }
                }
            }
            this = ft4Var2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Object m3659f() {
        return t00.f33165a.getObjectVolatile(this, f9979i);
    }

    /* JADX INFO: renamed from: i */
    public final ft4 m3660i() {
        Object objM3659f = m3659f();
        im7 im7Var = objM3659f instanceof im7 ? (im7) objM3659f : null;
        if (im7Var != null) {
            return im7Var.f14820a;
        }
        objM3659f.getClass();
        return (ft4) objM3659f;
    }

    /* JADX INFO: renamed from: j */
    public final ft4 m3661j() {
        ft4 ft4VarM3657d = m3657d();
        if (ft4VarM3657d != null) {
            return ft4VarM3657d;
        }
        Unsafe unsafe = t00.f33165a;
        long j = f9980j;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ft4 ft4Var = (ft4) objectVolatile;
            if (!ft4Var.mo3662k()) {
                return ft4Var;
            }
            objectVolatile = t00.f33165a.getObjectVolatile(ft4Var, j);
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean mo3662k() {
        return m3659f() instanceof im7;
    }

    public String toString() {
        return new uf4(this, iz1.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1, (byte) 3) + '@' + iz1.m5334B(this);
    }
}
