package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class id8 implements qw2 {

    /* JADX INFO: renamed from: a */
    public final ld8 f14405a;

    /* JADX INFO: renamed from: b */
    public final kz1 f14406b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0181et f14407c;

    /* JADX INFO: renamed from: d */
    public final c92 f14408d = py7.f28135b;

    public id8(ld8 ld8Var, kz1 kz1Var, InterfaceC0181et interfaceC0181et) {
        this.f14405a = ld8Var;
        this.f14406b = kz1Var;
        this.f14407c = interfaceC0181et;
    }

    @Override // p000.qw2
    /* JADX INFO: renamed from: a */
    public final Object mo4721a(iy7 iy7Var, float f, nn1 nn1Var) {
        return m5040c(iy7Var, f, jo7.f16542p, (pn1) nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5039b(iy7 iy7Var, float f, y73 y73Var, pn1 pn1Var) {
        dd8 dd8Var;
        y73 y73Var2;
        if (pn1Var instanceof dd8) {
            dd8Var = (dd8) pn1Var;
            int i = dd8Var.f5927o;
            if ((i & Integer.MIN_VALUE) != 0) {
                dd8Var.f5927o = i - Integer.MIN_VALUE;
            } else {
                dd8Var = new dd8(this, pn1Var);
            }
        } else {
            dd8Var = new dd8(this, pn1Var);
        }
        Object objM2782O = dd8Var.f5925m;
        int i2 = dd8Var.f5927o;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            fd8 fd8Var = new fd8(this, f, y73Var, iy7Var, null);
            dd8Var.f5924l = y73Var;
            dd8Var.f5927o = 1;
            objM2782O = e65.m2782O(this.f14408d, fd8Var, dd8Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM2782O == ap1Var) {
                return ap1Var;
            }
            y73Var2 = y73Var;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y73Var2 = dd8Var.f5924l;
            yy4.m12769w(objM2782O);
        }
        C0070bt c0070bt = (C0070bt) objM2782O;
        y73Var2.mo37c(new Float(0.0f));
        return c0070bt;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m5040c(iy7 iy7Var, float f, y73 y73Var, pn1 pn1Var) {
        gd8 gd8Var;
        if (pn1Var instanceof gd8) {
            gd8Var = (gd8) pn1Var;
            int i = gd8Var.f10952n;
            if ((i & Integer.MIN_VALUE) != 0) {
                gd8Var.f10952n = i - Integer.MIN_VALUE;
            } else {
                gd8Var = new gd8(this, pn1Var);
            }
        } else {
            gd8Var = new gd8(this, pn1Var);
        }
        Object objM5039b = gd8Var.f10950l;
        int i2 = gd8Var.f10952n;
        if (i2 == 0) {
            yy4.m12769w(objM5039b);
            gd8Var.f10952n = 1;
            objM5039b = m5039b(iy7Var, f, y73Var, gd8Var);
            Object obj = ap1.f1423i;
            if (objM5039b == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM5039b);
        }
        C0070bt c0070bt = (C0070bt) objM5039b;
        return new Float(c0070bt.f3213a.floatValue() != 0.0f ? ((Number) c0070bt.f3214b.m4292a()).floatValue() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: d */
    public final Object m5041d(iy7 iy7Var, float f, float f2, ed8 ed8Var, pn1 pn1Var) {
        hd8 hd8Var;
        if (pn1Var instanceof hd8) {
            hd8Var = (hd8) pn1Var;
            int i = hd8Var.f12589n;
            if ((i & Integer.MIN_VALUE) != 0) {
                hd8Var.f12589n = i - Integer.MIN_VALUE;
            } else {
                hd8Var = new hd8(this, pn1Var);
            }
        } else {
            hd8Var = new hd8(this, pn1Var);
        }
        hd8 hd8Var2 = hd8Var;
        Object objMo799e = hd8Var2.f12587l;
        int i2 = hd8Var2.f12589n;
        if (i2 == 0) {
            yy4.m12769w(objMo799e);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return C0860x5.m11848a(f, f2, 28);
            }
            hd8Var2.f12589n = 1;
            kz1 kz1Var = this.f14406b;
            objMo799e = (Math.abs(dz0.m2633M(kz1Var, 0.0f, f2)) >= Math.abs(f) ? new vk1(kz1Var) : new b0a(this.f14407c)).mo799e(iy7Var, new Float(f), new Float(f2), ed8Var, hd8Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objMo799e == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objMo799e);
        }
        return ((C0070bt) objMo799e).f3214b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof id8)) {
            return false;
        }
        id8 id8Var = (id8) obj;
        return z14.m12812k(id8Var.f14407c, this.f14407c) && z14.m12812k(id8Var.f14406b, this.f14406b) && id8Var.f14405a.equals(this.f14405a);
    }

    public final int hashCode() {
        return this.f14405a.hashCode() + ((this.f14406b.hashCode() + (this.f14407c.hashCode() * 31)) * 31);
    }
}
