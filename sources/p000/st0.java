package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class st0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32828m = 0;

    /* JADX INFO: renamed from: n */
    public byte f32829n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f32830o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f32831p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f32832q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f32833r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f32834s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(y73 y73Var, boolean z, m83 m83Var, zt0 zt0Var, t07 t07Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f32831p = y73Var;
        this.f32830o = z;
        this.f32832q = m83Var;
        this.f32833r = zt0Var;
        this.f32834s = t07Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32828m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((st0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f32828m;
        Object obj = this.f32834s;
        Object obj2 = this.f32833r;
        Object obj3 = this.f32832q;
        Object obj4 = this.f32831p;
        switch (b) {
            case 0:
                return new st0((y73) obj4, this.f32830o, (m83) obj3, (zt0) obj2, (t07) obj, nn1Var);
            default:
                return new st0(this.f32830o, (wo6) obj4, (String) obj3, (String) obj2, (String) obj, nn1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r13 != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r13 == r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b1, code lost:
    
        if (r13 != r4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        if (r13 == r4) goto L42;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r13) throws p000.kd0 {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.st0.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st0(boolean z, wo6 wo6Var, String str, String str2, String str3, nn1 nn1Var) {
        super(1, nn1Var);
        this.f32830o = z;
        this.f32831p = wo6Var;
        this.f32832q = str;
        this.f32833r = str2;
        this.f32834s = str3;
    }
}
