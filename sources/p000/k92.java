package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k92 extends rx7 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f17450n = t00.f33165a.objectFieldOffset(k92.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // p000.rx7, p000.b44
    /* JADX INFO: renamed from: h */
    public final void mo893h(Object obj) throws i92 {
        mo908x(obj);
    }

    @Override // p000.rx7, p000.b44
    /* JADX INFO: renamed from: x */
    public final void mo908x(Object obj) throws i92 {
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f17450n;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    jo7.m5788K(iz1.m5335C(this.f31288m), iz1.m5340J(obj));
                    return;
                } else {
                    fr2.m3619r("Already resumed");
                    return;
                }
            }
            k92 k92Var = this;
            if (unsafe.compareAndSwapInt(k92Var, j, 0, 2)) {
                return;
            } else {
                this = k92Var;
            }
        }
    }
}
