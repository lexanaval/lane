package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cd1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public Object[] f4093m;

    /* JADX INFO: renamed from: n */
    public u71 f4094n;

    /* JADX INFO: renamed from: o */
    public byte[] f4095o;

    /* JADX INFO: renamed from: p */
    public int f4096p;

    /* JADX INFO: renamed from: q */
    public int f4097q;

    /* JADX INFO: renamed from: r */
    public int f4098r;

    /* JADX INFO: renamed from: s */
    public byte f4099s;

    /* JADX INFO: renamed from: t */
    public /* synthetic */ Object f4100t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ex2[] f4101u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ n83 f4102v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ fx2 f4103w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd1(nn1 nn1Var, fx2 fx2Var, n83 n83Var, ex2[] ex2VarArr) {
        super(2, nn1Var);
        this.f4101u = ex2VarArr;
        this.f4102v = n83Var;
        this.f4103w = fx2Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((cd1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        cd1 cd1Var = new cd1(nn1Var, this.f4103w, this.f4102v, this.f4101u);
        cd1Var.f4100t = obj;
        return cd1Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8 A[DONT_INVERT, EDGE_INSN: B:30:0x00b8->B:17:0x0076 BREAK  A[LOOP:0: B:23:0x0099->B:36:?]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:23:0x0099->B:36:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00d2 -> B:17:0x0076). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.cd1.mo7w(java.lang.Object):java.lang.Object");
    }
}
