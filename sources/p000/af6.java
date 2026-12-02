package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class af6 {

    /* JADX INFO: renamed from: a */
    public static final long f702a = qu4.m8959o(30);

    /* JADX INFO: renamed from: b */
    public static final long f703b = qu4.m8963s(1.37f, 8589934592L);

    /* JADX INFO: renamed from: c */
    public static final ot1 f704c = new ot1(0.0f, 0.0f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: d */
    public static final ot1 f705d = new ot1(0.2f, 0.4f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: e */
    public static final ot1 f706e = new ot1(0.3f, 0.0f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: a */
    public static final void m281a(final ue6 ue6Var, final int i, final boolean z, final boolean z2, final zf6 zf6Var, final w73 w73Var, final y73 y73Var, final w73 w73Var2, final String str, final ob5 ob5Var, final int i2, final boolean z3, final boolean z4, final boolean z5, k93 k93Var, final int i3) {
        float f;
        ef5 ef5Var;
        boolean z6;
        int i4;
        w73 w73Var3;
        y73 y73Var2;
        k93 k93Var2;
        final ef5 ef5Var2;
        long j;
        ue6 ue6Var2 = ue6Var;
        ue6Var2.getClass();
        Long l = ue6Var2.f35563b;
        String str2 = ue6Var2.f35562a;
        w73Var.getClass();
        y73Var.getClass();
        w73Var2.getClass();
        str.getClass();
        k93Var.m6067d0(-1799816008);
        int i5 = i3 | (k93Var.m6074h(ue6Var2) ? 4 : 2) | (k93Var.m6066d(i) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | (k93Var.m6072g(z2) ? 2048 : 1024) | (k93Var.m6074h(zf6Var) ? 16384 : 8192) | (k93Var.m6074h(w73Var) ? 131072 : 65536) | (k93Var.m6074h(y73Var) ? 1048576 : 524288) | (k93Var.m6074h(w73Var2) ? 8388608 : 4194304) | (k93Var.m6070f(str) ? 67108864 : 33554432) | (k93Var.m6070f(ob5Var) ? 536870912 : 268435456);
        if (k93Var.m6053T(i5 & 1, ((i5 & 306783379) == 306783378 && (((((k93Var.m6066d(i2) ? (char) 4 : (char) 2) | (k93Var.m6072g(z3) ? ' ' : (char) 16)) | (k93Var.m6072g(z4) ? (char) 256 : (char) 128)) | (k93Var.m6072g(z5) ? (char) 2048 : (char) 1024)) & 1171) == 1170) ? false : true)) {
            k93Var.m6058Y();
            if ((i3 & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b((z2 && z5 && !z) ? 0.97f : 1.0f, new tf8(0.8838835f, 50.0f, Float.valueOf(4.0E-4f)), "lyricsLineFocus", k93Var, 3120, 20);
            if (!z2) {
                f = 1.0f;
            } else if (z) {
                f = 0.85f;
            } else {
                f = zf6Var != null ? 0.5f : 0.2f;
            }
            jg8 jg8VarM8873b2 = AbstractC0622qr.m8873b(f, x11.m11780Q(z ? 300 : 450, 0, f704c, 2), "lyricsLineOpacity", k93Var, 3072, 20);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new v96((byte) 14);
                k93Var.m6083l0(objM6051Q);
            }
            w73 w73Var4 = (w73) objM6051Q;
            boolean zM6070f = k93Var.m6070f(str2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var3 = (ef5) objM6051Q2;
            boolean z7 = z2 && l != null;
            boolean z8 = z && z2 && zf6Var != null;
            final long jM1005c = bc1.m1005c((!z2 || zf6Var == null) ? 1.0f : 0.4f, bc1.f2451e);
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            e42Var.getClass();
            final boolean z9 = z8;
            long j2 = f702a;
            final float fMo848G = e42Var.mo848G(j2) * 0.2f;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            p13 p13Var = p13.f26604p;
            boolean zM6070f2 = k93Var.m6070f(jg8VarM8873b) | k93Var.m6070f(ef5Var3) | k93Var.m6070f(jg8VarM8873b2) | k93Var.m6070f(w73Var4);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new C0437lr(jg8VarM8873b, jg8VarM8873b2, w73Var4, ef5Var3, (byte) 25);
                ef5Var = ef5Var3;
                k93Var.m6083l0(objM6051Q3);
            } else {
                ef5Var = ef5Var3;
            }
            ob5 ob5VarM2477S = ds7.m2477S(ni0.m7530Q(z14.m12788B(ob5Var, (y73) objM6051Q3), 12.0f, fMo848G), "player_lyrics_line_" + i);
            int i6 = 29360128 & i5;
            int i7 = i5 & 14;
            int i8 = i5 & 3670016;
            boolean zM6072g = ((i5 & 896) == 256) | ((234881024 & i5) == 67108864) | (i6 == 8388608) | k93Var.m6072g(z7) | (i7 == 4 || k93Var.m6074h(ue6Var2)) | (i8 == 1048576);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6072g || objM6051Q4 == c0769up) {
                z6 = z7;
                i4 = 4;
                objM6051Q4 = new we6(z, str, z6, w73Var2, ue6Var2, y73Var);
                w73Var3 = w73Var2;
                ue6Var2 = ue6Var2;
                y73Var2 = y73Var;
                k93Var.m6083l0(objM6051Q4);
            } else {
                w73Var3 = w73Var2;
                z6 = z7;
                i4 = 4;
                y73Var2 = y73Var;
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2477S, false, (y73) objM6051Q4);
            Object[] objArr = {l, Boolean.valueOf(z6), w73Var3, y73Var2};
            boolean zM6072g2 = (i6 == 8388608) | k93Var.m6072g(z6) | (i7 == i4 || k93Var.m6074h(ue6Var2)) | (i8 == 1048576);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6072g2 || objM6051Q5 == c0769up) {
                ze6 ze6Var = new ze6((byte) 0, w73Var3, ue6Var, y73Var2, z6);
                k93Var.m6083l0(ze6Var);
                objM6051Q5 = ze6Var;
            }
            ob5 ob5VarM1245c = bp8.m1245c(ob5VarM2744b, objArr, (PointerInputEventHandler) objM6051Q5);
            boolean zM6070f3 = k93Var.m6070f(ef5Var) | k93Var.m6072g(z9) | ((
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0359: ARITH (r1v13 'zM6070f3' boolean) = (wrap boolean:0x034e: ARITH (wrap boolean:0x0347: ARITH (wrap boolean:0x0340: ARITH (wrap boolean:0x032a: ARITH (wrap boolean:0x0320: INVOKE (r52v0 'k93Var' k93), (r14v13 'ef5Var' ef5) VIRTUAL call: k93.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:801)) | (wrap boolean:0x0326: INVOKE (r52v0 'k93Var' k93), (r18v3 'z9' boolean) VIRTUAL call: k93.g(boolean):boolean A[MD:(boolean):boolean (m), WRAPPED] (LINE:807)) A[DONT_WRAP, WRAPPED] (LINE:811)) | (wrap boolean:?: TERNARY null = (((wrap int:0x032e: ARITH (r8v6 int) & (57344 int) A[WRAPPED] (LINE:815)) == (16384 int) || (wrap boolean:0x0336: INVOKE (r52v0 'k93Var' k93), (r42v0 'zf6Var' zf6) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:823)) == true)) ? true : false) A[DONT_WRAP, WRAPPED] (LINE:833)) | (wrap boolean:0x0343: INVOKE (r52v0 'k93Var' k93), (r12v8 'fMo848G' float) VIRTUAL call: k93.c(float):boolean A[MD:(float):boolean (m), WRAPPED] (LINE:836)) A[DONT_WRAP, WRAPPED] (LINE:840)) | (wrap boolean:0x034a: INVOKE (r52v0 'k93Var' k93), (r5v3 'jM1005c' long) VIRTUAL call: k93.e(long):boolean A[MD:(long):boolean (m), WRAPPED] (LINE:843)) A[DONT_WRAP, WRAPPED] (LINE:847)) | (wrap boolean:?: TERNARY null = ((wrap int:0x0351: ARITH (r13v13 'i5' int) & (458752 int) A[WRAPPED] (LINE:850)) == (131072 int)) ? true : false) A[DECLARE_VAR] (LINE:858) in method: af6.a(ue6, int, boolean, boolean, zf6, w73, y73, w73, java.lang.String, ob5, int, boolean, boolean, boolean, k93, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v6 int
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1013
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.af6.m281a(ue6, int, boolean, boolean, zf6, w73, y73, w73, java.lang.String, ob5, int, boolean, boolean, boolean, k93, int):void");
        }

        /* JADX INFO: renamed from: b */
        public static final void m282b(ve4 ve4Var, dd3 dd3Var, uj7 uj7Var, float f, C0617qm c0617qm) {
            x61 x61VarM7923v = ve4Var.f36969i.f301j.m7923v();
            c0617qm.m8757h(((3.0f - (f * 2.0f)) * f * f * 0.6f) + 0.4f);
            x61VarM7923v.mo9350s(uj7Var, c0617qm);
            try {
                b04.m781s(ve4Var, dd3Var);
            } finally {
                x61VarM7923v.mo9349q();
                c0617qm.m8757h(1.0f);
            }
        }
    }
