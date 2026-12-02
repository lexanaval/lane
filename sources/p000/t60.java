package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t60 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33414m;

    /* JADX INFO: renamed from: n */
    public byte f33415n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f33416o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f33417p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f33418q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f33419r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t60(boolean z, ch5 ch5Var, long j, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f33414m = (byte) 3;
        this.f33417p = z;
        this.f33418q = ch5Var;
        this.f33416o = j;
        this.f33419r = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33414m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((t60) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f33414m;
        Object obj2 = this.f33419r;
        Object obj3 = this.f33418q;
        switch (b) {
            case 0:
                boolean z = this.f33417p;
                return new t60((byte) 0, this.f33416o, nn1Var, (y60) obj3, (String) obj2, z);
            case 1:
                boolean z2 = this.f33417p;
                return new t60((byte) 1, this.f33416o, nn1Var, (id0) obj3, (rb0) obj2, z2);
            case 2:
                long j = this.f33416o;
                return new t60((er4) obj3, this.f33417p, (dr4) obj2, j, nn1Var);
            default:
                return new t60(this.f33417p, (ch5) obj3, this.f33416o, (String) obj2, nn1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x023a  */
    /* JADX WARN: Code duplicated, block: B:103:0x023e  */
    /* JADX WARN: Code duplicated, block: B:105:0x024a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0250 A[LOOP:3: B:106:0x0250->B:120:0x029c, LOOP_START, PHI: r18
  0x0250: PHI (r18v4 boolean) = (r18v3 boolean), (r18v5 boolean) binds: [B:104:0x0248, B:120:0x029c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x0264  */
    /* JADX WARN: Code duplicated, block: B:116:0x028d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0294  */
    /* JADX WARN: Code duplicated, block: B:120:0x029c A[LOOP:3: B:106:0x0250->B:120:0x029c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x029f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0310  */
    /* JADX WARN: Code duplicated, block: B:240:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0121  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0194  */
    /* JADX WARN: Code duplicated, block: B:76:0x0197  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c0 A[LOOP:1: B:83:0x01aa->B:88:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:96:0x0217  */
    /* JADX WARN: Code duplicated, block: B:98:0x0221  */
    /* JADX WARN: Code duplicated, block: B:99:0x0224  */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02df, code lost:
    
        if (r1 != r11) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r0 == r11) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x040d, code lost:
    
        if (r0 == r11) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012d, code lost:
    
        if (r1 == r11) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [id0] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [ec0] */
    /* JADX WARN: Type inference failed for: r2v28, types: [mg8] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [rb0] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo7w(java.lang.Object r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.t60.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t60(er4 er4Var, boolean z, dr4 dr4Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f33414m = (byte) 2;
        this.f33418q = er4Var;
        this.f33417p = z;
        this.f33419r = dr4Var;
        this.f33416o = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t60(byte b, long j, nn1 nn1Var, Object obj, Object obj2, boolean z) {
        super(2, nn1Var);
        this.f33414m = b;
        this.f33418q = obj;
        this.f33419r = obj2;
        this.f33416o = j;
        this.f33417p = z;
    }
}
