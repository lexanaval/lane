package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zj1 extends f11 {

    /* JADX INFO: renamed from: z */
    public final v01 f43458z;

    public zj1(int i, v01 v01Var, iz0 iz0Var) {
        super(i, iz0Var);
        this.f43458z = v01Var;
        if (v01Var == v01.f36342i) {
            b85.m950t(fk7.m3566a(f11.class).m8338d(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        fr2.m3611j(tc5.m10168k(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // p000.f11
    /* JADX INFO: renamed from: A */
    public final boolean mo3235A() {
        return this.f43458z == v01.f36343j;
    }

    @Override // p000.f11
    /* JADX INFO: renamed from: I */
    public final void mo3242I(f28 f28Var, Object obj) {
        Object objM12982Q = m12982Q(obj, false);
        if (!(objM12982Q instanceof f81)) {
            f28Var.f8763m = dc9.f5870a;
        } else if (objM12982Q instanceof e81) {
            f28Var.f8763m = h11.f12028l;
        } else {
            fr2.m3619r("unreachable");
        }
    }

    /* JADX INFO: renamed from: Q */
    public final Object m12982Q(Object obj, boolean z) {
        v01 v01Var = this.f43458z;
        v01 v01Var2 = v01.f36344k;
        dc9 dc9Var = dc9.f5870a;
        if (v01Var == v01Var2) {
            Object objMo3253d = super.mo3253d(obj);
            if (!(objMo3253d instanceof f81) || (objMo3253d instanceof e81)) {
                return objMo3253d;
            }
        } else {
            Object obj2 = h11.f12020d;
            h81 h81Var = (h81) f11.f8683o.get(this);
            while (true) {
                long andIncrement = f11.f8679k.getAndIncrement(this);
                long j = 1152921504606846975L & andIncrement;
                boolean zM3272x = m3272x(andIncrement, false);
                int i = h11.f12018b;
                long j2 = i;
                long j3 = j / j2;
                int i2 = (int) (j % j2);
                if (h81Var.f41187l != j3) {
                    h81 h81VarM3260k = m3260k(j3, h81Var);
                    if (h81VarM3260k != null) {
                        h81Var = h81VarM3260k;
                    } else if (zM3272x) {
                        return new e81(m3267r());
                    }
                }
                int iM3247N = m3247N(h81Var, i2, obj, j, obj2, zM3272x);
                if (iM3247N == 0) {
                    h81Var.m11569b();
                    return dc9Var;
                }
                if (iM3247N != 1) {
                    if (iM3247N != 2) {
                        if (iM3247N == 3) {
                            fr2.m3619r("unexpected");
                            return null;
                        }
                        if (iM3247N == 4) {
                            if (j < m3266q()) {
                                h81Var.m11569b();
                            }
                            return new e81(m3267r());
                        }
                        if (iM3247N == 5) {
                            h81Var.m11569b();
                        }
                    } else {
                        if (zM3272x) {
                            h81Var.m12395i();
                            return new e81(m3267r());
                        }
                        yk9 yk9Var = obj2 instanceof yk9 ? (yk9) obj2 : null;
                        if (yk9Var != null) {
                            yk9Var.mo3287b(h81Var, i2 + i);
                        }
                        m3256g((h81Var.f41187l * j2) + ((long) i2));
                    }
                }
            }
        }
        return dc9Var;
    }

    @Override // p000.f11, p000.x38
    /* JADX INFO: renamed from: b */
    public final Object mo3251b(nn1 nn1Var, Object obj) throws Throwable {
        if (m12982Q(obj, true) instanceof e81) {
            throw m3267r();
        }
        return dc9.f5870a;
    }

    @Override // p000.f11, p000.x38
    /* JADX INFO: renamed from: d */
    public final Object mo3253d(Object obj) {
        return m12982Q(obj, false);
    }
}
