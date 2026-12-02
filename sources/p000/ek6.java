package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ek6 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public nt6 f7882k;

    /* JADX INFO: renamed from: l */
    public float f7883l;

    /* JADX INFO: renamed from: m */
    public float f7884m;

    /* JADX INFO: renamed from: n */
    public float f7885n;

    /* JADX INFO: renamed from: o */
    public float f7886o;

    /* JADX INFO: renamed from: p */
    public float f7887p;

    /* JADX INFO: renamed from: q */
    public byte f7888q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ nn1 f7889r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f7890s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ yi4 f7891t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f7892u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek6(ef5 ef5Var, yi4 yi4Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7890s = ef5Var;
        this.f7891t = yi4Var;
        this.f7892u = ef5Var2;
    }

    /* JADX INFO: renamed from: y */
    public static final void m2982y(float f, float f2, yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2, float f3) {
        float fM7751j = nv4.m7751j((f3 - f) / f2, 0.0f, 1.0f);
        ef5Var.setValue(Float.valueOf(fM7751j));
        ((iq6) ((w73) ef5Var2.getValue()).mo240b()).m5240a(yi4Var, fM7751j);
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ek6) mo6u((nn1) obj2, (ep8) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        ek6 ek6Var = new ek6(this.f7890s, this.f7891t, this.f7892u, nn1Var);
        ek6Var.f7889r = (nn1) obj;
        return ek6Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f4 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:35:0x00e6, B:36:0x00ee, B:38:0x00f4, B:42:0x0116, B:44:0x011a, B:46:0x0120, B:48:0x0124, B:49:0x0128, B:31:0x00c1, B:30:0x00ac), top: B:60:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:40:0x010a A[LOOP:0: B:36:0x00ee->B:40:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0116 A[EDGE_INSN: B:63:0x0116->B:42:0x0116 BREAK  A[LOOP:0: B:36:0x00ee->B:40:0x010a], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00da -> B:9:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ek6.mo7w(java.lang.Object):java.lang.Object");
    }
}
