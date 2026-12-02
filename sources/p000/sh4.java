package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sh4 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f32292k;

    /* JADX INFO: renamed from: l */
    public Object f32293l;

    /* JADX INFO: renamed from: m */
    public byte f32294m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ nn1 f32295n;

    /* JADX INFO: renamed from: o */
    public Object f32296o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f32297p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh4(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f32292k = b;
        this.f32293l = obj;
        this.f32296o = obj2;
        this.f32297p = obj3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32292k;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((sh4) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32292k;
        Object obj2 = this.f32297p;
        switch (b) {
            case 0:
                sh4 sh4Var = new sh4(obj2, nn1Var, (byte) 0);
                sh4Var.f32295n = (nn1) obj;
                return sh4Var;
            case 1:
                sh4 sh4Var2 = new sh4((xa1) this.f32296o, (vv0) obj2, nn1Var);
                sh4Var2.f32295n = (nn1) obj;
                return sh4Var2;
            case 2:
                sh4 sh4Var3 = new sh4((mm7) this.f32293l, (String) this.f32296o, (ef5) obj2, nn1Var, (byte) 2);
                sh4Var3.f32295n = (nn1) obj;
                return sh4Var3;
            case 3:
                sh4 sh4Var4 = new sh4((C0950zl) this.f32293l, (rc5) this.f32296o, (rs8) obj2, nn1Var, (byte) 3);
                sh4Var4.f32295n = (nn1) obj;
                return sh4Var4;
            default:
                sh4 sh4Var5 = new sh4(obj2, nn1Var, (byte) 4);
                sh4Var5.f32295n = (nn1) obj;
                return sh4Var5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:274:0x0508  */
    /* JADX WARN: Code duplicated, block: B:276:0x0514 A[LOOP:10: B:273:0x0506->B:276:0x0514, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:329:0x0517 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x04ec A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x0232 -> B:130:0x0234). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:246:0x046f -> B:247:0x0471). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:271:0x04fb -> B:272:0x04fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00cc -> B:36:0x00ce). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 1344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sh4.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh4(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f32292k = b;
        this.f32297p = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh4(xa1 xa1Var, vv0 vv0Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32292k = (byte) 1;
        this.f32296o = xa1Var;
        this.f32297p = vv0Var;
    }
}
