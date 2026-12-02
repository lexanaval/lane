package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nl6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public mq5 f24030m;

    /* JADX INFO: renamed from: n */
    public int f24031n;

    /* JADX INFO: renamed from: o */
    public int f24032o;

    /* JADX INFO: renamed from: p */
    public byte f24033p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f24034q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ lh6 f24035r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ yi4 f24036s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f24037t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f24038u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f24039v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f24040w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ef5 f24041x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl6(boolean z, lh6 lh6Var, yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, nn1 nn1Var) {
        super(2, nn1Var);
        this.f24034q = z;
        this.f24035r = lh6Var;
        this.f24036s = yi4Var;
        this.f24037t = ef5Var;
        this.f24038u = ef5Var2;
        this.f24039v = ef5Var3;
        this.f24040w = ef5Var4;
        this.f24041x = ef5Var5;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((nl6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new nl6(this.f24034q, this.f24035r, this.f24036s, this.f24037t, this.f24038u, this.f24039v, this.f24040w, this.f24041x, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[PHI: r1
  0x0081: PHI (r1v3 mq5) = (r1v2 mq5), (r1v8 mq5) binds: [B:28:0x006b, B:32:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4 A[Catch: all -> 0x017d, TryCatch #0 {all -> 0x017d, blocks: (B:8:0x0020, B:13:0x002f, B:52:0x0108, B:53:0x0112, B:55:0x0118, B:59:0x0125, B:61:0x0129, B:63:0x013a, B:65:0x0154, B:71:0x0163, B:69:0x015d, B:14:0x0036, B:38:0x009e, B:39:0x00ae, B:41:0x00b4, B:45:0x00c9, B:47:0x00cf, B:49:0x00e4, B:48:0x00d2, B:17:0x003e, B:31:0x0077, B:36:0x0084, B:25:0x0057, B:27:0x0063, B:29:0x006d), top: B:80:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2 A[LOOP:1: B:39:0x00ae->B:43:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf A[Catch: all -> 0x017d, TryCatch #0 {all -> 0x017d, blocks: (B:8:0x0020, B:13:0x002f, B:52:0x0108, B:53:0x0112, B:55:0x0118, B:59:0x0125, B:61:0x0129, B:63:0x013a, B:65:0x0154, B:71:0x0163, B:69:0x015d, B:14:0x0036, B:38:0x009e, B:39:0x00ae, B:41:0x00b4, B:45:0x00c9, B:47:0x00cf, B:49:0x00e4, B:48:0x00d2, B:17:0x003e, B:31:0x0077, B:36:0x0084, B:25:0x0057, B:27:0x0063, B:29:0x006d), top: B:80:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2 A[Catch: all -> 0x017d, TryCatch #0 {all -> 0x017d, blocks: (B:8:0x0020, B:13:0x002f, B:52:0x0108, B:53:0x0112, B:55:0x0118, B:59:0x0125, B:61:0x0129, B:63:0x013a, B:65:0x0154, B:71:0x0163, B:69:0x015d, B:14:0x0036, B:38:0x009e, B:39:0x00ae, B:41:0x00b4, B:45:0x00c9, B:47:0x00cf, B:49:0x00e4, B:48:0x00d2, B:17:0x003e, B:31:0x0077, B:36:0x0084, B:25:0x0057, B:27:0x0063, B:29:0x006d), top: B:80:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
    /* JADX WARN: Code duplicated, block: B:55:0x0118 A[Catch: all -> 0x017d, TryCatch #0 {all -> 0x017d, blocks: (B:8:0x0020, B:13:0x002f, B:52:0x0108, B:53:0x0112, B:55:0x0118, B:59:0x0125, B:61:0x0129, B:63:0x013a, B:65:0x0154, B:71:0x0163, B:69:0x015d, B:14:0x0036, B:38:0x009e, B:39:0x00ae, B:41:0x00b4, B:45:0x00c9, B:47:0x00cf, B:49:0x00e4, B:48:0x00d2, B:17:0x003e, B:31:0x0077, B:36:0x0084, B:25:0x0057, B:27:0x0063, B:29:0x006d), top: B:80:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0129 A[Catch: all -> 0x017d, TryCatch #0 {all -> 0x017d, blocks: (B:8:0x0020, B:13:0x002f, B:52:0x0108, B:53:0x0112, B:55:0x0118, B:59:0x0125, B:61:0x0129, B:63:0x013a, B:65:0x0154, B:71:0x0163, B:69:0x015d, B:14:0x0036, B:38:0x009e, B:39:0x00ae, B:41:0x00b4, B:45:0x00c9, B:47:0x00cf, B:49:0x00e4, B:48:0x00d2, B:17:0x003e, B:31:0x0077, B:36:0x0084, B:25:0x0057, B:27:0x0063, B:29:0x006d), top: B:80:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00c9 A[EDGE_INSN: B:85:0x00c9->B:45:0x00c9 BREAK  A[LOOP:1: B:39:0x00ae->B:43:0x00c2], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (r4 != r14) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        if (r4 != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0176, code lost:
    
        if (p000.v15.m10900k(r12, r6, p000.x11.m11775L(0.0f, 0.0f, null, 7), r18) == r14) goto L73;
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nl6.mo7w(java.lang.Object):java.lang.Object");
    }
}
