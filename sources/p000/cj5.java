package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cj5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f4397m = 0;

    /* JADX INFO: renamed from: n */
    public byte f4398n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f4399o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f4400p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f4401q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj5(float f, v18 v18Var, bi5 bi5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4399o = f;
        this.f4400p = v18Var;
        this.f4401q = bi5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4397m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((cj5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f4397m;
        Object obj2 = this.f4401q;
        float f = this.f4399o;
        Object obj3 = this.f4400p;
        switch (b) {
            case 0:
                return new cj5(f, (v18) obj3, (bi5) obj2, nn1Var);
            default:
                return new cj5((mm7) obj3, f, (String) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (p000.C0585pr.m8474b(r0, r2, r1, null, null, r19, 12) == r8) goto L15;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.cj5.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj5(mm7 mm7Var, float f, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4400p = mm7Var;
        this.f4399o = f;
        this.f4401q = str;
    }
}
