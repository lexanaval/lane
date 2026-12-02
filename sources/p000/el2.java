package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class el2 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final C0625qu f7915b;

    /* JADX INFO: renamed from: c */
    public final se7 f7916c;

    /* JADX INFO: renamed from: d */
    public final kg8 f7917d;

    /* JADX INFO: renamed from: e */
    public final rg2 f7918e;

    /* JADX INFO: renamed from: f */
    public final zi2 f7919f;

    /* JADX INFO: renamed from: g */
    public final lo2 f7920g;

    /* JADX INFO: renamed from: h */
    public final az8 f7921h;

    /* JADX INFO: renamed from: i */
    public final w73 f7922i;

    /* JADX INFO: renamed from: j */
    public final c82 f7923j;

    /* JADX INFO: renamed from: k */
    public final mg8 f7924k;

    /* JADX INFO: renamed from: l */
    public final se7 f7925l;

    /* JADX INFO: renamed from: m */
    public final se7 f7926m;

    /* JADX INFO: renamed from: n */
    public xf8 f7927n;

    /* JADX INFO: renamed from: o */
    public boolean f7928o;

    /* JADX INFO: renamed from: p */
    public p34 f7929p;

    /* JADX INFO: renamed from: q */
    public xf8 f7930q;

    /* JADX INFO: renamed from: r */
    public yy8 f7931r;

    /* JADX INFO: renamed from: s */
    public long f7932s;

    /* JADX INFO: renamed from: t */
    public boolean f7933t;

    /* JADX INFO: renamed from: u */
    public long f7934u;

    /* JADX INFO: renamed from: v */
    public boolean f7935v;

    /* JADX INFO: renamed from: w */
    public xg1 f7936w;

    public el2(C0625qu c0625qu, se7 se7Var, kg8 kg8Var, rg2 rg2Var, zi2 zi2Var, lo2 lo2Var, v44 v44Var, ex2 ex2Var, c82 c82Var) {
        lo2Var.getClass();
        this.f7915b = c0625qu;
        this.f7916c = se7Var;
        this.f7917d = kg8Var;
        this.f7918e = rg2Var;
        this.f7919f = zi2Var;
        this.f7920g = lo2Var;
        this.f7921h = zy8.f44119a;
        this.f7922i = v44Var;
        this.f7923j = c82Var;
        mg8 mg8VarM51e = a25.m51e(new wk2((t07) se7Var.f32186i.getValue(), null, null, null, false, 126));
        this.f7924k = mg8VarM51e;
        this.f7925l = ni0.m7572t(mg8VarM51e);
        this.f7926m = ni0.m7553i0(ex2Var, r00.m9066R(this), n88.f23434a, v44Var.mo240b());
        this.f7932s = ((Number) lo2Var.getValue()).longValue();
        this.f7933t = ((Boolean) kg8Var.getValue()).booleanValue();
        this.f7934u = ((Number) zi2Var.f43421p.f32186i.getValue()).longValue();
        nn1 nn1Var = null;
        e65.m2776G(r00.m9066R(this), null, null, new al2(this, nn1Var, (byte) 0), 3);
        e65.m2776G(r00.m9066R(this), null, null, new al2(this, nn1Var, (byte) 1), 3);
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m2989C(el2 el2Var, t07 t07Var, long j, long j2) {
        return el2Var.m2996v(j, t07Var) && !((Boolean) el2Var.f7917d.getValue()).booleanValue() && ((Number) el2Var.f7920g.getValue()).longValue() == j2 && ((Boolean) el2Var.f7922i.mo240b()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: A */
    public final Object m2990A(t07 t07Var, long j, fh2 fh2Var, j07 j07Var, pn1 pn1Var) {
        cl2 cl2Var;
        j07 j07Var2;
        long j2;
        t07 t07Var2;
        fh2 fh2Var2;
        if (pn1Var instanceof cl2) {
            cl2Var = (cl2) pn1Var;
            int i = cl2Var.f4605r;
            if ((i & Integer.MIN_VALUE) != 0) {
                cl2Var.f4605r = i - Integer.MIN_VALUE;
            } else {
                cl2Var = new cl2(this, pn1Var);
            }
        } else {
            cl2Var = new cl2(this, pn1Var);
        }
        Object objM9277q = cl2Var.f4603p;
        int i2 = cl2Var.f4605r;
        if (i2 == 0) {
            yy4.m12769w(objM9277q);
            rg2.m9269t(m2993E(t07Var), qg2.BOOKMARK_READ, null, null, 6);
            s58 s58Var = new s58(t07Var.f33186c, fh2Var.f9421a);
            cl2Var.f4599l = t07Var;
            cl2Var.f4600m = fh2Var;
            j07Var2 = j07Var;
            cl2Var.f4601n = j07Var2;
            j2 = j;
            cl2Var.f4602o = j2;
            cl2Var.f4605r = 1;
            objM9277q = this.f7918e.m9277q(s58Var, cl2Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9277q == ap1Var) {
                return ap1Var;
            }
            t07Var2 = t07Var;
            fh2Var2 = fh2Var;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = cl2Var.f4602o;
            j07Var2 = cl2Var.f4601n;
            fh2 fh2Var3 = cl2Var.f4600m;
            t07 t07Var3 = cl2Var.f4599l;
            yy4.m12769w(objM9277q);
            fh2Var2 = fh2Var3;
            t07Var2 = t07Var3;
            j2 = j3;
        }
        j07 j07Var3 = j07Var2;
        boolean zBooleanValue = ((Boolean) objM9277q).booleanValue();
        qo1 qo1Var = cl2Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (m2996v(j2, t07Var2) && !((wk2) this.f7925l.f32186i.getValue()).m11575b() && ((Boolean) this.f7922i.mo240b()).booleanValue()) {
            this.f7928o = true;
            wk2 wk2Var = new wk2(t07Var2, fh2Var2, j07Var3, null, zBooleanValue, 80);
            mg8 mg8Var = this.f7924k;
            mg8Var.getClass();
            mg8Var.m7181m(null, wk2Var);
            rg2.m9269t(m2993E(t07Var2), zBooleanValue ? qg2.SUMMARY_READY : qg2.BANNER_READY, null, null, 6);
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x016d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0171  */
    /* JADX WARN: Code duplicated, block: B:50:0x017f  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0122, code lost:
    
        if (r28.f7919f.m12972b(r5, r3, r6) == r9) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7, types: [fh2, java.lang.Long, java.lang.Object, rg2, t07, uk5] */
    /* JADX WARN: Type inference failed for: r13v9 */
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
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2991B(p000.t07 r29, p000.pn1 r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.el2.m2991B(t07, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: D */
    public final void m2992D() {
        rg2 rg2Var;
        t07 t07Var = (t07) this.f7916c.f32186i.getValue();
        se7 se7Var = this.f7925l;
        boolean zM12812k = z14.m12812k(t07Var, ((wk2) se7Var.f32186i.getValue()).f38860a);
        long j = this.f7934u;
        zi2 zi2Var = this.f7919f;
        boolean z = j != ((Number) zi2Var.f43421p.f32186i.getValue()).longValue();
        long j2 = this.f7932s;
        lo2 lo2Var = this.f7920g;
        long jLongValue = ((Number) lo2Var.getValue()).longValue();
        kg8 kg8Var = this.f7917d;
        boolean z2 = (j2 == jLongValue && this.f7933t == ((Boolean) kg8Var.getValue()).booleanValue()) ? false : true;
        this.f7932s = ((Number) lo2Var.getValue()).longValue();
        this.f7933t = ((Boolean) kg8Var.getValue()).booleanValue();
        this.f7934u = ((Number) zi2Var.f43421p.f32186i.getValue()).longValue();
        if (!zM12812k || z || (z2 && !((wk2) se7Var.f32186i.getValue()).m11575b())) {
            xg1 xg1Var = this.f7936w;
            if (xg1Var != null && (rg2Var = (rg2) xg1Var.f40269p) != null) {
                rg2.m9269t(rg2Var, !zM12812k ? qg2.OWNER_CHANGED : qg2.ENVIRONMENT_CHANGED, null, null, 6);
            }
            this.f7936w = null;
        }
        if (!zM12812k || z) {
            xf8 xf8Var = this.f7927n;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            this.f7927n = null;
            this.f7928o = false;
            if (!zM12812k && ((wk2) se7Var.f32186i.getValue()).f38860a != null) {
                zi2Var.m12974d();
            }
            wk2 wk2Var = new wk2(t07Var, null, null, null, false, 126);
            mg8 mg8Var = this.f7924k;
            mg8Var.getClass();
            mg8Var.m7181m(null, wk2Var);
            this.f7931r = null;
        } else {
            if (!z2 || ((wk2) se7Var.f32186i.getValue()).m11575b()) {
                return;
            }
            p34 p34Var = this.f7929p;
            if (p34Var != null && p34Var.mo892g()) {
                this.f7928o = false;
            }
            if (z14.m12812k(((wk2) se7Var.f32186i.getValue()).f38864e, qk5.f28926i)) {
                this.f7931r = null;
            }
        }
        xf8 xf8Var2 = this.f7930q;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f7930q = null;
        p34 p34Var2 = this.f7929p;
        if (p34Var2 != null) {
            p34Var2.mo895i(null);
        }
        this.f7929p = null;
    }

    /* JADX INFO: renamed from: E */
    public final rg2 m2993E(t07 t07Var) {
        c82 c82Var = this.f7923j;
        if (c82Var == null) {
            return rg2.f30431k;
        }
        xg1 xg1Var = this.f7936w;
        if (xg1Var != null) {
            if (!z14.m12812k((t07) xg1Var.f40263j, t07Var)) {
                xg1Var = null;
            }
            if (xg1Var != null) {
                return (rg2) xg1Var.f40269p;
            }
        }
        xg1 xg1Var2 = new xg1(t07Var, new xh2(c82Var, (byte) 2), new C0308i8(2, c82Var, c82.class, "record", "record(Lcom/skiy/lane/diagnostics/DiagnosticEvent;Lcom/skiy/lane/diagnostics/DiagnosticOwner;)V", 0, (byte) 17));
        rg2 rg2Var = (rg2) xg1Var2.f40269p;
        this.f7936w = xg1Var2;
        rg2.m9269t(rg2Var, qg2.HOME_CHECK, null, null, 6);
        return rg2Var;
    }

    /* JADX INFO: renamed from: t */
    public final void m2994t() {
        t07 t07Var;
        boolean z = this.f7935v;
        se7 se7Var = this.f7916c;
        if (z && (t07Var = (t07) se7Var.f32186i.getValue()) != null) {
            rg2.m9269t(m2993E(t07Var), qg2.SEASON_CLOSED, null, null, 6);
        }
        xf8 xf8Var = this.f7927n;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f7927n = null;
        xf8 xf8Var2 = this.f7930q;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        this.f7930q = null;
        p34 p34Var = this.f7929p;
        if (p34Var != null) {
            p34Var.mo895i(null);
        }
        this.f7929p = null;
        this.f7919f.m12974d();
        this.f7928o = false;
        this.f7931r = null;
        if (((wk2) this.f7925l.f32186i.getValue()).f38866g != null) {
            return;
        }
        wk2 wk2Var = new wk2((t07) se7Var.f32186i.getValue(), null, null, null, false, 126);
        mg8 mg8Var = this.f7924k;
        mg8Var.getClass();
        mg8Var.m7181m(null, wk2Var);
    }

    /* JADX INFO: renamed from: u */
    public final void m2995u(t07 t07Var, uk5 uk5Var) {
        Long l;
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        long jLongValue = (pk5Var == null || (l = pk5Var.f27408k) == null) ? 0L : l.longValue();
        rg2.m9269t(m2993E(t07Var), qg2.LOAD_FAILED, uk5Var, null, 4);
        yy8 yy8VarMo720a = this.f7921h.mo720a();
        C0769up c0769up = re2.f30351j;
        re2 re2Var = new re2(C0823w5.m11359V(5, ve2.SECONDS));
        re2 re2Var2 = new re2(C0823w5.m11360W(jLongValue, ve2.MILLISECONDS));
        if (re2Var.compareTo(re2Var2) < 0) {
            re2Var = re2Var2;
        }
        this.f7931r = yy8VarMo720a.m12775c(re2Var.f30355i);
        wk2 wk2Var = new wk2(t07Var, null, null, uk5Var, false, 110);
        mg8 mg8Var = this.f7924k;
        mg8Var.getClass();
        mg8Var.m7181m(null, wk2Var);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m2996v(long j, t07 t07Var) {
        if (!z14.m12812k(this.f7916c.f32186i.getValue(), t07Var)) {
            return false;
        }
        zi2 zi2Var = this.f7919f;
        zi2Var.getClass();
        t07Var.getClass();
        return ((Boolean) zi2Var.f43414i.mo37c(t07Var)).booleanValue() && ((Number) zi2Var.f43421p.f32186i.getValue()).longValue() == j;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m2997w(wk2 wk2Var) {
        t07 t07Var = wk2Var.f38860a;
        return t07Var != null && wk2Var.m11575b() && wk2Var.f38862c == ((wk2) this.f7924k.getValue()).f38862c && m2996v(this.f7934u, t07Var);
    }

    /* JADX INFO: renamed from: x */
    public final void m2998x() {
        t07 t07Var = (t07) this.f7916c.f32186i.getValue();
        if (t07Var == null || ((wk2) this.f7925l.f32186i.getValue()).m11575b()) {
            return;
        }
        rg2 rg2VarM2993E = m2993E(t07Var);
        if (!((Boolean) this.f7926m.f32186i.getValue()).booleanValue() || !((Boolean) this.f7922i.mo240b()).booleanValue()) {
            rg2.m9269t(rg2VarM2993E, qg2.SEASON_CLOSED, null, null, 6);
            return;
        }
        zi2 zi2Var = this.f7919f;
        zi2Var.getClass();
        if (!((Boolean) zi2Var.f43414i.mo37c(t07Var)).booleanValue()) {
            rg2.m9269t(rg2VarM2993E, qg2.OWNER_CHANGED, null, null, 6);
            return;
        }
        if (this.f7928o) {
            m2999y(t07Var);
            return;
        }
        xf8 xf8Var = this.f7927n;
        if (xf8Var == null || !xf8Var.mo892g()) {
            this.f7927n = e65.m2776G(r00.m9066R(this), null, null, new C0631r((Object) rg2VarM2993E, (Object) this, (Object) t07Var, this.f7934u, (nn1) null, (byte) 4), 3);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m2999y(t07 t07Var) {
        if (((Boolean) this.f7917d.getValue()).booleanValue()) {
            rg2.m9269t(m2993E(t07Var), qg2.OFFLINE, null, null, 6);
        } else {
            if (this.f7930q != null) {
                return;
            }
            this.f7930q = e65.m2776G(r00.m9066R(this), null, null, new ac0(this, t07Var, this.f7934u, null), 3);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m3000z() {
        this.f7935v = false;
        p34 p34Var = this.f7929p;
        if (p34Var == this.f7930q && p34Var != null && p34Var.mo892g()) {
            this.f7928o = false;
        }
        xf8 xf8Var = this.f7930q;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f7930q = null;
    }
}
