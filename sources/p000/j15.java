package p000;

import android.content.Context;
import android.os.Parcel;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class j15 {

    /* JADX INFO: renamed from: A */
    public static final ei9 f15494A;

    /* JADX INFO: renamed from: B */
    public static final ei9 f15495B;

    /* JADX INFO: renamed from: C */
    public static final ei9 f15496C;

    /* JADX INFO: renamed from: D */
    public static pr3 f15497D;

    /* JADX INFO: renamed from: E */
    public static pr3 f15498E;

    /* JADX INFO: renamed from: F */
    public static pr3 f15499F;

    /* JADX INFO: renamed from: G */
    public static pr3 f15500G;

    /* JADX INFO: renamed from: H */
    public static ll2 f15501H;

    /* JADX INFO: renamed from: I */
    public static pr3 f15502I;

    /* JADX INFO: renamed from: J */
    public static C0765ul f15503J;

    /* JADX INFO: renamed from: K */
    public static C0725ti f15504K;

    /* JADX INFO: renamed from: L */
    public static a71 f15505L;

    /* JADX INFO: renamed from: t */
    public static final oc1 f15525t;

    /* JADX INFO: renamed from: u */
    public static final oc1 f15526u;

    /* JADX INFO: renamed from: v */
    public static final float f15527v;

    /* JADX INFO: renamed from: w */
    public static final oc1 f15528w;

    /* JADX INFO: renamed from: x */
    public static final oc1 f15529x;

    /* JADX INFO: renamed from: y */
    public static final Object f15530y;

    /* JADX INFO: renamed from: z */
    public static final ei9 f15531z;

    /* JADX INFO: renamed from: a */
    public static final db7 f15506a = new db7(new gp0((byte) 12));

    /* JADX INFO: renamed from: b */
    public static final bh1 f15507b = new bh1(1254356382, false, new dh1((byte) 5));

    /* JADX INFO: renamed from: c */
    public static final bh1 f15508c = new bh1(-2004242055, false, new dh1((byte) 6));

    /* JADX INFO: renamed from: d */
    public static final bh1 f15509d = new bh1(-628089266, false, new dh1((byte) 7));

    /* JADX INFO: renamed from: e */
    public static final bh1 f15510e = new bh1(-1152236235, false, new dh1((byte) 8));

    /* JADX INFO: renamed from: f */
    public static final bh1 f15511f = new bh1(1288904740, false, new dh1((byte) 9));

    /* JADX INFO: renamed from: g */
    public static final bh1 f15512g = new bh1(1517023704, false, new dh1((byte) 10));

    /* JADX INFO: renamed from: h */
    public static final bh1 f15513h = new bh1(-1646377078, false, new dh1((byte) 11));

    /* JADX INFO: renamed from: i */
    public static final bh1 f15514i = new bh1(-858515257, false, new dh1((byte) 12));

    /* JADX INFO: renamed from: j */
    public static final bh1 f15515j = new bh1(967098241, false, new dh1((byte) 13));

    /* JADX INFO: renamed from: k */
    public static final bh1 f15516k = new bh1(295579852, false, new kh1((byte) 23));

    /* JADX INFO: renamed from: l */
    public static final bh1 f15517l = new bh1(1842604339, false, new kh1((byte) 24));

    /* JADX INFO: renamed from: m */
    public static final bh1 f15518m = new bh1(1648386059, false, new nh1((byte) 8));

    /* JADX INFO: renamed from: n */
    public static final bh1 f15519n = new bh1(-1949906672, false, new nh1((byte) 9));

    /* JADX INFO: renamed from: o */
    public static final int[] f15520o = new int[0];

    /* JADX INFO: renamed from: p */
    public static final long[] f15521p = new long[0];

    /* JADX INFO: renamed from: q */
    public static final Object[] f15522q = new Object[0];

    /* JADX INFO: renamed from: r */
    public static final bf2 f15523r = new bf2((byte) 20);

    /* JADX INFO: renamed from: s */
    public static final rg2 f15524s = new rg2(null, (byte) 13);

    static {
        oc1 oc1Var = oc1.f25183n;
        f15525t = oc1Var;
        f15526u = oc1Var;
        f15527v = 20.0f;
        f15528w = oc1.f25187r;
        f15529x = oc1.f25184o;
        f15530y = new Object();
        f15531z = new ei9((byte) 14);
        f15494A = new ei9((byte) 15);
        f15495B = new ei9((byte) 16);
        f15496C = new ei9((byte) 17);
    }

    /* JADX INFO: renamed from: A */
    public static final Object m5433A(n16 n16Var, cb7 cb7Var) {
        cb7Var.getClass();
        Object objMo1660b = n16Var.get(cb7Var);
        if (objMo1660b == null) {
            objMo1660b = cb7Var.mo1660b();
        }
        return ((ai9) objMo1660b).mo305a(n16Var);
    }

    /* JADX INFO: renamed from: B */
    public static int m5434B(double d) {
        if (Double.isNaN(d)) {
            fr2.m3618q("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    /* JADX INFO: renamed from: C */
    public static int m5435C(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        fr2.m3618q("Cannot round NaN value.");
        return 0;
    }

    /* JADX INFO: renamed from: D */
    public static long m5436D(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        fr2.m3618q("Cannot round NaN value.");
        return 0L;
    }

    /* JADX INFO: renamed from: E */
    public static final ob5 m5437E(ob5 ob5Var) {
        return ob5Var.mo6714D(new wp8(f15531z));
    }

    /* JADX INFO: renamed from: F */
    public static void m5438F(bc6 bc6Var, p55 p55Var) {
        int i = p55Var.f26845b;
        long j = p55Var.f26846c;
        ms3 ms3Var = p55Var.f26844a;
        if (i == -1) {
            if (bc6Var.mo1079m0(20)) {
                bc6Var.mo1041O0(ms3Var);
                return;
            } else {
                if (ms3Var.isEmpty()) {
                    return;
                }
                bc6Var.mo1019D0((s45) ms3Var.get(0));
                return;
            }
        }
        if (bc6Var.mo1079m0(20)) {
            bc6Var.mo1029I0(p55Var.f26845b, j, ms3Var);
        } else {
            if (ms3Var.isEmpty()) {
                return;
            }
            bc6Var.mo1069h((s45) ms3Var.get(0), j);
        }
    }

    /* JADX INFO: renamed from: G */
    public static final String m5439G(Object obj) {
        return ml1.m7224l(obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName(), "@", String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1)));
    }

    /* JADX INFO: renamed from: H */
    public static final ob5 m5440H(ob5 ob5Var) {
        return ob5Var.mo6714D(new wp8(f15494A));
    }

    /* JADX INFO: renamed from: I */
    public static final d78 m5441I(o01 o01Var) {
        if (o01Var instanceof d78) {
            return (d78) o01Var;
        }
        if (o01Var instanceof te8) {
            long j = ((te8) o01Var).f33868a;
            return new oo4(zl5.m13005E(new bc1(j), new bc1(j)), null, 0L, 2139095040L, 0);
        }
        fr2.m3615n();
        return null;
    }

    /* JADX INFO: renamed from: J */
    public static final n16 m5442J(fb7[] fb7VarArr, n16 n16Var, n16 n16Var2) {
        n16 n16Var3 = n16.f23114l;
        m16 m16Var = new m16(n16Var3);
        m16Var.f20674o = n16Var3;
        for (fb7 fb7Var : fb7VarArr) {
            cb7 cb7Var = fb7Var.f9169a;
            if (fb7Var.f9175g || !n16Var.containsKey(cb7Var)) {
                m16Var.put(cb7Var, cb7Var.m1662d(fb7Var, (ai9) n16Var2.get(cb7Var)));
            }
        }
        return m16Var.mo7066a();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0 A[Catch: Exception -> 0x00b8, CancellationException -> 0x00f1, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00f1, Exception -> 0x00b8, blocks: (B:14:0x0030, B:41:0x00cc, B:43:0x00dc, B:45:0x00e0, B:19:0x0041), top: B:53:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[PHI: r11 r12 r13
  PHI (r11v4 ??) = (r11v0 java.util.List), (r11v3 ??), (r11v3 ??), (r11v9 ??), (r11v13 ??) binds: [B:55:0x00b8, B:44:0x00de, B:46:0x00ee, B:37:0x00b3, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]
  PHI (r12v2 ??) = (r12v0 nm0), (r12v1 ??), (r12v1 ??), (r12v4 ??), (r12v6 ??) binds: [B:55:0x00b8, B:44:0x00de, B:46:0x00ee, B:37:0x00b3, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]
  PHI (r13v2 m83) = (r13v0 i8), (r13v1 m83), (r13v1 m83), (r13v3 m83), (r13v6 m83) binds: [B:55:0x00b8, B:44:0x00de, B:46:0x00ee, B:37:0x00b3, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r12v1, types: [m83] */
    /* JADX WARN: Type inference failed for: r12v2, types: [m83] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [m83] */
    /* JADX WARN: Type inference failed for: r12v6, types: [m83] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00de -> B:38:0x00b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ee -> B:38:0x00b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: K */
    public static final java.lang.Object m5443K(java.util.List r11, p000.nm0 r12, p000.m83 r13, p000.C0308i8 r14, p000.pn1 r15) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.j15.m5443K(java.util.List, nm0, i8, i8, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: L */
    public static final Exception m5444L(String str, FileNotFoundException fileNotFoundException) {
        int i;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            method.getClass();
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i + ".ce_available", "false");
            objInvoke.getClass();
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th) {
            kf2.m6228h(fileNotFoundException, th);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new x82(fileNotFoundException);
        } finally {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m5445a(mw3 mw3Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, y73 y73Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var;
        int i3;
        ob5 ob5Var2;
        dc4 dc4Var;
        k93 k93Var2;
        String strM2880a;
        C0769up c0769up;
        ob5 ob5VarM1243a;
        boolean z2;
        k93 k93Var3 = k93Var;
        k93Var3.m6067d0(-619263000);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var3.m6070f(mw3Var) : k93Var3.m6074h(mw3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var3.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var3.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var3.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var3.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var3.m6074h(y73Var) ? 131072 : 65536;
        }
        if (k93Var3.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            ef5 ef5VarM4851u = i15.m4851u(Boolean.valueOf(z), k93Var3);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var, k93Var);
            ef5 ef5VarM4851u3 = i15.m4851u(w73Var2, k93Var3);
            String str = mw3Var.f22859a;
            boolean zM6070f = k93Var3.m6070f(str);
            Object objM6051Q = k93Var3.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up2) {
                objM6051Q = new gy5(0.0f);
                k93Var3.m6083l0(objM6051Q);
            }
            gy5 gy5Var = (gy5) objM6051Q;
            boolean zM6070f2 = k93Var3.m6070f(str);
            Object objM6051Q2 = k93Var3.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up2) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var3.m6083l0(objM6051Q2);
            }
            ef5 ef5Var = (ef5) objM6051Q2;
            float fMo859r0 = ((e42) k93Var3.m6078j(oj1.f25525h)).mo859r0(24.0f);
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) ef5Var.getValue()).booleanValue() ? gy5Var.m4324h() : 0.0f, ((Boolean) ef5Var.getValue()).booleanValue() ? x11.m11774K() : x11.m11775L(1.0f, 400.0f, null, 4), "in-app-notification-drag", k93Var3, 3072, 20);
            boolean zM6070f3 = k93Var3.m6070f(ef5VarM4851u2);
            Object objM6051Q3 = k93Var3.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up2) {
                objM6051Q3 = new a53(ef5VarM4851u2, (byte) 18);
                k93Var3.m6083l0(objM6051Q3);
            }
            ni0.m7542b(str, (y73) objM6051Q3, k93Var3);
            ob5 ob5Var3 = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var3, 1.0f);
            boolean zM6070f4 = k93Var3.m6070f(jg8VarM8873b);
            Object objM6051Q4 = k93Var3.m6051Q();
            if (zM6070f4 || objM6051Q4 == c0769up2) {
                objM6051Q4 = new ip0(jg8VarM8873b, (byte) 13);
                k93Var3.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5VarM7962f, (y73) objM6051Q4);
            if (z) {
                k93Var3.m6065c0(-1577283371);
                boolean zM6070f5 = k93Var3.m6070f(ef5VarM4851u) | k93Var3.m6070f(ef5VarM4851u2);
                Object objM6051Q5 = k93Var3.m6051Q();
                if (zM6070f5 || objM6051Q5 == c0769up2) {
                    objM6051Q5 = new gw3(ef5VarM4851u, ef5VarM4851u2, (byte) 0);
                    k93Var3.m6083l0(objM6051Q5);
                }
                ob5 ob5VarM1243a2 = bp8.m1243a(ob5Var3, str, (PointerInputEventHandler) objM6051Q5);
                boolean zM6070f6 = k93Var3.m6070f(ef5Var) | k93Var3.m6070f(gy5Var) | k93Var3.m6070f(ef5VarM4851u) | k93Var3.m6064c(fMo859r0) | k93Var3.m6070f(ef5VarM4851u3);
                Object objM6051Q6 = k93Var3.m6051Q();
                if (zM6070f6 || objM6051Q6 == c0769up2) {
                    objM6051Q6 = new jw3(fMo859r0, ef5Var, ef5VarM4851u, ef5VarM4851u3, gy5Var);
                    k93Var3.m6083l0(objM6051Q6);
                }
                ob5Var = ob5VarM12788B;
                i3 = 18;
                ob5 ob5VarM8833B = qp4.m8833B(bp8.m1243a(ob5VarM1243a2, str, (PointerInputEventHandler) objM6051Q6), 0.98f, z, ec4.m2880a((dl8) kk8.f18224z.getValue(), new Object[0], k93Var3), new tr7(0), w73Var);
                k93Var3.m6090p(false);
                ob5Var3 = ob5VarM8833B;
            } else {
                ob5Var = ob5VarM12788B;
                i3 = 18;
                k93Var3.m6065c0(1888787856);
                k93Var3.m6090p(false);
            }
            ob5 ob5VarM2814h = e72.m2814h(ob5Var.mo6714D(ob5Var3), ot7.m8136b(24.0f));
            long jM5801h = jo7.m5801h(4279045389L);
            nk3 nk3Var = e65.f7205r;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var);
            boolean zM6070f7 = k93Var3.m6070f(ef5VarM4851u) | k93Var3.m6070f(ef5VarM4851u3);
            Object objM6051Q7 = k93Var3.m6051Q();
            if (zM6070f7 || objM6051Q7 == c0769up2) {
                objM6051Q7 = new p50(ef5VarM4851u, ef5VarM4851u3, (byte) 5);
                k93Var3.m6083l0(objM6051Q7);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(ds7.m2477S(e38.m2744b(ob5VarM11969p, false, (y73) objM6051Q7), "in_app_notification_" + str), 16.0f, 14.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var3, 54);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z3 = k93Var3.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z3) {
                k93Var3.m6080k(dc4Var2);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(ob5Var3, 48.0f), ot7.f26218a), jo7.m5801h(4280624421L), nk3Var);
            mx0 mx0Var = fv7.f10109n;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM11969p2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var2);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
            String upperCase = nl8.m7637J0(1, mw3Var.f22860b).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            pw8.m8565b(upperCase, null, jo7.m5801h(4288256409L), qu4.m8959o(20), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            String str2 = mw3Var.f22861c;
            String str3 = (str2 == null || nl8.m7654p0(str2)) ? null : str2;
            if (str3 == null) {
                k93Var.m6065c0(-1835139153);
                k93Var.m6090p(false);
                ob5Var2 = ob5Var3;
            } else {
                k93Var.m6065c0(-1835139152);
                ob5Var2 = ob5Var3;
                l14.m6457d(str3, null, ob8.m7970n(ob5Var3, 48.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(4.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                dc4Var = dc4Var2;
                k93Var.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var2;
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            String str4 = mw3Var.f22860b;
            long j = bc1.f2451e;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(14);
            long jM8959o2 = qu4.m8959o(20);
            p13 p13Var = p13.f26603o;
            dc4 dc4Var3 = dc4Var;
            pw8.m8565b(str4, null, j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, jM8959o2, 2, false, 1, 0, null, null, k93Var, 1597824, 25008, 239402);
            pw8.m8565b(mw3Var.f22862d, null, jo7.m5801h(4287466893L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(i3), 2, false, 2, 0, null, null, k93Var, 24960, 25008, 239466);
            String str5 = mw3Var.f22864f;
            if (str5 == null) {
                k93Var.m6065c0(-1930188072);
                k93Var.m6090p(false);
                k93Var2 = k93Var;
            } else {
                k93Var.m6065c0(-1930188071);
                pw8.m8565b(str5, null, jo7.m5801h(4294944422L), qu4.m8959o(11), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(16), 2, false, 2, 0, null, null, k93Var, 24960, 25008, 239466);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            lw3 lw3Var = mw3Var.f22863e;
            if (lw3Var == null) {
                k93Var2.m6065c0(-965153608);
                k93Var2.m6090p(false);
                k93Var3 = k93Var2;
                z2 = true;
            } else {
                k93Var2.m6065c0(-965153607);
                boolean z4 = z && (lw3Var == lw3.f20478j || lw3Var == lw3.f20481m);
                int iOrdinal = lw3Var.ordinal();
                if (iOrdinal == 3) {
                    k93Var2.m6065c0(1768423556);
                    strM2880a = ec4.m2880a((dl8) xj8.f40490v0.getValue(), new Object[0], k93Var2);
                    k93Var2.m6090p(false);
                } else if (iOrdinal != 4) {
                    k93Var2.m6065c0(1768428813);
                    strM2880a = ec4.m2880a((dl8) xj8.f40482r0.getValue(), new Object[0], k93Var2);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(1768426846);
                    strM2880a = ec4.m2880a((dl8) ok8.f25734H.getValue(), new Object[0], k93Var2);
                    k93Var2.m6090p(false);
                }
                String str6 = strM2880a;
                ob5 ob5Var4 = ob5Var2;
                ob5 ob5VarMo6714D = ob8.m7966j(ob5Var4, 48.0f, 0.0f, 2).mo6714D(z ? qp4.m8833B(ob5Var4, 0.95f, z4, str6, new tr7(0), w73Var3) : ob5Var4);
                if (!z || z4) {
                    c0769up = c0769up2;
                    k93Var2.m6065c0(1768453122);
                    k93Var2.m6090p(false);
                    ob5VarM1243a = ob5Var4;
                } else {
                    k93Var2.m6065c0(1768440553);
                    Object objM6051Q8 = k93Var2.m6051Q();
                    c0769up = c0769up2;
                    if (objM6051Q8 == c0769up) {
                        objM6051Q8 = vs1.f37505e;
                        k93Var2.m6083l0(objM6051Q8);
                    }
                    ob5VarM1243a = bp8.m1243a(ob5Var4, lw3Var, (PointerInputEventHandler) objM6051Q8);
                    k93Var2.m6090p(false);
                }
                ob5 ob5VarMo6714D2 = ob5VarMo6714D.mo6714D(ob5VarM1243a);
                boolean zM6066d = k93Var2.m6066d(lw3Var.ordinal());
                Object objM6051Q9 = k93Var2.m6051Q();
                if (zM6066d || objM6051Q9 == c0769up) {
                    objM6051Q9 = new mi3(lw3Var, (byte) 11);
                    k93Var2.m6083l0(objM6051Q9);
                }
                ob5 ob5VarM2477S = ds7.m2477S(e38.m2744b(ob5VarMo6714D2, false, (y73) objM6051Q9), "in_app_notification_follow_" + str);
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l4 = k93Var2.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM2477S);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var3);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                pw8.m8565b(str6, null, bc1.m1005c(z4 ? 1.0f : 0.55f, j), qu4.m8959o(12), null, p13Var, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(i3), 0, false, 1, 0, null, null, k93Var, 1597440, 24624, 243498);
                k93Var3 = k93Var;
                z2 = true;
                k93Var3.m6090p(true);
                k93Var3.m6090p(false);
            }
            k93Var3.m6090p(z2);
        } else {
            k93Var3.m6056W();
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qw0(mw3Var, z, w73Var, w73Var2, w73Var3, y73Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5446b(rw3 rw3Var, y73 y73Var, y73 y73Var2, y73 y73Var3, ob5 ob5Var, m83 m83Var, k93 k93Var, int i) {
        rw3Var.getClass();
        y73Var.getClass();
        y73Var2.getClass();
        y73Var3.getClass();
        k93Var.m6067d0(-686531111);
        int i2 = i | (k93Var.m6070f(rw3Var) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(y73Var2) ? 256 : 128) | (k93Var.m6074h(y73Var3) ? 2048 : 1024) | (k93Var.m6070f(ob5Var) ? 16384 : 8192) | (k93Var.m6074h(m83Var) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            mw3 mw3Var = rw3Var.f31240a;
            ef5 ef5VarM4851u = i15.m4851u(mw3Var != null ? mw3Var.f22859a : null, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var, k93Var);
            ef5 ef5VarM4851u3 = i15.m4851u(y73Var2, k93Var);
            int i3 = i2 >> 9;
            ef5 ef5VarM4851u4 = i15.m4851u(y73Var3, k93Var);
            ef5 ef5VarM4851u5 = i15.m4851u(m83Var, k93Var);
            mw3 mw3Var2 = rw3Var.f31240a;
            mx0 mx0Var = fv7.f10106k;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new cn3((byte) 16);
                k93Var.m6083l0(objM6051Q);
            }
            y73 y73Var4 = (y73) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new cn3((byte) 17);
                k93Var.m6083l0(objM6051Q2);
            }
            iz1.m5355b(mw3Var2, ob5Var, y73Var4, mx0Var, "in-app-notification", (y73) objM6051Q2, e72.m2831y(1387175023, new ew3(ef5VarM4851u, ef5VarM4851u2, ef5VarM4851u3, ef5VarM4851u4, ef5VarM4851u5, (byte) 0), k93Var), k93Var, 1797504 | (i3 & 112), 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0422lc(rw3Var, y73Var, y73Var2, y73Var3, ob5Var, m83Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0378  */
    /* JADX WARN: Code duplicated, block: B:151:0x03a4  */
    /* JADX INFO: renamed from: c */
    public static final void m5447c(final float f, final float f2, final y73 y73Var, final y73 y73Var2, final y73 y73Var3, final w73 w73Var, final w73 w73Var2, final um4 um4Var, final y73 y73Var4, an4 an4Var, final w73 w73Var3, final boolean z, k93 k93Var, final int i) {
        final an4 an4Var2;
        int i2;
        final an4 an4Var3;
        Object obj;
        Object obj2;
        int i3;
        Object obj3;
        boolean zM6074h;
        Object objM6051Q;
        boolean zM6074h2;
        Object objM6051Q2;
        an4 an4Var4;
        y73Var.getClass();
        y73Var2.getClass();
        y73Var3.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        y73Var4.getClass();
        k93Var.m6067d0(-697984698);
        int i4 = i | (k93Var.m6064c(f) ? 4 : 2) | (k93Var.m6064c(f2) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6074h(y73Var2) ? 2048 : 1024) | (k93Var.m6074h(y73Var3) ? 16384 : 8192) | (k93Var.m6074h(w73Var) ? 131072 : 65536) | (k93Var.m6074h(w73Var2) ? 1048576 : 524288) | (k93Var.m6070f(um4Var) ? 8388608 : 4194304) | 268435456;
        int i5 = (k93Var.m6074h(w73Var3) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16);
        if (k93Var.m6053T(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i4 & (-1879048193);
                    an4Var3 = (an4) x11.m11772I(fk7.m3566a(an4.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i4 & (-1879048193);
                an4Var3 = an4Var;
            }
            k93Var.m6091q();
            boolean zM6070f = k93Var.m6070f(an4Var3);
            Object objM6051Q3 = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q3 == c0769up) {
                objM6051Q3 = i15.m4847q(Boolean.valueOf(z));
                k93Var.m6083l0(objM6051Q3);
            }
            Object obj4 = (ef5) objM6051Q3;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zM6070f2 = k93Var.m6070f(obj4) | ((i5 & 112) == 32) | k93Var.m6074h(an4Var3);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == c0769up) {
                objM6051Q4 = new tw3(an4Var3, obj4, z, null, (byte) 13);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7556k((m83) objM6051Q4, k93Var, boolValueOf);
            ef5 ef5VarM3832u = fy5.m3832u(an4Var3.f1096e, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(an4Var3.f1097f, k93Var, 0);
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q5 == c0769up) {
                objM6051Q5 = ov6.m8183k(v78.class, qx7VarM1626a, null, null, k93Var);
            }
            final v78 v78Var = (v78) objM6051Q5;
            final y73 y73VarM8835D = qp4.m8835D(k93Var);
            final r78 r78VarM4225D = gp4.m4225D(an4Var3, k93Var);
            ef5 ef5VarM3832u3 = fy5.m3832u(r78VarM4225D.f30100c, k93Var, 0);
            final y73 y73Var5 = (y73) k93Var.m6078j(gd4.f10932a);
            final String strM2880a = ec4.m2880a((dl8) tk8.f34293n.getValue(), new Object[0], k93Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == c0769up) {
                objM6051Q6 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q6);
            }
            final ef5 ef5Var = (ef5) objM6051Q6;
            String str = ((xk4) ef5VarM3832u2.getValue()).f40514b;
            if (str == null && (str = (String) ef5Var.getValue()) == null) {
                str = ((s78) ef5VarM3832u3.getValue()).f31761b;
            }
            boolean zM6070f4 = k93Var.m6070f(str) | k93Var.m6070f(ef5VarM3832u2) | k93Var.m6074h(an4Var3) | k93Var.m6070f(ef5VarM3832u3) | k93Var.m6074h(r78VarM4225D);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q7 == c0769up) {
                objM6051Q7 = new C0879xo(str, an4Var3, r78VarM4225D, ef5VarM3832u2, ef5Var, ef5VarM3832u3, (nn1) null);
                k93Var.m6083l0(objM6051Q7);
            }
            ni0.m7556k((m83) objM6051Q7, k93Var, str);
            qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
            boolean zM6070f5 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q8 == c0769up) {
                obj = null;
                objM6051Q8 = ov6.m8183k(C0866xb.class, qx7VarM1626a2, null, null, k93Var);
            } else {
                obj = null;
            }
            C0866xb c0866xb = (C0866xb) objM6051Q8;
            qx7 qx7VarM1626a3 = c84.m1626a(k93Var);
            boolean zM6070f6 = k93Var.m6070f(obj) | k93Var.m6070f(qx7VarM1626a3);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q9 == c0769up) {
                objM6051Q9 = ov6.m8183k(l86.class, qx7VarM1626a3, null, null, k93Var);
            }
            l86 l86Var = (l86) objM6051Q9;
            boolean zM6070f7 = k93Var.m6070f(c0866xb) | k93Var.m6070f(l86Var);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q10 == c0769up) {
                objM6051Q10 = new dk4(c0866xb, l86Var);
                k93Var.m6083l0(objM6051Q10);
            }
            final dk4 dk4Var = (dk4) objM6051Q10;
            Object objM6051Q11 = k93Var.m6051Q();
            if (objM6051Q11 == c0769up) {
                objM6051Q11 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q11);
            }
            final zo1 zo1Var = (zo1) objM6051Q11;
            boolean zM6074h3 = k93Var.m6074h(an4Var3);
            Object objM6051Q12 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q12 == c0769up) {
                objM6051Q12 = new mi3(an4Var3, (byte) 25);
                k93Var.m6083l0(objM6051Q12);
            }
            fy5.m3817f(an4Var3, null, (y73) objM6051Q12, k93Var, 8);
            vm4 vm4Var = (vm4) ef5VarM3832u.getValue();
            int i6 = i2 & 896;
            int i7 = i2 & 7168;
            int i8 = i2;
            int i9 = i8 & 57344;
            boolean z2 = (i6 == 256) | (i7 == 2048) | (i9 == 16384);
            Object objM6051Q13 = k93Var.m6051Q();
            if (z2 || objM6051Q13 == c0769up) {
                objM6051Q13 = new kf3(y73Var, y73Var2, y73Var3, (byte) 9);
                k93Var.m6083l0(objM6051Q13);
            }
            y73 y73Var6 = (y73) objM6051Q13;
            boolean zM6074h4 = (i6 == 256) | (i7 == 2048) | (i9 == 16384) | k93Var.m6074h(zo1Var) | k93Var.m6074h(dk4Var) | k93Var.m6074h(an4Var3) | k93Var.m6070f(y73Var5) | k93Var.m6070f(strM2880a) | k93Var.m6074h(r78VarM4225D) | k93Var.m6074h(v78Var) | k93Var.m6070f(y73VarM8835D);
            Object objM6051Q14 = k93Var.m6051Q();
            if (zM6074h4) {
                obj2 = c0769up;
            } else {
                obj2 = c0769up;
                if (objM6051Q14 != obj2) {
                    obj3 = obj2;
                    i3 = 8;
                }
                m83 m83Var = (m83) objM6051Q14;
                zM6074h = k93Var.m6074h(an4Var3);
                objM6051Q = k93Var.m6051Q();
                if (zM6074h || objM6051Q == obj3) {
                    objM6051Q = new vi3(0, an4Var3, an4.class, "retry", "retry()V", 0, (byte) 10);
                    k93Var.m6083l0(objM6051Q);
                }
                w73 w73Var4 = (w73) ((x83) objM6051Q);
                zM6074h2 = k93Var.m6074h(an4Var3);
                objM6051Q2 = k93Var.m6051Q();
                if (!zM6074h2 || objM6051Q2 == obj3) {
                    an4Var4 = an4Var3;
                    objM6051Q2 = new v84(1, an4Var4, an4.class, "setSortOrder", "setSortOrder(Lcom/skiy/lane/data/model/LibrarySortOrder;)V", 0, (byte) 4);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    an4Var4 = an4Var3;
                }
                y73 y73Var7 = (y73) ((x83) objM6051Q2);
                int i10 = i8 << 3;
                int i11 = i3 | (i10 & 112) | (i10 & 896);
                int i12 = i8 >> 6;
                qm4.m8779j(vm4Var, f, f2, w73Var, w73Var2, y73Var6, m83Var, um4Var, str, w73Var4, y73Var7, null, w73Var3, z, k93Var, i11 | (i12 & 7168) | (i12 & 57344) | (i8 & 29360128), (i5 << 6) & 8064);
                an4Var2 = an4Var4;
            }
            i3 = 8;
            obj3 = obj2;
            objM6051Q14 = new m83() { // from class: im4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj5, Object obj6) {
                    w73 w73Var5;
                    C0656rn c0656rn;
                    C0007a6 c0007a6;
                    hm4 hm4Var;
                    vp1 vp1Var;
                    C0656rn c0656rn2;
                    final um4 um4Var2 = (um4) obj5;
                    uj7 uj7Var = (uj7) obj6;
                    um4Var2.getClass();
                    uj7Var.getClass();
                    uk4 uk4Var = um4Var2.f35875a;
                    int iOrdinal = uk4Var.ordinal();
                    final byte b = 0;
                    final byte b2 = 2;
                    final byte b3 = 1;
                    final y73 y73Var8 = y73Var;
                    if (iOrdinal == 0) {
                        final y73 y73Var9 = y73Var3;
                        w73Var5 = new w73() { // from class: km4
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b4 = b2;
                                dc9 dc9Var = dc9.f5870a;
                                um4 um4Var3 = um4Var2;
                                y73 y73Var10 = y73Var9;
                                switch (b4) {
                                    case 0:
                                        y73Var10.mo37c(um4Var3.f35876b);
                                        break;
                                    case 1:
                                        y73Var10.mo37c(um4Var3.f35876b);
                                        break;
                                    default:
                                        y73Var10.mo37c(um4Var3.f35876b);
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                    } else if (iOrdinal == 1) {
                        w73Var5 = new w73() { // from class: km4
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b4 = b;
                                dc9 dc9Var = dc9.f5870a;
                                um4 um4Var3 = um4Var2;
                                y73 y73Var10 = y73Var8;
                                switch (b4) {
                                    case 0:
                                        y73Var10.mo37c(um4Var3.f35876b);
                                        break;
                                    case 1:
                                        y73Var10.mo37c(um4Var3.f35876b);
                                        break;
                                    default:
                                        y73Var10.mo37c(um4Var3.f35876b);
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                    } else {
                        if (iOrdinal != 2) {
                            fr2.m3615n();
                            return null;
                        }
                        final y73 y73Var10 = y73Var2;
                        w73Var5 = new w73() { // from class: km4
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b4 = b3;
                                dc9 dc9Var = dc9.f5870a;
                                um4 um4Var3 = um4Var2;
                                y73 y73Var11 = y73Var10;
                                switch (b4) {
                                    case 0:
                                        y73Var11.mo37c(um4Var3.f35876b);
                                        break;
                                    case 1:
                                        y73Var11.mo37c(um4Var3.f35876b);
                                        break;
                                    default:
                                        y73Var11.mo37c(um4Var3.f35876b);
                                        break;
                                }
                                return dc9Var;
                            }
                        };
                    }
                    w73 w73Var6 = w73Var5;
                    zo1 zo1Var2 = zo1Var;
                    dk4 dk4Var2 = dk4Var;
                    ef5 ef5Var2 = ef5Var;
                    uk4 uk4Var2 = uk4.f35816k;
                    if (uk4Var == uk4Var2) {
                        c0656rn = new C0656rn(zo1Var2, dk4Var2, um4Var2, y73Var8, ef5Var2, (byte) 7);
                        c0007a6 = new C0007a6(dk4Var2, um4Var2, null, (byte) 19);
                    } else {
                        c0656rn = null;
                        c0007a6 = null;
                    }
                    an4 an4Var5 = an4Var3;
                    hm4 hm4Var2 = new w73() { // from class: hm4

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f13009i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ an4 f13010j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ um4 f13011k;

                        public /* synthetic */ hm4() {
                            b = b;
                            an4Var = an4Var5;
                            um4Var = um4Var2;
                        }

                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b4 = b;
                            dc9 dc9Var = dc9.f5870a;
                            um4 um4Var3 = um4Var;
                            an4 an4Var6 = an4Var;
                            switch (b4) {
                                case 0:
                                    mg8 mg8Var = an4Var6.f1097f;
                                    if (((xk4) mg8Var.getValue()).f40513a == null) {
                                        if (um4Var3.f35875a != uk4.f35814i) {
                                            mg8Var.m7181m(null, new xk4(um4Var3, null, 2));
                                            e65.m2776G(r00.m9066R(an4Var6), null, null, new ym4(an4Var6, um4Var3, null, (byte) 0), 3);
                                        } else {
                                            mg8Var.m7181m(null, new xk4(null, jd4.m5641b(mc4.f21318H9, new Object[0]), 1));
                                        }
                                    }
                                    break;
                                default:
                                    mg8 mg8Var2 = an4Var6.f1097f;
                                    if (((xk4) mg8Var2.getValue()).f40513a == null) {
                                        mg8Var2.m7181m(null, new xk4(um4Var3, null, 2));
                                        e65.m2776G(r00.m9066R(an4Var6), null, null, new ym4(an4Var6, um4Var3, null, (byte) 1), 3);
                                    }
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    if (uk4Var == uk4Var2) {
                        hm4Var = hm4Var2;
                        vp1 vp1Var2 = new vp1(zo1Var2, dk4Var2, um4Var2, y73Var5, strM2880a, ef5Var2);
                        ef5Var2 = ef5Var2;
                        vp1Var = vp1Var2;
                    } else {
                        hm4Var = hm4Var2;
                        vp1Var = null;
                    }
                    hm4 hm4Var3 = uk4Var == uk4.f35814i ? null : new w73() { // from class: hm4

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f13009i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ an4 f13010j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ um4 f13011k;

                        public /* synthetic */ hm4() {
                            b = b;
                            an4Var = an4Var5;
                            um4Var = um4Var2;
                        }

                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            byte b4 = b;
                            dc9 dc9Var = dc9.f5870a;
                            um4 um4Var3 = um4Var;
                            an4 an4Var6 = an4Var;
                            switch (b4) {
                                case 0:
                                    mg8 mg8Var = an4Var6.f1097f;
                                    if (((xk4) mg8Var.getValue()).f40513a == null) {
                                        if (um4Var3.f35875a != uk4.f35814i) {
                                            mg8Var.m7181m(null, new xk4(um4Var3, null, 2));
                                            e65.m2776G(r00.m9066R(an4Var6), null, null, new ym4(an4Var6, um4Var3, null, (byte) 0), 3);
                                        } else {
                                            mg8Var.m7181m(null, new xk4(null, jd4.m5641b(mc4.f21318H9, new Object[0]), 1));
                                        }
                                    }
                                    break;
                                default:
                                    mg8 mg8Var2 = an4Var6.f1097f;
                                    if (((xk4) mg8Var2.getValue()).f40513a == null) {
                                        mg8Var2.m7181m(null, new xk4(um4Var3, null, 2));
                                        e65.m2776G(r00.m9066R(an4Var6), null, null, new ym4(an4Var6, um4Var3, null, (byte) 1), 3);
                                    }
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    if (nl8.m7654p0(um4Var2.f35876b)) {
                        c0656rn2 = null;
                    } else {
                        c0656rn2 = new C0656rn(r78VarM4225D, ef5Var2, um4Var2, v78Var, y73VarM8835D, (byte) 6);
                    }
                    y73Var4.mo37c(new sk4(um4Var2, uj7Var, w73Var6, c0656rn, c0007a6, hm4Var, vp1Var, hm4Var3, c0656rn2));
                    return dc9.f5870a;
                }
            };
            k93Var.m6083l0(objM6051Q14);
            m83 m83Var2 = (m83) objM6051Q14;
            zM6074h = k93Var.m6074h(an4Var3);
            objM6051Q = k93Var.m6051Q();
            if (zM6074h) {
                objM6051Q = new vi3(0, an4Var3, an4.class, "retry", "retry()V", 0, (byte) 10);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new vi3(0, an4Var3, an4.class, "retry", "retry()V", 0, (byte) 10);
                k93Var.m6083l0(objM6051Q);
            }
            w73 w73Var5 = (w73) ((x83) objM6051Q);
            zM6074h2 = k93Var.m6074h(an4Var3);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2) {
                an4Var4 = an4Var3;
                objM6051Q2 = new v84(1, an4Var4, an4.class, "setSortOrder", "setSortOrder(Lcom/skiy/lane/data/model/LibrarySortOrder;)V", 0, (byte) 4);
                k93Var.m6083l0(objM6051Q2);
            } else {
                an4Var4 = an4Var3;
                objM6051Q2 = new v84(1, an4Var4, an4.class, "setSortOrder", "setSortOrder(Lcom/skiy/lane/data/model/LibrarySortOrder;)V", 0, (byte) 4);
                k93Var.m6083l0(objM6051Q2);
            }
            y73 y73Var8 = (y73) ((x83) objM6051Q2);
            int i13 = i8 << 3;
            int i14 = i3 | (i13 & 112) | (i13 & 896);
            int i15 = i8 >> 6;
            qm4.m8779j(vm4Var, f, f2, w73Var, w73Var2, y73Var6, m83Var2, um4Var, str, w73Var5, y73Var8, null, w73Var3, z, k93Var, i14 | (i15 & 7168) | (i15 & 57344) | (i8 & 29360128), (i5 << 6) & 8064);
            an4Var2 = an4Var4;
        } else {
            k93Var.m6056W();
            an4Var2 = an4Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(f, f2, y73Var, y73Var2, y73Var3, w73Var, w73Var2, um4Var, y73Var4, an4Var2, w73Var3, z, i) { // from class: jm4

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f16428i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ float f16429j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ y73 f16430k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ y73 f16431l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ y73 f16432m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ w73 f16433n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ w73 f16434o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ um4 f16435p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ y73 f16436q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ an4 f16437r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ w73 f16438s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ boolean f16439t;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iM4828F = i15.m4828F(100663297);
                    j15.m5447c(this.f16428i, this.f16429j, this.f16430k, this.f16431l, this.f16432m, this.f16433n, this.f16434o, this.f16435p, this.f16436q, this.f16437r, this.f16438s, this.f16439t, (k93) obj5, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5448d(a68 a68Var, a68 a68Var2) {
        ac6 ac6Var = a68Var.f275a;
        int i = ac6Var.f519b;
        ac6 ac6Var2 = a68Var2.f275a;
        return i == ac6Var2.f519b && ac6Var.f522e == ac6Var2.f522e && ac6Var.f525h == ac6Var2.f525h && ac6Var.f526i == ac6Var2.f526i;
    }

    /* JADX INFO: renamed from: e */
    public static IOException m5449e(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    /* JADX INFO: renamed from: f */
    public static IOException m5450f(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return m5449e(file, iOException);
        }
        if (!parentFile.exists()) {
            return m5449e(file, iOException);
        }
        if (parentFile.isFile()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? m5449e(file, iOException) : m5449e(file, iOException);
            }
            return parentFile.canWrite() ? m5449e(file, iOException) : m5449e(file, iOException);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? m5449e(file, iOException) : m5449e(file, iOException);
        }
        return parentFile.canWrite() ? m5449e(file, iOException) : m5449e(file, iOException);
    }

    /* JADX INFO: renamed from: g */
    public static final int m5451g(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: h */
    public static final int m5452h(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    /* JADX INFO: renamed from: i */
    public static int m5453i(long j, long j2) {
        if (j == -9223372036854775807L || j2 == -9223372036854775807L) {
            return 0;
        }
        if (j2 == 0) {
            return 100;
        }
        return Math.max(0, Math.min(fh9.m3530e(j, j2), 100));
    }

    /* JADX INFO: renamed from: j */
    public static void m5454j(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m5455k(jf8 jf8Var, int i) {
        Object obj;
        jf8Var.getClass();
        int iM5451g = m5451g(jf8Var.f16170l, i, jf8Var.f16168j);
        if (iM5451g < 0 || (obj = jf8Var.f16169k[iM5451g]) == f15530y) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: l */
    public static final void m5456l(jf8 jf8Var) {
        int i = jf8Var.f16170l;
        int[] iArr = jf8Var.f16168j;
        Object[] objArr = jf8Var.f16169k;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f15530y) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        jf8Var.f16167i = false;
        jf8Var.f16170l = i2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:23:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: m */
    public static final java.lang.Object m5457m(int r6, p000.pn1 r7, java.lang.String r8) {
        /*
            boolean r0 = r7 instanceof p000.lt1
            if (r0 == 0) goto L13
            r0 = r7
            lt1 r0 = (p000.lt1) r0
            int r1 = r0.f20363p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20363p = r1
            goto L18
        L13:
            lt1 r0 = new lt1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f20362o
            int r1 = r0.f20363p
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2c
            byte r6 = r0.f20361n
            java.lang.StringBuilder r8 = r0.f20360m
            java.lang.StringBuilder r1 = r0.f20359l
            p000.yy4.m12769w(r7)
            goto L5b
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r6)
            r6 = 0
            return r6
        L33:
            p000.yy4.m12769w(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r6)
            if (r8 == 0) goto L40
            r7.append(r8)
        L40:
            r8 = r7
            r1 = r8
        L42:
            int r7 = r8.length()
            if (r6 <= r7) goto L6e
            f11 r7 = p000.tm5.f34391g
            r0.f20359l = r1
            r0.f20360m = r8
            r0.f20361n = r6
            r0.f20363p = r2
            java.lang.Object r7 = r7.mo3268s(r0)
            ap1 r4 = p000.ap1.f1423i
            if (r7 != r4) goto L5b
            return r4
        L5b:
            java.lang.String r7 = (java.lang.String) r7
            int r4 = r8.length()
            int r4 = r6 - r4
            int r5 = r7.length()
            if (r4 <= r5) goto L6a
            r4 = r5
        L6a:
            r8.append(r7, r3, r4)
            goto L42
        L6e:
            java.lang.String r7 = r1.toString()
            java.lang.String r6 = r7.substring(r3, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.j15.m5457m(int, pn1, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r8 != r6) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m5458n(int r7, p000.pn1 r8) {
        /*
            boolean r0 = r8 instanceof p000.mt1
            if (r0 == 0) goto L13
            r0 = r8
            mt1 r0 = (p000.mt1) r0
            int r1 = r0.f22749n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22749n = r1
            goto L18
        L13:
            mt1 r0 = new mt1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f22748m
            int r1 = r0.f22749n
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            ap1 r6 = p000.ap1.f1423i
            if (r1 == 0) goto L41
            if (r1 == r5) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2e
            p000.yy4.m12769w(r8)
            return r8
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            r7 = 0
            return r7
        L35:
            byte r7 = r0.f22747l
            p000.yy4.m12769w(r8)
            goto L72
        L3b:
            byte r7 = r0.f22747l
            p000.yy4.m12769w(r8)
            goto L55
        L41:
            p000.yy4.m12769w(r8)
            xf8 r8 = p000.tm5.f34392h
            r8.start()
            f11 r8 = p000.tm5.f34391g
            r0.f22747l = r7
            r0.f22749n = r5
            java.lang.Object r8 = r8.mo3268s(r0)
            if (r8 == r6) goto L83
        L55:
            java.lang.String r8 = (java.lang.String) r8
            int r1 = r8.length()
            if (r1 < r7) goto L62
            java.lang.String r7 = r8.substring(r2, r7)
            return r7
        L62:
            r1 = 32
            if (r7 > r1) goto L79
            f11 r8 = p000.tm5.f34391g
            r0.f22747l = r7
            r0.f22749n = r4
            java.lang.Object r8 = r8.mo3268s(r0)
            if (r8 == r6) goto L83
        L72:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r7 = r8.substring(r2, r7)
            return r7
        L79:
            r0.f22747l = r7
            r0.f22749n = r3
            java.lang.Object r7 = m5457m(r7, r0, r8)
            if (r7 != r6) goto L84
        L83:
            return r6
        L84:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.j15.m5458n(int, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: o */
    public static final pr3 m5459o() {
        pr3 pr3Var = f15497D;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(19.0f, 13.0f);
        vk1Var.m11048B(-6.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(-2.0f);
        vk1Var.m11061O(-6.0f);
        vk1Var.m11047A(5.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11048B(6.0f);
        vk1Var.m11060N(5.0f);
        vk1Var.m11048B(2.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(6.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f15497D = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: p */
    public static final pr3 m5460p() {
        pr3 pr3Var = f15499F;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("AutoMirrored.Filled.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(12.0f, 4.0f);
        vk1Var.m11050D(-1.41f, 1.41f);
        vk1Var.m11049C(16.17f, 11.0f);
        vk1Var.m11047A(4.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(12.17f);
        vk1Var.m11050D(-5.58f, 5.59f);
        vk1Var.m11049C(12.0f, 20.0f);
        vk1Var.m11050D(8.0f, -8.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f15499F = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: q */
    public static oz9 m5461q(Context context) {
        tt4.m10387m(context);
        return new oz9(context, new d0a());
    }

    /* JADX INFO: renamed from: r */
    public static long m5462r(de6 de6Var, long j, long j2, long j3) {
        a68 a68Var = de6Var.f5994c;
        boolean z = a68Var.equals(a68.f264l) || j2 < a68Var.f277c;
        if (de6Var.f6015x) {
            if (z || j == -9223372036854775807L) {
                if (j3 == -9223372036854775807L) {
                    j3 = SystemClock.elapsedRealtime() - a68Var.f277c;
                }
                long j4 = a68Var.f275a.f523f + ((long) (j3 * de6Var.f5998g.f39959a));
                long j5 = a68Var.f278d;
                return j5 != -9223372036854775807L ? Math.min(j4, j5) : j4;
            }
        } else if (z || j == -9223372036854775807L) {
            return a68Var.f275a.f523f;
        }
        return j;
    }

    /* JADX INFO: renamed from: s */
    public static final ob5 m5463s(ob5 ob5Var) {
        return ob5Var.mo6714D(new wp8(f15495B));
    }

    /* JADX INFO: renamed from: t */
    public static xb6 m5464t(xb6 xb6Var, xb6 xb6Var2) {
        if (xb6Var != null) {
            mw2 mw2Var = xb6Var.f40069a;
            if (xb6Var2 != null) {
                wb6 wb6Var = new wb6();
                for (int i = 0; i < mw2Var.f22858a.size(); i++) {
                    if (xb6Var2.m12077a(mw2Var.m7341b(i))) {
                        wb6Var.m11451a(mw2Var.m7341b(i));
                    }
                }
                return wb6Var.m11452b();
            }
        }
        return xb6.f40067b;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m5465u(te4 te4Var) {
        if (te4Var.f33847p == null) {
            return false;
        }
        te4 te4VarM10252u = te4Var.m10252u();
        return (te4VarM10252u != null ? te4VarM10252u.f33847p : null) == null || te4Var.f33829O.f40184b;
    }

    /* JADX INFO: renamed from: v */
    public static final ArrayList m5466v(List list, List list2, float f) {
        int iMax = Math.max(list.size(), list2.size());
        ArrayList arrayList = new ArrayList(iMax);
        for (int i = 0; i < iMax; i++) {
            arrayList.add(new bc1(jo7.m5779B(((bc1) list.get(Math.min(i, list.size() - 1))).f2457a, ((bc1) list2.get(Math.min(i, list2.size() - 1))).f2457a, f)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public static final ArrayList m5467w(ArrayList arrayList, ArrayList arrayList2, float f) {
        if (arrayList2 == null || arrayList == null) {
            return null;
        }
        int iMax = Math.max(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = new ArrayList(iMax);
        for (int i = 0; i < iMax; i++) {
            arrayList3.add(Float.valueOf(i15.m4843m(((Number) arrayList.get(Math.min(i, arrayList.size() - 1))).floatValue(), ((Number) arrayList2.get(Math.min(i, arrayList2.size() - 1))).floatValue(), f)));
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: x */
    public static final long m5468x(long j, long j2, float f) {
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0 && ((((j2 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            return k15.m5958o(j, j2, f);
        }
        return f < 0.5f ? j : j2;
    }

    /* JADX INFO: renamed from: y */
    public static de6 m5469y(de6 de6Var, de6 de6Var2, be6 be6Var, xb6 xb6Var, boolean z, c68 c68Var) {
        de6 de6VarM2354b;
        b79 b79Var;
        if (be6Var.f2559a && xb6Var.m12077a(17)) {
            d68 d68Var = c68Var.f3776a;
            d68 d68Var2 = c68Var.f3776a;
            int i = d68Var.f5602c;
            kz8 kz8Var = de6Var.f6001j;
            boolean z2 = !kz8Var.m6432l() && de6Var2.f5994c.f275a.f519b >= kz8Var.mo4336k();
            if (i >= 10 || !z2) {
                boolean z3 = !z2;
                StringBuilder sb = new StringBuilder("Invalid PlayerInfo update, old index: ");
                sb.append(de6Var.f5994c.f275a.f519b);
                sb.append(" (count=");
                sb.append(kz8Var.mo4336k());
                sb.append("), new index = ");
                sb.append(de6Var2.f5994c.f275a.f519b);
                sb.append(", sent from ");
                String str = d68Var2.f5604e;
                if (str == null) {
                    str = d68Var2.f5603d;
                }
                sb.append(str);
                sb.append(", interface version=");
                sb.append(d68Var2.f5602c);
                bv4.m1344l(sb.toString(), z3);
                de6VarM2354b = de6Var2.m2364l(kz8Var);
            } else {
                StringBuilder sbM10175r = tc5.m10175r(i, "Inconsistent update from legacy session (interface version=", "). Index ");
                sbM10175r.append(de6Var2.f5994c.f275a.f519b);
                sbM10175r.append(" is out of bounds of timeline (size=");
                sbM10175r.append(kz8Var.mo4336k());
                sbM10175r.append("). Discarding stale timeline to prevent crash.");
                C0863x8.m11952a0("MediaUtils", sbM10175r.toString());
                de6VarM2354b = de6Var2.m2364l(kz8.f18868a);
            }
        } else {
            de6VarM2354b = de6Var2;
        }
        if (be6Var.f2560b && xb6Var.m12077a(30)) {
            de6VarM2354b = de6VarM2354b.m2354b(de6Var.f5990F);
        }
        if (!z || de6Var2.f6005n != 0.0f) {
            return de6VarM2354b;
        }
        float f = de6Var.f6006o;
        t86 t86Var = de6VarM2354b.f5992a;
        int i2 = de6VarM2354b.f5993b;
        a68 a68Var = de6VarM2354b.f5994c;
        ac6 ac6Var = de6VarM2354b.f5995d;
        ac6 ac6Var2 = de6VarM2354b.f5996e;
        int i3 = de6VarM2354b.f5997f;
        x86 x86Var = de6VarM2354b.f5998g;
        int i4 = de6VarM2354b.f5999h;
        boolean z4 = de6VarM2354b.f6000i;
        kz8 kz8Var2 = de6VarM2354b.f6001j;
        int i5 = de6VarM2354b.f6002k;
        nj9 nj9Var = de6VarM2354b.f6003l;
        w45 w45Var = de6VarM2354b.f6004m;
        float f2 = de6VarM2354b.f6005n;
        int i6 = de6VarM2354b.f6007p;
        k90 k90Var = de6VarM2354b.f6008q;
        rt1 rt1Var = de6VarM2354b.f6009r;
        f52 f52Var = de6VarM2354b.f6010s;
        int i7 = de6VarM2354b.f6011t;
        boolean z5 = de6VarM2354b.f6012u;
        boolean z6 = de6VarM2354b.f6013v;
        int i8 = de6VarM2354b.f6014w;
        boolean z7 = de6VarM2354b.f6015x;
        boolean z8 = de6VarM2354b.f6016y;
        int i9 = de6VarM2354b.f6017z;
        int i10 = de6VarM2354b.f5985A;
        w45 w45Var2 = de6VarM2354b.f5986B;
        long j = de6VarM2354b.f5987C;
        long j2 = de6VarM2354b.f5988D;
        long j3 = de6VarM2354b.f5989E;
        b79 b79Var2 = de6VarM2354b.f5990F;
        i69 i69Var = de6VarM2354b.f5991G;
        if (!kz8Var2.m6432l()) {
            b79Var = b79Var2;
            boolean z9 = a68Var.f275a.f519b < kz8Var2.mo4336k();
            du4.m2560t(z9);
            return new de6(t86Var, i2, a68Var, ac6Var, ac6Var2, i3, x86Var, i4, z4, nj9Var, kz8Var2, i5, w45Var, f2, f, k90Var, i6, rt1Var, f52Var, i7, z5, z6, i8, i9, i10, z7, z8, w45Var2, j, j2, j3, b79Var, i69Var);
        }
        b79Var = b79Var2;
        du4.m2560t(z9);
        return new de6(t86Var, i2, a68Var, ac6Var, ac6Var2, i3, x86Var, i4, z4, nj9Var, kz8Var2, i5, w45Var, f2, f, k90Var, i6, rt1Var, f52Var, i7, z5, z6, i8, i9, i10, z7, z8, w45Var2, j, j2, j3, b79Var, i69Var);
    }

    /* JADX INFO: renamed from: z */
    public static final ob5 m5470z(ob5 ob5Var) {
        return ob5Var.mo6714D(new wp8(f15496C));
    }
}
