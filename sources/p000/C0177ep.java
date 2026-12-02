package p000;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: ep */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0177ep extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f8153m;

    /* JADX INFO: renamed from: n */
    public byte f8154n;

    /* JADX INFO: renamed from: o */
    public Object f8155o;

    /* JADX INFO: renamed from: p */
    public Object f8156p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f8157q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0177ep(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8153m = b;
        this.f8155o = obj;
        this.f8156p = obj2;
        this.f8157q = obj3;
    }

    /* JADX INFO: renamed from: A */
    private final Object m3061A(Object obj) {
        String strM12889a;
        y44 y44Var;
        z44 z44Var = (z44) this.f8156p;
        ep3 ep3Var = z44Var.f42843a;
        byte b = this.f8154n;
        wn2 wn2Var = wn2.f38991i;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            strM12889a = z44.m12889a((String) this.f8157q);
            this.f8155o = strM12889a;
            this.f8154n = (byte) 1;
            obj = e65.m2782O((so1) ep3Var.f8167k, new C0653rk(ep3Var, strM12889a, null, (byte) 0), this);
            if (obj != ap1Var) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                yy4.m12769w(obj);
                return wn2Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        strM12889a = (String) this.f8155o;
        yy4.m12769w(obj);
        String str = (String) obj;
        if (str == null) {
            return wn2Var;
        }
        try {
            if (ul8.m10753Q(str).length <= 1048576) {
                Object objM2762b = z44Var.f42845c.m2762b(y44.Companion.serializer(), str);
                y44 y44Var2 = (y44) objM2762b;
                if (y44Var2.f41290a != 2 || y44Var2.f41291b.size() > 500) {
                    objM2762b = null;
                }
                y44Var = (y44) objM2762b;
            } else {
                y44Var = null;
            }
        } catch (m48 | IllegalArgumentException unused) {
        }
        if (y44Var != null) {
            return y44Var.f41291b;
        }
        this.f8155o = null;
        this.f8154n = (byte) 2;
        Object objM2782O = e65.m2782O((so1) ep3Var.f8167k, new C0653rk(ep3Var, strM12889a, null, (byte) 1), this);
        if (objM2782O != ap1Var) {
            objM2782O = dc9.f5870a;
        }
        return objM2782O == ap1Var ? ap1Var : wn2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [m83] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: B */
    private final Object m3062B(Object obj) {
        ?? r0;
        v02 v02Var = (v02) this.f8156p;
        byte b = this.f8154n;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            i83 i83Var = (m83) this.f8157q;
            this.f8156p = null;
            this.f8155o = (zo8) i83Var;
            this.f8154n = (byte) 1;
            Object objM11175N = vz4.m11175N(v02Var, this);
            if (objM11175N != ap1Var) {
                r0 = i83Var;
                obj = objM11175N;
            }
        }
        if (b != 1) {
            if (b == 2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        m83 m83Var = (m83) ((zo8) this.f8155o);
        yy4.m12769w(obj);
        r0 = m83Var;
        this.f8156p = null;
        this.f8155o = null;
        this.f8154n = (byte) 2;
        Object objMo5o = r0.mo5o(obj, this);
        return objMo5o == ap1Var ? ap1Var : objMo5o;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c7 A[RETURN] */
    /* JADX INFO: renamed from: C */
    private final Object m3063C(Object obj) throws Throwable {
        Float f;
        InterfaceC0181et interfaceC0181et;
        Object objM8474b;
        Float f2;
        x05 x05Var = (x05) this.f8157q;
        C0585pr c0585pr = x05Var.f39509H;
        byte b = this.f8154n;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                f = (Float) this.f8156p;
                if (f != null) {
                    int i = x05Var.f39511w;
                    float fFloatValue = f.floatValue();
                    short s = x05Var.f39513y;
                    short s2 = x05Var.f39512x;
                    k99 k99Var = new k99((int) Math.ceil(fFloatValue / (Math.abs(C0823w5.m11355R(x05Var).f33821G.mo859r0(x05Var.f39514z)) / 1000.0f)), s2, cf2.f4166c);
                    long j = ((-s2) + s) * (-1);
                    InterfaceC0181et interfaceC0181etM11767B = i == Integer.MAX_VALUE ? x11.m11767B(k99Var, null, j, 2) : new cn7(i, k99Var, j);
                    Float f3 = new Float(0.0f);
                    this.f8156p = f;
                    this.f8155o = interfaceC0181etM11767B;
                    this.f8154n = (byte) 1;
                    if (c0585pr.m8480g(this, f3) != ap1Var) {
                        interfaceC0181et = interfaceC0181etM11767B;
                    }
                    return ap1Var;
                }
                return dc9Var;
            }
            if (b == 1) {
                InterfaceC0181et interfaceC0181et2 = (InterfaceC0181et) this.f8155o;
                Float f4 = (Float) this.f8156p;
                yy4.m12769w(obj);
                interfaceC0181et = interfaceC0181et2;
                f = f4;
            } else {
                if (b != 2) {
                    if (b == 3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    if (b != 4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = (Throwable) this.f8156p;
                    yy4.m12769w(obj);
                    throw th;
                }
                yy4.m12769w(obj);
                objM8474b = obj;
            }
            f2 = new Float(0.0f);
            this.f8154n = (byte) 3;
            if (c0585pr.m8480g(this, f2) != ap1Var) {
                return dc9Var;
            }
            return ap1Var;
            C0585pr c0585pr2 = x05Var.f39509H;
            this.f8156p = null;
            this.f8155o = null;
            this.f8154n = (byte) 2;
            objM8474b = C0585pr.m8474b(c0585pr2, f, interfaceC0181et, null, null, this, 12);
            if (objM8474b != ap1Var) {
                f2 = new Float(0.0f);
                this.f8154n = (byte) 3;
                if (c0585pr.m8480g(this, f2) != ap1Var) {
                    return dc9Var;
                }
            }
        } catch (Throwable th2) {
            Float f5 = new Float(0.0f);
            this.f8156p = th2;
            this.f8155o = null;
            this.f8154n = (byte) 4;
            if (c0585pr.m8480g(this, f5) != ap1Var) {
                throw th2;
            }
        }
        return ap1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r13.mo3914e(r12) == r5) goto L14;
     */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3064D(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f8155o
            oq9 r0 = (p000.oq9) r0
            byte r1 = r12.f8154n
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L15
            p000.yy4.m12769w(r13)
            goto L4e
        L15:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            return r2
        L1b:
            p000.yy4.m12769w(r13)
            goto L41
        L1f:
            p000.yy4.m12769w(r13)
            java.lang.Object r13 = r12.f8156p
            r8 = r13
            j41 r8 = (p000.j41) r8
            java.lang.Object r13 = r12.f8157q
            r7 = r13
            ip1 r7 = (p000.ip1) r7
            l41 r9 = r0.f26090i
            r12.f8155o = r0
            r12.f8154n = r4
            j41 r13 = p000.xd5.f40150a
            k31 r6 = new k31
            r10 = 8193(0x2001, double:4.048E-320)
            r6.<init>(r7, r8, r9, r10)
            java.lang.Object r13 = r6.m5985d(r4, r12)
            if (r13 == r5) goto L4d
        L41:
            l41 r13 = r0.f26090i
            r12.f8155o = r2
            r12.f8154n = r3
            java.lang.Object r12 = r13.mo3914e(r12)
            if (r12 != r5) goto L4e
        L4d:
            return r5
        L4e:
            dc9 r12 = p000.dc9.f5870a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3064D(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r6.mo418a(r0, r5) == r4) goto L14;
     */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3065E(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f8155o
            yi4 r0 = (p000.yi4) r0
            byte r1 = r5.f8154n
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L14
            p000.yy4.m12769w(r6)
            goto L4f
        L14:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r5)
            r5 = 0
            return r5
        L1b:
            p000.yy4.m12769w(r6)
            goto L2b
        L1f:
            p000.yy4.m12769w(r6)
            r5.f8154n = r3
            r6 = 0
            java.lang.Object r6 = p000.yi4.m12641m(r0, r6, r5)
            if (r6 == r4) goto L4e
        L2b:
            java.lang.Object r6 = r5.f8156p
            ef5 r6 = (p000.ef5) r6
            bi3 r1 = new bi3
            r1.<init>(r0, r6, r2)
            iw1 r6 = p000.s05.m9492G(r1)
            ex2 r6 = p000.iz1.m5373w(r6)
            zd r0 = new zd
            java.lang.Object r1 = r5.f8157q
            ef5 r1 = (p000.ef5) r1
            r3 = 6
            r0.<init>(r1, r3)
            r5.f8154n = r2
            java.lang.Object r5 = r6.mo418a(r0, r5)
            if (r5 != r4) goto L4f
        L4e:
            return r4
        L4f:
            dc9 r5 = p000.dc9.f5870a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3065E(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        if (r0 == r10) goto L34;
     */
    /* JADX INFO: renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3066F(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3066F(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if (r5 != r3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r5.mo5o(r0, r4) == r3) goto L17;
     */
    /* JADX INFO: renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3067G(java.lang.Object r5) {
        /*
            r4 = this;
            byte r0 = r4.f8154n
            r1 = 2
            r2 = 1
            ap1 r3 = p000.ap1.f1423i
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            p000.yy4.m12769w(r5)
            goto L47
        L10:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r4)
            r4 = 0
            return r4
        L17:
            p000.yy4.m12769w(r5)
            goto L2e
        L1b:
            p000.yy4.m12769w(r5)
            java.lang.Object r5 = r4.f8155o
            m27 r5 = (p000.m27) r5
            xf8 r5 = r5.f20741r
            if (r5 == 0) goto L30
            r4.f8154n = r2
            java.lang.Object r5 = r5.mo906t(r4)
            if (r5 == r3) goto L46
        L2e:
            dc9 r5 = (p000.dc9) r5
        L30:
            java.lang.Object r5 = r4.f8156p
            l27 r5 = (p000.l27) r5
            cf r5 = r5.f19010g
            java.lang.Object r0 = r4.f8157q
            qq7 r0 = (p000.qq7) r0
            pq7 r0 = (p000.pq7) r0
            java.lang.Object r0 = r0.f27693a
            r4.f8154n = r1
            java.lang.Object r4 = r5.mo5o(r0, r4)
            if (r4 != r3) goto L47
        L46:
            return r3
        L47:
            dc9 r4 = p000.dc9.f5870a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3067G(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if (r5 != r3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        if (r5.mo5o(r0, r4) == r3) goto L17;
     */
    /* JADX INFO: renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3068H(java.lang.Object r5) {
        /*
            r4 = this;
            byte r0 = r4.f8154n
            r1 = 2
            r2 = 1
            ap1 r3 = p000.ap1.f1423i
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            p000.yy4.m12769w(r5)
            goto L43
        L10:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r4)
            r4 = 0
            return r4
        L17:
            p000.yy4.m12769w(r5)
            goto L2e
        L1b:
            p000.yy4.m12769w(r5)
            java.lang.Object r5 = r4.f8155o
            m27 r5 = (p000.m27) r5
            xf8 r5 = r5.f20741r
            if (r5 == 0) goto L30
            r4.f8154n = r2
            java.lang.Object r5 = r5.mo906t(r4)
            if (r5 == r3) goto L42
        L2e:
            dc9 r5 = (p000.dc9) r5
        L30:
            java.lang.Object r5 = r4.f8156p
            l27 r5 = (p000.l27) r5
            et7 r5 = r5.f19011h
            java.lang.Object r0 = r4.f8157q
            h17 r0 = (p000.h17) r0
            r4.f8154n = r1
            java.lang.Object r4 = r5.mo5o(r0, r4)
            if (r4 != r3) goto L43
        L42:
            return r3
        L43:
            dc9 r4 = p000.dc9.f5870a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3068H(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004d -> B:10:0x001e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: I */
    private final java.lang.Object m3069I(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f8155o
            zo1 r0 = (p000.zo1) r0
            byte r1 = r7.f8154n
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 == r2) goto L1b
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            r7 = 0
            return r7
        L17:
            p000.yy4.m12769w(r8)
            goto L3f
        L1b:
            p000.yy4.m12769w(r8)
        L1e:
            boolean r8 = p000.iz1.m5336D(r0)
            if (r8 == 0) goto L50
            java.lang.Object r8 = r7.f8156p
            t27 r8 = (p000.t27) r8
            j05 r8 = r8.f33284c
            java.lang.Object r8 = r8.f15463k
            m83 r8 = (p000.m83) r8
            java.lang.Long r1 = new java.lang.Long
            r5 = 20000(0x4e20, double:9.8813E-320)
            r1.<init>(r5)
            r7.f8155o = r0
            r7.f8154n = r3
            java.lang.Object r8 = r8.mo5o(r1, r7)
            if (r8 == r4) goto L4f
        L3f:
            java.lang.Object r8 = r7.f8157q
            f11 r8 = (p000.f11) r8
            r7.f8155o = r0
            r7.f8154n = r2
            h27 r1 = p000.h27.f12078a
            java.lang.Object r8 = r8.mo3251b(r7, r1)
            if (r8 != r4) goto L1e
        L4f:
            return r4
        L50:
            dc9 r7 = p000.dc9.f5870a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3069I(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (r13 != r4) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        if (p000.C0585pr.m8474b(r5, r6, r7, null, null, r12, 12) == r4) goto L17;
     */
    /* JADX INFO: renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3070J(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.f8154n
            r1 = 0
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            p000.yy4.m12769w(r13)
            goto L5d
        L11:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            return r1
        L17:
            p000.yy4.m12769w(r13)
            goto L2c
        L1b:
            p000.yy4.m12769w(r13)
            java.lang.Object r13 = r12.f8155o
            xf8 r13 = (p000.xf8) r13
            if (r13 == 0) goto L2e
            r12.f8154n = r3
            java.lang.Object r13 = r13.mo906t(r12)
            if (r13 == r4) goto L5c
        L2c:
            dc9 r13 = (p000.dc9) r13
        L2e:
            java.lang.Object r13 = r12.f8156p
            i37 r13 = (p000.i37) r13
            pr r5 = r13.f13695y
            java.lang.Float r6 = new java.lang.Float
            r13 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r13)
            java.lang.Object r0 = r12.f8157q
            ft r0 = (p000.EnumC0218ft) r0
            ot1 r3 = p000.qc4.f28607a
            r0.getClass()
            float r0 = r0.f9957i
            float r0 = r0 * r0
            r3 = 1137180672(0x43c80000, float:400.0)
            float r3 = r3 / r0
            r0 = 4
            tf8 r7 = p000.x11.m11775L(r13, r3, r1, r0)
            r12.f8154n = r2
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = p000.C0585pr.m8474b(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r4) goto L5d
        L5c:
            return r4
        L5d:
            dc9 r12 = p000.dc9.f5870a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3070J(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (((p000.C0798vh) r0).m11029e(r5, r4) == r3) goto L19;
     */
    /* JADX INFO: renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3071K(java.lang.Object r5) {
        /*
            r4 = this;
            byte r0 = r4.f8154n
            r1 = 2
            r2 = 1
            ap1 r3 = p000.ap1.f1423i
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            p000.yy4.m12769w(r5)     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            goto L43
        L10:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r4)
            r4 = 0
            return r4
        L17:
            p000.yy4.m12769w(r5)     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            goto L30
        L1b:
            p000.yy4.m12769w(r5)
            java.lang.Object r5 = r4.f8155o     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            ca7 r5 = (p000.ca7) r5     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            java.lang.Object r0 = r4.f8156p     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            yp0 r0 = (p000.yp0) r0     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            r4.f8154n = r2     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            u67 r5 = r5.f3988h     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            java.lang.Object r5 = r5.m10640k(r0, r4)     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            if (r5 == r3) goto L42
        L30:
            fj0 r5 = (p000.fj0) r5     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            if (r5 == 0) goto L43
            java.lang.Object r0 = r4.f8157q     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            sq0 r0 = (p000.sq0) r0     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            r4.f8154n = r1     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            vh r0 = (p000.C0798vh) r0     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            java.lang.Object r4 = r0.m11029e(r5, r4)     // Catch: java.lang.Exception -> L43 java.util.concurrent.CancellationException -> L46
            if (r4 != r3) goto L43
        L42:
            return r3
        L43:
            dc9 r4 = p000.dc9.f5870a
            return r4
        L46:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3071K(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: L */
    private final Object m3072L(Object obj) throws Throwable {
        vr7 vr7Var;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        byte b = this.f8154n;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                vr7Var = (vr7) this.f8157q;
                xf5Var = vr7Var.f37488c;
                this.f8155o = xf5Var;
                this.f8156p = vr7Var;
                this.f8154n = (byte) 1;
                if (xf5Var.mo11012f(this) != ap1Var) {
                }
                return ap1Var;
            }
            if (b != 1) {
                if (b != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = (xf5) this.f8155o;
                try {
                    yy4.m12769w(obj);
                    xf5Var2.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            vr7Var = (vr7) this.f8156p;
            xf5 xf5Var3 = (xf5) this.f8155o;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            C0934z5 c0934z5 = new C0934z5(vr7Var, null, (byte) 11);
            this.f8155o = xf5Var;
            this.f8156p = null;
            this.f8154n = (byte) 2;
            if (s05.m9495J(c0934z5, this) != ap1Var) {
                xf5Var2 = xf5Var;
                xf5Var2.mo11013g(null);
                return dc9.f5870a;
            }
            return ap1Var;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
    
        if (r0 != r11) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015f, code lost:
    
        if (r0 == r11) goto L54;
     */
    /* JADX INFO: renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3073M(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3073M(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r13.mo418a(r0, r12) != r4) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (p000.C0585pr.m8474b((p000.C0585pr) r1, r6, null, null, null, r12, 14) == r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        return r4;
     */
    /* JADX INFO: renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3074N(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.f8154n
            java.lang.Object r1 = r12.f8157q
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r0 == 0) goto L1d
            if (r0 == r3) goto L19
            if (r0 != r2) goto L12
            p000.yy4.m12769w(r13)
            goto L56
        L12:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            r12 = 0
            return r12
        L19:
            p000.yy4.m12769w(r13)     // Catch: java.util.concurrent.CancellationException -> L3e
            goto L36
        L1d:
            p000.yy4.m12769w(r13)
            java.lang.Object r13 = r12.f8155o
            ex2 r13 = (p000.ex2) r13
            jy6 r0 = new jy6     // Catch: java.util.concurrent.CancellationException -> L3e
            r5 = r1
            pr r5 = (p000.C0585pr) r5     // Catch: java.util.concurrent.CancellationException -> L3e
            r6 = 11
            r0.<init>(r5, r6)     // Catch: java.util.concurrent.CancellationException -> L3e
            r12.f8154n = r3     // Catch: java.util.concurrent.CancellationException -> L3e
            java.lang.Object r13 = r13.mo418a(r0, r12)     // Catch: java.util.concurrent.CancellationException -> L3e
            if (r13 == r4) goto L55
        L36:
            java.lang.Object r13 = r12.f8156p     // Catch: java.util.concurrent.CancellationException -> L3e
            w73 r13 = (p000.w73) r13     // Catch: java.util.concurrent.CancellationException -> L3e
            r13.mo240b()     // Catch: java.util.concurrent.CancellationException -> L3e
            goto L56
        L3e:
            r5 = r1
            pr r5 = (p000.C0585pr) r5
            java.lang.Float r6 = new java.lang.Float
            r13 = 0
            r6.<init>(r13)
            r12.f8154n = r2
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 14
            r10 = r12
            java.lang.Object r12 = p000.C0585pr.m8474b(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r4) goto L56
        L55:
            return r4
        L56:
            dc9 r12 = p000.dc9.f5870a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3074N(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r6.mo5o(r0, r5) == r4) goto L14;
     */
    /* JADX INFO: renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3075O(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.f8154n
            r1 = 0
            r2 = 2
            r3 = 1
            ap1 r4 = p000.ap1.f1423i
            if (r0 == 0) goto L1f
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            p000.yy4.m12769w(r6)
            goto L44
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r5)
            return r1
        L17:
            java.lang.Object r0 = r5.f8155o
            zo1 r0 = (p000.zo1) r0
            p000.yy4.m12769w(r6)
            goto L35
        L1f:
            p000.yy4.m12769w(r6)
            java.lang.Object r6 = r5.f8155o
            r0 = r6
            zo1 r0 = (p000.zo1) r0
            java.lang.Object r6 = r5.f8156p
            p34 r6 = (p000.p34) r6
            r5.f8155o = r0
            r5.f8154n = r3
            java.lang.Object r6 = r6.mo906t(r5)
            if (r6 == r4) goto L43
        L35:
            java.lang.Object r6 = r5.f8157q
            m83 r6 = (p000.m83) r6
            r5.f8155o = r1
            r5.f8154n = r2
            java.lang.Object r5 = r6.mo5o(r0, r5)
            if (r5 != r4) goto L44
        L43:
            return r4
        L44:
            dc9 r5 = p000.dc9.f5870a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3075O(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r8.mo37c(r7) != r6) goto L26;
     */
    /* JADX INFO: renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object m3076P(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f8156p
            ls8 r0 = (p000.ls8) r0
            byte r1 = r7.f8154n
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L31
            if (r1 == r5) goto L2d
            if (r1 == r4) goto L29
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1d
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            r7 = 0
            return r7
        L1d:
            java.lang.Object r7 = r7.f8155o
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            p000.yy4.m12769w(r8)
            goto L6c
        L25:
            p000.yy4.m12769w(r8)
            goto L58
        L29:
            p000.yy4.m12769w(r8)     // Catch: java.lang.Throwable -> L5b
            goto L4c
        L2d:
            p000.yy4.m12769w(r8)     // Catch: java.lang.Throwable -> L5b
            goto L40
        L31:
            p000.yy4.m12769w(r8)
            y73 r8 = r0.f20345z     // Catch: java.lang.Throwable -> L5b
            if (r8 == 0) goto L40
            r7.f8154n = r5     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r8.mo37c(r7)     // Catch: java.lang.Throwable -> L5b
            if (r8 == r6) goto L6a
        L40:
            java.lang.Object r8 = r7.f8157q     // Catch: java.lang.Throwable -> L5b
            fs8 r8 = (p000.fs8) r8     // Catch: java.lang.Throwable -> L5b
            r7.f8154n = r4     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r8.mo3140a(r0, r7)     // Catch: java.lang.Throwable -> L5b
            if (r8 == r6) goto L6a
        L4c:
            y73 r8 = r0.f20339A
            if (r8 == 0) goto L58
            r7.f8154n = r3
            java.lang.Object r7 = r8.mo37c(r7)
            if (r7 == r6) goto L6a
        L58:
            dc9 r7 = p000.dc9.f5870a
            return r7
        L5b:
            r8 = move-exception
            y73 r0 = r0.f20339A
            if (r0 == 0) goto L6d
            r7.f8155o = r8
            r7.f8154n = r2
            java.lang.Object r7 = r0.mo37c(r7)
            if (r7 != r6) goto L6b
        L6a:
            return r6
        L6b:
            r7 = r8
        L6c:
            r8 = r7
        L6d:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3076P(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX INFO: renamed from: Q */
    private final Object m3077Q(Object obj) throws Throwable {
        h79 h79Var;
        Object objMo3215b;
        gp5 gp5Var;
        ReentrantLock reentrantLock;
        fp5[] fp5VarArr;
        gp5 gp5Var2;
        ReentrantLock reentrantLock2;
        fp5 fp5Var;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        byte b = this.f8154n;
        if (b == 0) {
            yy4.m12769w(obj);
            h79Var = (h79) this.f8156p;
            this.f8156p = h79Var;
            this.f8154n = (byte) 1;
            objMo3215b = h79Var.mo3215b(this);
            if (objMo3215b != ap1Var) {
            }
            return ap1Var;
        }
        if (b != 1) {
            if (b != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            reentrantLock2 = (ReentrantLock) this.f8155o;
            gp5Var2 = (gp5) this.f8156p;
            try {
                yy4.m12769w(obj);
                reentrantLock = reentrantLock2;
                gp5Var = gp5Var2;
                gp5Var.getClass();
                reentrantLock.unlock();
                return dc9Var;
            } catch (Throwable th) {
                th = th;
                try {
                    gp5Var2.getClass();
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    reentrantLock = reentrantLock2;
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }
        h79Var = (h79) this.f8156p;
        yy4.m12769w(obj);
        objMo3215b = obj;
        if (((Boolean) objMo3215b).booleanValue()) {
            return dc9Var;
        }
        c99 c99Var = (c99) this.f8157q;
        gp5Var = (gp5) c99Var.f3947g;
        reentrantLock = gp5Var.f11602e;
        reentrantLock.lock();
        try {
            ReentrantLock reentrantLock3 = gp5Var.f11598a;
            reentrantLock3.lock();
            try {
                if (gp5Var.f11601d) {
                    boolean z = false;
                    gp5Var.f11601d = false;
                    int length = gp5Var.f11599b.length;
                    fp5VarArr = new fp5[length];
                    int i = 0;
                    boolean z2 = false;
                    while (i < length) {
                        boolean z3 = gp5Var.f11599b[i] > 0 ? true : z;
                        boolean[] zArr = gp5Var.f11600c;
                        if (z3 != zArr[i]) {
                            zArr[i] = z3;
                            fp5Var = z3 ? fp5.f9767j : fp5.f9768k;
                            z2 = true;
                        } else {
                            fp5Var = fp5.f9766i;
                        }
                        fp5VarArr[i] = fp5Var;
                        i++;
                        z = false;
                    }
                    if (!z2) {
                        fp5VarArr = null;
                    }
                } else {
                    fp5VarArr = null;
                }
                reentrantLock3.unlock();
                if (fp5VarArr != null) {
                    try {
                        if (fp5VarArr.length != 0) {
                            g79 g79Var = g79.f10686j;
                            b99 b99Var = new b99(fp5VarArr, c99Var, h79Var, null);
                            this.f8156p = gp5Var;
                            this.f8155o = reentrantLock;
                            this.f8154n = (byte) 2;
                            if (h79Var.mo3214a(g79Var, b99Var, this) != ap1Var) {
                                gp5Var2 = gp5Var;
                                reentrantLock2 = reentrantLock;
                                reentrantLock = reentrantLock2;
                                gp5Var = gp5Var2;
                            }
                            return ap1Var;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        gp5Var2 = gp5Var;
                        reentrantLock2 = reentrantLock;
                        gp5Var2.getClass();
                        throw th;
                    }
                }
                gp5Var.getClass();
                reentrantLock.unlock();
                return dc9Var;
            } catch (Throwable th4) {
                reentrantLock3.unlock();
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x023c  */
    /* JADX WARN: Code duplicated, block: B:103:0x023f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0244  */
    /* JADX WARN: Code duplicated, block: B:107:0x0253  */
    /* JADX WARN: Code duplicated, block: B:131:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x016f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0215  */
    /* JADX WARN: Code duplicated, block: B:92:0x021a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0239  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x0244 -> B:102:0x023d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0239 -> B:100:0x023a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: y */
    private final java.lang.Object m3078y(java.lang.Object r42) {
        /*
            Method dump skipped, instruction units count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.m3078y(java.lang.Object):java.lang.Object");
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8153m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0177ep) mo6u((nn1) obj2, (fx2) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0177ep) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                return ((C0177ep) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case 11:
                return ((C0177ep) mo6u((nn1) obj2, (Float) obj)).mo7w(dc9Var);
            case 12:
                return ((C0177ep) mo6u((nn1) obj2, (oq9) obj)).mo7w(dc9Var);
            case 13:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 15:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 17:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 20:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((C0177ep) mo6u((nn1) obj2, (m08) obj)).mo7w(dc9Var);
            case 22:
                return ((C0177ep) mo6u((nn1) obj2, (ex2) obj)).mo7w(dc9Var);
            case 23:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((C0177ep) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                return ((C0177ep) mo6u((nn1) obj2, (h79) obj)).mo7w(dc9Var);
            default:
                return ((C0177ep) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f8153m;
        Object obj2 = this.f8157q;
        switch (b) {
            case 0:
                return new C0177ep((C0288hp) obj2, nn1Var, (byte) 0);
            case 1:
                return new C0177ep((C0552ov) obj2, nn1Var, (byte) 1);
            case 2:
                return new C0177ep((i80) this.f8156p, (c80) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0177ep((bz0) this.f8155o, (c98) this.f8156p, (ef5) obj2, nn1Var, (byte) 3);
            case 4:
                return new C0177ep((mg8) this.f8156p, (o09) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0177ep c0177ep = new C0177ep((sw1) obj2, nn1Var, (byte) 5);
                c0177ep.f8156p = obj;
                return c0177ep;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0177ep c0177ep2 = new C0177ep((n61) this.f8156p, (p12) obj2, nn1Var, (byte) 6);
                c0177ep2.f8155o = obj;
                return c0177ep2;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0177ep((c82) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0177ep c0177ep3 = new C0177ep((c82) obj2, nn1Var, (byte) 8);
                c0177ep3.f8156p = obj;
                return c0177ep3;
            case 9:
                return new C0177ep((z44) this.f8156p, (String) obj2, nn1Var, (byte) 9);
            case 10:
                C0177ep c0177ep4 = new C0177ep((m83) obj2, nn1Var, (byte) 10);
                c0177ep4.f8156p = obj;
                return c0177ep4;
            case 11:
                C0177ep c0177ep5 = new C0177ep((x05) obj2, nn1Var, (byte) 11);
                c0177ep5.f8156p = obj;
                return c0177ep5;
            case 12:
                C0177ep c0177ep6 = new C0177ep((j41) this.f8156p, (ip1) obj2, nn1Var, (byte) 12);
                c0177ep6.f8155o = obj;
                return c0177ep6;
            case 13:
                return new C0177ep((yi4) this.f8155o, (ef5) this.f8156p, (ef5) obj2, nn1Var, (byte) 13);
            case 14:
                return new C0177ep((vx6) this.f8156p, (sx6) obj2, nn1Var, (byte) 14);
            case 15:
                return new C0177ep((m27) this.f8155o, (l27) this.f8156p, (qq7) obj2, nn1Var, (byte) 15);
            case 16:
                return new C0177ep((m27) this.f8155o, (l27) this.f8156p, (h17) obj2, nn1Var, (byte) 16);
            case 17:
                C0177ep c0177ep7 = new C0177ep((t27) this.f8156p, (f11) obj2, nn1Var, (byte) 17);
                c0177ep7.f8155o = obj;
                return c0177ep7;
            case 18:
                return new C0177ep((xf8) this.f8155o, (i37) this.f8156p, (EnumC0218ft) obj2, nn1Var, (byte) 18);
            case 19:
                return new C0177ep((ca7) this.f8155o, (yp0) this.f8156p, (sq0) obj2, nn1Var, (byte) 19);
            case 20:
                return new C0177ep((vr7) obj2, nn1Var, (byte) 20);
            case 21:
                C0177ep c0177ep8 = new C0177ep((j18) obj2, nn1Var, (byte) 21);
                c0177ep8.f8156p = obj;
                return c0177ep8;
            case 22:
                C0177ep c0177ep9 = new C0177ep((w73) this.f8156p, (C0585pr) obj2, nn1Var, (byte) 22);
                c0177ep9.f8155o = obj;
                return c0177ep9;
            case 23:
                C0177ep c0177ep10 = new C0177ep((p34) this.f8156p, (m83) obj2, nn1Var, (byte) 23);
                c0177ep10.f8155o = obj;
                return c0177ep10;
            case 24:
                return new C0177ep((ls8) this.f8156p, (fs8) obj2, nn1Var, (byte) 24);
            case 25:
                C0177ep c0177ep11 = new C0177ep((c99) obj2, nn1Var, (byte) 25);
                c0177ep11.f8156p = obj;
                return c0177ep11;
            default:
                C0177ep c0177ep12 = new C0177ep((String) this.f8156p, (ig9) obj2, nn1Var, (byte) 26);
                c0177ep12.f8155o = obj;
                return c0177ep12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:295:0x0545 A[PHI: r0
  0x0545: PHI (r0v7 w01) = (r0v2 w01), (r0v5 w01), (r0v5 w01), (r0v8 w01) binds: [B:294:0x0536, B:300:0x0563, B:302:0x056f, B:308:0x0589] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:297:0x0551 A[PHI: r0 r14
  0x0551: PHI (r0v5 w01) = (r0v7 w01), (r0v10 w01) binds: [B:296:0x054f, B:293:0x052e] A[DONT_GENERATE, DONT_INLINE]
  0x0551: PHI (r14v7 java.lang.Object) = (r14v14 java.lang.Object), (r14v0 java.lang.Object) binds: [B:296:0x054f, B:293:0x052e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:299:0x0559  */
    /* JADX WARN: Code duplicated, block: B:315:0x0565 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:300:0x0563 -> B:295:0x0545). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:302:0x056f -> B:295:0x0545). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:306:0x0579 -> B:308:0x0589). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:307:0x057b -> B:308:0x0589). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x00fd -> B:70:0x0101). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 1478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0177ep.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0177ep(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8153m = b;
        this.f8156p = obj;
        this.f8157q = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0177ep(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f8153m = b;
        this.f8157q = obj;
    }
}
