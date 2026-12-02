package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xs0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f40815m;

    /* JADX INFO: renamed from: n */
    public ps0 f40816n;

    /* JADX INFO: renamed from: o */
    public pq7 f40817o;

    /* JADX INFO: renamed from: p */
    public byte f40818p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f40819q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ zt0 f40820r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f40821s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xs0(byte b, zt0 zt0Var, nn1 nn1Var, String str) {
        super(2, nn1Var);
        this.f40815m = b;
        this.f40820r = zt0Var;
        this.f40821s = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40815m;
        dc9 dc9Var = dc9.f5870a;
        t07 t07Var = (t07) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((xs0) mo6u(nn1Var, t07Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f40815m;
        String str = this.f40821s;
        zt0 zt0Var = this.f40820r;
        switch (b) {
            case 0:
                xs0 xs0Var = new xs0((byte) 0, zt0Var, nn1Var, str);
                xs0Var.f40819q = obj;
                return xs0Var;
            default:
                xs0 xs0Var2 = new xs0((byte) 1, zt0Var, nn1Var, str);
                xs0Var2.f40819q = obj;
                return xs0Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015c, code lost:
    
        if (r11.m13135m(r1, r0, r16.f40821s, r4, r16) == r6) goto L52;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.xs0.mo7w(java.lang.Object):java.lang.Object");
    }
}
