package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lq8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20241m;

    /* JADX INFO: renamed from: n */
    public boolean f20242n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f20243o;

    /* JADX INFO: renamed from: p */
    public Object f20244p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f20245q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f20246r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f20247s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq8(rt6 rt6Var, y73 y73Var, n83 n83Var, y73 y73Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20241m = (byte) 0;
        this.f20244p = rt6Var;
        this.f20245q = y73Var;
        this.f20247s = n83Var;
        this.f20246r = y73Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20241m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((lq8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((lq8) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 2:
                return ((lq8) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            default:
                return ((lq8) mo6u((nn1) obj2, (xy7) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f20241m;
        Object obj2 = this.f20247s;
        Object obj3 = this.f20246r;
        Object obj4 = this.f20245q;
        switch (b) {
            case 0:
                lq8 lq8Var = new lq8((rt6) this.f20244p, (y73) obj4, (n83) obj2, (y73) obj3, nn1Var);
                lq8Var.f20243o = obj;
                return lq8Var;
            case 1:
                lq8 lq8Var2 = new lq8((a29) this.f20244p, (String) obj4, (String) obj3, (String) obj2, nn1Var, (byte) 1);
                lq8Var2.f20243o = obj;
                return lq8Var2;
            case 2:
                lq8 lq8Var3 = new lq8((va1) this.f20244p, (y73) obj4, (String) obj3, (ef5) obj2, nn1Var, (byte) 2);
                lq8Var3.f20243o = obj;
                return lq8Var3;
            default:
                lq8 lq8Var4 = new lq8((z69) obj4, (zy7) obj3, (ck7) obj2, nn1Var);
                lq8Var4.f20243o = obj;
                return lq8Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0081  */
    /* JADX WARN: Code duplicated, block: B:15:0x0084  */
    /* JADX WARN: Code duplicated, block: B:18:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:19:0x00f3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0084 -> B:16:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lq8.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq8(z69 z69Var, zy7 zy7Var, ck7 ck7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20241m = (byte) 3;
        this.f20245q = z69Var;
        this.f20246r = zy7Var;
        this.f20247s = ck7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lq8(Object obj, Object obj2, String str, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f20241m = b;
        this.f20244p = obj;
        this.f20245q = obj2;
        this.f20246r = str;
        this.f20247s = obj3;
    }
}
