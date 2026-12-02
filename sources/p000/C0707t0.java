package p000;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: t0 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0707t0 extends x11 {

    /* JADX INFO: renamed from: A */
    public static final long f33159A;

    /* JADX INFO: renamed from: v */
    public static final Unsafe f33160v;

    /* JADX INFO: renamed from: w */
    public static final long f33161w;

    /* JADX INFO: renamed from: x */
    public static final long f33162x;

    /* JADX INFO: renamed from: y */
    public static final long f33163y;

    /* JADX INFO: renamed from: z */
    public static final long f33164z;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                b85.m943m("Could not initialize intrinsics", e.getCause());
                return;
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C0670s0((byte) 0));
        }
        try {
            f33162x = unsafe.objectFieldOffset(AbstractC0781v0.class.getDeclaredField("k"));
            f33161w = unsafe.objectFieldOffset(AbstractC0781v0.class.getDeclaredField("j"));
            f33163y = unsafe.objectFieldOffset(AbstractC0781v0.class.getDeclaredField("i"));
            f33164z = unsafe.objectFieldOffset(C0744u0.class.getDeclaredField("a"));
            f33159A = unsafe.objectFieldOffset(C0744u0.class.getDeclaredField("b"));
            f33160v = unsafe;
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: G */
    public final void mo7381G(C0744u0 c0744u0, C0744u0 c0744u1) {
        f33160v.putObject(c0744u0, f33159A, c0744u1);
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: H */
    public final void mo7382H(C0744u0 c0744u0, Thread thread) {
        f33160v.putObject(c0744u0, f33164z, thread);
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: k */
    public final boolean mo7383k(AbstractC0781v0 abstractC0781v0, C0447m0 c0447m0, C0447m0 c0447m1) {
        while (true) {
            Unsafe unsafe = f33160v;
            long j = f33161w;
            AbstractC0781v0 abstractC0781v1 = abstractC0781v0;
            C0447m0 c0447m2 = c0447m0;
            C0447m0 c0447m3 = c0447m1;
            if (unsafe.compareAndSwapObject(abstractC0781v1, j, c0447m2, c0447m3)) {
                return true;
            }
            if (unsafe.getObject(abstractC0781v1, j) != c0447m2) {
                return false;
            }
            abstractC0781v0 = abstractC0781v1;
            c0447m0 = c0447m2;
            c0447m1 = c0447m3;
        }
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: l */
    public final boolean mo7384l(AbstractC0781v0 abstractC0781v0, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = f33160v;
            long j = f33163y;
            AbstractC0781v0 abstractC0781v1 = abstractC0781v0;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(abstractC0781v1, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(abstractC0781v1, j) != obj3) {
                return false;
            }
            abstractC0781v0 = abstractC0781v1;
            obj = obj3;
            obj2 = obj4;
        }
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: m */
    public final boolean mo7385m(AbstractC0781v0 abstractC0781v0, C0744u0 c0744u0, C0744u0 c0744u1) {
        while (true) {
            Unsafe unsafe = f33160v;
            long j = f33162x;
            AbstractC0781v0 abstractC0781v1 = abstractC0781v0;
            C0744u0 c0744u2 = c0744u0;
            C0744u0 c0744u3 = c0744u1;
            if (unsafe.compareAndSwapObject(abstractC0781v1, j, c0744u2, c0744u3)) {
                return true;
            }
            if (unsafe.getObject(abstractC0781v1, j) != c0744u2) {
                return false;
            }
            abstractC0781v0 = abstractC0781v1;
            c0744u0 = c0744u2;
            c0744u1 = c0744u3;
        }
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: w */
    public final C0447m0 mo7386w(AbstractC0781v0 abstractC0781v0) {
        C0447m0 c0447m0;
        C0447m0 c0447m1 = C0447m0.f20620d;
        do {
            c0447m0 = abstractC0781v0.f36340j;
            if (c0447m1 == c0447m0) {
                break;
            }
        } while (!mo7383k(abstractC0781v0, c0447m0, c0447m1));
        return c0447m0;
    }

    @Override // p000.x11
    /* JADX INFO: renamed from: x */
    public final C0744u0 mo7387x(AbstractC0781v0 abstractC0781v0) {
        C0744u0 c0744u0;
        C0744u0 c0744u1 = C0744u0.f34920c;
        do {
            c0744u0 = abstractC0781v0.f36341k;
            if (c0744u1 == c0744u0) {
                break;
            }
        } while (!mo7385m(abstractC0781v0, c0744u0, c0744u1));
        return c0744u0;
    }
}
