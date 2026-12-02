package p000;

import java.util.HashSet;

/* JADX INFO: renamed from: hp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0288hp implements ur3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f13138a;

    /* JADX INFO: renamed from: b */
    public final Object f13139b;

    /* JADX INFO: renamed from: c */
    public final Object f13140c;

    /* JADX INFO: renamed from: d */
    public final Object f13141d;

    /* JADX INFO: renamed from: e */
    public Object f13142e;

    /* JADX INFO: renamed from: f */
    public final Object f13143f;

    /* JADX INFO: renamed from: g */
    public Object f13144g;

    /* JADX INFO: renamed from: h */
    public Object f13145h;

    /* JADX INFO: renamed from: i */
    public Object f13146i;

    /* JADX INFO: renamed from: j */
    public Object f13147j;

    /* JADX INFO: renamed from: k */
    public Object f13148k;

    public C0288hp(zo1 zo1Var, ep3 ep3Var, C0431ll c0431ll, C0934z5 c0934z5, C0029ap c0029ap, C0029ap c0029ap2, C0029ap c0029ap3, C0308i8 c0308i8) {
        this.f13138a = (byte) 0;
        this.f13139b = zo1Var;
        this.f13140c = ep3Var;
        this.f13141d = c0431ll;
        this.f13142e = c0934z5;
        this.f13143f = c0029ap;
        this.f13144g = c0029ap2;
        this.f13145h = c0029ap3;
        this.f13146i = c0308i8;
        this.f13147j = fy5.m3814c(-1, 6, null);
        e65.m2776G(zo1Var, null, null, new C0177ep(this, null, (byte) 0), 3);
    }

    /* JADX INFO: renamed from: d */
    public static nb5 m4639d(mb5 mb5Var, nb5 nb5Var) {
        nb5 nb5VarMo8a;
        if (mb5Var instanceof tb5) {
            nb5VarMo8a = ((tb5) mb5Var).mo8a();
            nb5VarMo8a.f23503k = jm5.m5754f(nb5VarMo8a);
        } else {
            qi0 qi0Var = new qi0();
            qi0Var.f23503k = jm5.m5752d(mb5Var);
            qi0Var.f28843w = mb5Var;
            qi0Var.f28845y = new HashSet();
            nb5VarMo8a = qi0Var;
        }
        if (nb5VarMo8a.f23514v) {
            sy3.m9965b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        nb5VarMo8a.f23509q = true;
        nb5 nb5Var2 = nb5Var.f23506n;
        if (nb5Var2 != null) {
            nb5Var2.f23505m = nb5VarMo8a;
            nb5VarMo8a.f23506n = nb5Var2;
        }
        nb5Var.f23506n = nb5VarMo8a;
        nb5VarMo8a.f23505m = nb5Var;
        return nb5VarMo8a;
    }

    /* JADX INFO: renamed from: e */
    public static nb5 m4640e(nb5 nb5Var) {
        boolean z = nb5Var.f23514v;
        if (z) {
            le5 le5Var = jm5.f16440a;
            if (!z) {
                sy3.m9965b("autoInvalidateRemovedNode called on unattached node");
            }
            jm5.m5749a(nb5Var, -1, 2);
            nb5Var.mo5990k1();
            nb5Var.mo5987e1();
        }
        nb5 nb5Var2 = nb5Var.f23506n;
        nb5 nb5Var3 = nb5Var.f23505m;
        if (nb5Var2 != null) {
            nb5Var2.f23505m = nb5Var3;
            nb5Var.f23506n = null;
        }
        if (nb5Var3 != null) {
            nb5Var3.f23506n = nb5Var2;
            nb5Var.f23505m = null;
        }
        nb5Var3.getClass();
        return nb5Var3;
    }

    /* JADX INFO: renamed from: m */
    public static void m4641m(mb5 mb5Var, mb5 mb5Var2, nb5 nb5Var) {
        if ((mb5Var instanceof tb5) && (mb5Var2 instanceof tb5)) {
            nb5Var.getClass();
            ((tb5) mb5Var2).mo9b(nb5Var);
            if (nb5Var.f23514v) {
                jm5.m5751c(nb5Var);
                return;
            } else {
                nb5Var.f23510r = true;
                return;
            }
        }
        if (!(nb5Var instanceof qi0)) {
            sy3.m9965b("Unknown Modifier.Node type");
            return;
        }
        qi0 qi0Var = (qi0) nb5Var;
        if (qi0Var.f23514v) {
            qi0Var.m8721o1();
        }
        qi0Var.f28843w = mb5Var2;
        qi0Var.f23503k = jm5.m5752d(mb5Var2);
        if (qi0Var.f23514v) {
            qi0Var.m8720n1(false);
        }
        if (nb5Var.f23514v) {
            jm5.m5751c(nb5Var);
        } else {
            nb5Var.f23510r = true;
        }
    }

    @Override // p000.ur3
    /* JADX INFO: renamed from: a */
    public final int mo4642a() {
        return ((y3a) this.f13140c).mo4642a();
    }

    @Override // p000.ur3
    /* JADX INFO: renamed from: b */
    public final long mo4643b(long j) {
        return ((y3a) this.f13139b).mo4643b(j);
    }

    @Override // p000.ur3
    /* JADX INFO: renamed from: c */
    public final long mo4644c(long j) {
        return ((y3a) this.f13139b).mo4644c(j);
    }

    /* JADX INFO: renamed from: f */
    public final void m4645f(y73 y73Var) {
        y3a y3aVar = (y3a) this.f13139b;
        y3aVar.f41258b++;
        ((kf5) y3aVar.f41261e).m6248b(y73Var);
        y3aVar.m12430d();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4646g(int i) {
        return (((nb5) this.f13144g).f23504l & i) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m4647h(nb5 nb5Var, im5 im5Var) {
        for (nb5 nb5Var2 = nb5Var.f23505m; nb5Var2 != null; nb5Var2 = nb5Var2.f23505m) {
            if (nb5Var2 == ((em5) this.f13140c)) {
                te4 te4VarM10252u = ((te4) this.f13139b).m10252u();
                im5Var.f14789E = te4VarM10252u != null ? (yy3) te4VarM10252u.f33828N.f13141d : null;
                this.f13142e = im5Var;
                return;
            } else {
                if ((nb5Var2.f23503k & 2) != 0) {
                    return;
                }
                nb5Var2.mo5992m1(im5Var);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4648i() {
        for (nb5 nb5Var = (nb5) this.f13144g; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo5989j1();
            if (nb5Var.f23509q) {
                le5 le5Var = jm5.f16440a;
                if (!nb5Var.f23514v) {
                    sy3.m9965b("autoInvalidateInsertedNode called on unattached node");
                }
                jm5.m5749a(nb5Var, -1, 1);
            }
            if (nb5Var.f23510r) {
                jm5.m5751c(nb5Var);
            }
            nb5Var.f23509q = false;
            nb5Var.f23510r = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0147 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0192  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:75:0x0199  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:77:0x01a5
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: j */
    public final void m4649j(int r32, p000.pe5 r33, p000.pe5 r34, p000.nb5 r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0288hp.m4649j(int, pe5, pe5, nb5, boolean):void");
    }

    /* JADX INFO: renamed from: k */
    public final void m4650k() {
        me4 me4Var;
        zv5 zv5Var;
        te4 te4Var = (te4) this.f13139b;
        im5 im5Var = (yy3) this.f13141d;
        for (nb5 nb5Var = ((dq8) this.f13143f).f23505m; nb5Var != null; nb5Var = nb5Var.f23505m) {
            ke4 ke4VarM11376k = C0823w5.m11376k(nb5Var);
            if (ke4VarM11376k != null) {
                im5 im5Var2 = nb5Var.f23508p;
                if (im5Var2 != null) {
                    me4Var = (me4) im5Var2;
                    ke4 ke4Var = me4Var.f22112k0;
                    me4Var.m7168N1(ke4VarM11376k);
                    if (ke4Var != nb5Var && (zv5Var = me4Var.f14812b0) != null) {
                        ((gd3) zv5Var).m4032c();
                    }
                } else {
                    me4Var = new me4(te4Var, ke4VarM11376k);
                    nb5Var.mo5992m1(me4Var);
                }
                im5Var.f14789E = me4Var;
                me4Var.f14788D = im5Var;
                im5Var = me4Var;
            } else {
                nb5Var.mo5992m1(im5Var);
            }
        }
        te4 te4VarM10252u = te4Var.m10252u();
        im5Var.f14789E = te4VarM10252u != null ? (yy3) te4VarM10252u.f33828N.f13141d : null;
        this.f13142e = im5Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[PHI: r1 r2
  0x005b: PHI (r1v5 fp) = (r1v3 fp), (r1v12 fp) binds: [B:55:0x0161, B:18:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r2v34 java.lang.Object) = (r2v27 java.lang.Object), (r2v1 java.lang.Object) binds: [B:55:0x0161, B:18:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x013a A[PHI: r1
  0x013a: PHI (r1v3 fp) = (r1v0 fp), (r1v4 fp) binds: [B:26:0x0085, B:47:0x0138] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x013e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0147  */
    /* JADX WARN: Code duplicated, block: B:54:0x0154  */
    /* JADX WARN: Code duplicated, block: B:59:0x016d  */
    /* JADX WARN: Code duplicated, block: B:61:0x017d  */
    /* JADX WARN: Code duplicated, block: B:63:0x018f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x012a, code lost:
    
        if (r2 != r13) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a0, code lost:
    
        if (r2 == r13) goto L67;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m4651l(p000.C0214fp r18, p000.pn1 r19) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0288hp.m4651l(fp, pn1):java.lang.Object");
    }

    public final String toString() {
        switch (this.f13138a) {
            case 2:
                StringBuilder sb = new StringBuilder("[");
                nb5 nb5Var = (nb5) this.f13144g;
                dq8 dq8Var = (dq8) this.f13143f;
                if (nb5Var == dq8Var) {
                    sb.append("]");
                } else {
                    while (nb5Var != null && nb5Var != dq8Var) {
                        sb.append(String.valueOf(nb5Var));
                        if (nb5Var.f23506n == dq8Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            nb5Var = nb5Var.f23506n;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0288hp(te4 te4Var) {
        this.f13138a = (byte) 2;
        this.f13139b = te4Var;
        em5 em5Var = new em5();
        em5Var.f23504l = -1;
        this.f13140c = em5Var;
        yy3 yy3Var = new yy3(te4Var);
        this.f13141d = yy3Var;
        this.f13142e = yy3Var;
        dq8 dq8Var = yy3Var.f42525k0;
        this.f13143f = dq8Var;
        this.f13144g = dq8Var;
        this.f13145h = new pe5();
    }

    public C0288hp(y3a y3aVar, p79 p79Var, dz3 dz3Var, vx7 vx7Var, fu1 fu1Var, uw8 uw8Var, ft8 ft8Var, zj9 zj9Var, gt8 gt8Var) {
        this.f13138a = (byte) 1;
        this.f13140c = y3aVar;
        this.f13141d = p79Var;
        this.f13142e = dz3Var;
        this.f13143f = vx7Var;
        this.f13144g = fu1Var;
        this.f13145h = uw8Var;
        this.f13146i = ft8Var;
        this.f13147j = zj9Var;
        this.f13148k = gt8Var;
        this.f13139b = y3aVar;
    }
}
