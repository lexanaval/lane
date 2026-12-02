package p000;

/* JADX INFO: renamed from: qe */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0609qe extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28666m;

    /* JADX INFO: renamed from: n */
    public boolean f28667n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f28668o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f28669p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f28670q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f28671r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0609qe(s69 s69Var, boolean z, long j, t69 t69Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f28666m = (byte) 4;
        this.f28670q = s69Var;
        this.f28668o = z;
        this.f28669p = j;
        this.f28671r = t69Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28666m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0609qe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C0609qe) mo6u((nn1) obj2, bool)).mo7w(dc9Var);
            case 2:
                return ((C0609qe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0609qe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0609qe) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f28666m;
        Object obj2 = this.f28671r;
        Object obj3 = this.f28670q;
        switch (b) {
            case 0:
                boolean z = this.f28668o;
                return new C0609qe((byte) 0, this.f28669p, nn1Var, (C0795ve) obj3, (String) obj2, z);
            case 1:
                C0609qe c0609qe = new C0609qe((aw3) obj3, (t07) obj2, this.f28669p, nn1Var);
                c0609qe.f28668o = ((Boolean) obj).booleanValue();
                return c0609qe;
            case 2:
                return new C0609qe((m83) obj3, (l86) obj2, this.f28669p, this.f28668o, nn1Var);
            case 3:
                boolean z2 = this.f28668o;
                return new C0609qe((byte) 3, this.f28669p, nn1Var, (em6) obj3, (fm6) obj2, z2);
            default:
                return new C0609qe((s69) obj3, this.f28668o, this.f28669p, (t69) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x031e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0331  */
    /* JADX WARN: Code duplicated, block: B:143:0x0345  */
    /* JADX WARN: Code duplicated, block: B:145:0x035b  */
    /* JADX WARN: Code duplicated, block: B:196:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:204:0x0508  */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0326 -> B:137:0x0328). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 1340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0609qe.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0609qe(m83 m83Var, l86 l86Var, long j, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f28666m = (byte) 2;
        this.f28670q = m83Var;
        this.f28671r = l86Var;
        this.f28669p = j;
        this.f28668o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0609qe(aw3 aw3Var, t07 t07Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f28666m = (byte) 1;
        this.f28670q = aw3Var;
        this.f28671r = t07Var;
        this.f28669p = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0609qe(byte b, long j, nn1 nn1Var, Object obj, Object obj2, boolean z) {
        super(2, nn1Var);
        this.f28666m = b;
        this.f28670q = obj;
        this.f28671r = obj2;
        this.f28668o = z;
        this.f28669p = j;
    }
}
