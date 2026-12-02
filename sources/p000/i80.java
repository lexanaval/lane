package p000;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i80 extends lx5 implements yl7 {

    /* JADX INFO: renamed from: C */
    public static final x50 f14040C = new x50((byte) 2);

    /* JADX INFO: renamed from: A */
    public final mg8 f14041A;

    /* JADX INFO: renamed from: B */
    public final se7 f14042B;

    /* JADX INFO: renamed from: p */
    public fc1 f14045p;

    /* JADX INFO: renamed from: q */
    public boolean f14046q;

    /* JADX INFO: renamed from: r */
    public xf8 f14047r;

    /* JADX INFO: renamed from: t */
    public zo1 f14049t;

    /* JADX INFO: renamed from: u */
    public y73 f14050u;

    /* JADX INFO: renamed from: x */
    public l80 f14053x;

    /* JADX INFO: renamed from: y */
    public c80 f14054y;

    /* JADX INFO: renamed from: z */
    public final mg8 f14055z;

    /* JADX INFO: renamed from: n */
    public final ky5 f14043n = i15.m4847q(null);

    /* JADX INFO: renamed from: o */
    public float f14044o = 1.0f;

    /* JADX INFO: renamed from: s */
    public long f14048s = 9205357640488583168L;

    /* JADX INFO: renamed from: v */
    public um1 f14051v = tm1.f34372b;

    /* JADX INFO: renamed from: w */
    public byte f14052w = 1;

    public i80(c80 c80Var) {
        this.f14054y = c80Var;
        this.f14055z = a25.m51e(c80Var);
        mg8 mg8VarM51e = a25.m51e(d80.f5647a);
        this.f14041A = mg8VarM51e;
        this.f14042B = ni0.m7572t(mg8VarM51e);
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: a */
    public final void mo1110a() {
        xf8 xf8Var = this.f14047r;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f14047r = null;
        Object objM4910k = m4910k();
        yl7 yl7Var = objM4910k instanceof yl7 ? (yl7) objM4910k : null;
        if (yl7Var != null) {
            yl7Var.mo1110a();
        }
        this.f14046q = false;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: b */
    public final void mo1111b() {
        xf8 xf8Var = this.f14047r;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f14047r = null;
        Object objM4910k = m4910k();
        yl7 yl7Var = objM4910k instanceof yl7 ? (yl7) objM4910k : null;
        if (yl7Var != null) {
            yl7Var.mo1111b();
        }
        this.f14046q = false;
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: c */
    public final void mo1112c() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objM4910k = m4910k();
            yl7 yl7Var = objM4910k instanceof yl7 ? (yl7) objM4910k : null;
            if (yl7Var != null) {
                yl7Var.mo1112c();
            }
            m4911l();
            this.f14046q = true;
        } finally {
            Trace.endSection();
        }
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: d */
    public final boolean mo710d(float f) {
        this.f14044o = f;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: e */
    public final boolean mo711e(fc1 fc1Var) {
        this.f14045p = fc1Var;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: i */
    public final long mo713i() {
        lx5 lx5VarM4910k = m4910k();
        if (lx5VarM4910k != null) {
            return lx5VarM4910k.mo713i();
        }
        return 9205357640488583168L;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        long jMo7155h = md2Var.mo7155h();
        if (!ib8.m4952a(this.f14048s, jMo7155h)) {
            this.f14048s = jMo7155h;
        }
        lx5 lx5VarM4910k = m4910k();
        if (lx5VarM4910k != null) {
            lx5VarM4910k.m7001g(md2Var, md2Var.mo7155h(), this.f14044o, this.f14045p);
        }
    }

    /* JADX INFO: renamed from: k */
    public final lx5 m4910k() {
        return (lx5) this.f14043n.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final void m4911l() {
        c80 c80Var = this.f14054y;
        if (c80Var == null) {
            return;
        }
        zo1 zo1Var = this.f14049t;
        if (zo1Var == null) {
            z14.m12800N("scope");
            throw null;
        }
        C0177ep c0177ep = new C0177ep(this, c80Var, null, (byte) 2);
        qo1 qo1VarMo672f = zo1Var.mo672f();
        int i = nh9.f23840b;
        oo1 oo1VarMo89O = qo1VarMo672f.mo89O(fv7.f10078I);
        so1 so1Var = oo1VarMo89O instanceof so1 ? (so1) oo1VarMo89O : null;
        cp1 cp1Var = cp1.f4897l;
        xf8 xf8VarM2775F = (so1Var == null || so1Var.equals(p92.f26969b)) ? e65.m2775F(zo1Var, p92.f26969b, cp1Var, c0177ep) : e65.m2775F(iz1.m5358e(new a32(zo1Var.mo672f())), new b32(so1Var), cp1Var, c0177ep);
        xf8 xf8Var = this.f14047r;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f14047r = xf8VarM2775F;
    }

    /* JADX INFO: renamed from: m */
    public final void m4912m(c80 c80Var) {
        if (z14.m12812k(this.f14054y, c80Var)) {
            return;
        }
        this.f14054y = c80Var;
        if (c80Var == null) {
            xf8 xf8Var = this.f14047r;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f14047r = null;
        } else if (this.f14046q) {
            m4911l();
        }
        if (c80Var != null) {
            this.f14055z.m7181m(null, c80Var);
        }
    }

    /* JADX INFO: renamed from: n */
    public final br3 m4913n(br3 br3Var, boolean z) {
        yq3 yq3VarM1310a = br3.m1310a(br3Var);
        yq3VarM1310a.f42226d = new d65(br3Var, this, (byte) 3);
        ar3 ar3Var = br3Var.f3174r;
        if (ar3Var.f1529g == null) {
            yq3VarM1310a.f42237o = qb8.f28581g;
        }
        if (ar3Var.f1530h == null) {
            um1 um1Var = this.f14051v;
            int i = nh9.f23840b;
            yq3VarM1310a.f42238p = (z14.m12812k(um1Var, tm1.f34372b) || z14.m12812k(um1Var, tm1.f34374d)) ? dx7.f6866j : dx7.f6865i;
        }
        if (ar3Var.f1531i == null) {
            yq3VarM1310a.f42239q = tu6.f34696j;
        }
        if (z) {
            tn2 tn2Var = tn2.f34412i;
            yq3VarM1310a.f42231i = tn2Var;
            yq3VarM1310a.f42232j = tn2Var;
            yq3VarM1310a.f42233k = tn2Var;
        }
        return yq3VarM1310a.m12708a();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    public final void m4914o(h80 h80Var) {
        ir3 ir3Var;
        lx5 lx5VarMo2273a;
        y73 y73Var;
        Object objMo2273a;
        yl7 yl7Var;
        yl7 yl7Var2;
        mg8 mg8Var = this.f14041A;
        h80 h80Var2 = (h80) mg8Var.getValue();
        mg8Var.m7180l(h80Var);
        um1 um1Var = this.f14051v;
        if (!(h80Var instanceof g80)) {
            if (h80Var instanceof e80) {
                ir3Var = ((e80) h80Var).f7300b;
            } else {
                lx5VarMo2273a = null;
            }
            if (lx5VarMo2273a == null) {
                lx5VarMo2273a = h80Var.mo2273a();
            }
            this.f14043n.setValue(lx5VarMo2273a);
            if (h80Var2.mo2273a() != h80Var.mo2273a()) {
                objMo2273a = h80Var2.mo2273a();
                if (objMo2273a instanceof yl7) {
                    yl7Var = (yl7) objMo2273a;
                } else {
                    yl7Var = null;
                }
                if (yl7Var != null) {
                    yl7Var.mo1111b();
                }
                Object objMo2273a2 = h80Var.mo2273a();
                yl7Var2 = objMo2273a2 instanceof yl7 ? (yl7) objMo2273a2 : null;
                if (yl7Var2 != null) {
                    yl7Var2.mo1112c();
                }
            }
            y73Var = this.f14050u;
            if (y73Var != null) {
                y73Var.mo37c(h80Var);
            }
        }
        ir3Var = ((g80) h80Var).f10691b;
        z79 z79VarMo5844a = ((v79) C0863x8.m11932G(ir3Var.mo2061b(), er3.f8258a)).mo5844a(ir3Var);
        if (z79VarMo5844a instanceof kt1) {
            lx5 lx5VarMo2273a2 = h80Var2.mo2273a();
            if (!(h80Var2 instanceof f80)) {
                lx5VarMo2273a2 = null;
            }
            lx5 lx5VarMo2273a3 = h80Var.mo2273a();
            C0769up c0769up = re2.f30351j;
            lx5VarMo2273a = new it1(lx5VarMo2273a2, lx5VarMo2273a3, um1Var, C0823w5.m11359V(((kt1) z79VarMo5844a).f18562b, ve2.MILLISECONDS), ((ir3Var instanceof wn8) && ((wn8) ir3Var).f39011g) ? false : true, ((Boolean) C0863x8.m11932G(ir3Var.mo2061b(), jo7.f16539m)).booleanValue());
        } else {
            lx5VarMo2273a = null;
        }
        if (lx5VarMo2273a == null) {
            lx5VarMo2273a = h80Var.mo2273a();
        }
        this.f14043n.setValue(lx5VarMo2273a);
        if (h80Var2.mo2273a() != h80Var.mo2273a()) {
            objMo2273a = h80Var2.mo2273a();
            if (objMo2273a instanceof yl7) {
                yl7Var = (yl7) objMo2273a;
            } else {
                yl7Var = null;
            }
            if (yl7Var != null) {
                yl7Var.mo1111b();
            }
            Object objMo2273a3 = h80Var.mo2273a();
            if (objMo2273a3 instanceof yl7) {
            }
            if (yl7Var2 != null) {
                yl7Var2.mo1112c();
            }
        }
        y73Var = this.f14050u;
        if (y73Var != null) {
            y73Var.mo37c(h80Var);
        }
    }
}
