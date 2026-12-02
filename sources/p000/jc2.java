package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jc2 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f15998k;

    /* JADX INFO: renamed from: l */
    public byte f15999l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ nn1 f16000m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f16001n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f16002o;

    /* JADX INFO: renamed from: p */
    public Object f16003p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f16004q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f16005r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc2(u42 u42Var, im0 im0Var, m83 m83Var, w73 w73Var, C0790v9 c0790v9, nn1 nn1Var) {
        super(2, nn1Var);
        this.f15998k = (byte) 0;
        this.f16003p = u42Var;
        this.f16004q = im0Var;
        this.f16001n = m83Var;
        this.f16002o = w73Var;
        this.f16005r = c0790v9;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15998k;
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
        }
        return ((jc2) mo6u(nn1Var, ep8Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15998k;
        Object obj2 = this.f16005r;
        Object obj3 = this.f16002o;
        Object obj4 = this.f16001n;
        Object obj5 = this.f16004q;
        switch (b) {
            case 0:
                jc2 jc2Var = new jc2((u42) this.f16003p, (im0) obj5, (m83) obj4, (w73) obj3, (C0790v9) obj2, nn1Var);
                jc2Var.f16000m = (nn1) obj;
                return jc2Var;
            case 1:
                jc2 jc2Var2 = new jc2(obj5, obj4, obj3, obj2, nn1Var, (byte) 1);
                jc2Var2.f16000m = (nn1) obj;
                return jc2Var2;
            case 2:
                jc2 jc2Var3 = new jc2(obj5, obj4, obj3, obj2, nn1Var, (byte) 2);
                jc2Var3.f16000m = (nn1) obj;
                return jc2Var3;
            default:
                jc2 jc2Var4 = new jc2(obj5, obj4, obj3, obj2, nn1Var, (byte) 3);
                jc2Var4.f16000m = (nn1) obj;
                return jc2Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0195  */
    /* JADX WARN: Code duplicated, block: B:95:0x020f  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0091, code lost:
    
        if (r2 == r9) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0129, code lost:
    
        if (r0 == r9) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0236, code lost:
    
        if (r0 == r9) goto L97;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.jc2.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc2(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15998k = b;
        this.f16004q = obj;
        this.f16001n = obj2;
        this.f16002o = obj3;
        this.f16005r = obj4;
    }
}
