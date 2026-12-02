package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t44 extends dz0 {

    /* JADX INFO: renamed from: r */
    public final AbstractC0855x0 f33346r;

    /* JADX INFO: renamed from: s */
    public final de7 f33347s;

    public t44(AbstractC0855x0 abstractC0855x0, e44 e44Var) {
        this.f33346r = abstractC0855x0;
        this.f33347s = e44Var.f7102b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: B */
    public final short mo2655B() {
        fb9 fb9Var;
        AbstractC0855x0 abstractC0855x0 = this.f33346r;
        String strM11742n = abstractC0855x0.m11742n();
        try {
            strM11742n.getClass();
            pa9 pa9VarM6938B = lq4.m6938B(10, strM11742n);
            if (pa9VarM6938B != null) {
                int i = pa9VarM6938B.f27050i;
                if (Integer.compareUnsigned(i, 65535) <= 0) {
                    fb9Var = new fb9((short) i);
                } else {
                    fb9Var = null;
                }
            } else {
                fb9Var = null;
            }
            if (fb9Var != null) {
                return fb9Var.f9176i;
            }
            ul8.m10756T(strM11742n);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0855x0.m11731s(abstractC0855x0, tc5.m10166i('\'', "Failed to parse type 'UShort' for input '", strM11742n), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: b */
    public final de7 mo10068b() {
        return this.f33347s;
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: j */
    public final int mo3317j(g48 g48Var) {
        g48Var.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: o */
    public final int mo2669o() {
        AbstractC0855x0 abstractC0855x0 = this.f33346r;
        String strM11742n = abstractC0855x0.m11742n();
        try {
            strM11742n.getClass();
            pa9 pa9VarM6938B = lq4.m6938B(10, strM11742n);
            if (pa9VarM6938B != null) {
                return pa9VarM6938B.f27050i;
            }
            ul8.m10756T(strM11742n);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0855x0.m11731s(abstractC0855x0, tc5.m10166i('\'', "Failed to parse type 'UInt' for input '", strM11742n), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: v */
    public final long mo2676v() {
        AbstractC0855x0 abstractC0855x0 = this.f33346r;
        String strM11742n = abstractC0855x0.m11742n();
        try {
            strM11742n.getClass();
            ua9 ua9VarM6939C = lq4.m6939C(strM11742n);
            if (ua9VarM6939C != null) {
                return ua9VarM6939C.f35363i;
            }
            ul8.m10756T(strM11742n);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0855x0.m11731s(abstractC0855x0, tc5.m10166i('\'', "Failed to parse type 'ULong' for input '", strM11742n), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    @Override // p000.dz0, p000.rz1
    /* JADX INFO: renamed from: z */
    public final byte mo2680z() {
        ka9 ka9Var;
        AbstractC0855x0 abstractC0855x0 = this.f33346r;
        String strM11742n = abstractC0855x0.m11742n();
        try {
            strM11742n.getClass();
            pa9 pa9VarM6938B = lq4.m6938B(10, strM11742n);
            if (pa9VarM6938B != null) {
                int i = pa9VarM6938B.f27050i;
                if (Integer.compareUnsigned(i, 255) <= 0) {
                    ka9Var = new ka9((byte) i);
                } else {
                    ka9Var = null;
                }
            } else {
                ka9Var = null;
            }
            if (ka9Var != null) {
                return ka9Var.f17544i;
            }
            ul8.m10756T(strM11742n);
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0855x0.m11731s(abstractC0855x0, tc5.m10166i('\'', "Failed to parse type 'UByte' for input '", strM11742n), 0, null, 6);
            throw null;
        }
    }
}
