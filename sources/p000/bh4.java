package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bh4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2656m = 2;

    /* JADX INFO: renamed from: n */
    public byte f2657n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f2658o;

    /* JADX INFO: renamed from: p */
    public Object f2659p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f2660q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f2661r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh4(boolean z, ch4 ch4Var, k99 k99Var, dd3 dd3Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2658o = z;
        this.f2659p = ch4Var;
        this.f2660q = k99Var;
        this.f2661r = dd3Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2656m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((bh4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((bh4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((bh4) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((bh4) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f2656m;
        boolean z = this.f2658o;
        Object obj2 = this.f2661r;
        Object obj3 = this.f2660q;
        switch (b) {
            case 0:
                return new bh4(this.f2658o, (ch4) this.f2659p, (k99) obj3, (dd3) obj2, nn1Var);
            case 1:
                return new bh4((xf8) obj3, (an4) obj2, z, nn1Var);
            case 2:
                return new bh4((ig9) obj3, z, (ef5) obj2, nn1Var);
            default:
                bh4 bh4Var = new bh4(z, (a29) obj3, (String) obj2, nn1Var);
                bh4Var.f2659p = obj;
                return bh4Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
    
        if (r0 == r8) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e4, code lost:
    
        if (r0 != r8) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f8, code lost:
    
        if (r4 == r8) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x016c, code lost:
    
        if (r0 == r8) goto L90;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.bh4.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh4(ig9 ig9Var, boolean z, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2660q = ig9Var;
        this.f2658o = z;
        this.f2661r = ef5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh4(xf8 xf8Var, an4 an4Var, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2660q = xf8Var;
        this.f2661r = an4Var;
        this.f2658o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh4(boolean z, a29 a29Var, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2658o = z;
        this.f2660q = a29Var;
        this.f2661r = str;
    }
}
