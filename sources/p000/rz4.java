package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rz4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f31346m;

    /* JADX INFO: renamed from: n */
    public long f31347n;

    /* JADX INFO: renamed from: o */
    public byte f31348o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f31349p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz4(long j, ep8 ep8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f31346m = (byte) 2;
        this.f31347n = j;
        this.f31349p = ep8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31346m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((rz4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f31346m;
        Object obj2 = this.f31349p;
        switch (b) {
            case 0:
                return new rz4((uz4) obj2, nn1Var, (byte) 0);
            case 1:
                return new rz4((hy5) obj2, nn1Var, (byte) 1);
            default:
                return new rz4(this.f31347n, (ep8) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f A[LOOP:1: B:62:0x014f->B:86:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:64:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x016b  */
    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0182 A[LOOP:2: B:71:0x0182->B:88:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:73:0x018f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0192  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:0: B:30:0x0091->B:84:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (p000.C0860x5.m11865s(8, r21) == r5) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        if (r1 != r5) goto L29;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rz4.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rz4(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f31346m = b;
        this.f31349p = obj;
    }
}
