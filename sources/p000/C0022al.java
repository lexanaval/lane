package p000;

/* JADX INFO: renamed from: al */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0022al extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f995k;

    /* JADX INFO: renamed from: l */
    public byte f996l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ nn1 f997m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f998n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0022al(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f995k = b;
        this.f998n = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f995k;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0022al) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f995k;
        Object obj2 = this.f998n;
        switch (b) {
            case 0:
                C0022al c0022al = new C0022al((C0098cl) obj2, nn1Var, (byte) 0);
                c0022al.f997m = (nn1) obj;
                return c0022al;
            case 1:
                C0022al c0022al2 = new C0022al((y73) obj2, nn1Var, (byte) 1);
                c0022al2.f997m = (nn1) obj;
                return c0022al2;
            default:
                C0022al c0022al3 = new C0022al((ef5) obj2, nn1Var, (byte) 2);
                c0022al3.f997m = (nn1) obj;
                return c0022al3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c A[LOOP:3: B:76:0x0178->B:79:0x018c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0078 -> B:25:0x007a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x014c -> B:69:0x014e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0022al.mo7w(java.lang.Object):java.lang.Object");
    }
}
