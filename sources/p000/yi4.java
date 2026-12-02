package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yi4 implements uy7 {

    /* JADX INFO: renamed from: y */
    public static final d65 f41911y = qp4.m8864w(new ui4((byte) 0), new m84((byte) 23));

    /* JADX INFO: renamed from: a */
    public final c12 f41912a;

    /* JADX INFO: renamed from: b */
    public boolean f41913b;

    /* JADX INFO: renamed from: c */
    public ri4 f41914c;

    /* JADX INFO: renamed from: d */
    public boolean f41915d;

    /* JADX INFO: renamed from: e */
    public final fg4 f41916e;

    /* JADX INFO: renamed from: f */
    public final ky5 f41917f;

    /* JADX INFO: renamed from: g */
    public final ee5 f41918g;

    /* JADX INFO: renamed from: h */
    public float f41919h;

    /* JADX INFO: renamed from: i */
    public boolean f41920i;

    /* JADX INFO: renamed from: j */
    public final i22 f41921j;

    /* JADX INFO: renamed from: k */
    public final boolean f41922k;

    /* JADX INFO: renamed from: l */
    public te4 f41923l;

    /* JADX INFO: renamed from: m */
    public final jg4 f41924m;

    /* JADX INFO: renamed from: n */
    public final lh0 f41925n;

    /* JADX INFO: renamed from: o */
    public final gh4 f41926o;

    /* JADX INFO: renamed from: p */
    public final rg2 f41927p;

    /* JADX INFO: renamed from: q */
    public final xh4 f41928q;

    /* JADX INFO: renamed from: r */
    public final jl9 f41929r;

    /* JADX INFO: renamed from: s */
    public final uh4 f41930s;

    /* JADX INFO: renamed from: t */
    public final ef5 f41931t;

    /* JADX INFO: renamed from: u */
    public final ky5 f41932u;

    /* JADX INFO: renamed from: v */
    public final ky5 f41933v;

    /* JADX INFO: renamed from: w */
    public final ef5 f41934w;

    /* JADX INFO: renamed from: x */
    public final dz3 f41935x;

    public yi4(int i, int i2) {
        c12 c12Var = new c12();
        c12Var.f3526a = -1;
        c12Var.f3528c = -1;
        this.f41912a = c12Var;
        this.f41916e = new fg4(i, i2, (byte) 1);
        this.f41917f = new ky5(aj4.f884a, ko3.f18341A);
        this.f41918g = new ee5();
        this.f41921j = new i22(new ik2(this, (byte) 1));
        this.f41922k = true;
        this.f41924m = new jg4(this, (byte) 1);
        this.f41925n = new lh0();
        this.f41926o = new gh4();
        this.f41927p = new rg2((byte) 12);
        this.f41928q = new xh4(new xz2(this, i));
        this.f41929r = new jl9(this, (byte) 14);
        this.f41930s = new uh4();
        this.f41931t = yy4.m12757k();
        Boolean bool = Boolean.FALSE;
        this.f41932u = i15.m4847q(bool);
        this.f41933v = i15.m4847q(bool);
        this.f41934w = yy4.m12757k();
        this.f41935x = new dz3((byte) 15);
    }

    /* JADX INFO: renamed from: m */
    public static Object m12641m(yi4 yi4Var, int i, pn1 pn1Var) {
        yi4Var.getClass();
        Object objMo2591b = yi4Var.mo2591b(nf5.f23753i, new lg4(yi4Var, i, null, (byte) 1), pn1Var);
        return objMo2591b == ap1.f1423i ? objMo2591b : dc9.f5870a;
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: a */
    public final boolean mo2590a() {
        return this.f41921j.mo2590a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r6.f41921j.mo2591b(r7, r8, r0) == r5) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.uy7
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo2591b(p000.nf5 r7, p000.m83 r8, p000.nn1 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p000.xi4
            if (r0 == 0) goto L13
            r0 = r9
            xi4 r0 = (p000.xi4) r0
            int r1 = r0.f40369p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40369p = r1
            goto L18
        L13:
            xi4 r0 = new xi4
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f40367n
            int r1 = r0.f40369p
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            p000.yy4.m12769w(r9)
            goto L69
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            return r2
        L31:
            zo8 r7 = r0.f40366m
            r8 = r7
            m83 r8 = (p000.m83) r8
            nf5 r7 = r0.f40365l
            p000.yy4.m12769w(r9)
            goto L5a
        L3c:
            p000.yy4.m12769w(r9)
            ky5 r9 = r6.f41917f
            java.lang.Object r9 = r9.getValue()
            ri4 r1 = p000.aj4.f884a
            if (r9 != r1) goto L5a
            r0.f40365l = r7
            r9 = r8
            zo8 r9 = (p000.zo8) r9
            r0.f40366m = r9
            r0.f40369p = r4
            lh0 r9 = r6.f41925n
            java.lang.Object r9 = r9.m6815f(r0)
            if (r9 == r5) goto L68
        L5a:
            r0.f40365l = r2
            r0.f40366m = r2
            r0.f40369p = r3
            i22 r6 = r6.f41921j
            java.lang.Object r6 = r6.mo2591b(r7, r8, r0)
            if (r6 != r5) goto L69
        L68:
            return r5
        L69:
            dc9 r6 = p000.dc9.f5870a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.yi4.mo2591b(nf5, m83, nn1):java.lang.Object");
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: c */
    public final boolean mo2592c() {
        return ((Boolean) this.f41933v.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: d */
    public final boolean mo2593d() {
        return ((Boolean) this.f41932u.getValue()).booleanValue();
    }

    @Override // p000.uy7
    /* JADX INFO: renamed from: e */
    public final float mo2594e(float f) {
        return this.f41921j.mo2594e(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [dc9, java.lang.Object] */
    /* JADX INFO: renamed from: f */
    public final Object m12642f(int i, int i2, pn1 pn1Var) {
        vi4 vi4Var;
        if (pn1Var instanceof vi4) {
            vi4Var = (vi4) pn1Var;
            int i3 = vi4Var.f37131n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vi4Var.f37131n = i3 - Integer.MIN_VALUE;
            } else {
                vi4Var = new vi4(this, pn1Var);
            }
        } else {
            vi4Var = new vi4(this, pn1Var);
        }
        Object obj = vi4Var.f37129l;
        int i4 = vi4Var.f37131n;
        try {
            if (i4 == 0) {
                yy4.m12769w(obj);
                this.f41920i = true;
                wi4 wi4Var = new wi4(this, i, i2, null);
                vi4Var.f37131n = 1;
                Object objMo2591b = mo2591b(nf5.f23753i, wi4Var, vi4Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo2591b == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i4 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            this.f41920i = false;
            this = dc9.f5870a;
            return this;
        } catch (Throwable th) {
            this.f41920i = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12643g(ri4 ri4Var, boolean z, boolean z2) {
        List list = ri4Var.f30566l;
        int i = ri4Var.f30569o;
        int i2 = ri4Var.f30556b;
        si4 si4Var = ri4Var.f30555a;
        this.f41928q.f40302e = list.size();
        dz3 dz3Var = this.f41935x;
        fg4 fg4Var = this.f41916e;
        if (z) {
            this.f41913b = true;
        } else if (this.f41913b) {
            this.f41914c = ri4Var;
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                if (!(((Number) ((C0255gt) dz3Var.f6938k).f11763j.getValue()).floatValue() == 0.0f) && si4Var != null && si4Var.f32344a == fg4Var.f9354b.m4727h() && i2 == fg4Var.f9355c.m4727h()) {
                    dz3Var.m2689F();
                }
                return;
            } finally {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            }
        }
        this.f41933v.setValue(Boolean.valueOf(((si4Var != null ? si4Var.f32344a : 0) == 0 && i2 == 0) ? false : true));
        this.f41932u.setValue(Boolean.valueOf(ri4Var.f30557c));
        this.f41919h -= ri4Var.f30558d;
        this.f41917f.setValue(ri4Var);
        if (z2) {
            fg4Var.getClass();
            if (i2 < 0.0f) {
                vy3.m11159c("scrollOffset should be non-negative");
            }
            fg4Var.f9355c.m4728i(i2);
        } else {
            si4 si4Var2 = (si4) xb1.m12060k0(list);
            si4 si4Var3 = (si4) xb1.m12068s0(list);
            dz0.m2653h0(si4Var2 != null ? si4Var2.f32344a : -1L, "firstVisibleItem:index");
            dz0.m2653h0(si4Var3 != null ? si4Var3.f32344a : -1L, "lastVisibleItem:index");
            fg4Var.getClass();
            fg4Var.f9357e = si4Var != null ? si4Var.f32354k : null;
            if (fg4Var.f9356d || i > 0) {
                fg4Var.f9356d = true;
                if (i2 < r6) {
                    vy3.m11159c("scrollOffset should be non-negative");
                }
                fg4Var.m3503a(si4Var != null ? si4Var.f32344a : 0, i2);
            }
            if (this.f41922k) {
                c12 c12Var = this.f41912a;
                int i3 = c12Var.f3526a;
                boolean z3 = c12Var.f3527b;
                if (i3 != -1 && !list.isEmpty() && i3 != c12.m1417a(ri4Var, z3)) {
                    c12Var.f3526a = -1;
                    wh4 wh4Var = (wh4) c12Var.f3530e;
                    if (wh4Var != null) {
                        wh4Var.cancel();
                    }
                    c12Var.f3530e = null;
                }
                int i4 = c12Var.f3528c;
                if (i4 != -1 && c12Var.f3529d != r6 && i4 != i && !list.isEmpty()) {
                    int iM1417a = c12.m1417a(ri4Var, c12Var.f3529d < 0);
                    if (iM1417a >= 0 && iM1417a < i) {
                        c12Var.f3526a = iM1417a;
                        c12Var.f3530e = jl9.m5734h(iM1417a, this.f41929r);
                    }
                }
                c12Var.f3528c = i;
            }
        }
        if (z) {
            dz3Var.m2690G(ri4Var.f30560f, ri4Var.f30563i, ri4Var.f30562h);
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m12644h() {
        return this.f41916e.f9354b.m4727h();
    }

    /* JADX INFO: renamed from: i */
    public final int m12645i() {
        return this.f41916e.f9355c.m4727h();
    }

    /* JADX INFO: renamed from: j */
    public final ri4 m12646j() {
        return (ri4) this.f41917f.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final void m12647k(float f, ri4 ri4Var) {
        wh4 wh4Var;
        wh4 wh4Var2;
        if (this.f41922k) {
            boolean zIsEmpty = ri4Var.f30566l.isEmpty();
            c12 c12Var = this.f41912a;
            if (!zIsEmpty) {
                boolean z = f < 0.0f;
                int iM1417a = c12.m1417a(ri4Var, z);
                if (iM1417a >= 0 && iM1417a < ri4Var.f30569o) {
                    if (iM1417a != c12Var.f3526a) {
                        if (c12Var.f3527b != z) {
                            c12Var.f3526a = -1;
                            wh4 wh4Var3 = (wh4) c12Var.f3530e;
                            if (wh4Var3 != null) {
                                wh4Var3.cancel();
                            }
                            c12Var.f3530e = null;
                        }
                        c12Var.f3527b = z;
                        c12Var.f3526a = iM1417a;
                        c12Var.f3530e = jl9.m5734h(iM1417a, this.f41929r);
                    }
                    List list = ri4Var.f30566l;
                    if (z) {
                        si4 si4Var = (si4) xb1.m12067r0(list);
                        if (((si4Var.f32358o + si4Var.f32359p) + ri4Var.f30572r) - ri4Var.f30568n < (-f) && (wh4Var2 = (wh4) c12Var.f3530e) != null) {
                            wh4Var2.mo8701a();
                        }
                    } else if (ri4Var.f30567m - ((si4) xb1.m12058i0(list)).f32358o < f && (wh4Var = (wh4) c12Var.f3530e) != null) {
                        wh4Var.mo8701a();
                    }
                }
            }
            c12Var.f3529d = f;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12648l(int i, int i2) {
        if (this.f41921j.mo2590a()) {
            e65.m2776G(((ri4) this.f41917f.getValue()).f30562h, null, null, new uu3(this, null, (byte) 1), 3);
        }
        m12649n(i, i2, false);
    }

    /* JADX INFO: renamed from: n */
    public final void m12649n(int i, int i2, boolean z) {
        fg4 fg4Var = this.f41916e;
        if (fg4Var.f9354b.m4727h() != i || fg4Var.f9355c.m4727h() != i2) {
            gh4 gh4Var = this.f41926o;
            gh4Var.m4096e();
            gh4Var.f11106b = null;
            gh4Var.f11107c = -1;
        }
        fg4Var.m3503a(i, i2);
        fg4Var.f9357e = null;
        if (!z) {
            this.f41931t.setValue(dc9.f5870a);
            return;
        }
        te4 te4Var = this.f41923l;
        if (te4Var != null) {
            te4Var.m10242k();
        }
    }
}
