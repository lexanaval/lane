package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jg7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public ig7 f16216m;

    /* JADX INFO: renamed from: n */
    public long f16217n;

    /* JADX INFO: renamed from: o */
    public byte f16218o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ boolean f16219p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ pg7 f16220q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f16221r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ qn4 f16222s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f16223t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String f16224u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ri7 f16225v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f16226w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ef5 f16227x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg7(pg7 pg7Var, String str, qn4 qn4Var, String str2, String str3, ri7 ri7Var, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f16220q = pg7Var;
        this.f16221r = str;
        this.f16222s = qn4Var;
        this.f16223t = str2;
        this.f16224u = str3;
        this.f16225v = ri7Var;
        this.f16226w = ef5Var;
        this.f16227x = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((jg7) mo6u((nn1) obj2, bool)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        jg7 jg7Var = new jg7(this.f16220q, this.f16221r, this.f16222s, this.f16223t, this.f16224u, this.f16225v, this.f16226w, this.f16227x, nn1Var);
        jg7Var.f16219p = ((Boolean) obj).booleanValue();
        return jg7Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b A[PHI: r2 r13
  0x005b: PHI (r2v2 ig7) = (r2v1 ig7), (r2v7 ig7) binds: [B:22:0x005a, B:40:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r13v1 long) = (r13v0 long), (r13v2 long) binds: [B:22:0x005a, B:40:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0075 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cb -> B:23:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.jg7.mo7w(java.lang.Object):java.lang.Object");
    }
}
