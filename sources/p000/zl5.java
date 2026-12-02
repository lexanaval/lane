package p000;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.util.DisplayMetrics;
import android.view.inputmethod.HandwritingGesture;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.LockSupport;
import java.util.function.DoubleUnaryOperator;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zl5 {

    /* JADX INFO: renamed from: A */
    public static final kt2[] f43539A;

    /* JADX INFO: renamed from: y */
    public static final kt2 f43564y;

    /* JADX INFO: renamed from: z */
    public static final kt2 f43565z;

    /* JADX INFO: renamed from: a */
    public static final bh1 f43540a = new bh1(-345152129, false, new dh1((byte) 17));

    /* JADX INFO: renamed from: b */
    public static final bh1 f43541b = new bh1(-1156388849, false, new dh1((byte) 18));

    /* JADX INFO: renamed from: c */
    public static final bh1 f43542c = new bh1(544927841, false, new hm0((byte) 27));

    /* JADX INFO: renamed from: d */
    public static final bh1 f43543d = new bh1(-1283558853, false, new kh1((byte) 27));

    /* JADX INFO: renamed from: e */
    public static final bh1 f43544e = new bh1(-1294404374, false, new lh1((byte) 7));

    /* JADX INFO: renamed from: f */
    public static final bh1 f43545f = new bh1(1833863424, false, new nh1((byte) 13));

    /* JADX INFO: renamed from: g */
    public static final bh1 f43546g = new bh1(-2114410558, false, new nh1((byte) 14));

    /* JADX INFO: renamed from: h */
    public static final bh1 f43547h = new bh1(-1796090311, false, new nh1((byte) 15));

    /* JADX INFO: renamed from: i */
    public static final bh1 f43548i = new bh1(758527664, false, new nh1((byte) 16));

    /* JADX INFO: renamed from: j */
    public static final bh1 f43549j = new bh1(364123825, false, new nh1((byte) 17));

    /* JADX INFO: renamed from: k */
    public static final bh1 f43550k = new bh1(-144454439, false, new nh1((byte) 18));

    /* JADX INFO: renamed from: l */
    public static final bh1 f43551l = new bh1(-412576793, false, new nh1((byte) 19));

    /* JADX INFO: renamed from: m */
    public static final bh1 f43552m = new bh1(311092536, false, new nh1((byte) 20));

    /* JADX INFO: renamed from: n */
    public static final bh1 f43553n = new bh1(-1644921412, false, new nh1((byte) 21));

    /* JADX INFO: renamed from: o */
    public static final bh1 f43554o = new bh1(89298166, false, new nh1((byte) 22));

    /* JADX INFO: renamed from: p */
    public static final j56 f43555p = new j56(null, new t46());

    /* JADX INFO: renamed from: q */
    public static final zl9 f43556q = new zl9(0.31006f, 0.31616f);

    /* JADX INFO: renamed from: r */
    public static final zl9 f43557r = new zl9(0.34567f, 0.3585f);

    /* JADX INFO: renamed from: s */
    public static final zl9 f43558s = new zl9(0.32168f, 0.33767f);

    /* JADX INFO: renamed from: t */
    public static final zl9 f43559t = new zl9(0.31271f, 0.32902f);

    /* JADX INFO: renamed from: u */
    public static final float[] f43560u = {0.964212f, 1.0f, 0.825188f};

    /* JADX INFO: renamed from: v */
    public static final mr7 f43561v = new mr7();

    /* JADX INFO: renamed from: w */
    public static final kj7 f43562w = new kj7((byte) 5);

    /* JADX INFO: renamed from: x */
    public static final Object f43563x = new Object();

    static {
        kt2 kt2Var = new kt2(1L, "CLIENT_TELEMETRY");
        f43564y = kt2Var;
        kt2 kt2Var2 = new kt2(1L, "CLIENT_NOTIFICATION_TELEMETRY");
        f43565z = kt2Var2;
        f43539A = new kt2[]{kt2Var, kt2Var2};
    }

    /* JADX INFO: renamed from: A */
    public static void m13001A(p79 p79Var, long j, int i) {
        boolean zM2611d = dx8.m2611d(j);
        rt8 rt8Var = rt8.f31130i;
        if (zM2611d) {
            vv8 vv8Var = p79Var.f26926a;
            xu2 xu2Var = p79Var.f26927b;
            vv8Var.f37686b.m10795a().m3129v();
            us8 us8Var = vv8Var.f37686b;
            us8Var.f36098r = null;
            p79Var.m8333l(us8Var);
            vv8Var.m11141a(xu2Var, true, rt8Var);
            vv8Var.m11145e(true);
            vv8Var.m11144d(vv8Var.f37686b.f36093m);
            return;
        }
        long jM8328e = p79Var.m8328e(j);
        vv8 vv8Var2 = p79Var.f26926a;
        xu2 xu2Var2 = p79Var.f26927b;
        vv8Var2.f37686b.m10795a().m3129v();
        us8 us8Var2 = vv8Var2.f37686b;
        int i2 = (int) (jM8328e >> 32);
        int i3 = (int) (jM8328e & 4294967295L);
        j81 j81Var = us8Var2.f36091k;
        if (i2 >= i3) {
            fr2.m3618q(tc5.m10167j(i2, i3, "Do not set reversed or empty range: ", " > "));
            return;
        }
        us8Var2.f36098r = new ox5(new gw8(i), new dx8(qr4.m8900c(nv4.m7752k(i2, 0, j81Var.length()), nv4.m7752k(i3, 0, j81Var.length()))));
        vv8Var2.m11141a(xu2Var2, true, rt8Var);
        vv8Var2.m11145e(true);
        vv8Var2.m11144d(vv8Var2.f37686b.f36093m);
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m13002B(long j) {
        return (j & 2) != 0;
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m13003C(long j) {
        return (j & 1) != 0;
    }

    /* JADX INFO: renamed from: D */
    public static List m13004D(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    /* JADX INFO: renamed from: E */
    public static List m13005E(Object... objArr) {
        if (objArr.length <= 0) {
            return wn2.f38991i;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: F */
    public static ArrayList m13006F(Object... objArr) {
        return r00.m9055G(objArr);
    }

    /* JADX INFO: renamed from: G */
    public static List m13007G(Object obj) {
        return obj != null ? m13004D(obj) : wn2.f38991i;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0078  */
    /* JADX WARN: Code duplicated, block: B:19:0x007e  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:33:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:62:0x017d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a5 -> B:23:0x00aa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: H */
    public static final java.lang.Object m13008H(p000.C0458mb r24, p000.C0606qb r25, p000.pn1 r26) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zl5.m13008H(mb, qb, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: I */
    public static final jr3 m13009I(jr3 jr3Var, boolean z) {
        if (!z) {
            return jr3Var;
        }
        j11 j11VarMo2382T = jr3Var.mo2382T();
        return (j11VarMo2382T.mo5431k(0L, oz1.f26502b) || j11VarMo2382T.mo5431k(0L, oz1.f26501a)) ? AbstractC0021ak.m338g(new ue7(new i33(jr3Var.mo2382T())), jr3Var.getFileSystem()) : jr3Var;
    }

    /* JADX INFO: renamed from: J */
    public static ArrayList m13010J(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new d00(objArr, true));
    }

    /* JADX INFO: renamed from: K */
    public static final ob5 m13011K(ob5 ob5Var, yj5 yj5Var, ck5 ck5Var) {
        return ob5Var.mo6714D(new dk5(yj5Var, ck5Var));
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ ob5 m13012L(ob5 ob5Var, yj5 yj5Var) {
        return m13011K(ob5Var, yj5Var, null);
    }

    /* JADX INFO: renamed from: M */
    public static final List m13013M(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : m13004D(list.get(0));
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: N */
    public static void m13014N(long j, C0699st c0699st, boolean z, j17 j17Var) {
        if (z) {
            j = fy5.m3827p(j, c0699st);
        }
        int i = (int) (4294967295L & j);
        j17Var.mo37c(new le3(new ql2[]{new n68(i, i), new z32(dx8.m2612e(j), 0)}));
    }

    /* JADX INFO: renamed from: O */
    public static final void m13015O(int i, int i2) {
        if (i2 < 0) {
            fr2.m3618q(tc5.m10168k(i2, "fromIndex (0) is greater than toIndex (", ")."));
        } else {
            if (i2 <= i) {
                return;
            }
            fr2.m3616o(tc5.m10169l("toIndex (", i2, ") is greater than size (", i, ")."));
        }
    }

    /* JADX INFO: renamed from: P */
    public static final Object m13016P(qo1 qo1Var, m83 m83Var) throws Throwable {
        gr2 gr2VarM13153a;
        qo1 qo1VarM11866t;
        long jMo4262f0;
        po1 po1Var = fv7.f10078I;
        so1 so1Var = (so1) qo1Var.mo89O(po1Var);
        tn2 tn2Var = tn2.f34412i;
        if (so1Var == null) {
            gr2VarM13153a = zx8.m13153a();
            qo1VarM11866t = C0860x5.m11866t(tn2Var, qo1Var.mo88J(gr2VarM13153a), true);
            f22 f22Var = p92.f26968a;
            if (qo1VarM11866t != f22Var && qo1VarM11866t.mo89O(po1Var) == null) {
                qo1VarM11866t = qo1VarM11866t.mo88J(f22Var);
            }
        } else {
            gr2VarM13153a = (gr2) zx8.f44065a.get();
            qo1VarM11866t = C0860x5.m11866t(tn2Var, qo1Var, true);
            f22 f22Var2 = p92.f26968a;
            if (qo1VarM11866t != f22Var2 && qo1VarM11866t.mo89O(po1Var) == null) {
                qo1VarM11866t = qo1VarM11866t.mo88J(f22Var2);
            }
        }
        dy0 dy0Var = new dy0(qo1VarM11866t, Thread.currentThread(), gr2VarM13153a);
        dy0Var.m2186s0(cp1.f4894i, dy0Var, m83Var);
        gr2 gr2Var = dy0Var.f6888n;
        if (gr2Var != null) {
            int i = gr2.f11673n;
            gr2Var.m4261e0(false);
        }
        while (true) {
            if (gr2Var != null) {
                try {
                    jMo4262f0 = gr2Var.mo4262f0();
                } catch (Throwable th) {
                    if (gr2Var != null) {
                        int i2 = gr2.f11673n;
                        gr2Var.m4259c0(false);
                    }
                    throw th;
                }
            } else {
                jMo4262f0 = Long.MAX_VALUE;
            }
            if (dy0Var.m887b0()) {
                break;
            }
            LockSupport.parkNanos(dy0Var, jMo4262f0);
            if (Thread.interrupted()) {
                dy0Var.m867D(new InterruptedException());
            }
        }
        if (gr2Var != null) {
            int i3 = gr2.f11673n;
            gr2Var.m4259c0(false);
        }
        Object objM330H = AbstractC0021ak.m330H(dy0Var.m882W());
        of1 of1Var = objM330H instanceof of1 ? (of1) objM330H : null;
        if (of1Var == null) {
            return objM330H;
        }
        throw of1Var.f25289a;
    }

    /* JADX INFO: renamed from: Q */
    public static void m13017Q() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: R */
    public static void m13018R() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX INFO: renamed from: S */
    public static ob1 m13019S(C0765ul c0765ul) {
        int width = c0765ul.f35826a.getWidth();
        int height = c0765ul.f35826a.getHeight();
        int[] iArr = new int[width * height];
        c0765ul.m10744b(iArr, 0, 0, width, height, width);
        return new ob1(width, height, width, iArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T */
    public static final Object m13020T(qo1 qo1Var, Object obj, Object obj2, m83 m83Var, nn1 nn1Var) throws Throwable {
        x71 x71Var;
        Object objM11781R;
        Object objMo5o;
        if (nn1Var instanceof x71) {
            x71Var = (x71) nn1Var;
            int i = x71Var.f39866p;
            if ((i & Integer.MIN_VALUE) != 0) {
                x71Var.f39866p = i - Integer.MIN_VALUE;
            } else {
                x71Var = new x71(nn1Var);
            }
        } else {
            x71Var = new x71(nn1Var);
        }
        Object obj3 = x71Var.f39865o;
        int i2 = x71Var.f39866p;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj4 = x71Var.f39864n;
            qo1 qo1Var2 = x71Var.f39863m;
            try {
                yy4.m12769w(obj3);
                objM11781R = obj4;
                qo1Var = qo1Var2;
                x11.m11773J(qo1Var, objM11781R);
                return obj3;
            } catch (Throwable th) {
                objM11781R = obj4;
                qo1Var = qo1Var2;
                th = th;
                x11.m11773J(qo1Var, objM11781R);
                throw th;
            }
        }
        yy4.m12769w(obj3);
        objM11781R = x11.m11781R(qo1Var, obj2);
        try {
            x71Var.f39862l = obj;
            x71Var.f39863m = qo1Var;
            x71Var.f39864n = objM11781R;
            x71Var.f39866p = 1;
            uf8 uf8Var = new uf8(x71Var, qo1Var);
            if (m83Var == null) {
                objMo5o = iz1.m5352V(m83Var, obj, uf8Var);
            } else {
                o99.m7877w(2, m83Var);
                objMo5o = m83Var.mo5o(obj, uf8Var);
            }
            obj3 = objMo5o;
            Object obj5 = ap1.f1423i;
            if (obj3 == obj5) {
                return obj5;
            }
            x11.m11773J(qo1Var, objM11781R);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            x11.m11773J(qo1Var, objM11781R);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX INFO: renamed from: U */
    public static final vm4 m13021U(vm4 vm4Var, sm4 sm4Var) {
        Comparator j70Var;
        List list;
        String lowerCase;
        String string;
        List<um4> list2 = vm4Var.f37279a;
        list2.getClass();
        sm4Var.getClass();
        if (list2.size() < 2) {
            list = list2;
        } else {
            int iOrdinal = sm4Var.ordinal();
            if (iOrdinal == 0) {
                j70Var = new j70(new c03((byte) 29), (byte) 9);
            } else if (iOrdinal == 1) {
                j70Var = new vk4((byte) 0);
            } else if (iOrdinal == 2) {
                j70Var = new c03((byte) 26);
            } else {
                if (iOrdinal != 3) {
                    fr2.m3615n();
                    return null;
                }
                j70Var = new j70(new c03((byte) 27), (byte) 3);
            }
            j70 j70Var2 = new j70(new j70(new j70(new j70(new j70(new ef1(new j70(new c03((byte) 28), (byte) 10), j70Var), (byte) 4), (byte) 5), (byte) 6), (byte) 7), (byte) 8);
            ArrayList arrayList = new ArrayList(yb1.m12566V(list2, 10));
            for (um4 um4Var : list2) {
                String string2 = nl8.m7639L0(um4Var.f35877c).toString();
                Locale locale = Locale.ROOT;
                String lowerCase2 = string2.toLowerCase(locale);
                lowerCase2.getClass();
                String str = um4Var.f35882h;
                if (str == null || (string = nl8.m7639L0(str).toString()) == null) {
                    lowerCase = null;
                } else {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        lowerCase = string.toLowerCase(locale);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                }
                arrayList.add(new rm4(um4Var, lowerCase2, lowerCase));
            }
            List listM12032L0 = xb1.m12032L0(arrayList, j70Var2);
            ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12032L0, 10));
            Iterator it = listM12032L0.iterator();
            while (it.hasNext()) {
                arrayList2.add(((rm4) it.next()).f30743a);
            }
            list = arrayList2;
        }
        return vm4.m11077a(vm4Var, list, null, sm4Var, false, 46);
    }

    /* JADX INFO: renamed from: a */
    public static final void m13022a(int i, w73 w73Var, k93 k93Var) {
        w73Var.getClass();
        k93Var.m6067d0(1861373042);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            b04.m763a((i2 << 3) & 112, 1, w73Var, k93Var, false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0202fd((byte) 1, i, w73Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m13023b(int i, w73 w73Var, k93 k93Var, boolean z) {
        w73Var.getClass();
        k93Var.m6067d0(-476256828);
        int i2 = (k93Var.m6072g(z) ? 4 : 2) | i | (k93Var.m6074h(w73Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            b04.m763a(i2 & 126, 0, w73Var, k93Var, z);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ap0(z, w73Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x035b  */
    /* JADX INFO: renamed from: c */
    public static final void m13024c(jk4 jk4Var, w73 w73Var, y73 y73Var, hm2 hm2Var, gs1 gs1Var, id0 id0Var, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        hm2 hm2Var2;
        gs1 gs1Var2;
        id0 id0Var2;
        int i3;
        final hm2 hm2Var3;
        gs1 gs1Var3;
        Object c0533oc;
        hm2 hm2Var4;
        k93 k93Var2;
        hm2 hm2Var5;
        hm2 hm2Var6;
        hm2 hm2Var7;
        k93 k93Var3 = k93Var;
        jk4Var.getClass();
        String str = jk4Var.f16351a;
        w73Var.getClass();
        y73Var.getClass();
        k93Var3.m6067d0(1783623504);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var3.m6070f(jk4Var) : k93Var3.m6074h(jk4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var3.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var3.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var3.m6074h(w73Var2) ? 1048576 : 524288;
        }
        if (k93Var3.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            k93Var3.m6058Y();
            int i4 = i & 1;
            C0769up c0769up = ti1.f33974a;
            if (i4 == 0 || k93Var3.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var3);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                hm2 hm2Var8 = (hm2) x11.m11772I(fk7.m3566a(hm2.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var3), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var3);
                boolean zM6070f = k93Var3.m6070f(null) | k93Var3.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var3.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = ov6.m8183k(gs1.class, qx7VarM1626a, null, null, k93Var3);
                }
                gs1 gs1Var4 = (gs1) objM6051Q;
                qx7 qx7VarM1626a2 = c84.m1626a(k93Var3);
                boolean zM6070f2 = k93Var3.m6070f(null) | k93Var3.m6070f(qx7VarM1626a2);
                Object objM6051Q2 = k93Var3.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var3);
                }
                id0Var2 = (id0) objM6051Q2;
                i3 = i2 & (-523265);
                hm2Var3 = hm2Var8;
                gs1Var3 = gs1Var4;
            } else {
                k93Var3.m6056W();
                gs1Var3 = gs1Var;
                id0Var2 = id0Var;
                i3 = i2 & (-523265);
                hm2Var3 = hm2Var;
            }
            k93Var3.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(hm2Var3.f13004c, k93Var3, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(id0Var2.f14322p, k93Var3, 0);
            ef5 ef5VarM3832u3 = fy5.m3832u(gs1Var3.f11704b, k93Var3, 0);
            boolean zM6070f3 = k93Var3.m6070f(hm2Var3) | k93Var3.m6070f(str);
            Object objM6051Q3 = k93Var3.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up) {
                objM6051Q3 = i15.m4847q(Boolean.TRUE);
                k93Var3.m6083l0(objM6051Q3);
            }
            final ef5 ef5Var = (ef5) objM6051Q3;
            boolean zM6074h = k93Var3.m6074h(hm2Var3) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && k93Var3.m6074h(jk4Var)));
            Object objM6051Q4 = k93Var3.m6051Q();
            if (zM6074h || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0905yd(hm2Var3, jk4Var, null, (byte) 16);
                k93Var3.m6083l0(objM6051Q4);
            }
            ni0.m7558l(hm2Var3, str, (m83) objM6051Q4, k93Var3);
            boolean zM6070f4 = k93Var3.m6070f(ef5Var) | k93Var3.m6074h(hm2Var3);
            Object objM6051Q5 = k93Var3.m6051Q();
            if (zM6070f4 || objM6051Q5 == c0769up) {
                final byte b = 0;
                objM6051Q5 = new y73() { // from class: ul2
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        Object value;
                        String lowerCase;
                        Object value2;
                        Object value3;
                        Object value4;
                        byte b2 = b;
                        hm2 hm2Var9 = hm2Var3;
                        ef5 ef5Var2 = ef5Var;
                        switch (b2) {
                            case 0:
                                ((x92) obj).getClass();
                                return new f90(ef5Var2, hm2Var9, (byte) 4);
                            default:
                                b45 b45Var = (b45) obj;
                                b45Var.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    cq1 cq1Var = hm2Var9.f13003b;
                                    mg8 mg8Var = cq1Var.f4938g;
                                    if (cq1Var.m2046b()) {
                                        cq1Var.f4941j++;
                                        xf8 xf8Var = cq1Var.f4944m;
                                        if (xf8Var != null) {
                                            xf8Var.mo895i(null);
                                        }
                                        cq1Var.f4944m = null;
                                        do {
                                            value = mg8Var.getValue();
                                        } while (!mg8Var.m7179k(value, fm2.m3578a((fm2) value, null, null, null, false, null, null, false, null, 127)));
                                        if (C0823w5.m11384u(b45Var)) {
                                            lowerCase = "image/gif";
                                        } else {
                                            lowerCase = nl8.m7639L0(nl8.m7634G0(b45Var.f2060b, ';')).toString().toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                        }
                                        if (r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"}).contains(lowerCase)) {
                                            byte[] bArr = b45Var.f2059a;
                                            if (bArr.length == 0 || bArr.length >= 5242880) {
                                                do {
                                                    value2 = mg8Var.getValue();
                                                } while (!mg8Var.m7179k(value2, fm2.m3578a((fm2) value2, null, null, null, false, jd4.m5641b(mc4.f21560Xb, new Object[0]), null, false, null, 479)));
                                            } else {
                                                b45 b45Var2 = new b45(Arrays.copyOf(bArr, bArr.length), lowerCase);
                                                if (C0823w5.m11384u(b45Var2)) {
                                                    long j = cq1Var.f4940i;
                                                    long j2 = cq1Var.f4941j;
                                                    ox5 ox5Var = cq1Var.f4942k;
                                                    do {
                                                        value3 = mg8Var.getValue();
                                                    } while (!mg8Var.m7179k(value3, fm2.m3578a((fm2) value3, null, null, null, false, null, null, true, null, 95)));
                                                    xf8 xf8VarM2776G = e65.m2776G(cq1Var.f4933b, null, cp1.f4895j, new C0758ue(cq1Var, j, ox5Var, j2, b45Var2, (nn1) null, (byte) 4), 1);
                                                    cq1Var.f4944m = xf8VarM2776G;
                                                    xf8VarM2776G.start();
                                                } else {
                                                    do {
                                                        value4 = mg8Var.getValue();
                                                    } while (!mg8Var.m7179k(value4, fm2.m3578a((fm2) value4, null, null, b45Var2, false, null, null, false, null, 87)));
                                                }
                                            }
                                        } else {
                                            cq1Var.m2052h();
                                        }
                                    }
                                }
                                return dc9.f5870a;
                        }
                    }
                };
                k93Var3.m6083l0(objM6051Q5);
            }
            ni0.m7547f(hm2Var3, str, (y73) objM6051Q5, k93Var3);
            boolean zM6070f5 = k93Var3.m6070f(ef5Var) | k93Var3.m6074h(hm2Var3);
            Object objM6051Q6 = k93Var3.m6051Q();
            if (zM6070f5 || objM6051Q6 == c0769up) {
                final byte b2 = 1;
                objM6051Q6 = new y73() { // from class: ul2
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        Object value;
                        String lowerCase;
                        Object value2;
                        Object value3;
                        Object value4;
                        byte b3 = b2;
                        hm2 hm2Var9 = hm2Var3;
                        ef5 ef5Var2 = ef5Var;
                        switch (b3) {
                            case 0:
                                ((x92) obj).getClass();
                                return new f90(ef5Var2, hm2Var9, (byte) 4);
                            default:
                                b45 b45Var = (b45) obj;
                                b45Var.getClass();
                                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                                    cq1 cq1Var = hm2Var9.f13003b;
                                    mg8 mg8Var = cq1Var.f4938g;
                                    if (cq1Var.m2046b()) {
                                        cq1Var.f4941j++;
                                        xf8 xf8Var = cq1Var.f4944m;
                                        if (xf8Var != null) {
                                            xf8Var.mo895i(null);
                                        }
                                        cq1Var.f4944m = null;
                                        do {
                                            value = mg8Var.getValue();
                                        } while (!mg8Var.m7179k(value, fm2.m3578a((fm2) value, null, null, null, false, null, null, false, null, 127)));
                                        if (C0823w5.m11384u(b45Var)) {
                                            lowerCase = "image/gif";
                                        } else {
                                            lowerCase = nl8.m7639L0(nl8.m7634G0(b45Var.f2060b, ';')).toString().toLowerCase(Locale.ROOT);
                                            lowerCase.getClass();
                                        }
                                        if (r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif"}).contains(lowerCase)) {
                                            byte[] bArr = b45Var.f2059a;
                                            if (bArr.length == 0 || bArr.length >= 5242880) {
                                                do {
                                                    value2 = mg8Var.getValue();
                                                } while (!mg8Var.m7179k(value2, fm2.m3578a((fm2) value2, null, null, null, false, jd4.m5641b(mc4.f21560Xb, new Object[0]), null, false, null, 479)));
                                            } else {
                                                b45 b45Var2 = new b45(Arrays.copyOf(bArr, bArr.length), lowerCase);
                                                if (C0823w5.m11384u(b45Var2)) {
                                                    long j = cq1Var.f4940i;
                                                    long j2 = cq1Var.f4941j;
                                                    ox5 ox5Var = cq1Var.f4942k;
                                                    do {
                                                        value3 = mg8Var.getValue();
                                                    } while (!mg8Var.m7179k(value3, fm2.m3578a((fm2) value3, null, null, null, false, null, null, true, null, 95)));
                                                    xf8 xf8VarM2776G = e65.m2776G(cq1Var.f4933b, null, cp1.f4895j, new C0758ue(cq1Var, j, ox5Var, j2, b45Var2, (nn1) null, (byte) 4), 1);
                                                    cq1Var.f4944m = xf8VarM2776G;
                                                    xf8VarM2776G.start();
                                                } else {
                                                    do {
                                                        value4 = mg8Var.getValue();
                                                    } while (!mg8Var.m7179k(value4, fm2.m3578a((fm2) value4, null, null, b45Var2, false, null, null, false, null, 87)));
                                                }
                                            }
                                        } else {
                                            cq1Var.m2052h();
                                        }
                                    }
                                }
                                return dc9.f5870a;
                        }
                    }
                };
                k93Var3.m6083l0(objM6051Q6);
            }
            y73 y73Var2 = (y73) objM6051Q6;
            boolean zM6070f6 = k93Var3.m6070f(ef5Var) | k93Var3.m6074h(hm2Var3);
            Object objM6051Q7 = k93Var3.m6051Q();
            if (zM6070f6 || objM6051Q7 == c0769up) {
                objM6051Q7 = new ee1(ef5Var, hm2Var3, (byte) 11);
                k93Var3.m6083l0(objM6051Q7);
            }
            w73 w73Var3 = (w73) objM6051Q7;
            t07 t07Var = (t07) ef5VarM3832u2.getValue();
            Long lValueOf = t07Var != null ? Long.valueOf(t07Var.f33185b) : null;
            int i5 = i3 >> 12;
            gs1 gs1Var5 = gs1Var3;
            int i6 = i3;
            w73 w73VarM6960u = lq4.m6960u(gs1Var5, y73Var2, w73Var3, lValueOf, k93Var3, 8);
            gs1Var2 = gs1Var5;
            boolean zM6074h2 = k93Var3.m6074h(gs1Var2) | k93Var3.m6074h(hm2Var3) | ((i6 & 896) == 256) | ((i6 & 112) == 32);
            Object objM6051Q8 = k93Var3.m6051Q();
            if (zM6074h2 || objM6051Q8 == c0769up) {
                hm2Var4 = hm2Var3;
                k93Var2 = k93Var;
                c0533oc = new C0533oc(gs1Var2, hm2Var4, y73Var, w73Var, (byte) 13);
                k93Var2.m6083l0(c0533oc);
            } else {
                hm2Var4 = hm2Var3;
                k93Var2 = k93Var3;
                c0533oc = objM6051Q8;
            }
            w73 w73Var4 = (w73) c0533oc;
            if (((b45) ef5VarM3832u3.getValue()) != null) {
                k93Var3 = k93Var2;
                hm2Var5 = hm2Var4;
                k93Var3.m6065c0(-1405317678);
                k93Var3.m6090p(false);
            } else {
                jk4 jk4Var2 = ((fm2) ef5VarM3832u.getValue()).f9582a;
                if (z14.m12812k(jk4Var2 != null ? jk4Var2.f16351a : null, str)) {
                    k93Var2.m6065c0(-1406008637);
                    String str2 = jk4Var.f16352b;
                    String str3 = ((fm2) ef5VarM3832u.getValue()).f9583b;
                    boolean zM6074h3 = k93Var2.m6074h(hm2Var4);
                    Object objM6051Q9 = k93Var2.m6051Q();
                    if (zM6074h3 || objM6051Q9 == c0769up) {
                        objM6051Q9 = new w52(1, hm2Var4, hm2.class, "setName", "setName(Ljava/lang/String;)V", 0, (byte) 4);
                        k93Var2.m6083l0(objM6051Q9);
                    }
                    y73 y73Var3 = (y73) ((x83) objM6051Q9);
                    String str4 = ((fm2) ef5VarM3832u.getValue()).f9584c;
                    boolean zM6074h4 = k93Var2.m6074h(hm2Var4);
                    Object objM6051Q10 = k93Var2.m6051Q();
                    if (zM6074h4 || objM6051Q10 == c0769up) {
                        objM6051Q10 = new w52(1, hm2Var4, hm2.class, "setDescription", "setDescription(Ljava/lang/String;)V", 0, (byte) 5);
                        k93Var2.m6083l0(objM6051Q10);
                    }
                    y73 y73Var4 = (y73) ((x83) objM6051Q10);
                    b45 b45Var = ((fm2) ef5VarM3832u.getValue()).f9585d;
                    byte[] bArr = b45Var != null ? b45Var.f2059a : null;
                    b45 b45Var2 = ((fm2) ef5VarM3832u.getValue()).f9585d;
                    boolean z = b45Var2 != null && b45Var2.f2061c;
                    boolean zM3579b = ((fm2) ef5VarM3832u.getValue()).m3579b();
                    boolean z2 = ((fm2) ef5VarM3832u.getValue()).f9586e;
                    String str5 = ((fm2) ef5VarM3832u.getValue()).f9587f;
                    boolean zM6074h5 = k93Var2.m6074h(hm2Var4);
                    Object objM6051Q11 = k93Var2.m6051Q();
                    if (zM6074h5 || objM6051Q11 == c0769up) {
                        hm2Var7 = hm2Var4;
                        objM6051Q11 = new e60(0, hm2Var7, hm2.class, "applyChanges", "applyChanges()V", 0, (byte) 27);
                        k93Var2.m6083l0(objM6051Q11);
                    } else {
                        hm2Var7 = hm2Var4;
                    }
                    w73 w73Var5 = (w73) ((x83) objM6051Q11);
                    k93 k93Var4 = k93Var2;
                    hm2Var5 = hm2Var7;
                    em2.m3018e(str2, str3, y73Var3, str4, y73Var4, bArr, z, w73VarM6960u, zM3579b, z2, str5, w73Var4, w73Var5, ((fm2) ef5VarM3832u.getValue()).f9588g != null, w73Var4, k93Var4, 0);
                    k93Var3 = k93Var4;
                    k93Var3.m6090p(false);
                } else {
                    k93Var3 = k93Var2;
                    hm2Var5 = hm2Var4;
                    k93Var3.m6065c0(-1405317678);
                    k93Var3.m6090p(false);
                }
            }
            ua3 ua3Var = ((fm2) ef5VarM3832u.getValue()).f9590i;
            boolean zM6074h6 = k93Var3.m6074h(hm2Var5);
            Object objM6051Q12 = k93Var3.m6051Q();
            if (zM6074h6 || objM6051Q12 == c0769up) {
                hm2Var6 = hm2Var5;
                objM6051Q12 = new e60(0, hm2Var6, hm2.class, "dismissGifPaywall", "dismissGifPaywall()V", 0, (byte) 28);
                k93Var3.m6083l0(objM6051Q12);
            } else {
                hm2Var6 = hm2Var5;
            }
            C0860x5.m11851d(ua3Var, (w73) ((x83) objM6051Q12), w73Var2, k93Var3, 8 | (i5 & 896));
            hm2Var2 = hm2Var6;
        } else {
            k93Var3.m6056W();
            hm2Var2 = hm2Var;
            gs1Var2 = gs1Var;
            id0Var2 = id0Var;
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new yg1(jk4Var, w73Var, y73Var, hm2Var2, gs1Var2, id0Var2, w73Var2, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x013b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0143  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0151  */
    /* JADX WARN: Code duplicated, block: B:76:0x015d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0182  */
    /* JADX WARN: Code duplicated, block: B:80:0x0189  */
    /* JADX WARN: Code duplicated, block: B:82:0x0198  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c9  */
    /* JADX INFO: renamed from: d */
    public static C0765ul m13025d(int i, int i2, int i3, int i4) {
        ColorSpace rgb;
        String str;
        float[] fArrM13048a;
        i79 i79Var;
        byte b;
        ir7 ir7Var;
        float[] fArr;
        ColorSpace rgb2;
        ColorSpace.Rgb rgb3;
        ColorSpace colorSpace;
        int i5 = (i4 & 4) != 0 ? 0 : i3;
        ir7 ir7Var2 = sc1.f32081e;
        z14.m12801O(i5);
        Bitmap.Config configM12801O = z14.m12801O(i5);
        if (z14.m12812k(ir7Var2, ir7Var2)) {
            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (z14.m12812k(ir7Var2, sc1.f32093q)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (z14.m12812k(ir7Var2, sc1.f32094r)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (z14.m12812k(ir7Var2, sc1.f32091o)) {
            rgb = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (z14.m12812k(ir7Var2, sc1.f32086j)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (z14.m12812k(ir7Var2, sc1.f32085i)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (z14.m12812k(ir7Var2, sc1.f32096t)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (z14.m12812k(ir7Var2, sc1.f32095s)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (z14.m12812k(ir7Var2, sc1.f32087k)) {
            rgb = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (z14.m12812k(ir7Var2, sc1.f32088l)) {
            rgb = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (z14.m12812k(ir7Var2, sc1.f32083g)) {
            rgb = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (z14.m12812k(ir7Var2, sc1.f32084h)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (z14.m12812k(ir7Var2, sc1.f32082f)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (z14.m12812k(ir7Var2, sc1.f32089m)) {
            rgb = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (z14.m12812k(ir7Var2, sc1.f32092p)) {
            rgb = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!z14.m12812k(ir7Var2, sc1.f32090n)) {
                int i6 = Build.VERSION.SDK_INT;
                ColorSpace.Rgb.TransferParameters transferParameters = null;
                if (i6 >= 34) {
                    if (z14.m12812k(ir7Var2, sc1.f32098v)) {
                        colorSpace = ColorSpace.get(ColorSpace.Named.BT2020_HLG);
                    } else {
                        colorSpace = z14.m12812k(ir7Var2, sc1.f32099w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    }
                    if (colorSpace != null) {
                        rgb2 = colorSpace;
                    } else if (i6 < 36) {
                        if (z14.m12812k(ir7Var2, sc1.f32100x)) {
                            rgb = ColorSpace.get(ColorSpace.Named.OK_LAB);
                        } else {
                            rgb = null;
                        }
                        if (rgb == null) {
                            if (ir7Var2 != null) {
                                str = ir7Var2.f28592a;
                                fArrM13048a = ir7Var2.f15064d.m13048a();
                                i79Var = ir7Var2.f15067g;
                                if (i79Var != null) {
                                    b = 0;
                                    ColorSpace.Rgb.TransferParameters transferParameters2 = new ColorSpace.Rgb.TransferParameters(i79Var.f14033b, i79Var.f14034c, i79Var.f14035d, i79Var.f14036e, i79Var.f14037f, i79Var.f14038g, i79Var.f14032a);
                                    ir7Var = ir7Var2;
                                    transferParameters = transferParameters2;
                                } else {
                                    b = 0;
                                    ir7Var = ir7Var2;
                                }
                                fArr = ir7Var.f15069i;
                                if (transferParameters != null) {
                                    rgb3 = new ColorSpace.Rgb(str, ir7Var.f15068h, fArrM13048a, transferParameters);
                                    if (Float.isNaN(fArr[b])) {
                                    }
                                    rgb2 = rgb3;
                                } else {
                                    float[] fArr2 = ir7Var.f15068h;
                                    final hr7 hr7Var = ir7Var.f15072l;
                                    final byte b2 = b;
                                    DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: rc1
                                        @Override // java.util.function.DoubleUnaryOperator
                                        public final double applyAsDouble(double d) {
                                            byte b3 = b2;
                                            hr7 hr7Var2 = (hr7) hr7Var;
                                            switch (b3) {
                                                case 0:
                                                    break;
                                            }
                                            return ((Number) hr7Var2.mo37c(Double.valueOf(d))).doubleValue();
                                        }
                                    };
                                    final hr7 hr7Var2 = ir7Var.f15075o;
                                    final byte b3 = 1;
                                    rgb2 = new ColorSpace.Rgb(str, fArr2, fArrM13048a, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: rc1
                                        @Override // java.util.function.DoubleUnaryOperator
                                        public final double applyAsDouble(double d) {
                                            byte b4 = b3;
                                            hr7 hr7Var3 = (hr7) hr7Var2;
                                            switch (b4) {
                                                case 0:
                                                    break;
                                            }
                                            return ((Number) hr7Var3.mo37c(Double.valueOf(d))).doubleValue();
                                        }
                                    }, ir7Var.f15065e, ir7Var.f15066f);
                                }
                            } else {
                                rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                            }
                        }
                    } else if (ir7Var2 != null) {
                        str = ir7Var2.f28592a;
                        fArrM13048a = ir7Var2.f15064d.m13048a();
                        i79Var = ir7Var2.f15067g;
                        if (i79Var != null) {
                            b = 0;
                            ColorSpace.Rgb.TransferParameters transferParameters3 = new ColorSpace.Rgb.TransferParameters(i79Var.f14033b, i79Var.f14034c, i79Var.f14035d, i79Var.f14036e, i79Var.f14037f, i79Var.f14038g, i79Var.f14032a);
                            ir7Var = ir7Var2;
                            transferParameters = transferParameters3;
                        } else {
                            b = 0;
                            ir7Var = ir7Var2;
                        }
                        fArr = ir7Var.f15069i;
                        if (transferParameters != null) {
                            rgb3 = new ColorSpace.Rgb(str, ir7Var.f15068h, fArrM13048a, transferParameters);
                            if (Float.isNaN(fArr[b])) {
                            }
                            rgb2 = rgb3;
                        } else {
                            float[] fArr3 = ir7Var.f15068h;
                            final qa4 hr7Var3 = ir7Var.f15072l;
                            final byte b4 = b;
                            DoubleUnaryOperator doubleUnaryOperator2 = new DoubleUnaryOperator() { // from class: rc1
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b5 = b4;
                                    hr7 hr7Var4 = (hr7) hr7Var3;
                                    switch (b5) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) hr7Var4.mo37c(Double.valueOf(d))).doubleValue();
                                }
                            };
                            final qa4 hr7Var4 = ir7Var.f15075o;
                            final byte b5 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr3, fArrM13048a, doubleUnaryOperator2, new DoubleUnaryOperator() { // from class: rc1
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b6 = b5;
                                    hr7 hr7Var5 = (hr7) hr7Var4;
                                    switch (b6) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) hr7Var5.mo37c(Double.valueOf(d))).doubleValue();
                                }
                            }, ir7Var.f15065e, ir7Var.f15066f);
                        }
                    } else {
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (i6 < 36) {
                    if (z14.m12812k(ir7Var2, sc1.f32100x)) {
                        rgb = ColorSpace.get(ColorSpace.Named.OK_LAB);
                    } else {
                        rgb = null;
                    }
                    if (rgb == null) {
                        if (ir7Var2 != null) {
                            str = ir7Var2.f28592a;
                            fArrM13048a = ir7Var2.f15064d.m13048a();
                            i79Var = ir7Var2.f15067g;
                            if (i79Var != null) {
                                b = 0;
                                ColorSpace.Rgb.TransferParameters transferParameters4 = new ColorSpace.Rgb.TransferParameters(i79Var.f14033b, i79Var.f14034c, i79Var.f14035d, i79Var.f14036e, i79Var.f14037f, i79Var.f14038g, i79Var.f14032a);
                                ir7Var = ir7Var2;
                                transferParameters = transferParameters4;
                            } else {
                                b = 0;
                                ir7Var = ir7Var2;
                            }
                            fArr = ir7Var.f15069i;
                            if (transferParameters != null) {
                                rgb3 = new ColorSpace.Rgb(str, ir7Var.f15068h, fArrM13048a, transferParameters);
                                if (Float.isNaN(fArr[b])) {
                                }
                                rgb2 = rgb3;
                            } else {
                                float[] fArr4 = ir7Var.f15068h;
                                final qa4 hr7Var5 = ir7Var.f15072l;
                                final byte b6 = b;
                                DoubleUnaryOperator doubleUnaryOperator3 = new DoubleUnaryOperator() { // from class: rc1
                                    @Override // java.util.function.DoubleUnaryOperator
                                    public final double applyAsDouble(double d) {
                                        byte b7 = b6;
                                        hr7 hr7Var6 = (hr7) hr7Var5;
                                        switch (b7) {
                                            case 0:
                                                break;
                                        }
                                        return ((Number) hr7Var6.mo37c(Double.valueOf(d))).doubleValue();
                                    }
                                };
                                final qa4 hr7Var6 = ir7Var.f15075o;
                                final byte b7 = 1;
                                rgb2 = new ColorSpace.Rgb(str, fArr4, fArrM13048a, doubleUnaryOperator3, new DoubleUnaryOperator() { // from class: rc1
                                    @Override // java.util.function.DoubleUnaryOperator
                                    public final double applyAsDouble(double d) {
                                        byte b8 = b7;
                                        hr7 hr7Var7 = (hr7) hr7Var6;
                                        switch (b8) {
                                            case 0:
                                                break;
                                        }
                                        return ((Number) hr7Var7.mo37c(Double.valueOf(d))).doubleValue();
                                    }
                                }, ir7Var.f15065e, ir7Var.f15066f);
                            }
                        } else {
                            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                    }
                } else if (ir7Var2 != null) {
                    str = ir7Var2.f28592a;
                    fArrM13048a = ir7Var2.f15064d.m13048a();
                    i79Var = ir7Var2.f15067g;
                    if (i79Var != null) {
                        b = 0;
                        ColorSpace.Rgb.TransferParameters transferParameters5 = new ColorSpace.Rgb.TransferParameters(i79Var.f14033b, i79Var.f14034c, i79Var.f14035d, i79Var.f14036e, i79Var.f14037f, i79Var.f14038g, i79Var.f14032a);
                        ir7Var = ir7Var2;
                        transferParameters = transferParameters5;
                    } else {
                        b = 0;
                        ir7Var = ir7Var2;
                    }
                    fArr = ir7Var.f15069i;
                    if (transferParameters != null) {
                        rgb3 = new ColorSpace.Rgb(str, ir7Var.f15068h, fArrM13048a, transferParameters);
                        if (!Float.isNaN(fArr[b]) || Arrays.equals(rgb3.getTransform(), fArr)) {
                            rgb2 = rgb3;
                        } else {
                            rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                        }
                    } else {
                        float[] fArr5 = ir7Var.f15068h;
                        final qa4 hr7Var7 = ir7Var.f15072l;
                        final byte b8 = b;
                        DoubleUnaryOperator doubleUnaryOperator4 = new DoubleUnaryOperator() { // from class: rc1
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                byte b9 = b8;
                                hr7 hr7Var8 = (hr7) hr7Var7;
                                switch (b9) {
                                    case 0:
                                        break;
                                }
                                return ((Number) hr7Var8.mo37c(Double.valueOf(d))).doubleValue();
                            }
                        };
                        final qa4 hr7Var8 = ir7Var.f15075o;
                        final byte b9 = 1;
                        rgb2 = new ColorSpace.Rgb(str, fArr5, fArrM13048a, doubleUnaryOperator4, new DoubleUnaryOperator() { // from class: rc1
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                byte b10 = b9;
                                hr7 hr7Var9 = (hr7) hr7Var8;
                                switch (b10) {
                                    case 0:
                                        break;
                                }
                                return ((Number) hr7Var9.mo37c(Double.valueOf(d))).doubleValue();
                            }
                        }, ir7Var.f15065e, ir7Var.f15066f);
                    }
                } else {
                    rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new C0765ul(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM12801O, true, rgb2));
            }
            rgb = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb2 = rgb;
        return new C0765ul(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM12801O, true, rgb2));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:101:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0138  */
    /* JADX WARN: Code duplicated, block: B:108:0x014b  */
    /* JADX WARN: Code duplicated, block: B:110:0x014f  */
    /* JADX WARN: Code duplicated, block: B:113:0x015e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0164  */
    /* JADX WARN: Code duplicated, block: B:118:0x0171  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    /* JADX INFO: renamed from: e */
    public static final void m13026e(ob5 ob5Var, yi4 yi4Var, iw5 iw5Var, b00 b00Var, kx0 kx0Var, n02 n02Var, boolean z, C0098cl c0098cl, y73 y73Var, k93 k93Var, int i, int i2) {
        int i3;
        yi4 yi4VarM322a;
        iw5 iw5Var2;
        int i4;
        b00 b00Var2;
        int i5;
        int i6;
        boolean z2;
        int i7;
        C0098cl c0098cl2;
        y73 y73Var2;
        boolean z3;
        kx0 kx0Var2;
        yi4 yi4Var2;
        iw5 iw5Var3;
        b00 b00Var3;
        boolean z4;
        C0098cl c0098cl3;
        n02 n02Var2;
        hj7 hj7VarM6095u;
        iw5 iw5Var4;
        b00 b00Var4;
        kx0 kx0Var3;
        kz1 kz1VarM7494a;
        boolean zM6070f;
        Object objM6051Q;
        n02 n02Var3;
        int i8;
        C0098cl c0098clM11680b;
        int i9;
        int i10;
        k93Var.m6067d0(53695811);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                yi4VarM322a = yi4Var;
                int i11 = k93Var.m6070f(yi4VarM322a) ? 32 : 16;
                i3 |= i11;
            } else {
                yi4VarM322a = yi4Var;
            }
            i3 |= i11;
        } else {
            yi4VarM322a = yi4Var;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                iw5Var2 = iw5Var;
                i3 |= k93Var.m6070f(iw5Var2) ? 256 : 128;
            }
            i4 = i3 | 3072;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    b00Var2 = b00Var;
                    int i13 = k93Var.m6070f(b00Var2) ? 16384 : 8192;
                    i4 |= i13;
                } else {
                    b00Var2 = b00Var;
                }
                i4 |= i13;
            } else {
                b00Var2 = b00Var;
            }
            i5 = 196608 | i4;
            if ((1572864 & i) == 0) {
                i5 = 720896 | i4;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (k93Var.m6072g(z2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i5 |= i7;
                }
                if ((100663296 & i) == 0) {
                    if ((i2 & 256) == 0) {
                        c0098cl2 = c0098cl;
                        int i14 = k93Var.m6070f(c0098cl2) ? 67108864 : 33554432;
                        i5 |= i14;
                    } else {
                        c0098cl2 = c0098cl;
                    }
                    i5 |= i14;
                } else {
                    c0098cl2 = c0098cl;
                }
                if ((805306368 & i) == 0) {
                    y73Var2 = y73Var;
                    if (k93Var.m6074h(y73Var2)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i5 |= i10;
                } else {
                    y73Var2 = y73Var;
                }
                if ((306783379 & i5) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i5 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0 || k93Var.m6036B()) {
                        if ((i2 & 2) != 0) {
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            i5 &= -113;
                        }
                        if (i12 != 0) {
                            iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            iw5Var4 = iw5Var2;
                        }
                        if ((i2 & 16) != 0) {
                            b00Var4 = r00.f29642c;
                            i5 &= -57345;
                        } else {
                            b00Var4 = b00Var2;
                        }
                        kx0Var3 = fv7.f10117v;
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f || objM6051Q == ti1.f33974a) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02Var3 = (n02) objM6051Q;
                        i8 = i5 & (-3670017);
                        if (i6 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 256) != 0) {
                            i8 = i5 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                        } else {
                            c0098clM11680b = c0098cl2;
                        }
                        i9 = i8;
                    } else {
                        k93Var.m6056W();
                        if ((i2 & 2) != 0) {
                            i5 &= -113;
                        }
                        if ((i2 & 16) != 0) {
                            i5 &= -57345;
                        }
                        int i15 = i5 & (-3670017);
                        if ((i2 & 256) != 0) {
                            i15 = i5 & (-238551041);
                        }
                        n02Var3 = n02Var;
                        iw5Var4 = iw5Var2;
                        b00Var4 = b00Var2;
                        z2 = z2;
                        c0098clM11680b = c0098cl2;
                        i9 = i15;
                        kx0Var3 = kx0Var;
                    }
                    k93Var.m6091q();
                    int i16 = i9 >> 3;
                    yi4 yi4Var3 = yi4VarM322a;
                    n02 n02Var4 = n02Var3;
                    iz1.m5363j(ob5Var, yi4Var3, iw5Var4, true, n02Var4, z2, c0098clM11680b, kx0Var3, b00Var4, null, null, y73Var2, k93Var, (i9 & 14) | 24576 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (3670016 & i16) | (i16 & 29360128) | ((i9 << 12) & 1879048192), ((i9 >> 12) & 14) | ((i9 >> 18) & 7168), 6400);
                    C0098cl c0098cl4 = c0098clM11680b;
                    n02Var2 = n02Var4;
                    b00Var3 = b00Var4;
                    c0098cl3 = c0098cl4;
                    kx0 kx0Var4 = kx0Var3;
                    z4 = z2;
                    kx0Var2 = kx0Var4;
                    iw5Var3 = iw5Var4;
                    yi4Var2 = yi4Var3;
                } else {
                    k93Var.m6056W();
                    kx0Var2 = kx0Var;
                    yi4Var2 = yi4VarM322a;
                    iw5Var3 = iw5Var2;
                    b00Var3 = b00Var2;
                    z4 = z2;
                    c0098cl3 = c0098cl2;
                    n02Var2 = n02Var;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(ob5Var, yi4Var2, iw5Var3, b00Var3, kx0Var2, n02Var2, z4, c0098cl3, y73Var, i, i2, (byte) 1);
                }
            }
            i5 |= 12582912;
            z2 = z;
            if ((100663296 & i) == 0) {
                if ((i2 & 256) == 0) {
                    c0098cl2 = c0098cl;
                    if (k93Var.m6070f(c0098cl2)) {
                    }
                    i5 |= i14;
                } else {
                    c0098cl2 = c0098cl;
                }
                i5 |= i14;
            } else {
                c0098cl2 = c0098cl;
            }
            if ((805306368 & i) == 0) {
                y73Var2 = y73Var;
                if (k93Var.m6074h(y73Var2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i5 |= i10;
            } else {
                y73Var2 = y73Var;
            }
            if ((306783379 & i5) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i5 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        iw5Var4 = iw5Var2;
                    }
                    if ((i2 & 16) != 0) {
                        b00Var4 = r00.f29642c;
                        i5 &= -57345;
                    } else {
                        b00Var4 = b00Var2;
                    }
                    kx0Var3 = fv7.f10117v;
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02Var3 = (n02) objM6051Q;
                    i8 = i5 & (-3670017);
                    if (i6 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i8 = i5 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                    } else {
                        c0098clM11680b = c0098cl2;
                    }
                    i9 = i8;
                } else {
                    if ((i2 & 2) != 0) {
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        iw5Var4 = iw5Var2;
                    }
                    if ((i2 & 16) != 0) {
                        b00Var4 = r00.f29642c;
                        i5 &= -57345;
                    } else {
                        b00Var4 = b00Var2;
                    }
                    kx0Var3 = fv7.f10117v;
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02Var3 = (n02) objM6051Q;
                    i8 = i5 & (-3670017);
                    if (i6 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i8 = i5 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                    } else {
                        c0098clM11680b = c0098cl2;
                    }
                    i9 = i8;
                }
                k93Var.m6091q();
                int i17 = i9 >> 3;
                yi4 yi4Var4 = yi4VarM322a;
                n02 n02Var5 = n02Var3;
                iz1.m5363j(ob5Var, yi4Var4, iw5Var4, true, n02Var5, z2, c0098clM11680b, kx0Var3, b00Var4, null, null, y73Var2, k93Var, (i9 & 14) | 24576 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (3670016 & i17) | (i17 & 29360128) | ((i9 << 12) & 1879048192), ((i9 >> 12) & 14) | ((i9 >> 18) & 7168), 6400);
                C0098cl c0098cl5 = c0098clM11680b;
                n02Var2 = n02Var5;
                b00Var3 = b00Var4;
                c0098cl3 = c0098cl5;
                kx0 kx0Var5 = kx0Var3;
                z4 = z2;
                kx0Var2 = kx0Var5;
                iw5Var3 = iw5Var4;
                yi4Var2 = yi4Var4;
            } else {
                k93Var.m6056W();
                kx0Var2 = kx0Var;
                yi4Var2 = yi4VarM322a;
                iw5Var3 = iw5Var2;
                b00Var3 = b00Var2;
                z4 = z2;
                c0098cl3 = c0098cl2;
                n02Var2 = n02Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(ob5Var, yi4Var2, iw5Var3, b00Var3, kx0Var2, n02Var2, z4, c0098cl3, y73Var, i, i2, (byte) 1);
            }
        }
        i3 |= 384;
        iw5Var2 = iw5Var;
        i4 = i3 | 3072;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                b00Var2 = b00Var;
                if (k93Var.m6070f(b00Var2)) {
                }
                i4 |= i13;
            } else {
                b00Var2 = b00Var;
            }
            i4 |= i13;
        } else {
            b00Var2 = b00Var;
        }
        i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        i6 = i2 & 128;
        if (i6 != 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                if (k93Var.m6072g(z2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i5 |= i7;
            }
            if ((100663296 & i) == 0) {
                if ((i2 & 256) == 0) {
                    c0098cl2 = c0098cl;
                    if (k93Var.m6070f(c0098cl2)) {
                    }
                    i5 |= i14;
                } else {
                    c0098cl2 = c0098cl;
                }
                i5 |= i14;
            } else {
                c0098cl2 = c0098cl;
            }
            if ((805306368 & i) == 0) {
                y73Var2 = y73Var;
                if (k93Var.m6074h(y73Var2)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i5 |= i10;
            } else {
                y73Var2 = y73Var;
            }
            if ((306783379 & i5) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i5 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        iw5Var4 = iw5Var2;
                    }
                    if ((i2 & 16) != 0) {
                        b00Var4 = r00.f29642c;
                        i5 &= -57345;
                    } else {
                        b00Var4 = b00Var2;
                    }
                    kx0Var3 = fv7.f10117v;
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02Var3 = (n02) objM6051Q;
                    i8 = i5 & (-3670017);
                    if (i6 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i8 = i5 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                    } else {
                        c0098clM11680b = c0098cl2;
                    }
                    i9 = i8;
                } else {
                    if ((i2 & 2) != 0) {
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        i5 &= -113;
                    }
                    if (i12 != 0) {
                        iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        iw5Var4 = iw5Var2;
                    }
                    if ((i2 & 16) != 0) {
                        b00Var4 = r00.f29642c;
                        i5 &= -57345;
                    } else {
                        b00Var4 = b00Var2;
                    }
                    kx0Var3 = fv7.f10117v;
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02Var3 = (n02) objM6051Q;
                    i8 = i5 & (-3670017);
                    if (i6 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 256) != 0) {
                        i8 = i5 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                    } else {
                        c0098clM11680b = c0098cl2;
                    }
                    i9 = i8;
                }
                k93Var.m6091q();
                int i18 = i9 >> 3;
                yi4 yi4Var5 = yi4VarM322a;
                n02 n02Var6 = n02Var3;
                iz1.m5363j(ob5Var, yi4Var5, iw5Var4, true, n02Var6, z2, c0098clM11680b, kx0Var3, b00Var4, null, null, y73Var2, k93Var, (i9 & 14) | 24576 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (3670016 & i18) | (i18 & 29360128) | ((i9 << 12) & 1879048192), ((i9 >> 12) & 14) | ((i9 >> 18) & 7168), 6400);
                C0098cl c0098cl6 = c0098clM11680b;
                n02Var2 = n02Var6;
                b00Var3 = b00Var4;
                c0098cl3 = c0098cl6;
                kx0 kx0Var6 = kx0Var3;
                z4 = z2;
                kx0Var2 = kx0Var6;
                iw5Var3 = iw5Var4;
                yi4Var2 = yi4Var5;
            } else {
                k93Var.m6056W();
                kx0Var2 = kx0Var;
                yi4Var2 = yi4VarM322a;
                iw5Var3 = iw5Var2;
                b00Var3 = b00Var2;
                z4 = z2;
                c0098cl3 = c0098cl2;
                n02Var2 = n02Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(ob5Var, yi4Var2, iw5Var3, b00Var3, kx0Var2, n02Var2, z4, c0098cl3, y73Var, i, i2, (byte) 1);
            }
        }
        i5 |= 12582912;
        z2 = z;
        if ((100663296 & i) == 0) {
            if ((i2 & 256) == 0) {
                c0098cl2 = c0098cl;
                if (k93Var.m6070f(c0098cl2)) {
                }
                i5 |= i14;
            } else {
                c0098cl2 = c0098cl;
            }
            i5 |= i14;
        } else {
            c0098cl2 = c0098cl;
        }
        if ((805306368 & i) == 0) {
            y73Var2 = y73Var;
            if (k93Var.m6074h(y73Var2)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i5 |= i10;
        } else {
            y73Var2 = y73Var;
        }
        if ((306783379 & i5) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i5 & 1, z3)) {
            k93Var.m6058Y();
            if ((i & 1) != 0) {
                if ((i2 & 2) != 0) {
                    yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    i5 &= -113;
                }
                if (i12 != 0) {
                    iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    iw5Var4 = iw5Var2;
                }
                if ((i2 & 16) != 0) {
                    b00Var4 = r00.f29642c;
                    i5 &= -57345;
                } else {
                    b00Var4 = b00Var2;
                }
                kx0Var3 = fv7.f10117v;
                kz1VarM7494a = nf8.m7494a(k93Var);
                zM6070f = k93Var.m6070f(kz1VarM7494a);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f) {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                }
                n02Var3 = (n02) objM6051Q;
                i8 = i5 & (-3670017);
                if (i6 != 0) {
                    z2 = true;
                }
                if ((i2 & 256) != 0) {
                    i8 = i5 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                } else {
                    c0098clM11680b = c0098cl2;
                }
                i9 = i8;
            } else {
                if ((i2 & 2) != 0) {
                    yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    i5 &= -113;
                }
                if (i12 != 0) {
                    iw5Var4 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    iw5Var4 = iw5Var2;
                }
                if ((i2 & 16) != 0) {
                    b00Var4 = r00.f29642c;
                    i5 &= -57345;
                } else {
                    b00Var4 = b00Var2;
                }
                kx0Var3 = fv7.f10117v;
                kz1VarM7494a = nf8.m7494a(k93Var);
                zM6070f = k93Var.m6070f(kz1VarM7494a);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f) {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                }
                n02Var3 = (n02) objM6051Q;
                i8 = i5 & (-3670017);
                if (i6 != 0) {
                    z2 = true;
                }
                if ((i2 & 256) != 0) {
                    i8 = i5 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                } else {
                    c0098clM11680b = c0098cl2;
                }
                i9 = i8;
            }
            k93Var.m6091q();
            int i19 = i9 >> 3;
            yi4 yi4Var6 = yi4VarM322a;
            n02 n02Var7 = n02Var3;
            iz1.m5363j(ob5Var, yi4Var6, iw5Var4, true, n02Var7, z2, c0098clM11680b, kx0Var3, b00Var4, null, null, y73Var2, k93Var, (i9 & 14) | 24576 | (i9 & 112) | (i9 & 896) | (i9 & 7168) | (3670016 & i19) | (i19 & 29360128) | ((i9 << 12) & 1879048192), ((i9 >> 12) & 14) | ((i9 >> 18) & 7168), 6400);
            C0098cl c0098cl7 = c0098clM11680b;
            n02Var2 = n02Var7;
            b00Var3 = b00Var4;
            c0098cl3 = c0098cl7;
            kx0 kx0Var7 = kx0Var3;
            z4 = z2;
            kx0Var2 = kx0Var7;
            iw5Var3 = iw5Var4;
            yi4Var2 = yi4Var6;
        } else {
            k93Var.m6056W();
            kx0Var2 = kx0Var;
            yi4Var2 = yi4VarM322a;
            iw5Var3 = iw5Var2;
            b00Var3 = b00Var2;
            z4 = z2;
            c0098cl3 = c0098cl2;
            n02Var2 = n02Var;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m21(ob5Var, yi4Var2, iw5Var3, b00Var3, kx0Var2, n02Var2, z4, c0098cl3, y73Var, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0108  */
    /* JADX WARN: Code duplicated, block: B:86:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x011d  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:94:0x016e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0180  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static final void m13027f(ob5 ob5Var, yi4 yi4Var, iw5 iw5Var, InterfaceC0927yz interfaceC0927yz, lx0 lx0Var, n02 n02Var, boolean z, C0098cl c0098cl, y73 y73Var, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        int i3;
        yi4 yi4VarM322a;
        int i4;
        int i5;
        iw5 iw5Var2;
        int i6;
        int i7;
        int i8;
        lx0 lx0Var2;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        boolean z3;
        n02 n02Var2;
        ob5 ob5Var3;
        yi4 yi4Var2;
        iw5 iw5Var3;
        boolean z4;
        C0098cl c0098cl2;
        lx0 lx0Var3;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        kz1 kz1VarM7494a;
        boolean zM6070f;
        Object objM6051Q;
        int i14;
        C0098cl c0098clM11680b;
        lx0 lx0Var4;
        n02 n02Var3;
        ob5 ob5Var5;
        yi4 yi4Var3;
        boolean z5;
        iw5 iw5Var4;
        int i15;
        k93Var.m6067d0(-1884325601);
        int i16 = i2 & 1;
        if (i16 != 0) {
            i3 = i | 6;
            ob5Var2 = ob5Var;
        } else if ((i & 6) == 0) {
            ob5Var2 = ob5Var;
            i3 = (k93Var.m6070f(ob5Var2) ? 4 : 2) | i;
        } else {
            ob5Var2 = ob5Var;
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            yi4VarM322a = yi4Var;
            int i17 = k93Var.m6070f(yi4VarM322a) ? 32 : 16;
            i4 = i3 | i17;
            i5 = i2 & 4;
            if (i5 != 0) {
                if ((i & 384) == 0) {
                    iw5Var2 = iw5Var;
                    if (k93Var.m6070f(iw5Var2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 3072;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        lx0Var2 = lx0Var;
                        if (k93Var.m6070f(lx0Var2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i7 |= i9;
                    }
                    i10 = 524288 | i7;
                    i11 = i2 & 128;
                    if (i11 != 0) {
                        if ((12582912 & i) == 0) {
                            z2 = z;
                            if (k93Var.m6072g(z2)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i10 |= i12;
                        }
                        i13 = i10 | 33554432;
                        if ((805306368 & i) == 0) {
                            if (k93Var.m6074h(y73Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i13 |= i15;
                        }
                        if ((306783379 & i13) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i13 & 1, z3)) {
                            k93Var.m6058Y();
                            if ((i & 1) != 0 || k93Var.m6036B()) {
                                if (i16 != 0) {
                                    ob5Var4 = lb5.f19503i;
                                } else {
                                    ob5Var4 = ob5Var2;
                                }
                                if ((i2 & 2) != 0) {
                                    i13 &= -113;
                                    yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                                }
                                if (i5 != 0) {
                                    iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                                }
                                if (i8 != 0) {
                                    lx0Var2 = fv7.f10114s;
                                }
                                kz1VarM7494a = nf8.m7494a(k93Var);
                                zM6070f = k93Var.m6070f(kz1VarM7494a);
                                objM6051Q = k93Var.m6051Q();
                                if (zM6070f || objM6051Q == ti1.f33974a) {
                                    objM6051Q = new n02(kz1VarM7494a);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                n02 n02Var4 = (n02) objM6051Q;
                                if (i11 != 0) {
                                    z2 = true;
                                }
                                i14 = i13 & (-238551041);
                                c0098clM11680b = wv5.m11680b(k93Var);
                                lx0Var4 = lx0Var2;
                                n02Var3 = n02Var4;
                                ob5Var5 = ob5Var4;
                                yi4Var3 = yi4VarM322a;
                                z5 = z2;
                                iw5Var4 = iw5Var2;
                            } else {
                                k93Var.m6056W();
                                if ((i2 & 2) != 0) {
                                    i13 &= -113;
                                }
                                i14 = i13 & (-238551041);
                                c0098clM11680b = c0098cl;
                                ob5Var5 = ob5Var2;
                                lx0Var4 = lx0Var2;
                                n02Var3 = n02Var;
                                yi4Var3 = yi4VarM322a;
                                iw5Var4 = iw5Var2;
                                z5 = z2;
                            }
                            k93Var.m6091q();
                            iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                            iw5Var3 = iw5Var4;
                            z4 = z5;
                            c0098cl2 = c0098clM11680b;
                            lx0Var3 = lx0Var4;
                            yi4Var2 = yi4Var3;
                            n02Var2 = n02Var3;
                            ob5Var3 = ob5Var5;
                        } else {
                            k93Var.m6056W();
                            n02Var2 = n02Var;
                            ob5Var3 = ob5Var2;
                            yi4Var2 = yi4VarM322a;
                            iw5Var3 = iw5Var2;
                            z4 = z2;
                            c0098cl2 = c0098cl;
                            lx0Var3 = lx0Var2;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                        }
                    }
                    i10 = 13107200 | i7;
                    z2 = z;
                    i13 = i10 | 33554432;
                    if ((805306368 & i) == 0) {
                        if (k93Var.m6074h(y73Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i13 |= i15;
                    }
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i13 & 1, z3)) {
                        k93Var.m6058Y();
                        if ((i & 1) != 0) {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var5 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var5;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        } else {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var6 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var6;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        }
                        k93Var.m6091q();
                        iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                        iw5Var3 = iw5Var4;
                        z4 = z5;
                        c0098cl2 = c0098clM11680b;
                        lx0Var3 = lx0Var4;
                        yi4Var2 = yi4Var3;
                        n02Var2 = n02Var3;
                        ob5Var3 = ob5Var5;
                    } else {
                        k93Var.m6056W();
                        n02Var2 = n02Var;
                        ob5Var3 = ob5Var2;
                        yi4Var2 = yi4VarM322a;
                        iw5Var3 = iw5Var2;
                        z4 = z2;
                        c0098cl2 = c0098cl;
                        lx0Var3 = lx0Var2;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                    }
                }
                i7 = 199680 | i4;
                lx0Var2 = lx0Var;
                i10 = 524288 | i7;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (k93Var.m6072g(z2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    i13 = i10 | 33554432;
                    if ((805306368 & i) == 0) {
                        if (k93Var.m6074h(y73Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i13 |= i15;
                    }
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i13 & 1, z3)) {
                        k93Var.m6058Y();
                        if ((i & 1) != 0) {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var7 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var7;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        } else {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var8 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var8;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        }
                        k93Var.m6091q();
                        iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                        iw5Var3 = iw5Var4;
                        z4 = z5;
                        c0098cl2 = c0098clM11680b;
                        lx0Var3 = lx0Var4;
                        yi4Var2 = yi4Var3;
                        n02Var2 = n02Var3;
                        ob5Var3 = ob5Var5;
                    } else {
                        k93Var.m6056W();
                        n02Var2 = n02Var;
                        ob5Var3 = ob5Var2;
                        yi4Var2 = yi4VarM322a;
                        iw5Var3 = iw5Var2;
                        z4 = z2;
                        c0098cl2 = c0098cl;
                        lx0Var3 = lx0Var2;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                    }
                }
                i10 = 13107200 | i7;
                z2 = z;
                i13 = i10 | 33554432;
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(y73Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i13 |= i15;
                }
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i13 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0) {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var9 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var9;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    } else {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var10 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var10;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    }
                    k93Var.m6091q();
                    iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                    iw5Var3 = iw5Var4;
                    z4 = z5;
                    c0098cl2 = c0098clM11680b;
                    lx0Var3 = lx0Var4;
                    yi4Var2 = yi4Var3;
                    n02Var2 = n02Var3;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    n02Var2 = n02Var;
                    ob5Var3 = ob5Var2;
                    yi4Var2 = yi4VarM322a;
                    iw5Var3 = iw5Var2;
                    z4 = z2;
                    c0098cl2 = c0098cl;
                    lx0Var3 = lx0Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                }
            }
            i4 |= 384;
            iw5Var2 = iw5Var;
            i7 = i4 | 3072;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    lx0Var2 = lx0Var;
                    if (k93Var.m6070f(lx0Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i7 |= i9;
                }
                i10 = 524288 | i7;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (k93Var.m6072g(z2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    i13 = i10 | 33554432;
                    if ((805306368 & i) == 0) {
                        if (k93Var.m6074h(y73Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i13 |= i15;
                    }
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i13 & 1, z3)) {
                        k93Var.m6058Y();
                        if ((i & 1) != 0) {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var11 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var11;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        } else {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var12 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var12;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        }
                        k93Var.m6091q();
                        iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                        iw5Var3 = iw5Var4;
                        z4 = z5;
                        c0098cl2 = c0098clM11680b;
                        lx0Var3 = lx0Var4;
                        yi4Var2 = yi4Var3;
                        n02Var2 = n02Var3;
                        ob5Var3 = ob5Var5;
                    } else {
                        k93Var.m6056W();
                        n02Var2 = n02Var;
                        ob5Var3 = ob5Var2;
                        yi4Var2 = yi4VarM322a;
                        iw5Var3 = iw5Var2;
                        z4 = z2;
                        c0098cl2 = c0098cl;
                        lx0Var3 = lx0Var2;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                    }
                }
                i10 = 13107200 | i7;
                z2 = z;
                i13 = i10 | 33554432;
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(y73Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i13 |= i15;
                }
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i13 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0) {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var13 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var13;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    } else {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var14 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var14;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    }
                    k93Var.m6091q();
                    iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                    iw5Var3 = iw5Var4;
                    z4 = z5;
                    c0098cl2 = c0098clM11680b;
                    lx0Var3 = lx0Var4;
                    yi4Var2 = yi4Var3;
                    n02Var2 = n02Var3;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    n02Var2 = n02Var;
                    ob5Var3 = ob5Var2;
                    yi4Var2 = yi4VarM322a;
                    iw5Var3 = iw5Var2;
                    z4 = z2;
                    c0098cl2 = c0098cl;
                    lx0Var3 = lx0Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                }
            }
            i7 = 199680 | i4;
            lx0Var2 = lx0Var;
            i10 = 524288 | i7;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (k93Var.m6072g(z2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                i13 = i10 | 33554432;
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(y73Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i13 |= i15;
                }
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i13 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0) {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var15 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var15;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    } else {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var16 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var16;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    }
                    k93Var.m6091q();
                    iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                    iw5Var3 = iw5Var4;
                    z4 = z5;
                    c0098cl2 = c0098clM11680b;
                    lx0Var3 = lx0Var4;
                    yi4Var2 = yi4Var3;
                    n02Var2 = n02Var3;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    n02Var2 = n02Var;
                    ob5Var3 = ob5Var2;
                    yi4Var2 = yi4VarM322a;
                    iw5Var3 = iw5Var2;
                    z4 = z2;
                    c0098cl2 = c0098cl;
                    lx0Var3 = lx0Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                }
            }
            i10 = 13107200 | i7;
            z2 = z;
            i13 = i10 | 33554432;
            if ((805306368 & i) == 0) {
                if (k93Var.m6074h(y73Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i13 |= i15;
            }
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i13 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var17 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var17;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                } else {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var18 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var18;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                }
                k93Var.m6091q();
                iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                iw5Var3 = iw5Var4;
                z4 = z5;
                c0098cl2 = c0098clM11680b;
                lx0Var3 = lx0Var4;
                yi4Var2 = yi4Var3;
                n02Var2 = n02Var3;
                ob5Var3 = ob5Var5;
            } else {
                k93Var.m6056W();
                n02Var2 = n02Var;
                ob5Var3 = ob5Var2;
                yi4Var2 = yi4VarM322a;
                iw5Var3 = iw5Var2;
                z4 = z2;
                c0098cl2 = c0098cl;
                lx0Var3 = lx0Var2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
            }
        }
        yi4VarM322a = yi4Var;
        i4 = i3 | i17;
        i5 = i2 & 4;
        if (i5 != 0) {
            if ((i & 384) == 0) {
                iw5Var2 = iw5Var;
                if (k93Var.m6070f(iw5Var2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i4 | 3072;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    lx0Var2 = lx0Var;
                    if (k93Var.m6070f(lx0Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i7 |= i9;
                }
                i10 = 524288 | i7;
                i11 = i2 & 128;
                if (i11 != 0) {
                    if ((12582912 & i) == 0) {
                        z2 = z;
                        if (k93Var.m6072g(z2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i10 |= i12;
                    }
                    i13 = i10 | 33554432;
                    if ((805306368 & i) == 0) {
                        if (k93Var.m6074h(y73Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i13 |= i15;
                    }
                    if ((306783379 & i13) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i13 & 1, z3)) {
                        k93Var.m6058Y();
                        if ((i & 1) != 0) {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var19 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var19;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        } else {
                            if (i16 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if ((i2 & 2) != 0) {
                                i13 &= -113;
                                yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                            }
                            if (i5 != 0) {
                                iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i8 != 0) {
                                lx0Var2 = fv7.f10114s;
                            }
                            kz1VarM7494a = nf8.m7494a(k93Var);
                            zM6070f = k93Var.m6070f(kz1VarM7494a);
                            objM6051Q = k93Var.m6051Q();
                            if (zM6070f) {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            } else {
                                objM6051Q = new n02(kz1VarM7494a);
                                k93Var.m6083l0(objM6051Q);
                            }
                            n02 n02Var110 = (n02) objM6051Q;
                            if (i11 != 0) {
                                z2 = true;
                            }
                            i14 = i13 & (-238551041);
                            c0098clM11680b = wv5.m11680b(k93Var);
                            lx0Var4 = lx0Var2;
                            n02Var3 = n02Var110;
                            ob5Var5 = ob5Var4;
                            yi4Var3 = yi4VarM322a;
                            z5 = z2;
                            iw5Var4 = iw5Var2;
                        }
                        k93Var.m6091q();
                        iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                        iw5Var3 = iw5Var4;
                        z4 = z5;
                        c0098cl2 = c0098clM11680b;
                        lx0Var3 = lx0Var4;
                        yi4Var2 = yi4Var3;
                        n02Var2 = n02Var3;
                        ob5Var3 = ob5Var5;
                    } else {
                        k93Var.m6056W();
                        n02Var2 = n02Var;
                        ob5Var3 = ob5Var2;
                        yi4Var2 = yi4VarM322a;
                        iw5Var3 = iw5Var2;
                        z4 = z2;
                        c0098cl2 = c0098cl;
                        lx0Var3 = lx0Var2;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                    }
                }
                i10 = 13107200 | i7;
                z2 = z;
                i13 = i10 | 33554432;
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(y73Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i13 |= i15;
                }
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i13 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0) {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var111 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var111;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    } else {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var112 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var112;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    }
                    k93Var.m6091q();
                    iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                    iw5Var3 = iw5Var4;
                    z4 = z5;
                    c0098cl2 = c0098clM11680b;
                    lx0Var3 = lx0Var4;
                    yi4Var2 = yi4Var3;
                    n02Var2 = n02Var3;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    n02Var2 = n02Var;
                    ob5Var3 = ob5Var2;
                    yi4Var2 = yi4VarM322a;
                    iw5Var3 = iw5Var2;
                    z4 = z2;
                    c0098cl2 = c0098cl;
                    lx0Var3 = lx0Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                }
            }
            i7 = 199680 | i4;
            lx0Var2 = lx0Var;
            i10 = 524288 | i7;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (k93Var.m6072g(z2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                i13 = i10 | 33554432;
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(y73Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i13 |= i15;
                }
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i13 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0) {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var113 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var113;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    } else {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var114 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var114;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    }
                    k93Var.m6091q();
                    iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                    iw5Var3 = iw5Var4;
                    z4 = z5;
                    c0098cl2 = c0098clM11680b;
                    lx0Var3 = lx0Var4;
                    yi4Var2 = yi4Var3;
                    n02Var2 = n02Var3;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    n02Var2 = n02Var;
                    ob5Var3 = ob5Var2;
                    yi4Var2 = yi4VarM322a;
                    iw5Var3 = iw5Var2;
                    z4 = z2;
                    c0098cl2 = c0098cl;
                    lx0Var3 = lx0Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                }
            }
            i10 = 13107200 | i7;
            z2 = z;
            i13 = i10 | 33554432;
            if ((805306368 & i) == 0) {
                if (k93Var.m6074h(y73Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i13 |= i15;
            }
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i13 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var115 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var115;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                } else {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var116 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var116;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                }
                k93Var.m6091q();
                iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                iw5Var3 = iw5Var4;
                z4 = z5;
                c0098cl2 = c0098clM11680b;
                lx0Var3 = lx0Var4;
                yi4Var2 = yi4Var3;
                n02Var2 = n02Var3;
                ob5Var3 = ob5Var5;
            } else {
                k93Var.m6056W();
                n02Var2 = n02Var;
                ob5Var3 = ob5Var2;
                yi4Var2 = yi4VarM322a;
                iw5Var3 = iw5Var2;
                z4 = z2;
                c0098cl2 = c0098cl;
                lx0Var3 = lx0Var2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
            }
        }
        i4 |= 384;
        iw5Var2 = iw5Var;
        i7 = i4 | 3072;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                lx0Var2 = lx0Var;
                if (k93Var.m6070f(lx0Var2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i7 |= i9;
            }
            i10 = 524288 | i7;
            i11 = i2 & 128;
            if (i11 != 0) {
                if ((12582912 & i) == 0) {
                    z2 = z;
                    if (k93Var.m6072g(z2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i10 |= i12;
                }
                i13 = i10 | 33554432;
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(y73Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i13 |= i15;
                }
                if ((306783379 & i13) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i13 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0) {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var117 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var117;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    } else {
                        if (i16 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if ((i2 & 2) != 0) {
                            i13 &= -113;
                            yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                        }
                        if (i5 != 0) {
                            iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i8 != 0) {
                            lx0Var2 = fv7.f10114s;
                        }
                        kz1VarM7494a = nf8.m7494a(k93Var);
                        zM6070f = k93Var.m6070f(kz1VarM7494a);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            objM6051Q = new n02(kz1VarM7494a);
                            k93Var.m6083l0(objM6051Q);
                        }
                        n02 n02Var118 = (n02) objM6051Q;
                        if (i11 != 0) {
                            z2 = true;
                        }
                        i14 = i13 & (-238551041);
                        c0098clM11680b = wv5.m11680b(k93Var);
                        lx0Var4 = lx0Var2;
                        n02Var3 = n02Var118;
                        ob5Var5 = ob5Var4;
                        yi4Var3 = yi4VarM322a;
                        z5 = z2;
                        iw5Var4 = iw5Var2;
                    }
                    k93Var.m6091q();
                    iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                    iw5Var3 = iw5Var4;
                    z4 = z5;
                    c0098cl2 = c0098clM11680b;
                    lx0Var3 = lx0Var4;
                    yi4Var2 = yi4Var3;
                    n02Var2 = n02Var3;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    n02Var2 = n02Var;
                    ob5Var3 = ob5Var2;
                    yi4Var2 = yi4VarM322a;
                    iw5Var3 = iw5Var2;
                    z4 = z2;
                    c0098cl2 = c0098cl;
                    lx0Var3 = lx0Var2;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
                }
            }
            i10 = 13107200 | i7;
            z2 = z;
            i13 = i10 | 33554432;
            if ((805306368 & i) == 0) {
                if (k93Var.m6074h(y73Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i13 |= i15;
            }
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i13 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var119 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var119;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                } else {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var1110 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var1110;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                }
                k93Var.m6091q();
                iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                iw5Var3 = iw5Var4;
                z4 = z5;
                c0098cl2 = c0098clM11680b;
                lx0Var3 = lx0Var4;
                yi4Var2 = yi4Var3;
                n02Var2 = n02Var3;
                ob5Var3 = ob5Var5;
            } else {
                k93Var.m6056W();
                n02Var2 = n02Var;
                ob5Var3 = ob5Var2;
                yi4Var2 = yi4VarM322a;
                iw5Var3 = iw5Var2;
                z4 = z2;
                c0098cl2 = c0098cl;
                lx0Var3 = lx0Var2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
            }
        }
        i7 = 199680 | i4;
        lx0Var2 = lx0Var;
        i10 = 524288 | i7;
        i11 = i2 & 128;
        if (i11 != 0) {
            if ((12582912 & i) == 0) {
                z2 = z;
                if (k93Var.m6072g(z2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i10 |= i12;
            }
            i13 = i10 | 33554432;
            if ((805306368 & i) == 0) {
                if (k93Var.m6074h(y73Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i13 |= i15;
            }
            if ((306783379 & i13) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i13 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var1111 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var1111;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                } else {
                    if (i16 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if ((i2 & 2) != 0) {
                        i13 &= -113;
                        yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                    }
                    if (i5 != 0) {
                        iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i8 != 0) {
                        lx0Var2 = fv7.f10114s;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02 n02Var1112 = (n02) objM6051Q;
                    if (i11 != 0) {
                        z2 = true;
                    }
                    i14 = i13 & (-238551041);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    lx0Var4 = lx0Var2;
                    n02Var3 = n02Var1112;
                    ob5Var5 = ob5Var4;
                    yi4Var3 = yi4VarM322a;
                    z5 = z2;
                    iw5Var4 = iw5Var2;
                }
                k93Var.m6091q();
                iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
                iw5Var3 = iw5Var4;
                z4 = z5;
                c0098cl2 = c0098clM11680b;
                lx0Var3 = lx0Var4;
                yi4Var2 = yi4Var3;
                n02Var2 = n02Var3;
                ob5Var3 = ob5Var5;
            } else {
                k93Var.m6056W();
                n02Var2 = n02Var;
                ob5Var3 = ob5Var2;
                yi4Var2 = yi4VarM322a;
                iw5Var3 = iw5Var2;
                z4 = z2;
                c0098cl2 = c0098cl;
                lx0Var3 = lx0Var2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
            }
        }
        i10 = 13107200 | i7;
        z2 = z;
        i13 = i10 | 33554432;
        if ((805306368 & i) == 0) {
            if (k93Var.m6074h(y73Var)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i13 |= i15;
        }
        if ((306783379 & i13) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i13 & 1, z3)) {
            k93Var.m6058Y();
            if ((i & 1) != 0) {
                if (i16 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if ((i2 & 2) != 0) {
                    i13 &= -113;
                    yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                }
                if (i5 != 0) {
                    iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i8 != 0) {
                    lx0Var2 = fv7.f10114s;
                }
                kz1VarM7494a = nf8.m7494a(k93Var);
                zM6070f = k93Var.m6070f(kz1VarM7494a);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f) {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                }
                n02 n02Var1113 = (n02) objM6051Q;
                if (i11 != 0) {
                    z2 = true;
                }
                i14 = i13 & (-238551041);
                c0098clM11680b = wv5.m11680b(k93Var);
                lx0Var4 = lx0Var2;
                n02Var3 = n02Var1113;
                ob5Var5 = ob5Var4;
                yi4Var3 = yi4VarM322a;
                z5 = z2;
                iw5Var4 = iw5Var2;
            } else {
                if (i16 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if ((i2 & 2) != 0) {
                    i13 &= -113;
                    yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
                }
                if (i5 != 0) {
                    iw5Var2 = new iw5(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i8 != 0) {
                    lx0Var2 = fv7.f10114s;
                }
                kz1VarM7494a = nf8.m7494a(k93Var);
                zM6070f = k93Var.m6070f(kz1VarM7494a);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f) {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                }
                n02 n02Var1114 = (n02) objM6051Q;
                if (i11 != 0) {
                    z2 = true;
                }
                i14 = i13 & (-238551041);
                c0098clM11680b = wv5.m11680b(k93Var);
                lx0Var4 = lx0Var2;
                n02Var3 = n02Var1114;
                ob5Var5 = ob5Var4;
                yi4Var3 = yi4VarM322a;
                z5 = z2;
                iw5Var4 = iw5Var2;
            }
            k93Var.m6091q();
            iz1.m5363j(ob5Var5, yi4Var3, iw5Var4, false, n02Var3, z5, c0098clM11680b, null, null, lx0Var4, interfaceC0927yz, y73Var, k93Var, (i14 & 14) | 24576 | (i14 & 112) | (i14 & 896) | 3072 | ((i14 >> 3) & 3670016), ((i14 >> 12) & 112) | 384 | ((i14 >> 18) & 7168), 1792);
            iw5Var3 = iw5Var4;
            z4 = z5;
            c0098cl2 = c0098clM11680b;
            lx0Var3 = lx0Var4;
            yi4Var2 = yi4Var3;
            n02Var2 = n02Var3;
            ob5Var3 = ob5Var5;
        } else {
            k93Var.m6056W();
            n02Var2 = n02Var;
            ob5Var3 = ob5Var2;
            yi4Var2 = yi4VarM322a;
            iw5Var3 = iw5Var2;
            z4 = z2;
            c0098cl2 = c0098cl;
            lx0Var3 = lx0Var2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m21(ob5Var3, yi4Var2, iw5Var3, interfaceC0927yz, lx0Var3, n02Var2, z4, c0098cl2, y73Var, i, i2, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final C0617qm m13028g() {
        return new C0617qm(new Paint(7));
    }

    /* JADX INFO: renamed from: h */
    public static final void m13029h(ob5 ob5Var, m83 m83Var, k93 k93Var, int i, int i2) {
        int i3;
        k93Var.m6067d0(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6074h(m83Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new vm8(fv7.f10090U);
                k93Var.m6083l0(objM6051Q);
            }
            m13030i((vm8) objM6051Q, ob5Var, m83Var, k93Var, (i3 << 3) & 1008);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fk2(ob5Var, m83Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m13030i(vm8 vm8Var, ob5 ob5Var, m83 m83Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-511989831);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(vm8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            int iHashCode = Long.hashCode(k93Var.f17470T);
            i93 i93VarM6246z = kf2.m6246z(k93Var);
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            n16 n16VarM6082l = k93Var.m6082l();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(vm8Var.f37317c, k93Var, vm8Var);
            tt4.m10372G(vm8Var.f37318d, k93Var, i93VarM6246z);
            tt4.m10372G(vm8Var.f37319e, k93Var, m83Var);
            ni1.f23866d.getClass();
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            k93Var.m6090p(true);
            if (k93Var.m6039E()) {
                k93Var.m6065c0(-1259187287);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1259245908);
                boolean zM6074h = k93Var.m6074h(vm8Var);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6074h || objM6051Q == ti1.f33974a) {
                    objM6051Q = new mw7(vm8Var, (byte) 10);
                    k93Var.m6083l0(objM6051Q);
                }
                ni0.m7568q((w73) objM6051Q, k93Var);
                k93Var.m6090p(false);
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 28, i, vm8Var, ob5Var, m83Var);
        }
    }

    /* JADX INFO: renamed from: j */
    public static ArrayList m13031j(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new d00(objArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static final void m13032k(n31 n31Var, gl9 gl9Var) {
        Unsafe unsafe;
        long j;
        g31 g31Var = (g31) gl9Var.f11458i;
        s11 s11Var = new s11(n31Var, (byte) 1);
        bb1 bb1Var = (bb1) g31Var._closedCause;
        Throwable thM2807a = null;
        if (bb1Var != null) {
            Throwable th = bb1Var.f2403a;
            if (th != 0) {
                if (th instanceof un1) {
                    thM2807a = ((un1) th).mo7678a();
                } else {
                    thM2807a = th instanceof CancellationException ? e72.m2807a(((CancellationException) th).getMessage(), bb1Var.f2403a) : new eb1(th);
                }
            }
            s11Var.mo37c(thM2807a);
            return;
        }
        do {
            unsafe = t00.f33165a;
            j = g31.f10418g;
            s11 s11Var2 = s11Var;
            if (unsafe.compareAndSwapObject(g31Var, j, (Object) null, s11Var2)) {
                bb1 bb1Var2 = (bb1) g31Var._closedCause;
                if (bb1Var2 == null) {
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = t00.f33165a;
                    long j2 = g31.f10418g;
                    s11 s11Var3 = s11Var2;
                    if (unsafe2.compareAndSwapObject(g31Var, j2, s11Var3, (Object) null)) {
                        Throwable th2 = bb1Var2.f2403a;
                        if (th2 != 0) {
                            if (th2 instanceof un1) {
                                thM2807a = ((un1) th2).mo7678a();
                            } else {
                                thM2807a = th2 instanceof CancellationException ? e72.m2807a(((CancellationException) th2).getMessage(), bb1Var2.f2403a) : new eb1(th2);
                            }
                        }
                        s11Var3.mo37c(thM2807a);
                        return;
                    }
                    if (unsafe2.getObjectVolatile(g31Var, j2) != s11Var3) {
                        return;
                    } else {
                        s11Var2 = s11Var3;
                    }
                }
            } else {
                s11Var = s11Var2;
            }
        } while (unsafe.getObjectVolatile(g31Var, j) == null);
        fr2.m3619r("Only one invokeOnClose handler is supported per channel");
    }

    /* JADX INFO: renamed from: l */
    public static int m13033l(List list, Comparable comparable) {
        int size = list.size();
        list.getClass();
        m13015O(list.size(), size);
        int i = size - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int iM11861o = C0860x5.m11861o((Comparable) list.get(i3), comparable);
            if (iM11861o < 0) {
                i2 = i3 + 1;
            } else {
                if (iM11861o <= 0) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX INFO: renamed from: m */
    public static bp4 m13034m(bp4 bp4Var) {
        bp4Var.m1236i();
        bp4Var.f3093k = true;
        return bp4Var.f3092j > 0 ? bp4Var : bp4.f3090l;
    }

    /* JADX INFO: renamed from: n */
    public static final int m13035n(long j, long j2) {
        boolean zM13003C = m13003C(j);
        if (zM13003C != m13003C(j2)) {
            return zM13003C ? -1 : 1;
        }
        int iSignum = (int) Math.signum(m13042u(j) - m13042u(j2));
        if (Math.min(m13042u(j), m13042u(j2)) < 0.0f || m13002B(j) == m13002B(j2)) {
            return iSignum;
        }
        return m13002B(j) ? -1 : 1;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m13036o(uj7 uj7Var, float f, float f2) {
        float f3 = uj7Var.f35799a;
        if (f > uj7Var.f35801c || f3 > f) {
            return false;
        }
        return f2 <= uj7Var.f35802d && uj7Var.f35800b <= f2;
    }

    /* JADX INFO: renamed from: p */
    public static bp4 m13037p() {
        return new bp4(10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public static final Object m13038q(ArrayList arrayList, n31 n31Var, n99 n99Var, Charset charset, pn1 pn1Var) throws yl1 {
        bm1 bm1Var;
        if (pn1Var instanceof bm1) {
            bm1Var = (bm1) pn1Var;
            int i = bm1Var.f2929o;
            if ((i & Integer.MIN_VALUE) != 0) {
                bm1Var.f2929o = i - Integer.MIN_VALUE;
            } else {
                bm1Var = new bm1(pn1Var);
            }
        } else {
            bm1Var = new bm1(pn1Var);
        }
        Object objM6770w = bm1Var.f2928n;
        int i2 = bm1Var.f2929o;
        if (i2 == 0) {
            yy4.m12769w(objM6770w);
            am1 am1Var = new am1(new iw1(arrayList, (byte) 4), charset, n99Var, n31Var);
            C0905yd c0905yd = new C0905yd(n31Var, null, (byte) 8);
            bm1Var.f2926l = n31Var;
            bm1Var.f2927m = n99Var;
            bm1Var.f2929o = 1;
            objM6770w = ld0.m6770w(am1Var, c0905yd, bm1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6770w == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n99Var = bm1Var.f2927m;
            n31Var = bm1Var.f2926l;
            yy4.m12769w(objM6770w);
        }
        if (objM6770w != null) {
            return objM6770w;
        }
        if (!n31Var.mo1160h()) {
            return n31Var;
        }
        r99 r99Var = n99Var.f23464b;
        if (r99Var != null && r99Var.mo926a()) {
            return lo5.f20136a;
        }
        throw new yl1("No suitable converter found for " + n99Var, null);
    }

    /* JADX INFO: renamed from: r */
    public static int m13039r(p79 p79Var, HandwritingGesture handwritingGesture) {
        vv8 vv8Var = p79Var.f26926a;
        xu2 xu2Var = p79Var.f26927b;
        vv8Var.f37686b.m10795a().m3129v();
        us8 us8Var = vv8Var.f37686b;
        us8Var.f36098r = null;
        p79Var.m8333l(us8Var);
        vv8Var.m11141a(xu2Var, true, rt8.f31130i);
        vv8Var.m11145e(true);
        vv8Var.m11144d(vv8Var.f37686b.f36093m);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        p79.m8322h(p79Var, fallbackText, false, false, 28);
        return 5;
    }

    /* JADX INFO: renamed from: s */
    public static int m13040s(HandwritingGesture handwritingGesture, j17 j17Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        j17Var.mo37c(new pe1(1, fallbackText));
        return 5;
    }

    /* JADX INFO: renamed from: t */
    public static Object m13041t(Class cls) {
        String name;
        String str;
        Package r0 = cls.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            if (name.length() == 0) {
                str = strConcat;
            } else {
                str = name + '.' + strConcat;
            }
            Class<?> cls2 = Class.forName(str, true, cls.getClassLoader());
            cls2.getClass();
            return cls2.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName(), e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName(), e3);
        }
    }

    /* JADX INFO: renamed from: u */
    public static final float m13042u(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: v */
    public static final float m13043v(Layout layout, int i, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        ThreadLocal threadLocal = vw8.f37743a;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : gx3.f11901a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    /* JADX INFO: renamed from: w */
    public static final float m13044w(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = vw8.f37743a;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? gx3.f11901a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    /* JADX INFO: renamed from: x */
    public static s04 m13045x(Collection collection) {
        collection.getClass();
        return new s04(0, collection.size() - 1, 1);
    }

    /* JADX INFO: renamed from: y */
    public static int m13046y(List list) {
        list.getClass();
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: z */
    public static final Paint m13047z(C0617qm c0617qm) {
        if (c0617qm == null) {
            ry3.m9449a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + fk7.m3566a(c0617qm.getClass()).m8337c());
        }
        return (Paint) c0617qm.f28970b;
    }
}
