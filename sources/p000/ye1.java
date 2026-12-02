package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ye1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41734m;

    /* JADX INFO: renamed from: n */
    public bk7 f41735n;

    /* JADX INFO: renamed from: o */
    public bk7 f41736o;

    /* JADX INFO: renamed from: p */
    public byte f41737p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f41738q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ iy5 f41739r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye1(iy5 iy5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41734m = b;
        this.f41739r = iy5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f41734m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ye1) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f41734m) {
            case 0:
                ye1 ye1Var = new ye1(this.f41739r, nn1Var, (byte) 0);
                ye1Var.f41738q = obj;
                return ye1Var;
            default:
                ye1 ye1Var2 = new ye1(this.f41739r, nn1Var, (byte) 1);
                ye1Var2.f41738q = obj;
                return ye1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x00df  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:15:0x0060->B:47:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0107, code lost:
    
        if (p000.rq4.m9396n(r7).m10356a(r14, r15) == r5) goto L42;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0107 -> B:27:0x0096). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ye1.mo7w(java.lang.Object):java.lang.Object");
    }
}
