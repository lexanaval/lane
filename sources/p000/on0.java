package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class on0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f25926m;

    /* JADX INFO: renamed from: n */
    public Object f25927n;

    /* JADX INFO: renamed from: o */
    public byte f25928o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f25929p;

    /* JADX INFO: renamed from: q */
    public Object f25930q;

    /* JADX INFO: renamed from: r */
    public Object f25931r;

    /* JADX INFO: renamed from: s */
    public Object f25932s;

    /* JADX INFO: renamed from: t */
    public Object f25933t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f25934u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f25935v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on0(qn0 qn0Var, t07 t07Var, String str, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f25926m = (byte) 0;
        this.f25932s = qn0Var;
        this.f25929p = t07Var;
        this.f25934u = str;
        this.f25935v = str2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f25926m;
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
        return ((on0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f25926m;
        Object obj2 = this.f25935v;
        Object obj3 = this.f25929p;
        Object obj4 = this.f25934u;
        switch (b) {
            case 0:
                on0 on0Var = new on0((qn0) this.f25932s, (t07) obj3, (String) obj4, (String) obj2, nn1Var);
                on0Var.f25927n = obj;
                return on0Var;
            case 1:
                on0 on0Var2 = new on0((zt0) obj4, (t07) obj3, (m83) obj2, nn1Var, (byte) 1);
                on0Var2.f25933t = obj;
                return on0Var2;
            case 2:
                return new on0((du2) obj4, (my6) obj2, (Set) obj3, nn1Var);
            default:
                on0 on0Var3 = new on0((l57) obj4, (t07) obj3, (m83) obj2, nn1Var, (byte) 3);
                on0Var3.f25933t = obj;
                return on0Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02f9 A[Catch: all -> 0x031f, TRY_LEAVE, TryCatch #13 {all -> 0x031f, blocks: (B:113:0x02b7, B:115:0x02cb, B:120:0x02e7, B:122:0x02f9, B:128:0x031e, B:111:0x02ab), top: B:197:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x031e A[Catch: all -> 0x031f, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x031f, blocks: (B:113:0x02b7, B:115:0x02cb, B:120:0x02e7, B:122:0x02f9, B:128:0x031e, B:111:0x02ab), top: B:197:0x0236 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00be A[Catch: CancellationException -> 0x00d9, all -> 0x0112, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x00d9, blocks: (B:25:0x00aa, B:27:0x00be, B:23:0x009e), top: B:201:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ec A[Catch: all -> 0x0112, TRY_LEAVE, TryCatch #8 {all -> 0x0112, blocks: (B:25:0x00aa, B:27:0x00be, B:32:0x00da, B:34:0x00ec, B:40:0x0111, B:23:0x009e), top: B:201:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0111 A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0112, blocks: (B:25:0x00aa, B:27:0x00be, B:32:0x00da, B:34:0x00ec, B:40:0x0111, B:23:0x009e), top: B:201:0x009e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f2 A[Catch: all -> 0x021f, TryCatch #15 {all -> 0x021f, blocks: (B:76:0x01e6, B:77:0x01ec, B:79:0x01f2, B:81:0x0207, B:83:0x0211, B:85:0x0217, B:65:0x019a, B:67:0x01ac, B:68:0x01b7, B:70:0x01bd, B:72:0x01d0), top: B:212:0x019a }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0207 A[Catch: all -> 0x021f, TRY_LEAVE, TryCatch #15 {all -> 0x021f, blocks: (B:76:0x01e6, B:77:0x01ec, B:79:0x01f2, B:81:0x0207, B:83:0x0211, B:85:0x0217, B:65:0x019a, B:67:0x01ac, B:68:0x01b7, B:70:0x01bd, B:72:0x01d0), top: B:212:0x019a }] */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03ad, code lost:
    
        if (r1 == r9) goto L158;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [cp1] */
    /* JADX WARN: Type inference failed for: r4v10, types: [p34] */
    /* JADX WARN: Type inference failed for: r4v12, types: [xf8] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v6, types: [p34] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, xf8] */
    /* JADX WARN: Type inference failed for: r4v8, types: [p34] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, vf5, xf5] */
    /* JADX WARN: Type inference failed for: r5v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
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
    public final java.lang.Object mo7w(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1122
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.on0.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on0(du2 du2Var, my6 my6Var, Set set, nn1 nn1Var) {
        super(2, nn1Var);
        this.f25926m = (byte) 2;
        this.f25934u = du2Var;
        this.f25935v = my6Var;
        this.f25929p = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on0(Object obj, t07 t07Var, m83 m83Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f25926m = b;
        this.f25934u = obj;
        this.f25929p = t07Var;
        this.f25935v = m83Var;
    }
}
