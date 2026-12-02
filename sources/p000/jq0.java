package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jq0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f16663m;

    /* JADX INFO: renamed from: n */
    public bk7 f16664n;

    /* JADX INFO: renamed from: o */
    public byte f16665o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ float f16666p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zo1 f16667q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ gy5 f16668r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jq0(zo1 zo1Var, gy5 gy5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f16663m = b;
        this.f16667q = zo1Var;
        this.f16668r = gy5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f16663m;
        dc9 dc9Var = dc9.f5870a;
        float fFloatValue = ((Number) obj).floatValue();
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((jq0) mo6u(nn1Var, Float.valueOf(fFloatValue))).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f16663m;
        gy5 gy5Var = this.f16668r;
        zo1 zo1Var = this.f16667q;
        switch (b) {
            case 0:
                jq0 jq0Var = new jq0(zo1Var, gy5Var, nn1Var, (byte) 0);
                jq0Var.f16666p = ((Number) obj).floatValue();
                return jq0Var;
            default:
                jq0 jq0Var2 = new jq0(zo1Var, gy5Var, nn1Var, (byte) 1);
                jq0Var2.f16666p = ((Number) obj).floatValue();
                return jq0Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (p000.rq4.m9396n(r1).m10356a(r13, r14) == r8) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d3, code lost:
    
        if (p000.rq4.m9396n(r1).m10356a(r13, r14) == r8) goto L47;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0072 -> B:9:0x0027). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d3 -> B:32:0x0087). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.jq0.mo7w(java.lang.Object):java.lang.Object");
    }
}
