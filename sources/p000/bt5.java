package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bt5 extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f3230p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt5(ms6 ms6Var, byte b) {
        super(1, ms6Var, ms6.class, "onSearchQueryChange", "onSearchQueryChange(Ljava/lang/String;)V", 0);
        this.f3230p = b;
        switch (b) {
            case 24:
                super(1, ms6Var, ms6.class, "setSort", "setSort(Lcom/skiy/lane/data/model/PlaylistTrackSort;)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:242:0x07f2 A[LOOP:14: B:242:0x07f2->B:290:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:244:0x0804  */
    /* JADX WARN: Code duplicated, block: B:245:0x080c  */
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
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v6 java.lang.Object, still in use, count: 2, list:
          (r7v6 java.lang.Object) from 0x07ee: PHI (r7 I:??) = (r7v3 java.lang.Object), (r7v6 java.lang.Object) binds: [B:239:0x07ed, B:287:0x07ee] A[DONT_GENERATE, DONT_INLINE]
          (r7v6 java.lang.Object) from 0x07e2: CHECK_CAST (ls5) (r7v6 java.lang.Object)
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
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final java.lang.Object mo37c(java.lang.Object r47) {
        /*
            Method dump skipped, instruction units count: 2202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.bt5.mo37c(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt5(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f3230p = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt5(r49 r49Var) {
        super(1, r49Var, r49.class, "open", "open(Ljava/util/List;)V", 0);
        this.f3230p = (byte) 25;
    }
}
