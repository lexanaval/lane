package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q53 {

    /* JADX INFO: renamed from: a */
    public static final long f28375a = jo7.m5801h(4279111183L);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f28376b = 0;

    /* JADX WARN: Code duplicated, block: B:260:0x049b A[PHI: r0
  0x049b: PHI (r0v44 boolean) = (r0v24 boolean), (r0v45 boolean) binds: [B:259:0x0499, B:255:0x0492] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:266:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:269:0x0508  */
    /* JADX WARN: Code duplicated, block: B:271:0x0510  */
    /* JADX WARN: Code duplicated, block: B:272:0x0513  */
    /* JADX WARN: Code duplicated, block: B:275:0x051a  */
    /* JADX WARN: Code duplicated, block: B:276:0x051d  */
    /* JADX WARN: Code duplicated, block: B:278:0x0526  */
    /* JADX WARN: Code duplicated, block: B:279:0x0530  */
    /* JADX WARN: Code duplicated, block: B:283:0x0543 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x0545  */
    /* JADX WARN: Code duplicated, block: B:285:0x0547  */
    /* JADX WARN: Code duplicated, block: B:289:0x057a  */
    /* JADX WARN: Code duplicated, block: B:290:0x0593  */
    /* JADX WARN: Code duplicated, block: B:293:0x059c  */
    /* JADX WARN: Code duplicated, block: B:296:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:299:0x05ab A[PHI: r2
  0x05ab: PHI (r2v30 se7) = (r2v14 se7), (r2v31 se7) binds: [B:298:0x05a9, B:294:0x05a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:300:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:303:0x05b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:304:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:307:0x05d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:308:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:310:0x05de  */
    /* JADX WARN: Code duplicated, block: B:314:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:316:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:318:0x0601  */
    /* JADX WARN: Code duplicated, block: B:321:0x0616  */
    /* JADX WARN: Code duplicated, block: B:323:0x061c  */
    /* JADX WARN: Code duplicated, block: B:329:0x062a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:331:0x062e  */
    /* JADX WARN: Code duplicated, block: B:334:0x064a  */
    /* JADX WARN: Code duplicated, block: B:335:0x064f  */
    /* JADX WARN: Code duplicated, block: B:337:0x0652  */
    /* JADX WARN: Code duplicated, block: B:345:0x0666  */
    /* JADX WARN: Code duplicated, block: B:348:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:350:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:353:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:357:0x06d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:359:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:362:0x070f  */
    /* JADX WARN: Code duplicated, block: B:364:0x0719  */
    /* JADX WARN: Code duplicated, block: B:365:0x071b  */
    /* JADX WARN: Code duplicated, block: B:368:0x0722 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:370:0x0727  */
    /* JADX WARN: Code duplicated, block: B:372:0x073d  */
    /* JADX WARN: Code duplicated, block: B:375:0x0778  */
    /* JADX WARN: Code duplicated, block: B:376:0x077c  */
    /* JADX WARN: Code duplicated, block: B:379:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:380:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:383:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:384:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:387:0x07cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:388:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:391:0x07df  */
    /* JADX WARN: Code duplicated, block: B:393:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:394:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:396:0x0804  */
    /* JADX WARN: Code duplicated, block: B:399:0x0843  */
    /* JADX WARN: Code duplicated, block: B:400:0x0847  */
    /* JADX WARN: Code duplicated, block: B:403:0x086c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:404:0x086e  */
    /* JADX WARN: Instruction removed from duplicated block: B:289:0x057a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8650a(final i73 i73Var, final g53 g53Var, final se7 se7Var, final x53 x53Var, final ae6 ae6Var, final lx5 lx5Var, final boolean z, ob5 ob5Var, final int i, final boolean z2, final boolean z3, final kc6 kc6Var, final xf6 xf6Var, final cc6 cc6Var, m83 m83Var, k93 k93Var, final int i2) {
        int i3;
        final m83 m83Var2;
        ob5 ob5Var2;
        boolean z4;
        j39 j39Var;
        ox5 ox5Var;
        ox5 ox5Var2;
        boolean z5;
        boolean z6;
        boolean zM6074h;
        Object objM6051Q;
        ef5 ef5Var;
        n07 n07Var;
        boolean z7;
        ox5 ox5Var3;
        n07 n07Var2;
        ox5 ox5Var4;
        lx5 lx5Var2;
        boolean zM6070f;
        Object objM6051Q2;
        ox5 ox5Var5;
        int i4;
        String str;
        se7 se7Var2;
        boolean z8;
        Object objM6051Q3;
        hh6 hh6Var;
        boolean zM6070f2;
        Object objM6051Q4;
        int iM4528a;
        int i5;
        Integer numValueOf;
        int iIntValue;
        boolean zM6070f3;
        Object objM6051Q5;
        nn1 nn1Var;
        vc6 vc6Var;
        n07 n07Var3;
        boolean z9;
        int i6;
        boolean zM6070f4;
        boolean z10;
        Object q72Var;
        C0769up c0769up;
        int i7;
        ae6 ae6Var2;
        boolean z11;
        ob5 ob5VarM1243a;
        boolean z12;
        dc4 dc4Var;
        Object objM6051Q6;
        ef5 ef5Var2;
        boolean z13;
        Object objM6051Q7;
        ef5 ef5Var3;
        ob5 ob5VarM2470L;
        boolean zM6070f5;
        Object objM6051Q8;
        Object objM6051Q9;
        boolean z14;
        Object objM6051Q10;
        n07 n07Var4;
        ox5 ox5Var6;
        k93 k93Var2 = k93Var;
        bf6 bf6Var = xf6Var.f40242a;
        j39 j39Var2 = i73Var.f13937a;
        g53Var.getClass();
        se7Var.getClass();
        mg8 mg8Var = se7Var.f32186i;
        x53Var.getClass();
        ae6Var.getClass();
        k93Var2.m6067d0(-599339550);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? k93Var2.m6070f(i73Var) : k93Var2.m6074h(i73Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var2.m6070f(g53Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? k93Var2.m6070f(se7Var) : k93Var2.m6074h(se7Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? k93Var2.m6070f(x53Var) : k93Var2.m6074h(x53Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= k93Var2.m6070f(ae6Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (262144 & i2) == 0 ? k93Var2.m6070f(lx5Var) : k93Var2.m6074h(lx5Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= k93Var2.m6072g(z) ? 1048576 : 524288;
        }
        int i8 = i3 | 12582912;
        if ((100663296 & i2) == 0) {
            i8 |= k93Var2.m6066d(i) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i8 |= k93Var2.m6072g(z2) ? 536870912 : 268435456;
        }
        int i9 = i8;
        int i10 = 25152 | (k93Var2.m6072g(z3) ? 4 : 2) | (k93Var2.m6074h(kc6Var) ? 32 : 16) | (k93Var2.m6074h(xf6Var) ? 256 : 128) | (k93Var2.m6066d(cc6Var == null ? -1 : cc6Var.ordinal()) ? 2048 : 1024);
        if (k93Var2.m6053T(i9 & 1, ((i9 & 306783379) == 306783378 && (i10 & 9363) == 9362) ? false : true)) {
            k93Var2.m6058Y();
            int i11 = i2 & 1;
            lb5 lb5Var = lb5.f19503i;
            if (i11 == 0 || k93Var2.m6036B()) {
                ob5Var2 = lb5Var;
            } else {
                k93Var2.m6056W();
                ob5Var2 = ob5Var;
            }
            k93Var2.m6091q();
            boolean zM268d = ae6Var.m268d();
            C0769up c0769up2 = ti1.f33974a;
            if (zM268d) {
                k93Var2.m6065c0(-439668697);
                boolean z15 = (i9 & 7168) == 2048 || ((i9 & 4096) != 0 && k93Var2.m6074h(x53Var));
                Object objM6051Q11 = k93Var2.m6051Q();
                if (z15 || objM6051Q11 == c0769up2) {
                    objM6051Q11 = new xh2(x53Var, (byte) 5);
                    k93Var2.m6083l0(objM6051Q11);
                }
                z4 = false;
                du4.m2541a(0, (w73) objM6051Q11, k93Var2);
            } else {
                z4 = false;
                k93Var2.m6065c0(-744792160);
            }
            k93Var2.m6090p(z4);
            int i12 = i9 >> 9;
            final ef5 ef5VarM4851u = i15.m4851u(x53Var, k93Var2);
            bf6 bf6Var2 = bf6.f2585i;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(bf6Var != bf6Var2 ? 0.68f : 0.0f, x11.m11780Q(300, 0, null, 6), "playerLyricsBackdropDimming", k93Var, 3120, 20);
            Object objM6051Q12 = k93Var.m6051Q();
            if (objM6051Q12 == c0769up2) {
                objM6051Q12 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q12);
            }
            zo1 zo1Var = (zo1) objM6051Q12;
            boolean zM6070f6 = k93Var.m6070f(zo1Var);
            Object objM6051Q13 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q13 == c0769up2) {
                objM6051Q13 = new tc6(zo1Var);
                k93Var.m6083l0(objM6051Q13);
            }
            final tc6 tc6Var = (tc6) objM6051Q13;
            Object objM6051Q14 = k93Var.m6051Q();
            if (objM6051Q14 == c0769up2) {
                objM6051Q14 = i15.m4847q(new ib8(0L));
                k93Var.m6083l0(objM6051Q14);
            }
            ef5 ef5Var4 = (ef5) objM6051Q14;
            boolean z16 = cc6Var == cc6.f4072k;
            Object objM6051Q15 = k93Var.m6051Q();
            if (objM6051Q15 == c0769up2) {
                objM6051Q15 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q15);
            }
            ef5 ef5Var5 = (ef5) objM6051Q15;
            boolean zM6072g = k93Var.m6072g(z16);
            Object objM6051Q16 = k93Var.m6051Q();
            if (zM6072g || objM6051Q16 == c0769up2) {
                objM6051Q16 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q16);
            }
            final ef5 ef5Var6 = (ef5) objM6051Q16;
            if (j39Var2 != null) {
                j39Var = j39Var2;
                ox5Var = new ox5(j39Var.f15652b, j39Var.f15651a);
            } else {
                j39Var = j39Var2;
                ox5Var = null;
            }
            int i13 = i9 & 896;
            boolean z17 = i13 == 256 || ((i9 & 512) != 0 && k93Var.m6070f(se7Var));
            Object objM6051Q17 = k93Var.m6051Q();
            if (z17 || objM6051Q17 == c0769up2) {
                objM6051Q17 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q17);
            }
            ef5 ef5Var7 = (ef5) objM6051Q17;
            boolean z18 = i13 == 256 || ((i9 & 512) != 0 && k93Var.m6070f(se7Var));
            Object objM6051Q18 = k93Var.m6051Q();
            if (z18 || objM6051Q18 == c0769up2) {
                objM6051Q18 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q18);
            }
            ef5 ef5Var8 = (ef5) objM6051Q18;
            boolean zM6070f7 = (i13 == 256 || ((i9 & 512) != 0 && k93Var.m6074h(se7Var))) | k93Var.m6070f(ef5Var8) | k93Var.m6070f(ef5Var7);
            Object objM6051Q19 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q19 == c0769up2) {
                objM6051Q19 = new C0643ra((Object) se7Var, (Object) ef5Var7, (Object) ef5Var8, (byte) 24);
                k93Var.m6083l0(objM6051Q19);
            }
            fy5.m3817f(se7Var, null, (y73) objM6051Q19, k93Var, (i9 >> 6) & 14);
            boolean z19 = !z3 && (((ox5) ef5Var8.getValue()) == null || !z14.m12812k(ox5Var, (ox5) ef5Var8.getValue()));
            String strM10398x = j39Var != null ? tt4.m10398x(j39Var) : null;
            if (strM10398x == null) {
                strM10398x = "";
            }
            ib8 ib8Var = (ib8) ef5Var4.getValue();
            long j = ib8Var.f14199a;
            t04 t04Var = (t04) ef5Var6.getValue();
            boolean z20 = z16 != 0 && ((t04) ef5Var6.getValue()) == null && bf6Var == bf6Var2;
            int i14 = 512 | (i12 & 896) | (i12 & 7168) | ((i9 >> 15) & 57344);
            boolean zM6070f8 = k93Var.m6070f(ox5Var) | k93Var.m6070f(strM10398x) | ((((i14 & 896) ^ 384) > 256 && k93Var.m6070f(lx5Var)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && k93Var.m6072g(z)) || (i14 & 3072) == 2048);
            Object objM6051Q20 = k93Var.m6051Q();
            if (zM6070f8 || objM6051Q20 == c0769up2) {
                pc6 pc6Var = z ? new pc6(ox5Var, strM10398x, lx5Var) : null;
                k93Var.m6083l0(pc6Var);
                objM6051Q20 = pc6Var;
            }
            pc6 pc6Var2 = (pc6) objM6051Q20;
            Object objM6051Q21 = k93Var.m6051Q();
            if (objM6051Q21 == c0769up2) {
                objM6051Q21 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q21);
            }
            ef5 ef5Var9 = (ef5) objM6051Q21;
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
            boolean zM6070f9 = k93Var.m6070f(ox5Var);
            Object objM6051Q22 = k93Var.m6051Q();
            wn2 wn2Var = wn2.f38991i;
            if (zM6070f9 || objM6051Q22 == c0769up2) {
                ox5Var2 = ox5Var;
                objM6051Q22 = new n07(ox5Var2, new kc1(jo7.m5801h(4280624421L)), wn2Var, null, null, 32);
                k93Var.m6083l0(objM6051Q22);
            } else {
                ox5Var2 = ox5Var;
            }
            n07 n07Var5 = (n07) objM6051Q22;
            boolean zM6070f10 = k93Var.m6070f(pc6Var2) | k93Var.m6070f(n07Var5);
            Object objM6051Q23 = k93Var.m6051Q();
            if (zM6070f10 || objM6051Q23 == c0769up2) {
                objM6051Q23 = pc6Var2 != null ? new n07(pc6Var2.f27115a, pc6Var2.f27117c, wn2Var, null, null, 48) : n07Var5;
                k93Var.m6083l0(objM6051Q23);
            }
            n07 n07Var6 = (n07) objM6051Q23;
            ox5 ox5Var7 = ox5Var2;
            Object[] objArr = {ox5Var7, pc6Var2, Boolean.valueOf(z2), Boolean.valueOf(z19), ib8Var, e42Var, ce4Var, t04Var, Boolean.valueOf(z20)};
            boolean zM6072g2 = k93Var.m6072g(z19) | k93Var.m6070f(ox5Var7) | k93Var.m6074h(n07Var6) | k93Var.m6074h(pc6Var2);
            boolean z21 = z19;
            if (((i14 & 57344) ^ 24576) > 16384) {
                z5 = z2;
                if (k93Var.m6072g(z5)) {
                    z6 = true;
                }
                zM6074h = zM6072g2 | z6 | k93Var.m6074h(n07Var5) | k93Var.m6068e(j) | k93Var.m6072g(z20) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal()) | k93Var.m6070f(t04Var);
                objM6051Q = k93Var.m6051Q();
                if (!zM6074h || objM6051Q == c0769up2) {
                    ef5Var = ef5Var9;
                    n07Var = n07Var6;
                    objM6051Q = new p53(z21, ox5Var7, n07Var, pc6Var2, z5, n07Var5, j, z20, e42Var, ce4Var, t04Var, ef5Var, null);
                    z7 = z21;
                    ox5Var3 = ox5Var7;
                    k93Var.m6083l0(objM6051Q);
                } else {
                    n07Var = n07Var6;
                    ef5Var = ef5Var9;
                    z7 = z21;
                    ox5Var3 = ox5Var7;
                }
                ni0.m7562n(objArr, (m83) objM6051Q, k93Var);
                if (z7) {
                    n07Var2 = (n07) ef5Var.getValue();
                } else {
                    n07Var4 = (n07) ef5Var.getValue();
                    if (n07Var4 != null) {
                        ox5Var6 = n07Var4.f23089a;
                    } else {
                        ox5Var6 = null;
                    }
                    if (z14.m12812k(ox5Var6, ox5Var3)) {
                        n07Var2 = (n07) ef5Var.getValue();
                    } else {
                        n07Var2 = n07Var;
                    }
                }
                if (n07Var2 != null) {
                    ox5 ox5Var8 = n07Var2.f23089a;
                    lx5Var2 = n07Var2.f23090b;
                    ox5Var4 = ox5Var8;
                } else {
                    ox5Var4 = null;
                    lx5Var2 = null;
                }
                zM6070f = k93Var.m6070f(ox5Var4) | k93Var.m6070f(lx5Var2);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6070f || objM6051Q2 == c0769up2) {
                    if (n07Var2 == null) {
                        ox5Var5 = null;
                    } else {
                        ox5Var5 = new ox5(n07Var2.f23089a, n07Var2.f23090b);
                    }
                    k93Var.m6083l0(ox5Var5);
                    objM6051Q2 = ox5Var5;
                }
                final xc6 xc6VarM8964t = qu4.m8964t((ox5) objM6051Q2, n07Var2, 0, k93Var, 8, 28);
                int i15 = i73.f13936r;
                int i16 = i9 & 14;
                i4 = i15 | i16 | ((i9 >> 3) & 112) | ((i9 >> 18) & 896);
                if (j39Var != null) {
                    str = j39Var.f15652b + ":" + j39Var.f15651a;
                } else {
                    str = null;
                }
                if (((i4 & 112) ^ 48) > 32) {
                    se7Var2 = se7Var;
                    if (!k93Var.m6070f(se7Var2)) {
                        z8 = true;
                    }
                    objM6051Q3 = k93Var.m6051Q();
                    if (z8 || objM6051Q3 == c0769up2) {
                        objM6051Q3 = new hh6((sa6) mg8Var.getValue());
                        k93Var.m6083l0(objM6051Q3);
                    }
                    hh6Var = (hh6) objM6051Q3;
                    zM6070f2 = k93Var.m6070f(str);
                    objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q4 == c0769up2) {
                        iM4528a = hh6Var.m4528a((sa6) mg8Var.getValue());
                        if (i != 0) {
                            iM4528a = i;
                        }
                        objM6051Q4 = Integer.valueOf(iM4528a);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    int iIntValue2 = ((Number) objM6051Q4).intValue();
                    i5 = kc6Var.f17609c;
                    numValueOf = Integer.valueOf(i5);
                    if (i5 < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = ((sa6) mg8Var.getValue()).f32008b;
                    }
                    zM6070f3 = k93Var.m6070f(tc6Var) | ((((i10 & 112) ^ 48) <= 32 && k93Var.m6074h(kc6Var)) || (i10 & 48) == 32);
                    objM6051Q5 = k93Var.m6051Q();
                    if (!zM6070f3 || objM6051Q5 == c0769up2) {
                        nn1Var = null;
                        objM6051Q5 = new C0905yd(tc6Var, kc6Var, nn1Var, (byte) 17);
                        k93Var.m6083l0(objM6051Q5);
                    } else {
                        nn1Var = null;
                    }
                    ni0.m7558l(tc6Var, kc6Var, (m83) objM6051Q5, k93Var);
                    vc6Var = (vc6) xb1.m12030J0(xc6VarM8964t.m12090c());
                    if (vc6Var != null) {
                        n07Var3 = (n07) vc6Var.f36856c;
                    } else {
                        n07Var3 = nn1Var;
                    }
                    if (n07Var3 == 0 && z14.m12812k(n07Var3.f23089a, ox5Var3) && (n07Var3.f23093e || (n07Var3.f23090b == lx5Var && z))) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                    Boolean boolValueOf = Boolean.valueOf(z9);
                    Boolean boolValueOf2 = Boolean.valueOf(z7);
                    Boolean bool = (Boolean) tc6Var.f33719k.getValue();
                    bool.getClass();
                    Object[] objArr2 = {ox5Var3, numValueOf2, boolValueOf, boolValueOf2, bool, Integer.valueOf(tc6Var.f33718j.m4727h()), (ic6) tc6Var.f33720l.getValue()};
                    if (i13 != 256) {
                        i6 = i9;
                        boolean z22 = (i6 & 512) == 0 && k93Var.m6074h(se7Var2);
                        zM6070f4 = z22 | k93Var.m6070f(tc6Var) | k93Var.m6072g(z9) | k93Var.m6070f(ox5Var3) | k93Var.m6072g(z7) | k93Var.m6070f(ef5Var8);
                        z10 = z7;
                        Object objM6051Q24 = k93Var.m6051Q();
                        if (!zM6070f4 || objM6051Q24 == c0769up2) {
                            c0769up = c0769up2;
                            i7 = 16384;
                            q72Var = new q72(se7Var2, tc6Var, z9, ox5Var3, z10, ef5Var8, (nn1) null);
                            k93Var.m6083l0(q72Var);
                        } else {
                            c0769up = c0769up2;
                            i7 = 16384;
                            q72Var = objM6051Q24;
                        }
                        ni0.m7562n(objArr2, (m83) q72Var, k93Var);
                        if (ae6Var.m268d()) {
                            k93Var.m6065c0(-439577296);
                            if ((i6 & 57344) == i7) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            objM6051Q10 = k93Var.m6051Q();
                            if (!z14 || objM6051Q10 == c0769up) {
                                ae6Var2 = ae6Var;
                                objM6051Q10 = new C0062bl(ae6Var2, (byte) 1);
                                k93Var.m6083l0(objM6051Q10);
                            } else {
                                ae6Var2 = ae6Var;
                            }
                            ob5VarM1243a = bp8.m1243a(lb5Var, ae6Var2, (PointerInputEventHandler) objM6051Q10);
                            z11 = false;
                            k93Var.m6090p(false);
                        } else {
                            ae6Var2 = ae6Var;
                            z11 = false;
                            k93Var.m6065c0(-439509206);
                            k93Var.m6090p(false);
                            ob5VarM1243a = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0749: MOVE (r6v20 'ob5VarM1243a' ob5) = (r34v0 ob5) (LINE:1866) in method: q53.a(i73, g53, se7, x53, ae6, lx5, boolean, ob5, int, boolean, boolean, kc6, xf6, cc6, m83, k93, int):void, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r34v0 ob5
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 2334
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: p000.q53.m8650a(i73, g53, se7, x53, ae6, lx5, boolean, ob5, int, boolean, boolean, kc6, xf6, cc6, m83, k93, int):void");
                        }

                        /* JADX INFO: renamed from: b */
                        public static final void m8651b(xc6 xc6Var, k93 k93Var, int i) {
                            boolean z;
                            int i2;
                            boolean z2;
                            lb5 lb5Var;
                            nk3 nk3Var;
                            qh1 qh1Var = fv7.f10073D;
                            qh1 qh1Var2 = fv7.f10076G;
                            qh1 qh1Var3 = fv7.f10074E;
                            qh1 qh1Var4 = fv7.f10075F;
                            nk3 nk3Var2 = e65.f7205r;
                            mx0 mx0Var = fv7.f10105j;
                            k93Var.m6067d0(208999695);
                            int i3 = i | (k93Var.m6070f(xc6Var) ? 4 : 2);
                            if (k93Var.m6053T(i3 & 1, (i3 & 3) != 2)) {
                                List listM12090c = xc6Var.m12090c();
                                if (listM12090c != null && listM12090c.isEmpty()) {
                                    z = false;
                                    break;
                                }
                                Iterator it = listM12090c.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z = false;
                                        break;
                                    } else if (((n07) ((vc6) it.next()).f36856c).f23094f != null) {
                                        z = true;
                                        break;
                                    }
                                }
                                long jM1005c = bc1.m1005c(0.58f, bc1.f2448b);
                                lb5 lb5Var2 = lb5.f19503i;
                                ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
                                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                                int iHashCode = Long.hashCode(k93Var.f17470T);
                                n16 n16VarM6082l = k93Var.m6082l();
                                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7960d);
                                ni1.f23866d.getClass();
                                k93Var.m6071f0();
                                long j = jM1005c;
                                boolean z3 = k93Var.f17469S;
                                w73 w73Var = te4.f33812a0;
                                if (z3) {
                                    k93Var.m6080k(w73Var);
                                } else {
                                    k93Var.m6089o0();
                                }
                                tt4.m10372G(qh1Var4, k93Var, s15VarM9036c);
                                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
                                ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
                                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
                                k93Var.m6065c0(-1983988234);
                                Iterator it2 = xc6Var.m12090c().iterator();
                                while (it2.hasNext()) {
                                    vc6 vc6Var = (vc6) it2.next();
                                    k93Var.m6061a0(1701541621, Long.valueOf(vc6Var.f36854a));
                                    n07 n07Var = (n07) vc6Var.f36856c;
                                    Iterator it3 = it2;
                                    ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var2, 1.0f);
                                    int i4 = i3;
                                    boolean zM6074h = ((i3 & 14) == 4) | k93Var.m6074h(vc6Var);
                                    Object objM6051Q = k93Var.m6051Q();
                                    Object obj = ti1.f33974a;
                                    if (zM6074h || objM6051Q == obj) {
                                        objM6051Q = new h53(xc6Var, vc6Var, (byte) 0);
                                        k93Var.m6083l0(objM6051Q);
                                    }
                                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM7960d2, (y73) objM6051Q);
                                    if (n07Var.f23091c.isEmpty()) {
                                        ob5VarM12788B = C0863x8.m11969p(ob5VarM12788B, f28375a, nk3Var2);
                                    }
                                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                                    nk3 nk3Var3 = nk3Var2;
                                    mx0 mx0Var2 = mx0Var;
                                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                                    n16 n16VarM6082l2 = k93Var.m6082l();
                                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM12788B);
                                    ni1.f23866d.getClass();
                                    k93Var.m6071f0();
                                    if (k93Var.f17469S) {
                                        k93Var.m6080k(w73Var);
                                    } else {
                                        k93Var.m6089o0();
                                    }
                                    tt4.m10372G(qh1Var4, k93Var, s15VarM9036c2);
                                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                                    ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                                    if (!n07Var.f23091c.isEmpty()) {
                                        k93Var.m6065c0(1958393266);
                                        qz0.m9034a(k15.m5965v(ob8.m7960d(lb5Var2, 1.0f), f28375a, wn2.f38991i, n07Var.f23091c, 8), k93Var, 0);
                                        k93Var.m6090p(false);
                                        i2 = 6;
                                        z2 = false;
                                        lb5Var = lb5Var2;
                                    } else if (n07Var.f23092d != null) {
                                        k93Var.m6065c0(1958577685);
                                        C0765ul c0765ul = n07Var.f23092d;
                                        ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var2, 1.0f);
                                        Object objM6051Q2 = k93Var.m6051Q();
                                        if (objM6051Q2 == obj) {
                                            objM6051Q2 = new iq2((byte) 22);
                                            k93Var.m6083l0(objM6051Q2);
                                        }
                                        i2 = 6;
                                        z2 = false;
                                        lb5Var = lb5Var2;
                                        vv6.m11119e(c0765ul, z14.m12788B(ob5VarM7960d3, (y73) objM6051Q2), tm1.f34371a, k93Var, 25008, 232);
                                        k93Var.m6090p(false);
                                    } else {
                                        i2 = 6;
                                        z2 = false;
                                        lb5Var = lb5Var2;
                                        k93Var.m6065c0(1958961124);
                                        k93Var.m6090p(false);
                                    }
                                    if (z) {
                                        k93Var.m6065c0(1959004710);
                                        qz0.m9034a(C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), j, nk3Var3), k93Var, i2);
                                        C0765ul c0765ul2 = n07Var.f23094f;
                                        if (c0765ul2 == null) {
                                            k93Var.m6065c0(1959112620);
                                            k93Var.m6090p(z2);
                                            nk3Var = nk3Var3;
                                        } else {
                                            k93Var.m6065c0(1959112621);
                                            nk3Var = nk3Var3;
                                            vv6.m11119e(c0765ul2, ob8.m7960d(lb5Var, 1.0f), tm1.f34376f, k93Var, 25008, 232);
                                            k93Var.m6090p(z2);
                                        }
                                        k93Var.m6090p(z2);
                                    } else {
                                        nk3Var = nk3Var3;
                                        k93Var.m6065c0(1959218052);
                                        k93Var.m6090p(z2);
                                    }
                                    k93Var.m6090p(true);
                                    k93Var.m6090p(z2);
                                    lb5Var2 = lb5Var;
                                    j = j;
                                    nk3Var2 = nk3Var;
                                    mx0Var = mx0Var2;
                                    qh1Var = qh1Var;
                                    w73Var = w73Var;
                                    qh1Var2 = qh1Var2;
                                    it2 = it3;
                                    i3 = i4;
                                }
                                lb5 lb5Var3 = lb5Var2;
                                nk3 nk3Var4 = nk3Var2;
                                long j2 = j;
                                k93Var.m6090p(false);
                                if (z) {
                                    k93Var.m6065c0(-1372841607);
                                } else {
                                    k93Var.m6065c0(-1983949258);
                                    qz0.m9034a(C0863x8.m11969p(ob8.m7960d(lb5Var3, 1.0f), j2, nk3Var4), k93Var, 6);
                                }
                                k93Var.m6090p(false);
                                k93Var.m6090p(true);
                            } else {
                                k93Var.m6056W();
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new C0928z(xc6Var, i, (byte) 22);
                            }
                        }

                        /* JADX INFO: renamed from: c */
                        public static final void m8652c(boolean z, m83 m83Var, bh1 bh1Var, k93 k93Var, int i) {
                            bh1 bh1Var2;
                            ob5 ob5VarM11969p;
                            k93Var.m6067d0(1235780205);
                            int i2 = i | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6074h(m83Var) ? 32 : 16);
                            if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                                Object objM6051Q = k93Var.m6051Q();
                                C0769up c0769up = ti1.f33974a;
                                if (objM6051Q == c0769up) {
                                    objM6051Q = ot7.m8136b(22.0f);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                mt7 mt7Var = (mt7) objM6051Q;
                                Object objM6051Q2 = k93Var.m6051Q();
                                if (objM6051Q2 == c0769up) {
                                    f78 f78Var = new f78(28.0f, bc1.m1005c(0.4f, bc1.f2448b), -2.0f, 1090519040L, 1.0f, 3);
                                    k93Var.m6083l0(f78Var);
                                    objM6051Q2 = f78Var;
                                }
                                f78 f78Var2 = (f78) objM6051Q2;
                                lb5 lb5Var = lb5.f19503i;
                                if (z) {
                                    k93Var.m6065c0(-2121150027);
                                    k93Var.m6090p(false);
                                    ob5VarM11969p = lb5Var;
                                } else {
                                    k93Var.m6065c0(-2121146006);
                                    qa8 qa8Var = new qa8(mt7Var, f78Var2);
                                    Object objM6051Q3 = k93Var.m6051Q();
                                    if (objM6051Q3 == c0769up) {
                                        objM6051Q3 = new s11(mt7Var, (byte) 20);
                                        k93Var.m6083l0(objM6051Q3);
                                    }
                                    ob5VarM11969p = C0863x8.m11969p(z14.m12788B(qa8Var, (y73) objM6051Q3), jo7.m5801h(4280624421L), e65.f7205r);
                                    k93Var.m6090p(false);
                                }
                                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                                boolean z2 = (i2 & 112) == 32;
                                Object objM6051Q4 = k93Var.m6051Q();
                                if (z2 || objM6051Q4 == c0769up) {
                                    objM6051Q4 = new yk0(m83Var, (byte) 4);
                                    k93Var.m6083l0(objM6051Q4);
                                }
                                ob5 ob5VarMo6714D = z14.m12788B(ob5VarM7960d, (y73) objM6051Q4).mo6714D(ob5VarM11969p);
                                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                                int iHashCode = Long.hashCode(k93Var.f17470T);
                                n16 n16VarM6082l = k93Var.m6082l();
                                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
                                ni1.f23866d.getClass();
                                k93Var.m6071f0();
                                if (k93Var.f17469S) {
                                    k93Var.m6080k(te4.f33812a0);
                                } else {
                                    k93Var.m6089o0();
                                }
                                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                                tt4.m10369D(k93Var);
                                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                                bh1Var2 = bh1Var;
                                ml1.m7230r(6, bh1Var2, k93Var, true);
                            } else {
                                bh1Var2 = bh1Var;
                                k93Var.m6056W();
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new C0827w9(z, (Object) m83Var, (Object) bh1Var2, i, (byte) 4);
                            }
                        }

                        /* JADX INFO: renamed from: d */
                        public static final void m8653d(final ob5 ob5Var, final xc6 xc6Var, final lx5 lx5Var, final tc6 tc6Var, final kc6 kc6Var, final ox5 ox5Var, final se7 se7Var, final float f, final boolean z, final y73 y73Var, k93 k93Var, final int i) {
                            Object sr0Var;
                            int i2;
                            byte b;
                            xc6 xc6Var2;
                            lx5 lx5Var2;
                            final qc6 qc6Var;
                            boolean z2;
                            boolean z3;
                            Object obj;
                            boolean z4;
                            k93Var.m6067d0(829987327);
                            int i3 = i | (k93Var.m6070f(ob5Var) ? 4 : 2) | (k93Var.m6070f(xc6Var) ? 32 : 16) | (k93Var.m6074h(lx5Var) ? 256 : 128) | (k93Var.m6070f(tc6Var) ? 2048 : 1024) | (k93Var.m6074h(kc6Var) ? 16384 : 8192) | (k93Var.m6070f(ox5Var) ? 131072 : 65536) | (k93Var.m6070f(se7Var) ? 1048576 : 524288) | (k93Var.m6064c(f) ? 8388608 : 4194304) | (k93Var.m6072g(z) ? 67108864 : 33554432) | (k93Var.m6074h(y73Var) ? 536870912 : 268435456);
                            if (k93Var.m6053T(i3 & 1, (i3 & 306783379) != 306783378)) {
                                Object objM6051Q = k93Var.m6051Q();
                                Object obj2 = ti1.f33974a;
                                Object obj3 = objM6051Q;
                                if (objM6051Q == obj2) {
                                    Object kc1Var = new kc1(jo7.m5801h(4280624421L));
                                    k93Var.m6083l0(kc1Var);
                                    obj3 = kc1Var;
                                }
                                Object obj4 = (kc1) obj3;
                                int i4 = i3 & 7168;
                                boolean zM6074h = ((458752 & i3) == 131072) | (i4 == 2048) | ((57344 & i3) == 16384 || k93Var.m6074h(kc6Var)) | ((i3 & 112) == 32) | ((i3 & 896) == 256 || k93Var.m6074h(lx5Var)) | k93Var.m6074h(obj4);
                                Object objM6051Q2 = k93Var.m6051Q();
                                if (zM6074h || objM6051Q2 == obj2) {
                                    i2 = i3;
                                    b = 1;
                                    sr0Var = new sr0(ox5Var, tc6Var, kc6Var, xc6Var, lx5Var, obj4, (byte) 3);
                                    xc6Var2 = xc6Var;
                                    lx5Var2 = lx5Var;
                                    k93Var.m6083l0(sr0Var);
                                } else {
                                    i2 = i3;
                                    lx5Var2 = lx5Var;
                                    xc6Var2 = xc6Var;
                                    sr0Var = objM6051Q2;
                                    b = 1;
                                }
                                ef5 ef5VarM4851u = i15.m4851u((y73) sr0Var, k93Var);
                                byte b2 = 23;
                                lb5 lb5Var = lb5.f19503i;
                                ob5 ob5VarM6765r = z ? ld0.m6765r(z14.m12788B(lb5Var, new iq2(b2)), new iq2((byte) 24)) : lb5Var;
                                boolean zM6070f = k93Var.m6070f(ef5VarM4851u);
                                Object objM6051Q3 = k93Var.m6051Q();
                                Object obj5 = objM6051Q3;
                                if (zM6070f || objM6051Q3 == obj2) {
                                    Object a53Var = new a53(ef5VarM4851u, b);
                                    k93Var.m6083l0(a53Var);
                                    obj5 = a53Var;
                                }
                                y73 y73Var2 = (y73) obj5;
                                ob5Var.getClass();
                                y73Var2.getClass();
                                y73Var.getClass();
                                byte b3 = 23;
                                final tc6 tc6Var2 = tc6Var;
                                ob5 ob5VarMo6714D = bp8.m1245c(ob5Var, new Object[]{tc6Var, se7Var, Float.valueOf(f)}, new jw3(se7Var, y73Var2, f, tc6Var, y73Var)).mo6714D(ob5VarM6765r);
                                mx0 mx0Var = fv7.f10105j;
                                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                                int iHashCode = Long.hashCode(k93Var.f17470T);
                                n16 n16VarM6082l = k93Var.m6082l();
                                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
                                ni1.f23866d.getClass();
                                k93Var.m6071f0();
                                boolean z5 = k93Var.f17469S;
                                w73 w73Var = te4.f33812a0;
                                if (z5) {
                                    k93Var.m6080k(w73Var);
                                } else {
                                    k93Var.m6089o0();
                                }
                                qh1 qh1Var = fv7.f10075F;
                                tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
                                qh1 qh1Var2 = fv7.f10074E;
                                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                qh1 qh1Var3 = fv7.f10076G;
                                tt4.m10372G(qh1Var3, k93Var, numValueOf);
                                tt4.m10369D(k93Var);
                                qh1 qh1Var4 = fv7.f10073D;
                                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                                final qc6 qc6VarM10189f = tc6Var2.m10189f();
                                if (qc6VarM10189f == null) {
                                    k93Var.m6065c0(1229532536);
                                    boolean z6 = i4 == 2048;
                                    Object objM6051Q4 = k93Var.m6051Q();
                                    Object obj6 = objM6051Q4;
                                    if (z6 || objM6051Q4 == obj2) {
                                        Object c0928z = new C0928z(tc6Var2, b3);
                                        k93Var.m6083l0(c0928z);
                                        obj6 = c0928z;
                                    }
                                    m8652c(z, (m83) obj6, e72.m2831y(483794038, new C0618qn(tc6Var2, xc6Var2, lx5Var2, (byte) 11), k93Var), k93Var, ((i2 >> 24) & 14) | 384);
                                    k93Var.m6090p(false);
                                    z4 = true;
                                } else {
                                    k93Var.m6065c0(1230596363);
                                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                                    int i5 = i2;
                                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                                    n16 n16VarM6082l2 = k93Var.m6082l();
                                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7960d);
                                    k93Var.m6071f0();
                                    if (k93Var.f17469S) {
                                        k93Var.m6080k(w73Var);
                                    } else {
                                        k93Var.m6089o0();
                                    }
                                    tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
                                    tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                                    ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                                    tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                                    k93Var.m6065c0(-646852537);
                                    for (Object obj7 : qc6VarM10189f.f28622j) {
                                        boolean zM6074h2 = (i4 == 2048) | k93Var.m6074h(qc6VarM10189f) | k93Var.m6074h(obj7);
                                        Object objM6051Q5 = k93Var.m6051Q();
                                        if (zM6074h2 || objM6051Q5 == obj2) {
                                            objM6051Q5 = new C0618qn(tc6Var2, qc6VarM10189f, obj7, (byte) 12);
                                            k93Var.m6083l0(objM6051Q5);
                                        }
                                        m8652c(z, (m83) objM6051Q5, e72.m2831y(-591356001, new C0928z(obj7, (byte) 24), k93Var), k93Var, ((i5 >> 24) & 14) | 384);
                                    }
                                    k93Var.m6090p(false);
                                    final jc6 jc6Var = qc6VarM10189f.f28616d;
                                    if (jc6Var == null) {
                                        k93Var.m6065c0(1422669536);
                                        k93Var.m6090p(false);
                                        qc6Var = qc6VarM10189f;
                                        z2 = z;
                                    } else {
                                        k93Var.m6065c0(1422669537);
                                        boolean zM6074h3 = (i4 == 2048) | k93Var.m6074h(qc6VarM10189f);
                                        Object objM6051Q6 = k93Var.m6051Q();
                                        Object obj8 = objM6051Q6;
                                        if (zM6074h3 || objM6051Q6 == obj2) {
                                            final byte b4 = 1;
                                            Object obj9 = new m83() { // from class: i53
                                                @Override // p000.m83
                                                /* JADX INFO: renamed from: o */
                                                public final Object mo5o(Object obj10, Object obj11) {
                                                    float fM10191h;
                                                    byte b5 = b4;
                                                    qc6 qc6Var2 = qc6VarM10189f;
                                                    tc6 tc6Var3 = tc6Var2;
                                                    ((Float) obj11).getClass();
                                                    ((ar7) obj10).getClass();
                                                    switch (b5) {
                                                        case 0:
                                                            fM10191h = tc6Var3.m10191h(qc6Var2) + qc6Var2.f28619g;
                                                            break;
                                                        case 1:
                                                            fM10191h = tc6Var3.m10191h(qc6Var2) - qc6Var2.f28619g;
                                                            break;
                                                        default:
                                                            fM10191h = tc6Var3.m10191h(qc6Var2);
                                                            break;
                                                    }
                                                    return Float.valueOf(fM10191h);
                                                }
                                            };
                                            k93Var.m6083l0(obj9);
                                            obj8 = obj9;
                                        }
                                        m83 m83Var = (m83) obj8;
                                        final byte b5 = 1;
                                        qc6Var = qc6VarM10189f;
                                        z2 = z;
                                        m83 m83Var2 = new m83() { // from class: j53
                                            /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
                                            /* JADX WARN: Code duplicated, block: B:55:0x0140  */
                                            @Override // p000.m83
                                            /* JADX INFO: renamed from: o */
                                            public final Object mo5o(Object obj10, Object obj11) {
                                                String strM2880a;
                                                String strM2880a2;
                                                byte b6 = b5;
                                                dc9 dc9Var = dc9.f5870a;
                                                xc6 xc6Var3 = xc6Var;
                                                ox5 ox5Var2 = ox5Var;
                                                tc6 tc6Var3 = tc6Var2;
                                                jc6 jc6Var2 = jc6Var;
                                                qc6 qc6Var2 = qc6Var;
                                                switch (b6) {
                                                    case 0:
                                                        hy5 hy5Var = tc6Var3.f33718j;
                                                        k93 k93Var2 = (k93) obj10;
                                                        int iIntValue = ((Integer) obj11).intValue();
                                                        if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                            k93Var2.m6056W();
                                                        } else {
                                                            List listM13004D = qc6Var2.f28621i;
                                                            if (listM13004D == null) {
                                                                listM13004D = zl5.m13004D(new nc6(jc6Var2.f16011b));
                                                            }
                                                            if (hy5Var.m4727h() == 1) {
                                                                k93Var2.m6065c0(813634128);
                                                                strM2880a = ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var2);
                                                            } else {
                                                                k93Var2.m6065c0(813635981);
                                                                strM2880a = ec4.m2880a((dl8) gk8.f11415p0.getValue(), new Object[0], k93Var2);
                                                            }
                                                            k93Var2.m6090p(false);
                                                            q53.m8654e(listM13004D, strM2880a, k93Var2, 0);
                                                            if (hy5Var.m4727h() == 1 && ((Boolean) tc6Var3.f33721m.getValue()).booleanValue()) {
                                                                jc6 jc6VarM10188e = tc6Var3.m10188e();
                                                                if (!z14.m12812k(ox5Var2, jc6VarM10188e != null ? jc6VarM10188e.f16010a : null)) {
                                                                    k93Var2.m6065c0(-546801210);
                                                                    k93Var2.m6090p(false);
                                                                } else {
                                                                    k93Var2.m6065c0(-546910764);
                                                                    q53.m8655f(xc6Var3, qc6Var2.f28618f, k93Var2, 0);
                                                                    k93Var2.m6090p(false);
                                                                }
                                                            } else {
                                                                k93Var2.m6065c0(-546801210);
                                                                k93Var2.m6090p(false);
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        hy5 hy5Var2 = tc6Var3.f33718j;
                                                        k93 k93Var3 = (k93) obj10;
                                                        int iIntValue2 = ((Integer) obj11).intValue();
                                                        if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                            k93Var3.m6056W();
                                                        } else {
                                                            List listM13004D2 = qc6Var2.f28620h;
                                                            if (listM13004D2 == null) {
                                                                listM13004D2 = zl5.m13004D(new nc6(jc6Var2.f16011b));
                                                            }
                                                            if (hy5Var2.m4727h() == -1) {
                                                                k93Var3.m6065c0(-1616815303);
                                                                strM2880a2 = ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var3);
                                                            } else {
                                                                k93Var3.m6065c0(-1616813446);
                                                                strM2880a2 = ec4.m2880a((dl8) kk8.f18211s0.getValue(), new Object[0], k93Var3);
                                                            }
                                                            k93Var3.m6090p(false);
                                                            q53.m8654e(listM13004D2, strM2880a2, k93Var3, 0);
                                                            if (hy5Var2.m4727h() == -1 && ((Boolean) tc6Var3.f33721m.getValue()).booleanValue()) {
                                                                jc6 jc6VarM10188e2 = tc6Var3.m10188e();
                                                                if (!z14.m12812k(ox5Var2, jc6VarM10188e2 != null ? jc6VarM10188e2.f16010a : null)) {
                                                                    k93Var3.m6065c0(1418682717);
                                                                    k93Var3.m6090p(false);
                                                                } else {
                                                                    k93Var3.m6065c0(1418573163);
                                                                    q53.m8655f(xc6Var3, qc6Var2.f28618f, k93Var3, 0);
                                                                    k93Var3.m6090p(false);
                                                                }
                                                            } else {
                                                                k93Var3.m6065c0(1418682717);
                                                                k93Var3.m6090p(false);
                                                            }
                                                        }
                                                        break;
                                                }
                                                return dc9Var;
                                            }
                                        };
                                        tc6Var2 = tc6Var2;
                                        m8652c(z2, m83Var, e72.m2831y(96641477, m83Var2, k93Var), k93Var, ((i5 >> 24) & 14) | 384);
                                        k93Var.m6090p(false);
                                    }
                                    boolean zM6074h4 = (i4 == 2048) | k93Var.m6074h(qc6Var);
                                    Object objM6051Q7 = k93Var.m6051Q();
                                    Object obj10 = objM6051Q7;
                                    if (zM6074h4 || objM6051Q7 == obj2) {
                                        final byte b6 = 2;
                                        Object obj11 = new m83() { // from class: i53
                                            @Override // p000.m83
                                            /* JADX INFO: renamed from: o */
                                            public final Object mo5o(Object obj12, Object obj13) {
                                                float fM10191h;
                                                byte b7 = b6;
                                                qc6 qc6Var2 = qc6Var;
                                                tc6 tc6Var3 = tc6Var2;
                                                ((Float) obj13).getClass();
                                                ((ar7) obj12).getClass();
                                                switch (b7) {
                                                    case 0:
                                                        fM10191h = tc6Var3.m10191h(qc6Var2) + qc6Var2.f28619g;
                                                        break;
                                                    case 1:
                                                        fM10191h = tc6Var3.m10191h(qc6Var2) - qc6Var2.f28619g;
                                                        break;
                                                    default:
                                                        fM10191h = tc6Var3.m10191h(qc6Var2);
                                                        break;
                                                }
                                                return Float.valueOf(fM10191h);
                                            }
                                        };
                                        k93Var.m6083l0(obj11);
                                        obj10 = obj11;
                                    }
                                    int i6 = ((i5 >> 24) & 14) | 384;
                                    m8652c(z2, (m83) obj10, e72.m2831y(-2118980539, new ek2((Object) qc6Var, (Object) tc6Var2, (Object) ox5Var, (Object) se7Var, (Object) xc6Var, (byte) 2), k93Var), k93Var, i6);
                                    final jc6 jc6Var2 = qc6Var.f28617e;
                                    if (jc6Var2 == null) {
                                        k93Var.m6065c0(1423866322);
                                        z3 = false;
                                        k93Var.m6090p(false);
                                    } else {
                                        k93Var.m6065c0(1423866323);
                                        boolean zM6074h5 = (i4 == 2048) | k93Var.m6074h(qc6Var);
                                        Object objM6051Q8 = k93Var.m6051Q();
                                        if (zM6074h5 || objM6051Q8 == obj2) {
                                            z3 = false;
                                            final boolean z7 = false ? 1 : 0;
                                            Object obj12 = new m83() { // from class: i53
                                                @Override // p000.m83
                                                /* JADX INFO: renamed from: o */
                                                public final Object mo5o(Object obj13, Object obj14) {
                                                    float fM10191h;
                                                    byte b7 = z7;
                                                    qc6 qc6Var2 = qc6Var;
                                                    tc6 tc6Var3 = tc6Var2;
                                                    ((Float) obj14).getClass();
                                                    ((ar7) obj13).getClass();
                                                    switch (b7) {
                                                        case 0:
                                                            fM10191h = tc6Var3.m10191h(qc6Var2) + qc6Var2.f28619g;
                                                            break;
                                                        case 1:
                                                            fM10191h = tc6Var3.m10191h(qc6Var2) - qc6Var2.f28619g;
                                                            break;
                                                        default:
                                                            fM10191h = tc6Var3.m10191h(qc6Var2);
                                                            break;
                                                    }
                                                    return Float.valueOf(fM10191h);
                                                }
                                            };
                                            k93Var.m6083l0(obj12);
                                            obj = obj12;
                                        } else {
                                            z3 = false;
                                            obj = objM6051Q8;
                                        }
                                        m83 m83Var3 = (m83) obj;
                                        final byte b7 = 0;
                                        final tc6 tc6Var3 = tc6Var2;
                                        m8652c(z2, m83Var3, e72.m2831y(139393980, new m83() { // from class: j53
                                            /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
                                            /* JADX WARN: Code duplicated, block: B:55:0x0140  */
                                            @Override // p000.m83
                                            /* JADX INFO: renamed from: o */
                                            public final Object mo5o(Object obj13, Object obj14) {
                                                String strM2880a;
                                                String strM2880a2;
                                                byte b8 = b7;
                                                dc9 dc9Var = dc9.f5870a;
                                                xc6 xc6Var3 = xc6Var;
                                                ox5 ox5Var2 = ox5Var;
                                                tc6 tc6Var4 = tc6Var3;
                                                jc6 jc6Var3 = jc6Var2;
                                                qc6 qc6Var2 = qc6Var;
                                                switch (b8) {
                                                    case 0:
                                                        hy5 hy5Var = tc6Var4.f33718j;
                                                        k93 k93Var2 = (k93) obj13;
                                                        int iIntValue = ((Integer) obj14).intValue();
                                                        if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                            k93Var2.m6056W();
                                                        } else {
                                                            List listM13004D = qc6Var2.f28621i;
                                                            if (listM13004D == null) {
                                                                listM13004D = zl5.m13004D(new nc6(jc6Var3.f16011b));
                                                            }
                                                            if (hy5Var.m4727h() == 1) {
                                                                k93Var2.m6065c0(813634128);
                                                                strM2880a = ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var2);
                                                            } else {
                                                                k93Var2.m6065c0(813635981);
                                                                strM2880a = ec4.m2880a((dl8) gk8.f11415p0.getValue(), new Object[0], k93Var2);
                                                            }
                                                            k93Var2.m6090p(false);
                                                            q53.m8654e(listM13004D, strM2880a, k93Var2, 0);
                                                            if (hy5Var.m4727h() == 1 && ((Boolean) tc6Var4.f33721m.getValue()).booleanValue()) {
                                                                jc6 jc6VarM10188e = tc6Var4.m10188e();
                                                                if (!z14.m12812k(ox5Var2, jc6VarM10188e != null ? jc6VarM10188e.f16010a : null)) {
                                                                    k93Var2.m6065c0(-546801210);
                                                                    k93Var2.m6090p(false);
                                                                } else {
                                                                    k93Var2.m6065c0(-546910764);
                                                                    q53.m8655f(xc6Var3, qc6Var2.f28618f, k93Var2, 0);
                                                                    k93Var2.m6090p(false);
                                                                }
                                                            } else {
                                                                k93Var2.m6065c0(-546801210);
                                                                k93Var2.m6090p(false);
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        hy5 hy5Var2 = tc6Var4.f33718j;
                                                        k93 k93Var3 = (k93) obj13;
                                                        int iIntValue2 = ((Integer) obj14).intValue();
                                                        if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                            k93Var3.m6056W();
                                                        } else {
                                                            List listM13004D2 = qc6Var2.f28620h;
                                                            if (listM13004D2 == null) {
                                                                listM13004D2 = zl5.m13004D(new nc6(jc6Var3.f16011b));
                                                            }
                                                            if (hy5Var2.m4727h() == -1) {
                                                                k93Var3.m6065c0(-1616815303);
                                                                strM2880a2 = ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var3);
                                                            } else {
                                                                k93Var3.m6065c0(-1616813446);
                                                                strM2880a2 = ec4.m2880a((dl8) kk8.f18211s0.getValue(), new Object[0], k93Var3);
                                                            }
                                                            k93Var3.m6090p(false);
                                                            q53.m8654e(listM13004D2, strM2880a2, k93Var3, 0);
                                                            if (hy5Var2.m4727h() == -1 && ((Boolean) tc6Var4.f33721m.getValue()).booleanValue()) {
                                                                jc6 jc6VarM10188e2 = tc6Var4.m10188e();
                                                                if (!z14.m12812k(ox5Var2, jc6VarM10188e2 != null ? jc6VarM10188e2.f16010a : null)) {
                                                                    k93Var3.m6065c0(1418682717);
                                                                    k93Var3.m6090p(false);
                                                                } else {
                                                                    k93Var3.m6065c0(1418573163);
                                                                    q53.m8655f(xc6Var3, qc6Var2.f28618f, k93Var3, 0);
                                                                    k93Var3.m6090p(false);
                                                                }
                                                            } else {
                                                                k93Var3.m6065c0(1418682717);
                                                                k93Var3.m6090p(false);
                                                            }
                                                        }
                                                        break;
                                                }
                                                return dc9Var;
                                            }
                                        }, k93Var), k93Var, i6);
                                        k93Var.m6090p(z3);
                                    }
                                    z4 = true;
                                    k93Var.m6090p(true);
                                    k93Var.m6090p(z3);
                                }
                                k93Var.m6090p(z4);
                            } else {
                                k93Var.m6056W();
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new m83(xc6Var, lx5Var, tc6Var, kc6Var, ox5Var, se7Var, f, z, y73Var, i) { // from class: k53

                                    /* JADX INFO: renamed from: j */
                                    public final /* synthetic */ xc6 f17320j;

                                    /* JADX INFO: renamed from: k */
                                    public final /* synthetic */ lx5 f17321k;

                                    /* JADX INFO: renamed from: l */
                                    public final /* synthetic */ tc6 f17322l;

                                    /* JADX INFO: renamed from: m */
                                    public final /* synthetic */ kc6 f17323m;

                                    /* JADX INFO: renamed from: n */
                                    public final /* synthetic */ ox5 f17324n;

                                    /* JADX INFO: renamed from: o */
                                    public final /* synthetic */ se7 f17325o;

                                    /* JADX INFO: renamed from: p */
                                    public final /* synthetic */ float f17326p;

                                    /* JADX INFO: renamed from: q */
                                    public final /* synthetic */ boolean f17327q;

                                    /* JADX INFO: renamed from: r */
                                    public final /* synthetic */ y73 f17328r;

                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj13, Object obj14) {
                                        ((Integer) obj14).getClass();
                                        int iM4828F = i15.m4828F(33281);
                                        q53.m8653d(this.f17319i, this.f17320j, this.f17321k, this.f17322l, this.f17323m, this.f17324n, this.f17325o, this.f17326p, this.f17327q, this.f17328r, (k93) obj13, iM4828F);
                                        return dc9.f5870a;
                                    }
                                };
                            }
                        }

                        /* JADX INFO: renamed from: e */
                        public static final void m8654e(List list, String str, k93 k93Var, int i) {
                            k93 k93Var2 = k93Var;
                            k93Var2.m6067d0(1020519806);
                            int i2 = (k93Var2.m6070f(list) ? 4 : 2) | i;
                            if ((i & 48) == 0) {
                                i2 |= k93Var2.m6070f(str) ? 32 : 16;
                            }
                            int i3 = 0;
                            if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
                                for (Object obj : list) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        zl5.m13018R();
                                        throw null;
                                    }
                                    nc6 nc6Var = (nc6) obj;
                                    lx5 lx5Var = nc6Var.f23654a;
                                    String str2 = i3 == list.size() - 1 ? str : null;
                                    ob5 ob5VarM7960d = ob8.m7960d(lb5.f19503i, 1.0f);
                                    boolean zM6074h = k93Var2.m6074h(nc6Var);
                                    Object objM6051Q = k93Var2.m6051Q();
                                    if (zM6074h || objM6051Q == ti1.f33974a) {
                                        objM6051Q = new s11(nc6Var, (byte) 21);
                                        k93Var2.m6083l0(objM6051Q);
                                    }
                                    vv6.m11118d(lx5Var, str2, z14.m12788B(ob5VarM7960d, (y73) objM6051Q), null, tm1.f34371a, 0.0f, null, k93Var2, 24584, 104);
                                    k93Var2 = k93Var;
                                    i3 = i4;
                                }
                            } else {
                                k93Var.m6056W();
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new ce1(list, str, i, (byte) 3);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:29:0x009d  */
                        /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
                        /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
                        /* JADX INFO: renamed from: f */
                        public static final void m8655f(xc6 xc6Var, List list, k93 k93Var, int i) {
                            boolean z;
                            boolean zM6074h;
                            Object objM6051Q;
                            boolean z2;
                            k93Var.m6067d0(1981886832);
                            byte b = 2;
                            int i2 = (k93Var.m6070f(xc6Var) ? 4 : 2) | i | (k93Var.m6070f(list) ? 32 : 16);
                            boolean z3 = false;
                            if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                                for (vc6 vc6Var : xc6Var.m12090c()) {
                                    if (list.isEmpty()) {
                                        k93Var.m6065c0(-1575308331);
                                        k93Var.m6061a0(-1297741963, Long.valueOf(vc6Var.f36854a));
                                        lx5 lx5Var = ((n07) vc6Var.f36856c).f23090b;
                                        ob5 ob5VarM7960d = ob8.m7960d(lb5.f19503i, 1.0f);
                                        if ((i2 & 14) == 4) {
                                            z = true;
                                        } else {
                                            z = z3;
                                        }
                                        zM6074h = z | k93Var.m6074h(vc6Var);
                                        objM6051Q = k93Var.m6051Q();
                                        if (zM6074h) {
                                            objM6051Q = new h53(xc6Var, vc6Var, b);
                                            k93Var.m6083l0(objM6051Q);
                                        } else {
                                            objM6051Q = new h53(xc6Var, vc6Var, b);
                                            k93Var.m6083l0(objM6051Q);
                                        }
                                        z2 = z3;
                                        vv6.m11118d(lx5Var, null, z14.m12788B(ob5VarM7960d, (y73) objM6051Q), null, tm1.f34371a, 0.0f, null, k93Var, 24632, 104);
                                        k93Var.m6090p(z2);
                                        k93Var.m6090p(z2);
                                    } else {
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                k93Var.m6065c0(-1575308331);
                                                k93Var.m6061a0(-1297741963, Long.valueOf(vc6Var.f36854a));
                                                lx5 lx5Var2 = ((n07) vc6Var.f36856c).f23090b;
                                                ob5 ob5VarM7960d2 = ob8.m7960d(lb5.f19503i, 1.0f);
                                                if ((i2 & 14) == 4) {
                                                    z = true;
                                                } else {
                                                    z = z3;
                                                }
                                                zM6074h = z | k93Var.m6074h(vc6Var);
                                                objM6051Q = k93Var.m6051Q();
                                                if (zM6074h || objM6051Q == ti1.f33974a) {
                                                    objM6051Q = new h53(xc6Var, vc6Var, b);
                                                    k93Var.m6083l0(objM6051Q);
                                                }
                                                z2 = z3;
                                                vv6.m11118d(lx5Var2, null, z14.m12788B(ob5VarM7960d2, (y73) objM6051Q), null, tm1.f34371a, 0.0f, null, k93Var, 24632, 104);
                                                k93Var.m6090p(z2);
                                                k93Var.m6090p(z2);
                                            } else if (((lx5) it.next()) == ((n07) vc6Var.f36856c).f23090b) {
                                                k93Var.m6065c0(-1575088262);
                                                k93Var.m6090p(z3);
                                                z2 = z3;
                                            }
                                        }
                                    }
                                    z3 = z2;
                                    b = 2;
                                }
                            } else {
                                k93Var.m6056W();
                            }
                            hj7 hj7VarM6095u = k93Var.m6095u();
                            if (hj7VarM6095u != null) {
                                hj7VarM6095u.f12920d = new C0090cd((Object) xc6Var, list, i, (byte) 22);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:17:0x00b0  */
                        /* JADX INFO: renamed from: g */
                        public static final C0765ul m8656g(lx5 lx5Var, long j, e42 e42Var, ce4 ce4Var) throws Throwable {
                            long jFloatToRawIntBits;
                            long j2;
                            int i = (int) (j >> 32);
                            int iM5435C = j15.m5435C(Float.intBitsToFloat(i));
                            if (iM5435C < 1) {
                                iM5435C = 1;
                            }
                            int iMin = Math.min(192, iM5435C);
                            float f = iMin;
                            int iM5435C2 = j15.m5435C((Float.intBitsToFloat((int) (j & 4294967295L)) * f) / Float.intBitsToFloat(i));
                            int i2 = iM5435C2 >= 1 ? iM5435C2 : 1;
                            C0765ul c0765ulM13025d = zl5.m13025d(iMin, i2, 0, 28);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(i2)) & 4294967295L);
                            long jMo713i = lx5Var.mo713i();
                            int i3 = (int) (jMo713i >> 32);
                            if (Math.abs(Float.intBitsToFloat(i3)) <= Float.MAX_VALUE) {
                                int i4 = (int) (jMo713i & 4294967295L);
                                if (Math.abs(Float.intBitsToFloat(i4)) > Float.MAX_VALUE || Float.intBitsToFloat(i3) <= 0.0f || Float.intBitsToFloat(i4) <= 0.0f) {
                                    jFloatToRawIntBits = jFloatToRawIntBits2;
                                } else {
                                    float fMax = Math.max(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)) / Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) / Float.intBitsToFloat(i4));
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) * fMax)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4) * fMax)) & 4294967295L);
                                }
                            } else {
                                jFloatToRawIntBits = jFloatToRawIntBits2;
                            }
                            a71 a71Var = new a71();
                            C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
                            z61 z61Var = a71Var.f300i;
                            e42 e42Var2 = z61Var.f42957a;
                            ce4 ce4Var2 = z61Var.f42958b;
                            x61 x61Var = z61Var.f42959c;
                            long j3 = z61Var.f42960d;
                            z61Var.f42957a = e42Var;
                            z61Var.f42958b = ce4Var;
                            z61Var.f42959c = c0725tiM10713a;
                            z61Var.f42960d = jFloatToRawIntBits2;
                            c0725tiM10713a.mo9341i();
                            oa1 oa1Var = a71Var.f301j;
                            long jM7889E = oa1Var.m7889E();
                            oa1Var.m7923v().mo9341i();
                            try {
                                ((ct7) oa1Var.f25076j).m2131x((Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)) - Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) / 2.0f, (Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) - Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))) / 2.0f);
                                j2 = jM7889E;
                                try {
                                    lx5.m7000h(lx5Var, a71Var, jFloatToRawIntBits, null, 6);
                                    oa1Var.m7923v().mo9349q();
                                    oa1Var.m7907Y(j2);
                                    c0725tiM10713a.mo9349q();
                                    z61Var.f42957a = e42Var2;
                                    z61Var.f42958b = ce4Var2;
                                    z61Var.f42959c = x61Var;
                                    z61Var.f42960d = j3;
                                    return c0765ulM13025d;
                                } catch (Throwable th) {
                                    th = th;
                                    ov6.m8194v(oa1Var, j2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j2 = jM7889E;
                            }
                        }

                        /* JADX INFO: renamed from: h */
                        public static final ox5 m8657h(qc6 qc6Var, kc6 kc6Var, ox5 ox5Var, int i) {
                            Object obj;
                            jc6 jc6Var;
                            jc6 jc6Var2;
                            Object next;
                            Object obj2 = null;
                            if (z14.m12812k(qc6Var != null ? qc6Var.f28613a : null, ox5Var)) {
                                int i2 = qc6Var.f28614b;
                                List list = qc6Var.f28615c;
                                if (i2 == i) {
                                    return new ox5(new jc6(ox5Var, ((nc6) xb1.m12067r0(list)).f23654a, i, true), list);
                                }
                            }
                            if (qc6Var != null) {
                                Iterator it = qc6Var.f28622j.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    hc6 hc6Var = (hc6) next;
                                    if (z14.m12812k(hc6Var.f12534a, ox5Var) && hc6Var.f12535b == i) {
                                        break;
                                    }
                                }
                                hc6 hc6Var2 = (hc6) next;
                                if (hc6Var2 != null) {
                                    List list2 = hc6Var2.f12536c;
                                    return new ox5(new jc6(ox5Var, ((nc6) xb1.m12067r0(list2)).f23654a, i, true), list2);
                                }
                            }
                            jc6 jc6Var3 = kc6Var.f17607a;
                            ox5 ox5Var2 = jc6Var3 != null ? new ox5(jc6Var3, null) : null;
                            jc6 jc6Var4 = kc6Var.f17608b;
                            ArrayList arrayListM9055G = r00.m9055G(new ox5[]{ox5Var2, jc6Var4 != null ? new ox5(jc6Var4, null) : null, (qc6Var == null || (jc6Var2 = qc6Var.f28616d) == null) ? null : new ox5(jc6Var2, qc6Var.f28620h), (qc6Var == null || (jc6Var = qc6Var.f28617e) == null) ? null : new ox5(jc6Var, qc6Var.f28621i)});
                            ArrayList arrayList = new ArrayList();
                            int size = arrayListM9055G.size();
                            int i3 = 0;
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj3 = arrayListM9055G.get(i4);
                                i4++;
                                ox5 ox5Var3 = (ox5) obj3;
                                if (z14.m12812k(((jc6) ox5Var3.f26456i).f16010a, ox5Var) && ((jc6) ox5Var3.f26456i).f16012c == i) {
                                    arrayList.add(obj3);
                                }
                            }
                            int size2 = arrayList.size();
                            int i5 = 0;
                            do {
                                if (i5 >= size2) {
                                    obj = null;
                                    break;
                                }
                                obj = arrayList.get(i5);
                                i5++;
                            } while (((ox5) obj).f26457j == null);
                            ox5 ox5Var4 = (ox5) obj;
                            if (ox5Var4 != null) {
                                return ox5Var4;
                            }
                            int size3 = arrayList.size();
                            while (i3 < size3) {
                                Object obj4 = arrayList.get(i3);
                                i3++;
                                if (((jc6) ((ox5) obj4).f26456i).f16013d) {
                                    obj2 = obj4;
                                    break;
                                }
                            }
                            ox5 ox5Var5 = (ox5) obj2;
                            return ox5Var5 == null ? (ox5) xb1.m12060k0(arrayList) : ox5Var5;
                        }

                        /* JADX INFO: renamed from: i */
                        public static final ox5 m8658i(lx5 lx5Var, qc6 qc6Var, kc6 kc6Var, ix3 ix3Var) {
                            if (ix3Var == null) {
                                return null;
                            }
                            int i = ix3Var.f15337a;
                            j39 j39Var = (j39) ix3Var.f15338b;
                            ox5 ox5Var = new ox5(j39Var.f15652b, j39Var.f15651a);
                            ox5 ox5VarM8657h = m8657h(qc6Var, kc6Var, ox5Var, i);
                            return ox5VarM8657h == null ? new ox5(new jc6(ox5Var, lx5Var, i, false), null) : ox5VarM8657h;
                        }
                    }
