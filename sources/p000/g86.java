package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g86 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public ck7 f10698m;

    /* JADX INFO: renamed from: n */
    public byte f10699n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ l86 f10700o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ kb6 f10701p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f10702q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f10703r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f10704s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f10705t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String f10706u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ boolean f10707v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g86(l86 l86Var, kb6 kb6Var, boolean z, boolean z2, long j, String str, String str2, boolean z3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f10700o = l86Var;
        this.f10701p = kb6Var;
        this.f10702q = z;
        this.f10703r = z2;
        this.f10704s = j;
        this.f10705t = str;
        this.f10706u = str2;
        this.f10707v = z3;
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m3968A(l86 l86Var, long j, kb6 kb6Var, String str, String str2) {
        if (l86Var.f19352a0 != j) {
            return false;
        }
        kb6 kb6Var2 = l86Var.f19370j0;
        if (!z14.m12812k(kb6Var2 != null ? kb6Var2.f17566a : null, kb6Var.f17566a)) {
            return false;
        }
        kb6 kb6Var3 = l86Var.f19370j0;
        return z14.m12812k(kb6Var3 != null ? kb6Var3.f17569d : null, kb6Var.f17569d) && z14.m12812k(l86Var.f19355c.getValue(), str) && z14.m12812k(l86Var.f19359e.m10105h(), str2);
    }

    /* JADX INFO: renamed from: y */
    public static final void m3969y(l86 l86Var, boolean z, ck7 ck7Var, uk5 uk5Var) {
        Long l;
        boolean z2 = l86Var.f19384q0;
        se7 se7Var = l86Var.f19399y;
        if (z2) {
            mg8 mg8Var = l86Var.f19397x;
            sa6 sa6VarM9707a = sa6.m9707a((sa6) se7Var.f32186i.getValue(), null, 0, null, false, false, 0L, 0L, jd4.m5641b(mc4.f21920v2, new Object[0]), null, false, null, null, null, null, null, null, null, null, null, null, false, 2097023);
            mg8Var.getClass();
            mg8Var.m7181m(null, sa6VarM9707a);
            if (z && uk5Var != null && db6.m2290a(uk5Var) && l86Var.f19386r0 == ra6.f30226k && ((sa6) se7Var.f32186i.getValue()).f32009c == xa6.f40020m) {
                pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
                long jMax = Math.max(5000L, (pk5Var == null || (l = pk5Var.f27408k) == null) ? 0L : l.longValue());
                ck7Var.f4584i = jMax <= 30000 ? Long.valueOf(jMax) : null;
            }
        }
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((g86) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new g86(this.f10700o, this.f10701p, this.f10702q, this.f10703r, this.f10704s, this.f10705t, this.f10706u, this.f10707v, nn1Var);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 30841. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r53) {
        /*
            Method dump skipped, instruction units count: 3084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.g86.mo7w(java.lang.Object):java.lang.Object");
    }
}
