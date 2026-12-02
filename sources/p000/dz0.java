package p000;

import android.os.Build;
import android.os.Trace;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.io.EOFException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dz0 implements rz1, yi1 {

    /* JADX INFO: renamed from: p */
    public static pr3 f6930p;

    /* JADX INFO: renamed from: q */
    public static pr3 f6931q;

    /* JADX INFO: renamed from: a */
    public static final nn1[] f6915a = new nn1[0];

    /* JADX INFO: renamed from: b */
    public static final bh1 f6916b = new bh1(210148896, false, new hm0((byte) 13));

    /* JADX INFO: renamed from: c */
    public static final bh1 f6917c = new bh1(1879092929, false, new kh1((byte) 1));

    /* JADX INFO: renamed from: d */
    public static final bh1 f6918d = new bh1(353843759, false, new kh1((byte) 2));

    /* JADX INFO: renamed from: e */
    public static final bh1 f6919e = new bh1(1064108624, false, new mh1((byte) 14));

    /* JADX INFO: renamed from: f */
    public static final bh1 f6920f = new bh1(1641972144, false, new ch1((byte) 6));

    /* JADX INFO: renamed from: g */
    public static final bh1 f6921g = new bh1(-1788455386, false, new qh1((byte) 1));

    /* JADX INFO: renamed from: h */
    public static final bh1 f6922h = new bh1(1164553210, false, new qh1((byte) 2));

    /* JADX INFO: renamed from: i */
    public static final fs3 f6923i = new fs3(false);

    /* JADX INFO: renamed from: j */
    public static final jl9 f6924j = new jl9("STATE_REG", (byte) 23);

    /* JADX INFO: renamed from: k */
    public static final jl9 f6925k = new jl9("STATE_COMPLETED", (byte) 23);

    /* JADX INFO: renamed from: l */
    public static final jl9 f6926l = new jl9("STATE_CANCELLED", (byte) 23);

    /* JADX INFO: renamed from: m */
    public static final jl9 f6927m = new jl9("NO_RESULT", (byte) 23);

    /* JADX INFO: renamed from: n */
    public static final jl9 f6928n = new jl9("PARAM_CLAUSE_0", (byte) 23);

    /* JADX INFO: renamed from: o */
    public static final C0470mn f6929o = new C0470mn(1022);

    /* JADX INFO: renamed from: F */
    public static final void m2626F(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        ob5Var.getClass();
        k93Var.m6067d0(-929010296);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new iy5(0L);
                k93Var.m6083l0(objM6051Q);
            }
            iy5 iy5Var = (iy5) objM6051Q;
            if (z) {
                k93Var.m6065c0(623680027);
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new ye1(iy5Var, null, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                }
                ni0.m7556k((m83) objM6051Q2, k93Var, dc9.f5870a);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(624017338);
                k93Var.m6090p(false);
            }
            ob5 ob5VarM12789C = z14.m12789C(ob5Var, 0.0f, 0.0f, 0.0f, 0.0f, null, 1048575);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = new s11(iy5Var, (byte) 3);
                k93Var.m6083l0(objM6051Q3);
            }
            xo4.m12268c(k93Var, ld0.m6765r(ob5VarM12789C, (y73) objM6051Q3));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0504nk(ob5Var, z, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:189:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:203:0x0414  */
    /* JADX WARN: Code duplicated, block: B:204:0x041d  */
    /* JADX WARN: Code duplicated, block: B:206:0x0425  */
    /* JADX WARN: Code duplicated, block: B:212:0x0443  */
    /* JADX WARN: Code duplicated, block: B:215:0x045b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0466  */
    /* JADX WARN: Code duplicated, block: B:221:0x0479  */
    /* JADX WARN: Code duplicated, block: B:223:0x047d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0489  */
    /* JADX WARN: Code duplicated, block: B:229:0x0498  */
    /* JADX WARN: Code duplicated, block: B:232:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:235:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:238:0x0533  */
    /* JADX WARN: Code duplicated, block: B:239:0x0535  */
    /* JADX WARN: Code duplicated, block: B:242:0x053f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0541  */
    /* JADX WARN: Code duplicated, block: B:246:0x054f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0552  */
    /* JADX WARN: Code duplicated, block: B:250:0x0560  */
    /* JADX WARN: Code duplicated, block: B:252:0x0568  */
    /* JADX WARN: Code duplicated, block: B:253:0x056d  */
    /* JADX WARN: Code duplicated, block: B:256:0x0579 A[PHI: r14 r25 r30
  0x0579: PHI (r14v25 zr3) = (r14v18 zr3), (r14v26 zr3) binds: [B:255:0x0577, B:252:0x0568] A[DONT_GENERATE, DONT_INLINE]
  0x0579: PHI (r25v10 iw8) = (r25v4 iw8), (r25v12 iw8) binds: [B:255:0x0577, B:252:0x0568] A[DONT_GENERATE, DONT_INLINE]
  0x0579: PHI (r30v8 qz2) = (r30v2 qz2), (r30v9 qz2) binds: [B:255:0x0577, B:252:0x0568] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:257:0x057b  */
    /* JADX WARN: Code duplicated, block: B:260:0x0597 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:262:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:265:0x0603  */
    /* JADX WARN: Code duplicated, block: B:268:0x060c  */
    /* JADX WARN: Code duplicated, block: B:270:0x0612 A[PHI: r32
  0x0612: PHI (r32v7 sj4) = (r32v2 sj4), (r32v9 sj4) binds: [B:269:0x0610, B:267:0x0609] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:271:0x0614  */
    /* JADX WARN: Code duplicated, block: B:274:0x061d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x062c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0676  */
    /* JADX WARN: Code duplicated, block: B:282:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:283:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:286:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:287:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:290:0x06cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:295:0x0708  */
    /* JADX WARN: Code duplicated, block: B:302:0x0734  */
    /* JADX WARN: Code duplicated, block: B:304:0x0737  */
    /* JADX WARN: Code duplicated, block: B:305:0x0751  */
    /* JADX WARN: Code duplicated, block: B:308:0x075f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:309:0x0761  */
    /* JADX WARN: Code duplicated, block: B:312:0x077b  */
    /* JADX WARN: Code duplicated, block: B:313:0x077d  */
    /* JADX WARN: Code duplicated, block: B:316:0x0783  */
    /* JADX WARN: Code duplicated, block: B:318:0x0789  */
    /* JADX WARN: Code duplicated, block: B:324:0x0797 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:326:0x079b  */
    /* JADX WARN: Code duplicated, block: B:329:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:330:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:333:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:335:0x07db  */
    /* JADX WARN: Code duplicated, block: B:339:0x07f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:340:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:343:0x082b  */
    /* JADX WARN: Code duplicated, block: B:346:0x083f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:347:0x0841  */
    /* JADX WARN: Code duplicated, block: B:350:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:357:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:359:0x08dc  */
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
    /* JADX INFO: renamed from: G */
    public static final void m2627G(final bw8 bw8Var, final y73 y73Var, final ob5 ob5Var, final lx8 lx8Var, final px7 px7Var, final y73 y73Var2, final ee5 ee5Var, final te8 te8Var, final boolean z, final int i, final int i2, final zr3 zr3Var, final s74 s74Var, final boolean z2, final bh1 bh1Var, k93 k93Var, final int i3, final int i4) {
        int i5;
        int i6;
        k93 k93Var2;
        dx8 dx8Var;
        C0699st c0699st;
        C0769up c0769up;
        Object sj4Var;
        e42 e42Var;
        j03 j03Var;
        C0699st c0699st2;
        lx8 lx8Var2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long j2;
        bw8 bw8Var2;
        bw8 bw8VarM1360a;
        bw8 bw8Var3;
        Object objM6051Q;
        C0769up c0769up2;
        final yb9 yb9Var;
        long jCurrentTimeMillis;
        Object objM6051Q2;
        final zo1 zo1Var;
        Object objM6051Q3;
        final d01 d01Var;
        Object objM6051Q4;
        final yu8 yu8Var;
        int i7;
        boolean z6;
        boolean z7;
        boolean z8;
        int i8;
        zr3 zr3Var2;
        iw8 iw8Var;
        qz2 qz2Var;
        boolean z9;
        boolean zM6074h;
        Object objM6051Q5;
        final zr3 zr3Var3;
        final iw8 iw8Var2;
        k93 k93Var3;
        final sj4 sj4Var2;
        boolean z10;
        bw8 bw8Var4;
        lb5 lb5Var;
        ef5 ef5VarM4851u;
        sj4 sj4Var3;
        boolean z11;
        boolean z12;
        Object objM6051Q6;
        ee5 ee5Var2;
        ob5 ob5VarM11976w;
        sj4 sj4Var4;
        ob5 ob5VarM1243a;
        h43 h43Var;
        sj4 sj4Var5;
        ob5 ob5VarM4255x;
        boolean z13;
        boolean z14;
        boolean zM6074h2;
        Object objM6051Q7;
        ob5 ob5Var2;
        dm9 dm9Var;
        io1 io1Var;
        final yu8 yu8Var2;
        final sj4 sj4Var6;
        final wq5 wq5Var;
        boolean z15;
        io1 io1Var2;
        ob5 ob5VarM11976w2;
        boolean zM6074h3;
        Object objM6051Q8;
        boolean z16;
        boolean z17;
        Object objM6051Q9;
        zr3 zr3Var4;
        final boolean z18;
        int i9;
        boolean z19;
        boolean zM6072g;
        Object objM6051Q10;
        Object te8Var2;
        long j3;
        long jM5799f;
        boolean zM6074h4;
        Object objM6051Q11;
        final boolean z20;
        Long l;
        long j4 = bw8Var.f3362b;
        dx8 dx8Var2 = bw8Var.f3363c;
        C0699st c0699st3 = bw8Var.f3361a;
        k93Var.m6067d0(31062401);
        if ((i3 & 6) == 0) {
            i5 = i3 | (k93Var.m6070f(bw8Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= k93Var.m6070f(lx8Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= k93Var.m6070f(px7Var) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= k93Var.m6074h(y73Var2) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= k93Var.m6070f(ee5Var) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= k93Var.m6070f(te8Var) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= k93Var.m6072g(z) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= k93Var.m6066d(i) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (k93Var.m6066d(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= k93Var.m6070f(zr3Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= k93Var.m6070f(s74Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= k93Var.m6072g(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= k93Var.m6072g(false) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= k93Var.m6074h(bh1Var) ? 131072 : 65536;
        }
        int i10 = i6 | 1572864;
        if (k93Var.m6053T(i5 & 1, ((i5 & 306783379) == 306783378 && (599187 & i10) == 599186) ? false : true)) {
            k93Var.m6058Y();
            if ((i3 & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            Object objM6051Q12 = k93Var.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (objM6051Q12 == c0769up3) {
                objM6051Q12 = new qz2();
                k93Var.m6083l0(objM6051Q12);
            }
            qz2 qz2Var2 = (qz2) objM6051Q12;
            Object objM6051Q13 = k93Var.m6051Q();
            if (objM6051Q13 == c0769up3) {
                oj4 oj4Var = pj4.f27372a;
                objM6051Q13 = new C0174em();
                k93Var.m6083l0(objM6051Q13);
            }
            C0174em c0174em = (C0174em) objM6051Q13;
            Object objM6051Q14 = k93Var.m6051Q();
            if (objM6051Q14 == c0769up3) {
                objM6051Q14 = new iw8(c0174em);
                k93Var.m6083l0(objM6051Q14);
            }
            iw8 iw8Var3 = (iw8) objM6051Q14;
            e42 e42Var2 = (e42) k93Var.m6078j(oj1.f25525h);
            j03 j03Var2 = (j03) k93Var.m6078j(oj1.f25528k);
            long j5 = ((fx8) k93Var.m6078j(gx8.f11915a)).f10203b;
            kz2 kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            dm9 dm9Var2 = (dm9) k93Var.m6078j(oj1.f25538u);
            qe8 qe8Var = (qe8) k93Var.m6078j(oj1.f25534q);
            bv5 bv5Var = bv5.f3294i;
            bv5 bv5Var2 = (i == 1 && !z && zr3Var.f43806a) ? bv5.f3295j : bv5Var;
            k93Var.m6065c0(-213744626);
            Object[] objArr = {bv5Var2};
            d65 d65Var = ru8.f31162g;
            boolean zM6066d = k93Var.m6066d(bv5Var2.ordinal());
            Object objM6051Q15 = k93Var.m6051Q();
            if (zM6066d || objM6051Q15 == c0769up3) {
                objM6051Q15 = new C0083c6(bv5Var2, (byte) 23);
                k93Var.m6083l0(objM6051Q15);
            }
            ru8 ru8Var = (ru8) cp4.m2008O(objArr, d65Var, (w73) objM6051Q15, k93Var, 0);
            k93Var.m6090p(false);
            if (((bv5) ru8Var.f31168f.getValue()) != bv5Var2) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(bv5Var2 == bv5Var ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int i11 = i5 & 14;
            boolean z21 = (i11 == 4) | ((i5 & 57344) == 16384);
            Object objM6051Q16 = k93Var.m6051Q();
            if (z21 || objM6051Q16 == c0769up3) {
                m79 m79VarM6235o = kf2.m6235o(px7Var, c0699st3);
                wq5 wq5Var2 = m79VarM6235o.f20993b;
                if (dx8Var2 != null) {
                    long j6 = dx8Var2.f6870a;
                    int i12 = dx8.f6869c;
                    int iMo10783l = wq5Var2.mo10783l((int) (j6 >> 32));
                    int iMo10783l2 = wq5Var2.mo10783l((int) (j6 & 4294967295L));
                    int iMin = Math.min(iMo10783l, iMo10783l2);
                    int iMax = Math.max(iMo10783l, iMo10783l2);
                    C0624qt c0624qt = new C0624qt(m79VarM6235o.f20992a);
                    dx8Var = dx8Var2;
                    c0624qt.f29310k.add(new C0587pt(new ff8(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, ms8.f22728c, null, 61439), iMin, iMax, 8));
                    objM6051Q16 = new m79(c0624qt.m8933e(), wq5Var2);
                } else {
                    dx8Var = dx8Var2;
                    objM6051Q16 = m79VarM6235o;
                }
                k93Var.m6083l0(objM6051Q16);
            } else {
                ru8Var = ru8Var;
                dx8Var = dx8Var2;
                c0699st3 = c0699st3;
            }
            m79 m79Var = (m79) objM6051Q16;
            C0699st c0699st4 = m79Var.f20992a;
            final wq5 wq5Var3 = m79Var.f20993b;
            hj7 hj7VarM6035A = k93Var.m6035A();
            if (hj7VarM6035A == null) {
                fr2.m3619r("no recompose scope found");
                return;
            }
            hj7VarM6035A.f12918b |= 1;
            boolean zM6070f = k93Var.m6070f(qe8Var);
            Object objM6051Q17 = k93Var.m6051Q();
            if (zM6070f || objM6051Q17 == c0769up3) {
                c0699st = c0699st3;
                c0769up = c0769up3;
                e42Var = e42Var2;
                j03Var = j03Var2;
                c0699st2 = c0699st4;
                lx8Var2 = lx8Var;
                z3 = z;
                sj4Var = new sj4(new os8(c0699st2, lx8Var2, z3, e42Var, j03Var), hj7VarM6035A, qe8Var);
                k93Var.m6083l0(sj4Var);
            } else {
                c0699st = c0699st3;
                z3 = z;
                c0769up = c0769up3;
                c0699st2 = c0699st4;
                sj4Var = objM6051Q17;
                e42Var = e42Var2;
                j03Var = j03Var2;
                lx8Var2 = lx8Var;
            }
            sj4 sj4Var7 = (sj4) sj4Var;
            sj4Var7.f32467u = y73Var;
            sj4Var7.f32472z = j5;
            q74 q74Var = sj4Var7.f32464r;
            q74Var.f28467b = s74Var;
            q74Var.f28468c = 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0380: IPUT (r31v1 ?? I:??[OBJECT, ARRAY]), (r2v11 'q74Var' q74) (LINE:86) q74.c kz2 in method: dz0.G(bw8, y73, ob5, lx8, px7, y73, ee5, te8, boolean, int, int, zr3, s74, boolean, bh1, k93, int, int):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r31v1 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 2407
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.dz0.m2627G(bw8, y73, ob5, lx8, px7, y73, ee5, te8, boolean, int, int, zr3, s74, boolean, bh1, k93, int, int):void");
        }

        /* JADX INFO: renamed from: H */
        public static final void m2628H(ob5 ob5Var, yu8 yu8Var, bh1 bh1Var, k93 k93Var, int i) {
            k93Var.m6067d0(2036174316);
            int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6074h(yu8Var) ? 32 : 16);
            if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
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
                AbstractC0021ak.m334c(yu8Var, bh1Var, k93Var, (i2 >> 3) & 126);
                k93Var.m6090p(true);
            } else {
                k93Var.m6056W();
            }
            hj7 hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0618qn((byte) 9, i, ob5Var, yu8Var, bh1Var);
            }
        }

        /* JADX INFO: renamed from: I */
        public static final void m2629I(String str, k93 k93Var, int i) {
            int i2;
            byte b;
            Object obj = str;
            k93 k93Var2 = k93Var;
            k93Var2.m6067d0(-1369417858);
            if ((i & 6) == 0) {
                i2 = i | (k93Var2.m6070f(obj) ? 4 : 2);
            } else {
                i2 = i;
            }
            if (k93Var2.m6053T(i2 & 1, (i2 & 3) != 2)) {
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 50.0f), ot7.f26218a), jo7.m5801h(4282797130L), e65.f7205r);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                pw8.m8565b(ec4.m2880a((dl8) bk8.f2886r0.getValue(), new Object[0], k93Var2), null, bc1.f2451e, qu4.m8959o(23), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                if (str == null || nl8.m7654p0(str)) {
                    obj = str;
                    k93Var2.m6065c0(1585894858);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(1585629622);
                    obj = str;
                    l14.m6457d(obj, ec4.m2880a((dl8) gj8.f11222C0.getValue(), new Object[0], k93Var2), ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, (i2 & 14) | 12583296, 0, 8056);
                    k93Var2.m6090p(false);
                }
                b = 1;
                k93Var2.m6090p(true);
            } else {
                b = 1;
                k93Var2.m6056W();
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new nk2(obj, i, b);
            }
        }

        /* JADX INFO: renamed from: J */
        public static final void m2630J(jv3 jv3Var, String str, w73 w73Var, ob5 ob5Var, w73 w73Var2, k93 k93Var, int i) {
            ob5 ob5Var2;
            dc4 dc4Var;
            String strM2880a;
            k93 k93Var2 = k93Var;
            w73Var.getClass();
            k93Var2.m6067d0(-1154197933);
            int i2 = i | (k93Var2.m6066d(jv3Var.ordinal()) ? 4 : 2) | (k93Var2.m6070f(str) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | 3072 | (k93Var2.m6074h(w73Var2) ? 16384 : 8192);
            if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                long j = iv3.f15262a;
                ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, j, e65.f7205r);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                boolean z = k93Var2.f17469S;
                dc4 dc4Var2 = te4.f33812a0;
                if (z) {
                    k93Var2.m6080k(dc4Var2);
                } else {
                    k93Var2.m6089o0();
                }
                qh1 qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                qh1 qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                tt4.m10369D(k93Var2);
                qh1 qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                int i3 = i2 & 14;
                iv3.m5321a(jv3Var, uz0.f36301a.mo10593a(lb5Var), k93Var2, i3);
                ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                WeakHashMap weakHashMap = nn9.f24117w;
                ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(yb4.m12570D(ob5VarM7960d2, s05.m9513l(k93Var2).f24129l), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                kx0 kx0Var = fv7.f10118w;
                C0890xz c0890xz = r00.f29642c;
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 48);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var2);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 80.0f, 44.0f);
                Object objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new cn3((byte) 9);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM2498q = ds7.m2498q(e38.m2744b(ob5VarM7971o, false, (y73) objM6051Q), false, jd4.m5641b(mc4.f21653e0, new Object[0]), new tr7(0), w73Var, 9);
                mx0 mx0Var = fv7.f10109n;
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM2498q);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    dc4Var = dc4Var2;
                    k93Var2.m6080k(dc4Var);
                } else {
                    dc4Var = dc4Var2;
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                ob5 ob5VarM7971o2 = ob8.m7971o(lb5Var, 32.0f, 3.0f);
                long j2 = nv3.f24433a;
                xo4.m12268c(k93Var2, C0863x8.m11969p(ob5VarM7971o2, j2, ot7.m8136b(2.0f)));
                k93Var2.m6090p(true);
                ob5 ob5VarM7962f = ob8.m7962f(new if4(1.0f, true), 1.0f);
                s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c3);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var2), false, 14), 0.0f, 24.0f, 1);
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 48);
                int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l5 = k93Var2.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
                cu7 cu7VarM628a = au7.m628a(new C0964zz(18.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                int iHashCode6 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l6 = k93Var2.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var2, lb5Var);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P6);
                e72.m2810d(jv3Var, jv3Var.f16820j, ob8.m7970n(lb5Var, 50.0f), k93Var2, i3 | 384);
                long j3 = bc1.f2451e;
                pw8.m8565b("+", null, j3, qu4.m8959o(30), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24966, 0, 261994);
                m2629I(str, k93Var, (i2 >> 3) & 14);
                ov6.m8170A(k93Var, true, lb5Var, 44.0f, k93Var);
                iz1.m5361h(ec4.m2880a((dl8) tk8.f34269b.getValue(), new Object[0], k93Var), j3, null, 3, 0L, 0L, k93Var, 48, 52);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 22.0f));
                if (jv3Var == jv3.YANDEX_MUSIC) {
                    k93Var.m6065c0(-1866113912);
                    strM2880a = ec4.m2880a((dl8) tk8.f34275e.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-1865989912);
                    strM2880a = ec4.m2880a((dl8) tk8.f34273d.getValue(), new Object[]{ec4.m2880a(jv3Var.f16819i, new Object[0], k93Var)}, k93Var);
                    k93Var.m6090p(false);
                }
                String str2 = strM2880a;
                pw8.m8565b(str2, ob8.m7962f(lb5Var, 1.0f), j2, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(26), 0, false, 0, 0, null, null, k93Var, 24624, 48, 258920);
                xo4.m12268c(k93Var, ov6.m8179g(k93Var, true, true, lb5Var, 20.0f));
                o99.m7857c(w73Var2, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 50.0f), false, ot7.m8136b(28.0f), h21.m4358a(j3, j, 0L, 0L, k93Var, 12), null, null, null, e72.f7250c, k93Var, ((i2 >> 12) & 14) | 805306416, 484);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                ob5Var2 = lb5Var;
            } else {
                k93Var2.m6056W();
                ob5Var2 = ob5Var;
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new ek2(jv3Var, str, w73Var, ob5Var2, w73Var2, i);
            }
        }

        /* JADX INFO: renamed from: K */
        public static final void m2631K(yu8 yu8Var, boolean z, k93 k93Var, int i) {
            tw8 tw8VarM9871d;
            k93Var.m6067d0(626339208);
            int i2 = (k93Var.m6074h(yu8Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16);
            if (!k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                k93Var.m6056W();
            } else if (z) {
                k93Var.m6065c0(1530097388);
                sj4 sj4Var = yu8Var.f42384d;
                sw8 sw8Var = null;
                if (sj4Var != null && (tw8VarM9871d = sj4Var.m9871d()) != null) {
                    sw8 sw8Var2 = tw8VarM9871d.f34799a;
                    sj4 sj4Var2 = yu8Var.f42384d;
                    if (!(sj4Var2 != null ? sj4Var2.f32462p : true)) {
                        sw8Var = sw8Var2;
                    }
                }
                if (sw8Var == null) {
                    k93Var.m6065c0(1530097387);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1530097388);
                    if (dx8.m2611d(yu8Var.m12732l().f3362b)) {
                        k93Var.m6065c0(2110860558);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(2109807302);
                        int iMo10783l = yu8Var.f42382b.mo10783l((int) (yu8Var.m12732l().f3362b >> 32));
                        int iMo10783l2 = yu8Var.f42382b.mo10783l((int) (yu8Var.m12732l().f3362b & 4294967295L));
                        co7 co7VarM9948a = sw8Var.m9948a(iMo10783l);
                        co7 co7VarM9948a2 = sw8Var.m9948a(Math.max(iMo10783l2 - 1, 0));
                        sj4 sj4Var3 = yu8Var.f42384d;
                        if (sj4Var3 == null || !((Boolean) sj4Var3.f32459m.getValue()).booleanValue()) {
                            k93Var.m6065c0(2110490542);
                            k93Var.m6090p(false);
                        } else {
                            k93Var.m6065c0(2110225306);
                            v15.m10896g(true, co7VarM9948a, yu8Var, k93Var, ((i2 << 6) & 896) | 6);
                            k93Var.m6090p(false);
                        }
                        sj4 sj4Var4 = yu8Var.f42384d;
                        if (sj4Var4 == null || !((Boolean) sj4Var4.f32460n.getValue()).booleanValue()) {
                            k93Var.m6065c0(2110838734);
                            k93Var.m6090p(false);
                        } else {
                            k93Var.m6065c0(2110574459);
                            v15.m10896g(false, co7VarM9948a2, yu8Var, k93Var, ((i2 << 6) & 896) | 6);
                            k93Var.m6090p(false);
                        }
                        k93Var.m6090p(false);
                    }
                    sj4 sj4Var5 = yu8Var.f42384d;
                    if (sj4Var5 != null) {
                        ky5 ky5Var = sj4Var5.f32458l;
                        if (!z14.m12812k(yu8Var.f42400t.f3361a.f32825j, yu8Var.m12732l().f3361a.f32825j)) {
                            ky5Var.setValue(Boolean.FALSE);
                        }
                        if (sj4Var5.m9869b()) {
                            if (((Boolean) ky5Var.getValue()).booleanValue()) {
                                yu8Var.m12739s();
                            } else {
                                yu8Var.m12733m();
                            }
                        }
                    }
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1989076778);
                k93Var.m6090p(false);
                yu8Var.m12733m();
            }
            hj7 hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0571pd(yu8Var, z, i, (byte) 1);
            }
        }

        /* JADX INFO: renamed from: L */
        public static final void m2632L(yu8 yu8Var, k93 k93Var, int i) {
            C0699st c0699stM12731k;
            k93Var.m6067d0(-1436003720);
            int i2 = (k93Var.m6074h(yu8Var) ? 4 : 2) | i;
            if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
                sj4 sj4Var = yu8Var.f42384d;
                if (sj4Var == null || !((Boolean) sj4Var.f32461o.getValue()).booleanValue() || (c0699stM12731k = yu8Var.m12731k()) == null || c0699stM12731k.f32825j.length() <= 0) {
                    k93Var.m6065c0(-2111042550);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-2112351432);
                    boolean zM6070f = k93Var.m6070f(yu8Var);
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new uu8(yu8Var);
                        k93Var.m6083l0(objM6051Q);
                    }
                    rs8 rs8Var = (rs8) objM6051Q;
                    e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                    wq5 wq5Var = yu8Var.f42382b;
                    long j = yu8Var.m12732l().f3362b;
                    int i3 = dx8.f6869c;
                    int iMo10783l = wq5Var.mo10783l((int) (j >> 32));
                    sj4 sj4Var2 = yu8Var.f42384d;
                    tw8 tw8VarM9871d = sj4Var2 != null ? sj4Var2.m9871d() : null;
                    tw8VarM9871d.getClass();
                    sw8 sw8Var = tw8VarM9871d.f34799a;
                    uj7 uj7VarM9950c = sw8Var.m9950c(nv4.m7752k(iMo10783l, 0, sw8Var.f32982a.f31251a.f32825j.length()));
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((e42Var.mo859r0(2.0f) / 2.0f) + uj7VarM9950c.f35799a)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM9950c.f35802d)) & 4294967295L);
                    boolean zM6068e = k93Var.m6068e(jFloatToRawIntBits);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6068e || objM6051Q2 == c0769up) {
                        objM6051Q2 = new go1(jFloatToRawIntBits);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    yq5 yq5Var = (yq5) objM6051Q2;
                    boolean zM6074h = k93Var.m6074h(rs8Var) | k93Var.m6074h(yu8Var);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q3 == c0769up) {
                        objM6051Q3 = new xq0(rs8Var, yu8Var, (byte) 1);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    ob5 ob5VarM1243a = bp8.m1243a(lb5.f19503i, rs8Var, (PointerInputEventHandler) objM6051Q3);
                    boolean zM6068e2 = k93Var.m6068e(jFloatToRawIntBits);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6068e2 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new C0541ok((byte) 2, jFloatToRawIntBits);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    AbstractC0615qk.m8738a(yq5Var, e38.m2744b(ob5VarM1243a, false, (y73) objM6051Q4), 0L, k93Var, 0, 4);
                    k93Var.m6090p(false);
                }
            } else {
                k93Var.m6056W();
            }
            hj7 hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0928z(yu8Var, i, (byte) 15);
            }
        }

        /* JADX INFO: renamed from: M */
        public static final float m2633M(kz1 kz1Var, float f, float f2) {
            float f3;
            float f4;
            ww2 ww2Var = kz1Var.f18858a;
            C0292ht c0292ht = new C0292ht(0.0f);
            int iMo5842b = c0292ht.mo5842b();
            for (int i = 0; i < iMo5842b; i++) {
                if (i == 0) {
                    f4 = f;
                    f3 = f2;
                } else {
                    f3 = 0.0f;
                    f4 = 0.0f;
                }
                c0292ht.mo4705e(i, ww2Var.mo3695l(f4, f3));
            }
            return c0292ht.f13289a;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:28:0x0062  */
        /* JADX INFO: renamed from: N */
        public static final fg3 m2634N(rg3 rg3Var) {
            EnumC0527o6 enumC0527o6;
            String lowerCase;
            String string;
            rg3Var.getClass();
            String str = rg3Var.f30435b;
            ri7 ri7Var = null;
            switch (str) {
                case "artist":
                    enumC0527o6 = EnumC0527o6.f24867k;
                    break;
                case "album":
                    enumC0527o6 = EnumC0527o6.f24868l;
                    break;
                case "track":
                    enumC0527o6 = EnumC0527o6.f24866j;
                    break;
                case "playlist":
                    enumC0527o6 = EnumC0527o6.f24869m;
                    break;
                default:
                    if (str.equals("artist")) {
                        enumC0527o6 = EnumC0527o6.f24867k;
                        break;
                    }
                    return null;
            }
            String str2 = rg3Var.f30434a;
            if (nl8.m7654p0(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                String str3 = rg3Var.f30439f;
                if (str3 == null || (string = nl8.m7639L0(str3).toString()) == null) {
                    lowerCase = null;
                } else {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (nl8.m7654p0(lowerCase)) {
                        lowerCase = null;
                    }
                }
                ri7 ri7Var2 = rg3Var.f30449p;
                if (ri7Var2 != null && ri7Var2.f30603c == enumC0527o6 && z14.m12812k(ri7Var2.f30604d, str2) && !nl8.m7654p0(ri7Var2.f30601a)) {
                    ri7Var = ri7Var2;
                }
                return new fg3(enumC0527o6, str2, lowerCase, ri7Var);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00da -> B:45:0x00de). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: O */
        public static final Object m2635O(n31 n31Var, WritableByteChannel writableByteChannel, long j, pn1 pn1Var) throws Throwable {
            a41 a41Var;
            z31 z31Var;
            bk7 bk7Var;
            Throwable thMo1157b;
            n31 n31Var2;
            long j2;
            z31 z31Var2;
            n31 n31Var3;
            if (pn1Var instanceof a41) {
                a41Var = (a41) pn1Var;
                int i = a41Var.f141s;
                if ((i & Integer.MIN_VALUE) != 0) {
                    a41Var.f141s = i - Integer.MIN_VALUE;
                } else {
                    a41Var = new a41(pn1Var);
                }
            } else {
                a41Var = new a41(pn1Var);
            }
            Object objMo1159g = a41Var.f140r;
            int i2 = a41Var.f141s;
            if (i2 == 0) {
                yy4.m12769w(objMo1159g);
                if (j < 0) {
                    fr2.m3611j(ml1.m7221i(j, "Limit shouldn't be negative: "));
                    return null;
                }
                if ((writableByteChannel instanceof SelectableChannel) && !((SelectableChannel) writableByteChannel).isBlocking()) {
                    fr2.m3618q("Non-blocking channels are not supported");
                    return null;
                }
                if (n31Var.mo1160h()) {
                    Throwable thMo1157b2 = n31Var.mo1157b();
                    if (thMo1157b2 == null) {
                        return new Long(0L);
                    }
                    throw thMo1157b2;
                }
                bk7 bk7Var2 = new bk7();
                z31Var = new z31(j, bk7Var2, writableByteChannel);
                bk7Var = bk7Var2;
                if (bk7Var.f2804i < j) {
                }
                thMo1157b = n31Var.mo1157b();
                if (thMo1157b == null) {
                    return new Long(bk7Var.f2804i);
                }
                throw thMo1157b;
            }
            if (i2 == 1) {
                j2 = a41Var.f139q;
                z31 z31Var3 = a41Var.f138p;
                n31 n31Var4 = a41Var.f137o;
                z31Var = a41Var.f136n;
                bk7Var = a41Var.f135m;
                n31Var2 = a41Var.f134l;
                yy4.m12769w(objMo1159g);
                if (!((Boolean) objMo1159g).booleanValue()) {
                    StringBuilder sb = new StringBuilder("Not enough bytes available: required 0 but ");
                    n31Var4.getClass();
                    t01 t01VarMo1158f = n31Var4.mo1158f();
                    t01VarMo1158f.getClass();
                    throw new EOFException(tc5.m10171n(sb, (int) t01VarMo1158f.f33168k, " available"));
                }
                hz0.m4787u0(n31Var4.mo1158f(), z31Var3);
                j = j2;
                n31Var = n31Var2;
                if (bk7Var.f2804i < j || n31Var.mo1160h()) {
                    thMo1157b = n31Var.mo1157b();
                    if (thMo1157b == null) {
                        return new Long(bk7Var.f2804i);
                    }
                    throw thMo1157b;
                }
                a41Var.f134l = n31Var;
                a41Var.f135m = bk7Var;
                a41Var.f136n = z31Var;
                a41Var.f137o = n31Var;
                a41Var.f138p = z31Var;
                a41Var.f139q = j;
                a41Var.f141s = 2;
                objMo1159g = n31Var.mo1159g(1, a41Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo1159g == ap1Var) {
                    return ap1Var;
                }
                n31Var2 = n31Var;
                j2 = j;
                z31Var2 = z31Var;
                n31Var3 = n31Var2;
            } else {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = a41Var.f139q;
                z31Var2 = a41Var.f138p;
                n31Var3 = a41Var.f137o;
                z31Var = a41Var.f136n;
                bk7Var = a41Var.f135m;
                n31Var2 = a41Var.f134l;
                yy4.m12769w(objMo1159g);
            }
            if (((Boolean) objMo1159g).booleanValue()) {
                hz0.m4787u0(n31Var3.mo1158f(), z31Var2);
            }
            j = j2;
            n31Var = n31Var2;
            if (bk7Var.f2804i < j) {
            }
            thMo1157b = n31Var.mo1157b();
            if (thMo1157b == null) {
                return new Long(bk7Var.f2804i);
            }
            throw thMo1157b;
        }

        /* JADX INFO: renamed from: P */
        public static fa3 m2636P(String str, String str2) {
            Exception excM11131q;
            try {
                ka3 ka3Var = new ka3(new C0188f((byte) 26), null);
                if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ABORT_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 0), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_CONSTRAINT_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 1), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_CLONE_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 2), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 3), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ENCODING_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 4), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 5), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 6), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_CHARACTER_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 7), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 8), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 9), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_STATE_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 10), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NAMESPACE_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 11), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NETWORK_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 12), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 13), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_ALLOWED_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 14), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_FOUND_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 15), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_READABLE_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 16), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_SUPPORTED_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 17), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPERATION_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 18), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPT_OUT_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 19), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 20), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_READ_ONLY_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 21), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SECURITY_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 22), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SYNTAX_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 23), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TIMEOUT_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 24), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 25), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_UNKNOWN_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 26), str2, ka3Var);
                } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_VERSION_ERROR")) {
                    excM11131q = vv6.m11131q(new C0188f((byte) 27), str2, ka3Var);
                } else {
                    if (!str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR")) {
                        throw new k33();
                    }
                    excM11131q = vv6.m11131q(new C0188f((byte) 28), str2, ka3Var);
                }
                return (fa3) excM11131q;
            } catch (k33 unused) {
                return new ea3(str2, str);
            }
        }

        /* JADX INFO: renamed from: Q */
        public static final String m2637Q(CharsetDecoder charsetDecoder, af8 af8Var) {
            charsetDecoder.getClass();
            af8Var.getClass();
            StringBuilder sb = new StringBuilder((int) Math.min(2147483647L, af8Var.mo285b().f33168k));
            Charset charset = charsetDecoder.charset();
            charset.getClass();
            if (charset.equals(z81.f43002a)) {
                sb.append((CharSequence) sd5.m9720F(af8Var));
            } else {
                long j = af8Var.mo285b().f33168k;
                byte[] bArrM6127P = ka5.m6127P(af8Var, -1);
                Charset charset2 = charsetDecoder.charset();
                charset2.getClass();
                sb.append((CharSequence) new String(bArrM6127P, charset2));
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: S */
        public static final void m2638S(CharsetEncoder charsetEncoder, t01 t01Var, String str, int i, int i2) {
            charsetEncoder.getClass();
            if (i < i2) {
                do {
                    byte[] bArrM5815v = jo7.m5815v(charsetEncoder, str, i, i2);
                    t01Var.m9983y(bArrM5815v.length, bArrM5815v);
                    int length = bArrM5815v.length;
                    if (length < 0) {
                        fr2.m3619r("Check failed.");
                        return;
                    }
                    i += length;
                } while (i < i2);
            }
        }

        /* JADX INFO: renamed from: T */
        public static final void m2639T(sj4 sj4Var) {
            lw8 lw8Var = sj4Var.f32451e;
            if (lw8Var != null) {
                sj4Var.f32468v.mo37c(bw8.m1360a((bw8) sj4Var.f32450d.f8166j, null, 0L, 3));
                iw8 iw8Var = lw8Var.f20499a;
                AtomicReference atomicReference = iw8Var.f15321b;
                while (!atomicReference.compareAndSet(lw8Var, null)) {
                    if (atomicReference.get() != lw8Var) {
                    }
                }
                iw8Var.f15320a.mo3006d();
            }
            sj4Var.f32451e = null;
        }

        /* JADX INFO: renamed from: U */
        public static final int m2640U(int i, jh4 jh4Var, Object obj) {
            int iMo5702e;
            return (obj == null || jh4Var.mo5698a() == 0 || (i < jh4Var.mo5698a() && obj.equals(jh4Var.mo5699b(i))) || (iMo5702e = jh4Var.mo5702e(obj)) == -1) ? i : iMo5702e;
        }

        /* JADX INFO: renamed from: V */
        public static final pr3 m2641V() {
            pr3 pr3Var = f6930p;
            if (pr3Var != null) {
                return pr3Var;
            }
            or3 or3Var = new or3("Outlined.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i = hi9.f12865a;
            te8 te8Var = new te8(bc1.f2448b);
            ArrayList arrayList = new ArrayList(32);
            arrayList.add(new oz5(9.0f, 16.17f));
            arrayList.add(new nz5(4.83f, 12.0f));
            arrayList.add(new vz5(-1.42f, 1.41f));
            arrayList.add(new nz5(9.0f, 19.0f));
            arrayList.add(new nz5(21.0f, 7.0f));
            arrayList.add(new vz5(-1.41f, -1.41f));
            arrayList.add(new nz5(9.0f, 16.17f));
            arrayList.add(kz5.f18863c);
            or3.m8122d(or3Var, arrayList, te8Var);
            pr3 pr3VarM8125e = or3Var.m8125e();
            f6930p = pr3VarM8125e;
            return pr3VarM8125e;
        }

        /* JADX INFO: renamed from: W */
        public static final pr3 m2642W() {
            pr3 pr3Var = f6931q;
            if (pr3Var != null) {
                return pr3Var;
            }
            or3 or3Var = new or3("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
            int i = hi9.f12865a;
            te8 te8Var = new te8(bc1.f2448b);
            ArrayList arrayList = new ArrayList(32);
            arrayList.add(new oz5(8.59f, 16.59f));
            arrayList.add(new nz5(13.17f, 12.0f));
            arrayList.add(new nz5(8.59f, 7.41f));
            arrayList.add(new nz5(10.0f, 6.0f));
            arrayList.add(new vz5(6.0f, 6.0f));
            arrayList.add(new vz5(-6.0f, 6.0f));
            arrayList.add(new vz5(-1.41f, -1.41f));
            arrayList.add(kz5.f18863c);
            or3.m8122d(or3Var, arrayList, te8Var);
            pr3 pr3VarM8125e = or3Var.m8125e();
            f6931q = pr3VarM8125e;
            return pr3VarM8125e;
        }

        /* JADX INFO: renamed from: X */
        public static final boolean m2643X(c38 c38Var) {
            n38 n38Var = l38.f19089s;
            xe5 xe5Var = c38Var.f3627i;
            Object objM12116g = xe5Var.m12116g(n38Var);
            if (objM12116g == null) {
                objM12116g = null;
            }
            if (z14.m12812k(objM12116g, ko3.f18357m)) {
                return false;
            }
            return xe5Var.m12111b(b38.f2021g) || xe5Var.m12111b(b38.f2022h);
        }

        /* JADX INFO: renamed from: Y */
        public static final void m2644Y(sj4 sj4Var, bw8 bw8Var, wq5 wq5Var) {
            lw8 lw8Var;
            be4 be4VarM9870c;
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                tw8 tw8VarM9871d = sj4Var.m9871d();
                if (tw8VarM9871d != null && (lw8Var = sj4Var.f32451e) != null && (be4VarM9870c = sj4Var.m9870c()) != null) {
                    yy4.m12766t(bw8Var, sj4Var.f32447a, tw8VarM9871d.f34799a, be4VarM9870c, lw8Var, sj4Var.m9869b(), wq5Var);
                }
            } finally {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
            }
        }

        /* JADX INFO: renamed from: Z */
        public static final ob5 m2645Z(ob5 ob5Var, y73 y73Var) {
            return ob5Var.mo6714D(new m74(y73Var, null));
        }

        /* JADX INFO: renamed from: a0 */
        public static final ob5 m2646a0(ob5 ob5Var, y73 y73Var) {
            return ob5Var.mo6714D(new m74(null, y73Var));
        }

        /* JADX INFO: renamed from: b0 */
        public static ob5 m2647b0(ob5 ob5Var, lx5 lx5Var, mx0 mx0Var, um1 um1Var, float f, fc1 fc1Var, int i) {
            if ((i & 4) != 0) {
                mx0Var = fv7.f10109n;
            }
            mx0 mx0Var2 = mx0Var;
            if ((i & 16) != 0) {
                f = 1.0f;
            }
            return ob5Var.mo6714D(new mx5(lx5Var, mx0Var2, um1Var, f, fc1Var));
        }

        /* JADX INFO: renamed from: c0 */
        public static final long m2648c0(long j, long j2) {
            return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
        }

        /* JADX INFO: renamed from: d0 */
        public static final long m2649d0(long j) {
            return (((long) Math.round(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
        }

        /* JADX INFO: renamed from: e0 */
        public static final Object m2650e0(zz2 zz2Var, int i, y73 y73Var) {
            int i2;
            Object objMo37c;
            nb5 nb5VarM11348K;
            wg4 wg4VarM13183r1;
            C0288hp c0288hp;
            if (!zz2Var.f23501i.f23514v) {
                sy3.m9965b("visitAncestors called on an unattached node");
            }
            nb5 nb5Var = zz2Var.f23501i.f23505m;
            te4 te4VarM11355R = C0823w5.m11355R(zz2Var);
            loop0: while (true) {
                i2 = 0;
                objMo37c = null;
                if (te4VarM11355R == null) {
                    nb5VarM11348K = null;
                    break;
                }
                if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 1024) != 0) {
                    while (nb5Var != null) {
                        if ((nb5Var.f23503k & 1024) != 0) {
                            nb5VarM11348K = nb5Var;
                            kf5 kf5Var = null;
                            while (nb5VarM11348K != null) {
                                if (nb5VarM11348K instanceof zz2) {
                                    break loop0;
                                }
                                if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                    int i3 = 0;
                                    for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                        if ((nb5Var2.f23503k & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                nb5VarM11348K = nb5Var2;
                                            } else {
                                                if (kf5Var == null) {
                                                    kf5Var = new kf5(0, new nb5[16]);
                                                }
                                                if (nb5VarM11348K != null) {
                                                    kf5Var.m6248b(nb5VarM11348K);
                                                    nb5VarM11348K = null;
                                                }
                                                kf5Var.m6248b(nb5Var2);
                                            }
                                        }
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                nb5VarM11348K = C0823w5.m11348K(kf5Var);
                            }
                        }
                        nb5Var = nb5Var.f23505m;
                    }
                }
                te4VarM11355R = te4VarM11355R.m10252u();
                nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
            }
            zz2 zz2Var2 = (zz2) nb5VarM11348K;
            if ((zz2Var2 == null || !z14.m12812k(zz2Var2.m13183r1(), zz2Var.m13183r1())) && (wg4VarM13183r1 = zz2Var.m13183r1()) != null) {
                int i4 = 5;
                if (i != 5) {
                    i4 = 6;
                    if (i != 6) {
                        i4 = 3;
                        if (i != 3) {
                            i4 = 4;
                            if (i != 4) {
                                i4 = 2;
                                if (i != 1) {
                                    if (i == 2) {
                                        i4 = 1;
                                    } else {
                                        fr2.m3619r("Unsupported direction for beyond bounds layout");
                                    }
                                }
                            }
                        }
                    }
                }
                if (wg4VarM13183r1.f38662w.mo5707a() <= 0 || !wg4VarM13183r1.f38662w.mo5710d() || !wg4VarM13183r1.f23514v) {
                    return y73Var.mo37c(wg4.f38661z);
                }
                boolean zM11495o1 = wg4VarM13183r1.m11495o1(i4);
                xg4 xg4Var = wg4VarM13183r1.f38662w;
                int iMo5708b = zM11495o1 ? xg4Var.mo5708b() : xg4Var.mo5711e();
                ck7 ck7Var = new ck7();
                rg2 rg2Var = wg4VarM13183r1.f38663x;
                rg2Var.getClass();
                sg4 sg4Var = new sg4(iMo5708b, iMo5708b);
                ((kf5) rg2Var.f30433j).m6248b(sg4Var);
                ck7Var.f4584i = sg4Var;
                int iMo5709c = wg4VarM13183r1.f38662w.mo5709c() << 1;
                int iMo5707a = wg4VarM13183r1.f38662w.mo5707a();
                if (iMo5709c > iMo5707a) {
                    iMo5709c = iMo5707a;
                }
                while (objMo37c == null && wg4VarM13183r1.m11494n1((sg4) ck7Var.f4584i, i4) && i2 < iMo5709c) {
                    sg4 sg4Var2 = (sg4) ck7Var.f4584i;
                    int i5 = sg4Var2.f32240a;
                    int i6 = sg4Var2.f32241b;
                    if (wg4VarM13183r1.m11495o1(i4)) {
                        i6++;
                    } else {
                        i5--;
                    }
                    rg2 rg2Var2 = wg4VarM13183r1.f38663x;
                    rg2Var2.getClass();
                    sg4 sg4Var3 = new sg4(i5, i6);
                    ((kf5) rg2Var2.f30433j).m6248b(sg4Var3);
                    ((kf5) wg4VarM13183r1.f38663x.f30433j).m6256j((sg4) ck7Var.f4584i);
                    ck7Var.f4584i = sg4Var3;
                    i2++;
                    C0823w5.m11355R(wg4VarM13183r1).m10242k();
                    objMo37c = y73Var.mo37c(new vg4(wg4VarM13183r1, ck7Var, i4));
                }
                ((kf5) wg4VarM13183r1.f38663x.f30433j).m6256j((sg4) ck7Var.f4584i);
                C0823w5.m11355R(wg4VarM13183r1).m10242k();
                return objMo37c;
            }
            return null;
        }

        /* JADX INFO: renamed from: f0 */
        public static final void m2651f0(iw8 iw8Var, sj4 sj4Var, bw8 bw8Var, zr3 zr3Var, wq5 wq5Var) {
            ep3 ep3Var = sj4Var.f32450d;
            yn1 yn1Var = sj4Var.f32468v;
            yn1 yn1Var2 = sj4Var.f32469w;
            ck7 ck7Var = new ck7();
            iv7 iv7Var = new iv7(ep3Var, yn1Var, ck7Var, (byte) 4);
            i56 i56Var = iw8Var.f15320a;
            i56Var.mo3007e(bw8Var, zr3Var, iv7Var, yn1Var2);
            lw8 lw8Var = new lw8(iw8Var, i56Var);
            iw8Var.f15321b.set(lw8Var);
            ck7Var.f4584i = lw8Var;
            sj4Var.f32451e = lw8Var;
            m2644Y(sj4Var, bw8Var, wq5Var);
        }

        /* JADX INFO: renamed from: g0 */
        public static String m2652g0(String str) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    char[] charArray = str.toCharArray();
                    while (i < length) {
                        char c = charArray[i];
                        if (c >= 'A' && c <= 'Z') {
                            charArray[i] = (char) (c ^ ' ');
                        }
                        i++;
                    }
                    return String.valueOf(charArray);
                }
                i++;
            }
            return str;
        }

        /* JADX INFO: renamed from: h0 */
        public static final void m2653h0(long j, String str) {
            if (Build.VERSION.SDK_INT >= 29) {
                Trace.setCounter(str, j);
            }
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: A */
        public final double mo2654A(g48 g48Var, int i) {
            g48Var.getClass();
            return mo2658E();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: B */
        public short mo2655B() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Short) objMo2659R).shortValue();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: C */
        public float mo2656C() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Float) objMo2659R).floatValue();
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: D */
        public final long mo2657D(g48 g48Var, int i) {
            g48Var.getClass();
            return mo2676v();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: E */
        public double mo2658E() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Double) objMo2659R).doubleValue();
        }

        /* JADX INFO: renamed from: R */
        public Object mo2659R() {
            throw new m48(fk7.m3566a(getClass()) + " can't retrieve untyped values");
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: a */
        public void mo2660a(g48 g48Var) {
            g48Var.getClass();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: c */
        public yi1 mo2661c(g48 g48Var) {
            g48Var.getClass();
            return this;
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: e */
        public final rz1 mo2662e(n37 n37Var, int i) {
            return mo2671q(n37Var.mo537j(i));
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: f */
        public boolean mo2663f() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Boolean) objMo2659R).booleanValue();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: g */
        public char mo2664g() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Character) objMo2659R).charValue();
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: i */
        public final float mo2665i(g48 g48Var, int i) {
            g48Var.getClass();
            return mo2656C();
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: k */
        public final char mo2666k(n37 n37Var, int i) {
            return mo2664g();
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: m */
        public final byte mo2667m(n37 n37Var, int i) {
            return mo2680z();
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: n */
        public final String mo2668n(g48 g48Var, int i) {
            g48Var.getClass();
            return mo2674t();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: o */
        public int mo2669o() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Integer) objMo2659R).intValue();
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: p */
        public final short mo2670p(n37 n37Var, int i) {
            return mo2655B();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: q */
        public rz1 mo2671q(g48 g48Var) {
            g48Var.getClass();
            return this;
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: r */
        public Object mo2672r(g48 g48Var, int i, a74 a74Var, Object obj) {
            g48Var.getClass();
            a74Var.getClass();
            return mo9454h(a74Var);
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: s */
        public final int mo2673s(g48 g48Var, int i) {
            g48Var.getClass();
            return mo2669o();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: t */
        public String mo2674t() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return (String) objMo2659R;
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: u */
        public int mo2675u(g48 g48Var) {
            g48Var.getClass();
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Integer) objMo2659R).intValue();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: v */
        public long mo2676v() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Long) objMo2659R).longValue();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: w */
        public boolean mo2677w() {
            return true;
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: x */
        public final Object mo2678x(g48 g48Var, int i, a74 a74Var, Object obj) {
            g48Var.getClass();
            a74Var.getClass();
            if (a74Var.mo24e().mo3925c() || mo2677w()) {
                return mo9454h(a74Var);
            }
            return null;
        }

        @Override // p000.yi1
        /* JADX INFO: renamed from: y */
        public final boolean mo2679y(g48 g48Var, int i) {
            g48Var.getClass();
            return mo2663f();
        }

        @Override // p000.rz1
        /* JADX INFO: renamed from: z */
        public byte mo2680z() {
            Object objMo2659R = mo2659R();
            objMo2659R.getClass();
            return ((Byte) objMo2659R).byteValue();
        }
    }
