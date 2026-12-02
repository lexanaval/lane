package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qq0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public n31 f29212m;

    /* JADX INFO: renamed from: n */
    public byte[] f29213n;

    /* JADX INFO: renamed from: o */
    public int f29214o;

    /* JADX INFO: renamed from: p */
    public byte f29215p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f29216q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ lj0 f29217r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ep3 f29218s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ dz3 f29219t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String f29220u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq0(lj0 lj0Var, ep3 ep3Var, dz3 dz3Var, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f29217r = lj0Var;
        this.f29218s = ep3Var;
        this.f29219t = dz3Var;
        this.f29220u = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((qq0) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        qq0 qq0Var = new qq0(this.f29217r, this.f29218s, this.f29219t, this.f29220u, nn1Var);
        qq0Var.f29216q = obj;
        return qq0Var;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:60:0x011a, B:62:0x0122, B:71:0x014d, B:72:0x0154, B:55:0x00f0, B:57:0x00f9, B:74:0x0157, B:75:0x015e, B:48:0x00cc, B:50:0x00d4, B:44:0x00b1, B:46:0x00b4, B:53:0x00de, B:51:0x00d6, B:52:0x00dd, B:31:0x007c, B:34:0x0088, B:36:0x0094, B:39:0x009e, B:41:0x00a6, B:42:0x00ab, B:43:0x00ac, B:76:0x015f, B:77:0x0164), top: B:85:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00de A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:60:0x011a, B:62:0x0122, B:71:0x014d, B:72:0x0154, B:55:0x00f0, B:57:0x00f9, B:74:0x0157, B:75:0x015e, B:48:0x00cc, B:50:0x00d4, B:44:0x00b1, B:46:0x00b4, B:53:0x00de, B:51:0x00d6, B:52:0x00dd, B:31:0x007c, B:34:0x0088, B:36:0x0094, B:39:0x009e, B:41:0x00a6, B:42:0x00ab, B:43:0x00ac, B:76:0x015f, B:77:0x0164), top: B:85:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0 A[Catch: all -> 0x0165, PHI: r2 r3 r4 r5
  0x00f0: PHI (r2v6 int) = (r2v10 int), (r2v17 int) binds: [B:54:0x00ee, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x00f0: PHI (r3v3 byte[]) = (r3v6 byte[]), (r3v9 byte[]) binds: [B:54:0x00ee, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x00f0: PHI (r4v3 java.lang.Object) = (r4v14 java.lang.Object), (r4v27 java.lang.Object) binds: [B:54:0x00ee, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x00f0: PHI (r5v3 n31) = (r5v5 n31), (r5v9 n31) binds: [B:54:0x00ee, B:21:0x0050] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0165, blocks: (B:60:0x011a, B:62:0x0122, B:71:0x014d, B:72:0x0154, B:55:0x00f0, B:57:0x00f9, B:74:0x0157, B:75:0x015e, B:48:0x00cc, B:50:0x00d4, B:44:0x00b1, B:46:0x00b4, B:53:0x00de, B:51:0x00d6, B:52:0x00dd, B:31:0x007c, B:34:0x0088, B:36:0x0094, B:39:0x009e, B:41:0x00a6, B:42:0x00ab, B:43:0x00ac, B:76:0x015f, B:77:0x0164), top: B:85:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:60:0x011a, B:62:0x0122, B:71:0x014d, B:72:0x0154, B:55:0x00f0, B:57:0x00f9, B:74:0x0157, B:75:0x015e, B:48:0x00cc, B:50:0x00d4, B:44:0x00b1, B:46:0x00b4, B:53:0x00de, B:51:0x00d6, B:52:0x00dd, B:31:0x007c, B:34:0x0088, B:36:0x0094, B:39:0x009e, B:41:0x00a6, B:42:0x00ab, B:43:0x00ac, B:76:0x015f, B:77:0x0164), top: B:85:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0115  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122 A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #2 {all -> 0x0165, blocks: (B:60:0x011a, B:62:0x0122, B:71:0x014d, B:72:0x0154, B:55:0x00f0, B:57:0x00f9, B:74:0x0157, B:75:0x015e, B:48:0x00cc, B:50:0x00d4, B:44:0x00b1, B:46:0x00b4, B:53:0x00de, B:51:0x00d6, B:52:0x00dd, B:31:0x007c, B:34:0x0088, B:36:0x0094, B:39:0x009e, B:41:0x00a6, B:42:0x00ab, B:43:0x00ac, B:76:0x015f, B:77:0x0164), top: B:85:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d A[Catch: all -> 0x0165, TRY_ENTER, TryCatch #2 {all -> 0x0165, blocks: (B:60:0x011a, B:62:0x0122, B:71:0x014d, B:72:0x0154, B:55:0x00f0, B:57:0x00f9, B:74:0x0157, B:75:0x015e, B:48:0x00cc, B:50:0x00d4, B:44:0x00b1, B:46:0x00b4, B:53:0x00de, B:51:0x00d6, B:52:0x00dd, B:31:0x007c, B:34:0x0088, B:36:0x0094, B:39:0x009e, B:41:0x00a6, B:42:0x00ab, B:43:0x00ac, B:76:0x015f, B:77:0x0164), top: B:85:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0157 A[Catch: all -> 0x0165, TryCatch #2 {all -> 0x0165, blocks: (B:60:0x011a, B:62:0x0122, B:71:0x014d, B:72:0x0154, B:55:0x00f0, B:57:0x00f9, B:74:0x0157, B:75:0x015e, B:48:0x00cc, B:50:0x00d4, B:44:0x00b1, B:46:0x00b4, B:53:0x00de, B:51:0x00d6, B:52:0x00dd, B:31:0x007c, B:34:0x0088, B:36:0x0094, B:39:0x009e, B:41:0x00a6, B:42:0x00ab, B:43:0x00ac, B:76:0x015f, B:77:0x0164), top: B:85:0x007c }] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        if (r5 != r14) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ca, code lost:
    
        if (r4 != r14) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [n31] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [n31] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3, types: [n31] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00d4 -> B:44:0x00b1). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qq0.mo7w(java.lang.Object):java.lang.Object");
    }
}
