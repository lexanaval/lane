package p000;

/* JADX INFO: renamed from: mp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0472mp implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22573i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f22574j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f22575k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f22576l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f22577m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f22578n;

    public /* synthetic */ C0472mp(ng3 ng3Var, fh3 fh3Var, long j, String str, boolean z) {
        this.f22576l = ng3Var;
        this.f22577m = fh3Var;
        this.f22574j = j;
        this.f22578n = str;
        this.f22575k = z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:63:0x0112  */
    /* JADX WARN: Code duplicated, block: B:82:0x015f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b1  */
    /* JADX WARN: Multi-variable type inference failed */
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
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v7 java.lang.Object, still in use, count: 2, list:
          (r9v7 java.lang.Object) from 0x0070: PHI (r9 I:??) = (r9v3 java.lang.Object), (r9v7 java.lang.Object) binds: [B:29:0x006f, B:111:0x0070] A[DONT_GENERATE, DONT_INLINE]
          (r9v7 java.lang.Object) from 0x0064: CHECK_CAST (jh3) (r9v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final java.lang.Object mo5o(java.lang.Object r24, java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0472mp.mo5o(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ C0472mp(zj9 zj9Var, long j, boolean z, ob5 ob5Var, yq5 yq5Var) {
        this.f22576l = zj9Var;
        this.f22574j = j;
        this.f22575k = z;
        this.f22577m = ob5Var;
        this.f22578n = yq5Var;
    }
}
