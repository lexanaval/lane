package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w01 implements yk9 {

    /* JADX INFO: renamed from: i */
    public Object f37890i = h11.f12032p;

    /* JADX INFO: renamed from: j */
    public t61 f37891j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ f11 f37892k;

    public w01(f11 f11Var) {
        this.f37892k = f11Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m11229a(nn1 nn1Var) {
        h81 h81VarM3259j;
        Object obj = this.f37890i;
        boolean z = true;
        if (obj == h11.f12032p || obj == h11.f12028l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11.f8684p;
            f11 f11Var = this.f37892k;
            h81 h81Var = (h81) atomicReferenceFieldUpdater.get(f11Var);
            while (!f11Var.m3273y()) {
                long andIncrement = f11.f8680l.getAndIncrement(f11Var);
                long j = h11.f12018b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (h81Var.f41187l != j2) {
                    h81VarM3259j = f11Var.m3259j(j2, h81Var);
                    if (h81VarM3259j == null) {
                        continue;
                    }
                } else {
                    h81VarM3259j = h81Var;
                }
                Object objM3246M = f11Var.m3246M(h81VarM3259j, i, andIncrement, null);
                jl9 jl9Var = h11.f12029m;
                if (objM3246M == jl9Var) {
                    fr2.m3619r("unreachable");
                    return null;
                }
                jl9 jl9Var2 = h11.f12031o;
                if (objM3246M == jl9Var2) {
                    if (andIncrement < f11Var.m3269t()) {
                        h81VarM3259j.m11569b();
                    }
                    h81Var = h81VarM3259j;
                } else {
                    if (objM3246M == h11.f12030n) {
                        f11 f11Var2 = this.f37892k;
                        t61 t61VarM739C = b04.m739C(iz1.m5335C(nn1Var));
                        try {
                            this.f37891j = t61VarM739C;
                            Object objM3246M2 = f11Var2.m3246M(h81VarM3259j, i, andIncrement, this);
                            if (objM3246M2 != jl9Var) {
                                if (objM3246M2 == jl9Var2) {
                                    if (andIncrement < f11Var2.m3269t()) {
                                        h81VarM3259j.m11569b();
                                    }
                                    h81 h81Var2 = (h81) f11.f8684p.get(f11Var2);
                                    while (true) {
                                        if (f11Var2.m3273y()) {
                                            t61 t61Var = this.f37891j;
                                            t61Var.getClass();
                                            this.f37891j = null;
                                            this.f37890i = h11.f12028l;
                                            Throwable thM3263n = f11Var.m3263n();
                                            if (thM3263n != null) {
                                                t61Var.mo913k(new oq7(thM3263n));
                                                break;
                                            }
                                            t61Var.mo913k(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = f11.f8680l.getAndIncrement(f11Var2);
                                        long j3 = h11.f12018b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (h81Var2.f41187l != j4) {
                                            h81 h81VarM3259j2 = f11Var2.m3259j(j4, h81Var2);
                                            if (h81VarM3259j2 != null) {
                                                h81Var2 = h81VarM3259j2;
                                            } else {
                                                continue;
                                            }
                                        }
                                        Object objM3246M3 = f11Var2.m3246M(h81Var2, i2, andIncrement2, this);
                                        if (objM3246M3 == h11.f12029m) {
                                            mo3287b(h81Var2, i2);
                                            break;
                                        }
                                        if (objM3246M3 == h11.f12031o) {
                                            if (andIncrement2 < f11Var2.m3269t()) {
                                                h81Var2.m11569b();
                                            }
                                        } else {
                                            if (objM3246M3 == h11.f12030n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            h81Var2.m11569b();
                                            this.f37890i = objM3246M3;
                                        }
                                    }
                                } else {
                                    h81VarM3259j.m11569b();
                                    this.f37890i = objM3246M2;
                                }
                                this.f37891j = null;
                                t61VarM739C.mo9635r(Boolean.TRUE, null);
                                break;
                            }
                            mo3287b(h81VarM3259j, i);
                            return t61VarM739C.m10086t();
                        } catch (Throwable th) {
                            t61VarM739C.m10077D();
                            throw th;
                        }
                    }
                    h81VarM3259j.m11569b();
                    this.f37890i = objM3246M;
                }
            }
            this.f37890i = h11.f12028l;
            Throwable thM3263n2 = f11Var.m3263n();
            if (thM3263n2 != null) {
                int i3 = vf8.f37009a;
                throw thM3263n2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000.yk9
    /* JADX INFO: renamed from: b */
    public final void mo3287b(y18 y18Var, int i) {
        t61 t61Var = this.f37891j;
        if (t61Var != null) {
            t61Var.mo3287b(y18Var, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m11230c() throws Throwable {
        Object obj = this.f37890i;
        jl9 jl9Var = h11.f12032p;
        if (obj == jl9Var) {
            fr2.m3619r("`hasNext()` has not been invoked");
            return null;
        }
        this.f37890i = jl9Var;
        if (obj != h11.f12028l) {
            return obj;
        }
        Throwable thM3265p = this.f37892k.m3265p();
        int i = vf8.f37009a;
        throw thM3265p;
    }
}
