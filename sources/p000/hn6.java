package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hn6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ String f13074A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ long f13075B;

    /* JADX INFO: renamed from: m */
    public ck7 f13076m;

    /* JADX INFO: renamed from: n */
    public Object f13077n;

    /* JADX INFO: renamed from: o */
    public wo6 f13078o;

    /* JADX INFO: renamed from: p */
    public Object f13079p;

    /* JADX INFO: renamed from: q */
    public String f13080q;

    /* JADX INFO: renamed from: r */
    public Object f13081r;

    /* JADX INFO: renamed from: s */
    public hn6 f13082s;

    /* JADX INFO: renamed from: t */
    public C0561p3 f13083t;

    /* JADX INFO: renamed from: u */
    public C0561p3 f13084u;

    /* JADX INFO: renamed from: v */
    public long f13085v;

    /* JADX INFO: renamed from: w */
    public byte f13086w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ wo6 f13087x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ jk4 f13088y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ String f13089z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn6(long j, nn1 nn1Var, jk4 jk4Var, wo6 wo6Var, String str, String str2) {
        super(1, nn1Var);
        this.f13087x = wo6Var;
        this.f13088y = jk4Var;
        this.f13089z = str;
        this.f13074A = str2;
        this.f13075B = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((hn6) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new hn6(this.f13075B, nn1Var, this.f13088y, this.f13087x, this.f13089z, this.f13074A);
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x07c9: MOVE (r1 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:1994), block:B:292:0x07c9 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0268: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:617), block:B:53:0x0268 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 2124
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hn6.mo7w(java.lang.Object):java.lang.Object");
    }
}
