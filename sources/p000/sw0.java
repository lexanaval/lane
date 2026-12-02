package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sw0 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f32952k;

    /* JADX INFO: renamed from: l */
    public boolean f32953l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ nn1 f32954m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f32955n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sw0(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f32952k = b;
        this.f32955n = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f32952k;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        ep8 ep8Var = (ep8) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((sw0) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
            case 1:
                return ((sw0) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
            case 2:
                ((sw0) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
                return ap1Var;
            default:
                ((sw0) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
                return ap1Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f32952k;
        Object obj2 = this.f32955n;
        switch (b) {
            case 0:
                sw0 sw0Var = new sw0((gt6) obj2, nn1Var, (byte) 0);
                sw0Var.f32954m = (nn1) obj;
                return sw0Var;
            case 1:
                sw0 sw0Var2 = new sw0((w73) obj2, nn1Var, (byte) 1);
                sw0Var2.f32954m = (nn1) obj;
                return sw0Var2;
            case 2:
                sw0 sw0Var3 = new sw0((yn1) obj2, nn1Var, (byte) 2);
                sw0Var3.f32954m = (nn1) obj;
                return sw0Var3;
            default:
                sw0 sw0Var4 = new sw0((pv8) obj2, nn1Var, (byte) 3);
                sw0Var4.f32954m = (nn1) obj;
                return sw0Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0032 -> B:13:0x0035). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0066 -> B:23:0x0069). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x0043
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sw0.mo7w(java.lang.Object):java.lang.Object");
    }
}
