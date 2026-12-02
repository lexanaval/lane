package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vu7 implements nn1, bp1 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ long f37595j = t00.f33165a.objectFieldOffset(vu7.class.getDeclaredField("result"));

    /* JADX INFO: renamed from: i */
    public final nn1 f37596i;
    private volatile Object result;

    public vu7(nn1 nn1Var, Object obj) {
        this.f37596i = nn1Var;
        this.result = obj;
    }

    /* JADX INFO: renamed from: b */
    public final Object m11109b() {
        Object obj = this.result;
        ap1 ap1Var = ap1.f1424j;
        if (obj == ap1Var) {
            ap1 ap1Var2 = ap1.f1423i;
            while (true) {
                vu7 vu7Var = this;
                if (t00.f33165a.compareAndSwapObject(vu7Var, f37595j, ap1Var, ap1Var2)) {
                    return ap1.f1423i;
                }
                if (t00.f33165a.getObjectVolatile(vu7Var, f37595j) != ap1Var) {
                    obj = vu7Var.result;
                    break;
                }
                this = vu7Var;
            }
        }
        if (obj == ap1.f1425k) {
            return ap1.f1423i;
        }
        if (obj instanceof oq7) {
            throw ((oq7) obj).f26085i;
        }
        return obj;
    }

    @Override // p000.bp1
    /* JADX INFO: renamed from: e */
    public final bp1 mo1232e() {
        nn1 nn1Var = this.f37596i;
        if (nn1Var instanceof bp1) {
            return (bp1) nn1Var;
        }
        return null;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        vu7 vu7Var;
        Unsafe unsafe;
        long j;
        while (true) {
            Object obj2 = this.result;
            ap1 ap1Var = ap1.f1424j;
            if (obj2 == ap1Var) {
                while (true) {
                    Unsafe unsafe2 = t00.f33165a;
                    long j2 = f37595j;
                    vu7Var = this;
                    if (!unsafe2.compareAndSwapObject(vu7Var, j2, ap1Var, obj)) {
                        if (unsafe2.getObjectVolatile(vu7Var, j2) != ap1Var) {
                            break;
                        } else {
                            this = vu7Var;
                        }
                    } else {
                        return;
                    }
                }
            } else {
                vu7Var = this;
                ap1 ap1Var2 = ap1.f1423i;
                if (obj2 != ap1Var2) {
                    fr2.m3619r("Already resumed");
                    return;
                }
                ap1 ap1Var3 = ap1.f1425k;
                do {
                    unsafe = t00.f33165a;
                    j = f37595j;
                    if (unsafe.compareAndSwapObject(vu7Var, j, ap1Var2, ap1Var3)) {
                        vu7Var.f37596i.mo913k(obj);
                        return;
                    }
                } while (unsafe.getObjectVolatile(vu7Var, j) == ap1Var2);
            }
            this = vu7Var;
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return this.f37596i.mo914q();
    }

    public final String toString() {
        return "SafeContinuation for " + this.f37596i;
    }
}
