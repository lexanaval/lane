package p000;

import java.io.Serializable;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zi2 {

    /* JADX INFO: renamed from: q */
    public static final Set f43405q = r00.m9108q0(new Integer[]{404, 410, 451});

    /* JADX INFO: renamed from: a */
    public final q41 f43406a;

    /* JADX INFO: renamed from: b */
    public final C0618qn f43407b;

    /* JADX INFO: renamed from: c */
    public final r60 f43408c;

    /* JADX INFO: renamed from: d */
    public final n84 f43409d;

    /* JADX INFO: renamed from: e */
    public final gm2 f43410e;

    /* JADX INFO: renamed from: f */
    public final r60 f43411f;

    /* JADX INFO: renamed from: g */
    public final tw3 f43412g;

    /* JADX INFO: renamed from: i */
    public final y73 f43414i;

    /* JADX INFO: renamed from: j */
    public final o83 f43415j;

    /* JADX INFO: renamed from: k */
    public final p83 f43416k;

    /* JADX INFO: renamed from: o */
    public final mg8 f43420o;

    /* JADX INFO: renamed from: p */
    public final se7 f43421p;

    /* JADX INFO: renamed from: h */
    public final az8 f43413h = zy8.f44119a;

    /* JADX INFO: renamed from: l */
    public final mg8 f43417l = a25.m51e(null);

    /* JADX INFO: renamed from: m */
    public final xf5 f43418m = new xf5();

    /* JADX INFO: renamed from: n */
    public final mg8 f43419n = a25.m51e(null);

    public zi2(q41 q41Var, C0618qn c0618qn, r60 r60Var, n84 n84Var, gm2 gm2Var, r60 r60Var2, tw3 tw3Var, fc0 fc0Var, o84 o84Var, gm2 gm2Var2) {
        this.f43406a = q41Var;
        this.f43407b = c0618qn;
        this.f43408c = r60Var;
        this.f43409d = n84Var;
        this.f43410e = gm2Var;
        this.f43411f = r60Var2;
        this.f43412g = tw3Var;
        this.f43414i = fc0Var;
        this.f43415j = o84Var;
        this.f43416k = gm2Var2;
        mg8 mg8VarM51e = a25.m51e(0L);
        this.f43420o = mg8VarM51e;
        this.f43421p = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: f */
    public static Object m12970f(qg2 qg2Var, qq7 qq7Var) throws ji2 {
        if (qq7Var instanceof pq7) {
            return ((pq7) qq7Var).f27693a;
        }
        if (qq7Var instanceof nq7) {
            throw new ji2((uk5) ((nq7) qq7Var).f24238a, qg2Var);
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m12971a(t07 t07Var, long j, pn1 pn1Var) throws ji2 {
        b04.m782t(pn1Var.mo914q());
        if (!((Boolean) this.f43407b.mo5o(t07Var, new Long(j))).booleanValue()) {
            throw new ji2();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m12972b(t07 t07Var, long j, pn1 pn1Var) throws Throwable {
        ki2 ki2Var;
        t07 t07Var2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (pn1Var instanceof ki2) {
            ki2Var = (ki2) pn1Var;
            int i = ki2Var.f17926q;
            if ((i & Integer.MIN_VALUE) != 0) {
                ki2Var.f17926q = i - Integer.MIN_VALUE;
            } else {
                ki2Var = new ki2(this, pn1Var);
            }
        } else {
            ki2Var = new ki2(this, pn1Var);
        }
        Object obj = ki2Var.f17924o;
        int i2 = ki2Var.f17926q;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                m12974d();
                ki2Var.f17921l = t07Var;
                xf5 xf5Var3 = this.f43418m;
                ki2Var.f17922m = xf5Var3;
                ki2Var.f17923n = j;
                ki2Var.f17926q = 1;
                if (xf5Var3.mo11012f(ki2Var) != ap1Var) {
                    t07Var2 = t07Var;
                    xf5Var = xf5Var3;
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = ki2Var.f17922m;
                try {
                    yy4.m12769w(obj);
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            j = ki2Var.f17923n;
            xf5Var = ki2Var.f17922m;
            t07Var2 = ki2Var.f17921l;
            yy4.m12769w(obj);
            if (((Boolean) this.f43407b.mo5o(t07Var2, new Long(j))).booleanValue() && this.f43417l.getValue() == null) {
                r60 r60Var = this.f43411f;
                wn2 wn2Var = wn2.f38991i;
                Long l = new Long(j);
                ki2Var.f17921l = null;
                ki2Var.f17922m = xf5Var;
                ki2Var.f17923n = j;
                ki2Var.f17926q = 2;
                if (r60Var.mo272m(wn2Var, t07Var2, l, ki2Var) != ap1Var) {
                    xf5Var2 = xf5Var;
                    xf5Var = xf5Var2;
                }
                return ap1Var;
            }
            xf5Var.mo11013g(null);
            return dc9.f5870a;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e2, code lost:
    
        if (r4 == r13) goto L34;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12973c(p000.fh2 r19, p000.t07 r20, long r21, p000.rg2 r23, p000.pn1 r24) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zi2.m12973c(fh2, t07, long, rg2, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public final void m12974d() {
        mg8 mg8Var;
        Object value;
        hi2 hi2Var;
        this.f43419n.m7180l(null);
        do {
            mg8Var = this.f43417l;
            value = mg8Var.getValue();
            hi2Var = (hi2) value;
        } while (!mg8Var.m7179k(value, null));
        if (hi2Var != null) {
            hi2Var.f12841b.mo895i(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m12975e(p84 p84Var, pn1 pn1Var) throws Throwable {
        qi2 qi2Var;
        p84 p84Var2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        Object value;
        if (pn1Var instanceof qi2) {
            qi2Var = (qi2) pn1Var;
            int i = qi2Var.f28851p;
            if ((i & Integer.MIN_VALUE) != 0) {
                qi2Var.f28851p = i - Integer.MIN_VALUE;
            } else {
                qi2Var = new qi2(this, pn1Var);
            }
        } else {
            qi2Var = new qi2(this, pn1Var);
        }
        Object obj = qi2Var.f28849n;
        int i2 = qi2Var.f28851p;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                m12974d();
                qi2Var.f28847l = p84Var;
                xf5 xf5Var3 = this.f43418m;
                qi2Var.f28848m = xf5Var3;
                qi2Var.f28851p = 1;
                if (xf5Var3.mo11012f(qi2Var) != ap1Var) {
                    p84Var2 = p84Var;
                    xf5Var = xf5Var3;
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = qi2Var.f28848m;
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
            xf5Var = qi2Var.f28848m;
            p84Var2 = qi2Var.f28847l;
            yy4.m12769w(obj);
            this.f43419n.m7180l(null);
            mg8 mg8Var = this.f43420o;
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, new Long(((Number) value).longValue() + 1)));
            qi2Var.f28847l = null;
            qi2Var.f28848m = xf5Var;
            qi2Var.f28851p = 2;
            if (p84Var2.mo37c(qi2Var) != ap1Var) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r10 == r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v9, types: [yy8] */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12976g(p000.rg2 r6, p000.qg2 r7, p000.qg2 r8, p000.y73 r9, p000.pn1 r10) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zi2.m12976g(rg2, qg2, qg2, y73, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [b44, z22] */
    /* JADX WARN: Type inference failed for: r0v8, types: [b44, z22] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.concurrent.CancellationException, qo1] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [mg8] */
    /* JADX WARN: Type inference failed for: r6v5 */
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
    /* JADX INFO: renamed from: h */
    public final Object m12977h(fh2 fh2Var, t07 t07Var, long j, rg2 rg2Var, pn1 pn1Var) throws Throwable {
        si2 si2Var;
        t07 t07Var2;
        long j2;
        hi2 hi2Var;
        ?? r10;
        long j3;
        Object nq7Var;
        ?? r11;
        fh2 fh2Var2 = fh2Var;
        if (pn1Var instanceof si2) {
            si2Var = (si2) pn1Var;
            int i = si2Var.f32340q;
            if ((i & Integer.MIN_VALUE) != 0) {
                si2Var.f32340q = i - Integer.MIN_VALUE;
            } else {
                si2Var = new si2(this, pn1Var);
            }
        } else {
            si2Var = new si2(this, pn1Var);
        }
        si2 si2Var2 = si2Var;
        Object objM866C = si2Var2.f32338o;
        int i2 = si2Var2.f32340q;
        C0618qn c0618qn = this.f43407b;
        ?? r13 = this.f43417l;
        sk5 sk5Var = sk5.f32500i;
        if (i2 == 0) {
            yy4.m12769w(objM866C);
            sh2 sh2Var = fh2Var2.f9421a;
            ?? r0 = 0;
            ii2 ii2Var = new ii2(t07Var, j, sh2Var.f32274d, sh2Var.f32272b, sh2Var.f32273c, fh2Var2.f9423c);
            t07Var2 = t07Var;
            j2 = j;
            while (((Boolean) c0618qn.mo5o(t07Var2, new Long(j2))).booleanValue()) {
                hi2Var = (hi2) r13.getValue();
                if (hi2Var == null || !hi2Var.f12840a.equals(ii2Var)) {
                    ?? r12 = r0;
                    ?? M2788l = e65.m2788l(this.f43406a, r12, cp1.f4895j, new ti2(this, fh2Var2, t07Var2, j2, rg2Var, null), 1);
                    hi2 hi2Var2 = new hi2(ii2Var, M2788l);
                    if (r13.m7179k(hi2Var, hi2Var2)) {
                        if (hi2Var != null) {
                            hi2Var.f12841b.mo895i(r12);
                        }
                        hi2Var = hi2Var2;
                        r10 = r12;
                    } else {
                        M2788l.mo895i(r12);
                        fh2Var2 = fh2Var;
                        r0 = r12;
                    }
                } else {
                    r10 = r0;
                }
                try {
                    z22 z22Var = hi2Var.f12841b;
                    si2Var2.f32335l = t07Var2;
                    si2Var2.f32336m = hi2Var;
                    si2Var2.f32337n = j2;
                    si2Var2.f32340q = 1;
                    objM866C = z22Var.m866C(si2Var2);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM866C == ap1Var) {
                        return ap1Var;
                    }
                    j3 = j2;
                    r10 = r10;
                } catch (CancellationException unused) {
                    qo1 qo1Var = si2Var2.f27540j;
                    qo1Var.getClass();
                    b04.m782t(qo1Var);
                    nq7Var = new nq7(sk5Var);
                    j3 = j2;
                    r11 = r10;
                }
            }
            return new nq7(sk5Var);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = si2Var2.f32337n;
        hi2 hi2Var3 = si2Var2.f32336m;
        t07 t07Var3 = si2Var2.f32335l;
        try {
            yy4.m12769w(objM866C);
            hi2Var = hi2Var3;
            r10 = 0;
            t07Var2 = t07Var3;
        } catch (CancellationException unused2) {
            hi2Var = hi2Var3;
            r10 = 0;
            t07Var2 = t07Var3;
            j2 = j3;
            qo1 qo1Var2 = si2Var2.f27540j;
            qo1Var2.getClass();
            b04.m782t(qo1Var2);
            nq7Var = new nq7(sk5Var);
            j3 = j2;
            r11 = r10;
            if (!((Boolean) c0618qn.mo5o(t07Var2, new Long(j3))).booleanValue()) {
                return new nq7(sk5Var);
            }
            if (nq7Var instanceof nq7) {
                r13.m7179k(hi2Var, r11);
                return nq7Var;
            }
            if (r13.getValue() == hi2Var) {
                return nq7Var;
            }
            return new nq7(sk5Var);
        }
        try {
            nq7Var = (qq7) objM866C;
            r11 = r10;
        } catch (CancellationException unused3) {
            j2 = j3;
            qo1 qo1Var3 = si2Var2.f27540j;
            qo1Var3.getClass();
            b04.m782t(qo1Var3);
            nq7Var = new nq7(sk5Var);
            j3 = j2;
            r11 = r10;
        }
        if (!((Boolean) c0618qn.mo5o(t07Var2, new Long(j3))).booleanValue()) {
            return new nq7(sk5Var);
        }
        if (nq7Var instanceof nq7) {
            r13.m7179k(hi2Var, r11);
            return nq7Var;
        }
        if (r13.getValue() == hi2Var) {
            return nq7Var;
        }
        return new nq7(sk5Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:42:0x0103  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r5 != r12) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013f, code lost:
    
        if (r5 == r12) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12978i(java.lang.String r25, p000.cj2 r26, p000.yy8 r27, p000.t07 r28, long r29, p000.pn1 r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zi2.m12978i(java.lang.String, cj2, yy8, t07, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:93:0x00ca A[EDGE_INSN: B:93:0x00ca->B:24:0x00ca BREAK  A[LOOP:2: B:18:0x00ad->B:23:0x00c7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01e3 -> B:66:0x01eb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:93:0x00ca
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: j */
    public final java.io.Serializable m12979j(java.util.List r21, p000.ei2 r22, p000.cj2 r23, p000.yy8 r24, p000.t07 r25, long r26, p000.rg2 r28, p000.pn1 r29) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zi2.m12979j(java.util.List, ei2, cj2, yy8, t07, long, rg2, pn1):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012c A[Catch: all -> 0x01da, TRY_ENTER, TryCatch #4 {all -> 0x01da, blocks: (B:45:0x0128, B:47:0x012c, B:48:0x0142, B:50:0x0158, B:52:0x0166, B:54:0x0177, B:59:0x0182, B:67:0x01ad, B:72:0x01d9), top: B:85:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0142 A[Catch: all -> 0x01da, TryCatch #4 {all -> 0x01da, blocks: (B:45:0x0128, B:47:0x012c, B:48:0x0142, B:50:0x0158, B:52:0x0166, B:54:0x0177, B:59:0x0182, B:67:0x01ad, B:72:0x01d9), top: B:85:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:57:0x017e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0182 A[Catch: all -> 0x01da, TryCatch #4 {all -> 0x01da, blocks: (B:45:0x0128, B:47:0x012c, B:48:0x0142, B:50:0x0158, B:52:0x0166, B:54:0x0177, B:59:0x0182, B:67:0x01ad, B:72:0x01d9), top: B:85:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int, short] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX INFO: renamed from: k */
    public final Serializable m12980k(t07 t07Var, int i, long j, rg2 rg2Var, pn1 pn1Var) {
        yi2 yi2Var;
        Object obj;
        xf5 xf5Var;
        ap1 ap1Var;
        long j2;
        xf5 xf5Var2;
        t07 t07Var2;
        rg2 rg2Var2;
        long j3;
        ?? r12;
        yy8 yy8VarMo720a;
        rg2 rg2Var3;
        yy8 yy8Var;
        ?? r0;
        long j4;
        ox5 ox5Var;
        Object obj2;
        ox5 ox5Var2;
        Object obj3;
        j07 j07Var;
        boolean z;
        if (pn1Var instanceof yi2) {
            yi2Var = (yi2) pn1Var;
            int i2 = yi2Var.f41908u;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yi2Var.f41908u = i2 - Integer.MIN_VALUE;
            } else {
                yi2Var = new yi2(this, pn1Var);
            }
        } else {
            yi2Var = new yi2(this, pn1Var);
        }
        Object obj4 = yi2Var.f41906s;
        int i3 = yi2Var.f41908u;
        qg2 qg2Var = qg2.DISK_MISS;
        mg8 mg8Var = this.f43419n;
        y73 y73Var = this.f43414i;
        mg8 mg8Var2 = this.f43420o;
        ap1 ap1Var2 = ap1.f1423i;
        try {
            try {
                if (i3 == 0) {
                    ap1Var = ap1Var2;
                    yy4.m12769w(obj4);
                    long jLongValue = ((Number) mg8Var2.getValue()).longValue();
                    yi2Var.f41899l = t07Var;
                    yi2Var.f41900m = rg2Var;
                    xf5 xf5Var3 = this.f43418m;
                    yi2Var.f41901n = xf5Var3;
                    int i4 = i;
                    yi2Var.f41903p = i4 == true ? (short) 1 : (short) 0;
                    j2 = j;
                    yi2Var.f41904q = j2;
                    yi2Var.f41905r = jLongValue;
                    yi2Var.f41908u = 1;
                    if (xf5Var3.mo11012f(yi2Var) != ap1Var) {
                        xf5Var2 = xf5Var3;
                        t07Var2 = t07Var;
                        rg2Var2 = rg2Var;
                        j3 = jLongValue;
                        r12 = i4;
                    }
                    return ap1Var;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4 = yi2Var.f41905r;
                    short s = yi2Var.f41903p;
                    yy8 yy8Var2 = yi2Var.f41902o;
                    xf5Var = yi2Var.f41901n;
                    rg2Var3 = yi2Var.f41900m;
                    t07 t07Var3 = yi2Var.f41899l;
                    try {
                        try {
                            yy4.m12769w(obj4);
                            t07Var2 = t07Var3;
                            mg8Var2 = mg8Var2;
                            yy8Var = yy8Var2;
                            r0 = s;
                            try {
                                ox5Var2 = (ox5) obj4;
                                if (ox5Var2 == null) {
                                    rg2.m9269t(rg2Var3, qg2Var, null, new Long(re2.m9258d(yy8.m12773a(yy8Var.f42536i))), 2);
                                } else {
                                    obj3 = ox5Var2.f26457j;
                                    qo1 qo1Var = yi2Var.f27540j;
                                    qo1Var.getClass();
                                    b04.m782t(qo1Var);
                                    if (((Boolean) y73Var.mo37c(t07Var2)).booleanValue() && ((Number) mg8Var2.getValue()).longValue() == j4) {
                                        j07Var = (j07) obj3;
                                        j07Var.getClass();
                                        t07Var2.getClass();
                                        if (z14.m12812k(j07Var.f15468b, t07Var2) || j07Var.f15476j != r0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z) {
                                            mg8Var.m7180l(obj3);
                                            rg2.m9269t(rg2Var3, qg2.DISK_HIT, null, new Long(re2.m9258d(yy8.m12773a(yy8Var.f42536i))), 2);
                                            ox5Var = ox5Var2;
                                            xf5Var2 = xf5Var;
                                            obj2 = null;
                                            xf5Var2.mo11013g(obj2);
                                            return ox5Var;
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                                yy8VarMo720a = yy8Var;
                                tk5 tk5Var = new tk5(new IllegalStateException("Unable to prepare Echo soundtrack"));
                                Long l = new Long(re2.m9258d(yy8.m12773a(yy8VarMo720a.f42536i)));
                                rg2Var3.getClass();
                                ((n83) rg2Var3.f30433j).mo25g(qg2Var, tk5Var, l);
                            }
                        } catch (Exception unused2) {
                            yy8VarMo720a = yy8Var2;
                            tk5 tk5Var2 = new tk5(new IllegalStateException("Unable to prepare Echo soundtrack"));
                            Long l2 = new Long(re2.m9258d(yy8.m12773a(yy8VarMo720a.f42536i)));
                            rg2Var3.getClass();
                            ((n83) rg2Var3.f30433j).mo25g(qg2Var, tk5Var2, l2);
                            xf5Var2 = xf5Var;
                            obj2 = null;
                            ox5Var = null;
                            xf5Var2.mo11013g(obj2);
                            return ox5Var;
                        } catch (Throwable th) {
                            th = th;
                            obj = null;
                            xf5Var.mo11013g(obj);
                            throw th;
                        }
                        xf5Var2 = xf5Var;
                        obj2 = null;
                        ox5Var = null;
                        xf5Var2.mo11013g(obj2);
                        return ox5Var;
                    } catch (CancellationException e) {
                        throw e;
                    }
                }
                long j5 = yi2Var.f41905r;
                ap1Var = ap1Var2;
                long j6 = yi2Var.f41904q;
                short s2 = yi2Var.f41903p;
                xf5 xf5Var4 = yi2Var.f41901n;
                rg2Var2 = yi2Var.f41900m;
                t07Var2 = yi2Var.f41899l;
                yy4.m12769w(obj4);
                xf5Var2 = xf5Var4;
                r12 = s2;
                j3 = j5;
                j2 = j6;
                if (((Boolean) y73Var.mo37c(t07Var2)).booleanValue()) {
                    try {
                        if (((Number) mg8Var2.getValue()).longValue() == j3) {
                            j07 j07Var2 = (j07) mg8Var.getValue();
                            try {
                                if (j07Var2 != null) {
                                    t07Var2.getClass();
                                    if (z14.m12812k(j07Var2.f15468b, t07Var2) && j07Var2.f15476j == r12) {
                                        rg2.m9269t(rg2Var2, qg2.MEMORY_HIT, null, null, 6);
                                        ox5Var = new ox5(j07Var2.f15467a, j07Var2);
                                    }
                                    obj2 = null;
                                }
                                o83 o83Var = this.f43415j;
                                Integer num = new Integer((int) r12);
                                Long l3 = new Long(j2);
                                yi2Var.f41899l = t07Var2;
                                yi2Var.f41900m = rg2Var2;
                                yi2Var.f41901n = xf5Var2;
                                yi2Var.f41902o = yy8VarMo720a;
                                yi2Var.f41903p = r12;
                                yi2Var.f41904q = j2;
                                yi2Var.f41905r = j3;
                                yi2Var.f41908u = 2;
                                Object objMo272m = o83Var.mo272m(t07Var2, num, l3, yi2Var);
                                if (objMo272m != ap1Var) {
                                    yy8Var = yy8VarMo720a;
                                    xf5Var = xf5Var2;
                                    obj4 = objMo272m;
                                    rg2Var3 = rg2Var2;
                                    r0 = r12;
                                    j4 = j3;
                                    ox5Var2 = (ox5) obj4;
                                    if (ox5Var2 == null) {
                                        rg2.m9269t(rg2Var3, qg2Var, null, new Long(re2.m9258d(yy8.m12773a(yy8Var.f42536i))), 2);
                                    } else {
                                        obj3 = ox5Var2.f26457j;
                                        qo1 qo1Var2 = yi2Var.f27540j;
                                        qo1Var2.getClass();
                                        b04.m782t(qo1Var2);
                                        if (((Boolean) y73Var.mo37c(t07Var2)).booleanValue()) {
                                            j07Var = (j07) obj3;
                                            j07Var.getClass();
                                            t07Var2.getClass();
                                            if (z14.m12812k(j07Var.f15468b, t07Var2)) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                mg8Var.m7180l(obj3);
                                                rg2.m9269t(rg2Var3, qg2.DISK_HIT, null, new Long(re2.m9258d(yy8.m12773a(yy8Var.f42536i))), 2);
                                                ox5Var = ox5Var2;
                                                xf5Var2 = xf5Var;
                                                obj2 = null;
                                            }
                                        }
                                    }
                                    xf5Var2 = xf5Var;
                                }
                                return ap1Var;
                            } catch (CancellationException e2) {
                                throw e2;
                            } catch (Exception unused3) {
                                xf5Var = xf5Var2;
                                rg2Var3 = rg2Var2;
                                tk5 tk5Var3 = new tk5(new IllegalStateException("Unable to prepare Echo soundtrack"));
                                Long l4 = new Long(re2.m9258d(yy8.m12773a(yy8VarMo720a.f42536i)));
                                rg2Var3.getClass();
                                ((n83) rg2Var3.f30433j).mo25g(qg2Var, tk5Var3, l4);
                                xf5Var2 = xf5Var;
                                obj2 = null;
                                ox5Var = null;
                                xf5Var2.mo11013g(obj2);
                                return ox5Var;
                            }
                            yy8VarMo720a = this.f43413h.mo720a();
                        }
                        xf5Var2.mo11013g(obj2);
                        return ox5Var;
                    } catch (Throwable th2) {
                        th = th2;
                        xf5Var = xf5Var2;
                        obj = null;
                        xf5Var.mo11013g(obj);
                        throw th;
                    }
                }
                obj2 = null;
                ox5Var = null;
                xf5Var2.mo11013g(obj2);
                return ox5Var;
            } catch (Throwable th3) {
                th = th3;
                obj = null;
                xf5Var = xf5Var2;
                xf5Var.mo11013g(obj);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
