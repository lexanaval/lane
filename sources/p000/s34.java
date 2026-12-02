package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s34 extends ft4 implements z92, yw3 {

    /* JADX INFO: renamed from: l */
    public b44 f31515l;

    @Override // p000.z92
    /* JADX INFO: renamed from: a */
    public final void mo1627a() {
        s34 s34Var;
        Unsafe unsafe;
        long j;
        b44 b44VarM9571l = m9571l();
        while (true) {
            Object objM882W = b44VarM9571l.m882W();
            if (objM882W instanceof s34) {
                if (objM882W != this) {
                    return;
                }
                pn2 pn2Var = AbstractC0021ak.f948z;
                do {
                    unsafe = t00.f33165a;
                    j = b44.f2057j;
                    if (unsafe.compareAndSwapObject(b44VarM9571l, j, objM882W, pn2Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(b44VarM9571l, j) == objM882W);
            } else {
                if (!(objM882W instanceof yw3) || ((yw3) objM882W).mo6334h() == null) {
                    return;
                }
                while (true) {
                    Object objM3659f = this.m3659f();
                    if (objM3659f instanceof im7) {
                        return;
                    }
                    if (objM3659f == this) {
                        return;
                    }
                    objM3659f.getClass();
                    ft4 ft4Var = (ft4) objM3659f;
                    Unsafe unsafe2 = t00.f33165a;
                    long j2 = ft4.f9981k;
                    im7 im7Var = (im7) unsafe2.getObjectVolatile(ft4Var, j2);
                    if (im7Var == null) {
                        im7Var = new im7(ft4Var);
                        unsafe2.putObjectVolatile(ft4Var, j2, im7Var);
                    }
                    im7 im7Var2 = im7Var;
                    while (true) {
                        Unsafe unsafe3 = t00.f33165a;
                        long j3 = ft4.f9979i;
                        s34Var = this;
                        if (unsafe3.compareAndSwapObject(s34Var, j3, objM3659f, im7Var2)) {
                            ft4Var.m3657d();
                            return;
                        } else if (unsafe3.getObjectVolatile(s34Var, j3) != objM3659f) {
                            break;
                        } else {
                            this = s34Var;
                        }
                    }
                    this = s34Var;
                }
            }
        }
    }

    @Override // p000.yw3
    /* JADX INFO: renamed from: g */
    public final boolean mo6333g() {
        return true;
    }

    @Override // p000.yw3
    /* JADX INFO: renamed from: h */
    public final km5 mo6334h() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final b44 m9571l() {
        b44 b44Var = this.f31515l;
        if (b44Var != null) {
            return b44Var;
        }
        z14.m12800N("job");
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo995m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo996n(Throwable th);

    @Override // p000.ft4
    public final String toString() {
        return getClass().getSimpleName() + '@' + iz1.m5334B(this) + "[job@" + iz1.m5334B(m9571l()) + ']';
    }
}
