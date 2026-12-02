package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s49 extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f31582p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s49(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f31582p = b;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v4 java.lang.Object, still in use, count: 2, list:
          (r5v4 java.lang.Object) from 0x00b0: PHI (r5 I:??) = (r5v1 java.lang.Object), (r5v4 java.lang.Object) binds: [B:27:0x00af, B:35:0x00b0] A[DONT_GENERATE, DONT_INLINE]
          (r5v4 java.lang.Object) from 0x00a4: CHECK_CAST (pa) (r5v4 java.lang.Object)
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
    public final java.lang.Object mo37c(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            byte r2 = r0.f31582p
            dc9 r3 = p000.dc9.f5870a
            r4 = 0
            java.lang.Object r0 = r0.f41330j
            switch(r2) {
                case 0: goto L81;
                case 1: goto L60;
                default: goto Le;
            }
        Le:
            r10 = r1
            ep9 r10 = (p000.ep9) r10
            r10.getClass()
            op9 r0 = (p000.op9) r0
            r0.getClass()
            t07 r1 = r0.m8110A()
            if (r1 == 0) goto L5f
            se7 r1 = r0.f26055h
            mg8 r1 = r1.f32186i
            java.lang.Object r1 = r1.getValue()
            kp9 r1 = (p000.kp9) r1
            ep9 r1 = r1.f18443d
            if (r1 == r10) goto L5f
            r0.f26056i = r4
            mg8 r1 = r0.f26054g
        L31:
            java.lang.Object r2 = r1.getValue()
            r5 = r2
            kp9 r5 = (p000.kp9) r5
            r21 = 0
            r22 = 65382(0xff66, float:9.162E-41)
            wn2 r6 = p000.wn2.f38991i
            r7 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            kp9 r4 = p000.kp9.m6375a(r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            boolean r2 = r1.m7179k(r2, r4)
            if (r2 == 0) goto L31
            r1 = 0
            r0.m8116y(r1)
        L5f:
            return r3
        L60:
            pa7 r0 = (p000.pa7) r0
            ue5 r2 = r0.f27013a
            java.lang.Object r1 = r2.mo8463k(r1)
            if (r1 == 0) goto L6c
            r4 = r1
            goto L7e
        L6c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Field "
            r1.<init>(r2)
            java.lang.String r0 = r0.f27014b
            java.lang.String r2 = " is not set"
            java.lang.String r0 = p000.ov6.m8187o(r1, r0, r2)
            p000.fr2.m3619r(r0)
        L7e:
            java.lang.Integer r4 = (java.lang.Integer) r4
            return r4
        L81:
            java.lang.String r1 = (java.lang.String) r1
            r1.getClass()
            r49 r0 = (p000.r49) r0
            r0.getClass()
            ky5 r2 = r0.f29994b
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto Lbc
            java.util.Iterator r2 = r2.iterator()
        L99:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Laf
            java.lang.Object r5 = r2.next()
            r6 = r5
            pa r6 = (p000.C0568pa) r6
            java.lang.String r6 = r6.f26978a
            boolean r6 = p000.z14.m12812k(r6, r1)
            if (r6 == 0) goto L99
            goto Lb0
        Laf:
            r5 = r4
        Lb0:
            pa r5 = (p000.C0568pa) r5
            if (r5 == 0) goto Lbc
            r0.m9203b(r4)
            h19 r0 = r0.f29993a
            r0.mo37c(r5)
        Lbc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s49.mo37c(java.lang.Object):java.lang.Object");
    }
}
