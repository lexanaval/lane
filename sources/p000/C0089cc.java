package p000;

/* JADX INFO: renamed from: cc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0089cc implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4049i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f4050j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f4051k;

    public /* synthetic */ C0089cc(yi4 yi4Var, float f, byte b) {
        this.f4049i = b;
        this.f4050j = yi4Var;
        this.f4051k = f;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v5 java.lang.Object, still in use, count: 2, list:
          (r3v5 java.lang.Object) from 0x003d: PHI (r3 I:??) = (r3v2 java.lang.Object), (r3v5 java.lang.Object) binds: [B:13:0x003c, B:41:0x003d] A[DONT_GENERATE, DONT_INLINE]
          (r3v5 java.lang.Object) from 0x0035: CHECK_CAST (si4) (r3v5 java.lang.Object)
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
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final java.lang.Object mo240b() {
        /*
            r6 = this;
            byte r0 = r6.f4049i
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            float r5 = r6.f4051k
            yi4 r6 = r6.f4050j
            switch(r0) {
                case 0: goto L8c;
                case 1: goto L77;
                case 2: goto L66;
                case 3: goto L55;
                case 4: goto L20;
                default: goto Le;
            }
        Le:
            int r0 = r6.m12644h()
            if (r0 > 0) goto L9c
            int r6 = r6.m12645i()
            float r6 = (float) r6
            float r6 = r6 / r5
            float r4 = p000.nv4.m7751j(r6, r3, r4)
            goto L9c
        L20:
            ri4 r6 = r6.m12646j()
            java.util.List r0 = r6.f30566l
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r0.next()
            r4 = r3
            si4 r4 = (p000.si4) r4
            int r4 = r4.f32344a
            if (r4 != 0) goto L2a
            goto L3d
        L3c:
            r3 = 0
        L3d:
            si4 r3 = (p000.si4) r3
            if (r3 == 0) goto L4c
            int r0 = r3.f32358o
            int r6 = r6.f30567m
            int r0 = r0 - r6
            float r6 = (float) r0
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 > 0) goto L86
            goto L87
        L4c:
            java.util.List r6 = r6.f30566l
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L86
            goto L87
        L55:
            int r0 = r6.m12644h()
            if (r0 > 0) goto L9c
            int r6 = r6.m12645i()
            float r6 = (float) r6
            float r6 = r6 / r5
            float r4 = p000.nv4.m7751j(r6, r3, r4)
            goto L9c
        L66:
            int r0 = r6.m12644h()
            if (r0 > 0) goto L9c
            int r6 = r6.m12645i()
            float r6 = (float) r6
            float r6 = r6 / r5
            float r4 = p000.nv4.m7751j(r6, r3, r4)
            goto L9c
        L77:
            int r0 = r6.m12644h()
            if (r0 > 0) goto L87
            int r6 = r6.m12645i()
            float r6 = (float) r6
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 > 0) goto L87
        L86:
            r1 = r2
        L87:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            return r6
        L8c:
            int r0 = r6.m12644h()
            if (r0 > 0) goto L9c
            int r6 = r6.m12645i()
            float r6 = (float) r6
            float r6 = r6 / r5
            float r4 = p000.nv4.m7751j(r6, r3, r4)
        L9c:
            java.lang.Float r6 = java.lang.Float.valueOf(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0089cc.mo240b():java.lang.Object");
    }
}
