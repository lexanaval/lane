package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hi4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12844m;

    /* JADX INFO: renamed from: n */
    public int f12845n;

    /* JADX INFO: renamed from: o */
    public boolean f12846o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f12847p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi4(int i, gy5 gy5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12844m = (byte) 3;
        this.f12845n = i;
        this.f12847p = gy5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12844m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((hi4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                ((hi4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case 2:
                return ((hi4) mo6u((nn1) obj2, Integer.valueOf(((Number) obj).intValue()))).mo7w(dc9Var);
            default:
                return ((hi4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f12844m;
        Object obj2 = this.f12847p;
        switch (b) {
            case 0:
                return new hi4((ii4) obj2, this.f12845n, nn1Var);
            case 1:
                return new hi4((hq5) obj2, nn1Var, (byte) 1);
            case 2:
                hi4 hi4Var = new hi4((at8) obj2, nn1Var, (byte) 2);
                hi4Var.f12845n = ((Number) obj).intValue();
                return hi4Var;
            default:
                return new hi4(this.f12845n, (gy5) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009a -> B:38:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x0077
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hi4.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi4(ii4 ii4Var, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f12844m = (byte) 0;
        this.f12847p = ii4Var;
        this.f12845n = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hi4(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12844m = b;
        this.f12847p = obj;
    }
}
