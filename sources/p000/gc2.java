package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc2 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f10841k;

    /* JADX INFO: renamed from: l */
    public boolean f10842l;

    /* JADX INFO: renamed from: m */
    public byte f10843m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ nn1 f10844n;

    /* JADX INFO: renamed from: o */
    public Object f10845o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f10846p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f10847q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f10848r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc2(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f10841k = b;
        this.f10846p = obj;
        this.f10847q = obj2;
        this.f10848r = obj3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10841k;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((gc2) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f10841k;
        Object obj2 = this.f10848r;
        Object obj3 = this.f10847q;
        Object obj4 = this.f10846p;
        switch (b) {
            case 0:
                gc2 gc2Var = new gc2((xj7) obj4, (ck7) obj3, (ck7) obj2, nn1Var, (byte) 0);
                gc2Var.f10844n = (nn1) obj;
                return gc2Var;
            default:
                gc2 gc2Var2 = new gc2((vd3) obj4, (e42) obj3, (u71) obj2, nn1Var, (byte) 1);
                gc2Var2.f10844n = (nn1) obj;
                return gc2Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:153:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x021e  */
    /* JADX WARN: Code duplicated, block: B:97:0x022a A[LOOP:3: B:94:0x021c->B:97:0x022a, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x0286 -> B:115:0x0288). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b6 -> B:23:0x00b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 776
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gc2.mo7w(java.lang.Object):java.lang.Object");
    }
}
