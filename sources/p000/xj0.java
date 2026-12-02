package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xj0 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40393i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f40394j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f40395k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f40396l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f40397m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f40398n;

    public /* synthetic */ xj0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f40393i = b;
        this.f40394j = obj;
        this.f40395k = obj2;
        this.f40396l = obj3;
        this.f40397m = obj4;
        this.f40398n = obj5;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v7 java.lang.Object, still in use, count: 2, list:
          (r4v7 java.lang.Object) from 0x006a: PHI (r4 I:??) = (r4v5 java.lang.Object), (r4v7 java.lang.Object) binds: [B:13:0x0069, B:44:0x006a] A[DONT_GENERATE, DONT_INLINE]
          (r4v7 java.lang.Object) from 0x0060: CHECK_CAST (bi5) (r4v7 java.lang.Object)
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
    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final java.lang.Object mo272m(java.lang.Object r21, java.lang.Object r22, java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.xj0.mo272m(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
