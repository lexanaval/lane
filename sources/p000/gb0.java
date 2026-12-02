package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gb0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f10796m = 0;

    /* JADX INFO: renamed from: n */
    public byte f10797n;

    /* JADX INFO: renamed from: o */
    public Object f10798o;

    /* JADX INFO: renamed from: p */
    public Object f10799p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f10800q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb0(o09 o09Var, nf5 nf5Var, C0934z5 c0934z5, nn1 nn1Var) {
        super(1, nn1Var);
        this.f10798o = o09Var;
        this.f10799p = nf5Var;
        this.f10800q = c0934z5;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f10796m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((gb0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f10796m;
        Object obj = this.f10800q;
        switch (b) {
            case 0:
                return new gb0((lb0) obj, nn1Var);
            case 1:
                return new gb0((qs7) this.f10799p, (String) obj, nn1Var);
            default:
                return new gb0((o09) this.f10798o, (nf5) this.f10799p, (C0934z5) obj, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        if (p000.s05.m9500O(1500, r4, r24) == r5) goto L19;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gb0.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb0(qs7 qs7Var, String str, nn1 nn1Var) {
        super(1, nn1Var);
        this.f10799p = qs7Var;
        this.f10800q = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb0(lb0 lb0Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f10800q = lb0Var;
    }
}
