package p000;

import android.app.Application;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.view.View;
import com.skiy.lane.R;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class du4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f6703a;

    /* JADX INFO: renamed from: b */
    public static pr3 f6704b;

    /* JADX INFO: renamed from: c */
    public static String f6705c;

    /* JADX INFO: renamed from: d */
    public static int f6706d;

    /* JADX INFO: renamed from: e */
    public static Boolean f6707e;

    /* JADX INFO: renamed from: f */
    public static pr3 f6708f;

    /* JADX INFO: renamed from: g */
    public static pr3 f6709g;

    /* JADX INFO: renamed from: A */
    public static String m2530A() throws Throwable {
        BufferedReader bufferedReader;
        String str = f6705c;
        if (str != null) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = Application.getProcessName();
            f6705c = processName;
            return processName;
        }
        int iMyPid = f6706d;
        if (iMyPid == 0) {
            iMyPid = Process.myPid();
            f6706d = iMyPid;
        }
        String strTrim = null;
        strTrim = null;
        strTrim = null;
        BufferedReader bufferedReader2 = null;
        if (iMyPid > 0) {
            try {
                StringBuilder sb = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                sb.append("/proc/");
                sb.append(iMyPid);
                sb.append("/cmdline");
                String string = sb.toString();
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    bufferedReader = new BufferedReader(new FileReader(string));
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    try {
                        String line = bufferedReader.readLine();
                        tt4.m10387m(line);
                        strTrim = line.trim();
                    } catch (IOException unused) {
                        if (bufferedReader != null) {
                        }
                        f6705c = strTrim;
                        return strTrim;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th2;
                }
            } catch (IOException unused4) {
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        f6705c = strTrim;
        return strTrim;
    }

    /* JADX INFO: renamed from: B */
    public static final List m2531B(rd9 rd9Var) {
        String str = rd9Var.f30340e;
        if (str == null) {
            return wn2.f38991i;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        while (i < str.length()) {
            int i2 = i + 1;
            int iM7651m0 = nl8.m7651m0(str, '/', i2, 4);
            if (iM7651m0 == -1) {
                iM7651m0 = str.length();
            }
            String strSubstring = str.substring(i2, iM7651m0);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
            i = iM7651m0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public static final pr3 m2532C() {
        pr3 pr3Var = f6708f;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Replay", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(12.0f, 5.0f);
        vk1Var.m11060N(1.0f);
        vk1Var.m11049C(7.0f, 6.0f);
        vk1Var.m11050D(5.0f, 5.0f);
        vk1Var.m11060N(7.0f);
        vk1Var.m11066y(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        vk1Var.m11056J(-2.69f, 6.0f, -6.0f, 6.0f);
        vk1Var.m11056J(-6.0f, -2.69f, -6.0f, -6.0f);
        vk1Var.m11047A(4.0f);
        vk1Var.m11066y(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        vk1Var.m11056J(8.0f, -3.58f, 8.0f, -8.0f);
        vk1Var.m11055I(16.42f, 5.0f, 12.0f, 5.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f6708f = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: D */
    public static final nb5 m2533D(j32 j32Var, int i) {
        nb5 nb5Var = ((nb5) j32Var).f23501i.f23506n;
        if (nb5Var == null || (nb5Var.f23504l & i) == 0) {
            return null;
        }
        while (nb5Var != null) {
            int i2 = nb5Var.f23503k;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return nb5Var;
            }
            nb5Var = nb5Var.f23506n;
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static final String m2534E(byte[] bArr, String str) {
        int length = str.length();
        int i = 0;
        int iMax = Math.max(0, length - 2);
        int i2 = 0;
        while (true) {
            if (i >= iMax) {
                if (i == i2) {
                    return str;
                }
                if (i >= length) {
                    return ul8.m10752P(bArr, i2, 5);
                }
            } else if (str.charAt(i) == '%') {
                int i3 = i + 3;
                try {
                    String strSubstring = str.substring(i + 1, i3);
                    vv6.m11125k(16);
                    bArr[i2] = (byte) Integer.parseInt(strSubstring, 16);
                    i2++;
                    i = i3;
                } catch (NumberFormatException unused) {
                    bArr[i2] = (byte) str.charAt(i);
                    i2++;
                    i++;
                }
            }
            bArr[i2] = (byte) str.charAt(i);
            i2++;
            i++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static final String m2535F(uk5 uk5Var, String str) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21332I8, new Object[0]);
        }
        return z14.m12812k(uk5Var, sk5.f32500i) ? jd4.m5641b(mc4.f21960xc, new Object[0]) : str;
    }

    /* JADX INFO: renamed from: G */
    public static final void m2536G(dz3 dz3Var, vs8 vs8Var, vs8 vs8Var2, ep3 ep3Var, boolean z) {
        kf5 kf5Var = (kf5) ep3Var.f8166j;
        int i = kf5Var.f17778k;
        if (i > 1) {
            dz3Var.m2685B(new qx8(0, vs8Var.f37527k.toString(), vs8Var2.f37527k.toString(), vs8Var.f37528l, vs8Var2.f37528l, 0L, false, 32));
            return;
        }
        if (i == 1) {
            s71 s71Var = (s71) kf5Var.f17776i[0];
            long jM8900c = qr4.m8900c(s71Var.f31718c, s71Var.f31719d);
            s71 s71Var2 = (s71) ((kf5) ep3Var.f8166j).f17776i[0];
            long jM8900c2 = qr4.m8900c(s71Var2.f31716a, s71Var2.f31717b);
            if (dx8.m2611d(jM8900c) && dx8.m2611d(jM8900c2)) {
                return;
            }
            dz3Var.m2685B(new qx8(dx8.m2614g(jM8900c), qr4.m8891G(jM8900c, vs8Var), qr4.m8891G(jM8900c2, vs8Var2), vs8Var.f37528l, vs8Var2.f37528l, 0L, z, 32));
        }
    }

    /* JADX INFO: renamed from: H */
    public static final jv7 m2537H(k93 k93Var) {
        k93Var.m6065c0(1967007413);
        Object[] objArr = new Object[0];
        Object objM6051Q = k93Var.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = new ls7((byte) 1);
            k93Var.m6083l0(objM6051Q);
        }
        jv7 jv7Var = (jv7) cp4.m2008O(objArr, jv7.f16827m, (w73) objM6051Q, k93Var, 384);
        jv7Var.f16830k = (lv7) k93Var.m6078j(nv7.f24455a);
        k93Var.m6090p(false);
        return jv7Var;
    }

    /* JADX INFO: renamed from: I */
    public static rd9 m2538I(String str) {
        String strSubstring;
        String strSubstring2;
        String str2 = hz5.f13543j;
        String strM10759W = !z14.m12812k(str2, "/") ? ul8.m10759W(str, str2, "/") : str;
        int i = 0;
        boolean z = true;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (i < strM10759W.length()) {
            char cCharAt = strM10759W.charAt(i);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i4 == -1 && i2 == -1) {
                            i4 = i + 1;
                        }
                    } else if (z && i4 == -1 && i2 == -1) {
                        int i7 = i + 2;
                        if (i7 < str.length() && str.charAt(i + 1) == '/' && str.charAt(i7) == '/') {
                            i5 = i + 3;
                            z = false;
                            i6 = i;
                            i = i7;
                        } else if (strM10759W.equals(str)) {
                            i3 = i + 1;
                            i6 = i;
                            i = i3;
                            i5 = i;
                        }
                    }
                } else if (i3 == -1 && i4 == -1 && i2 == -1) {
                    i3 = i5 == -1 ? 0 : i;
                    z = false;
                }
            } else if (i2 == -1) {
                i2 = i + 1;
            }
            i++;
        }
        int iMin = Math.min(i2 == -1 ? Integer.MAX_VALUE : i2 - 1, strM10759W.length());
        int iMin2 = Math.min(i4 == -1 ? Integer.MAX_VALUE : i4 - 1, iMin);
        if (i5 != -1) {
            strSubstring2 = strM10759W.substring(0, i6);
            strSubstring = strM10759W.substring(i5, Math.min(i3 != -1 ? i3 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i3 != -1 ? strM10759W.substring(i3, iMin2) : null;
        String strSubstring4 = i4 != -1 ? strM10759W.substring(i4, iMin) : null;
        String strSubstring5 = i2 != -1 ? strM10759W.substring(i2, strM10759W.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(strSubstring2 != null ? strSubstring2.length() : 0, Math.max(strSubstring != null ? strSubstring.length() : 0, Math.max(strSubstring3 != null ? strSubstring3.length() : 0, Math.max(strSubstring4 != null ? strSubstring4.length() : 0, strSubstring5 != null ? strSubstring5.length() : 0)))) - 2)];
        String strM2534E = strSubstring2 != null ? m2534E(bArr, strSubstring2) : null;
        String strM2534E2 = strSubstring != null ? m2534E(bArr, strSubstring) : null;
        String strM2534E3 = strSubstring3 != null ? m2534E(bArr, strSubstring3) : null;
        if (strSubstring4 != null) {
            m2534E(bArr, strSubstring4);
        }
        if (strSubstring5 != null) {
            m2534E(bArr, strSubstring5);
        }
        return new rd9(strM10759W, str2, strM2534E, strM2534E2, strM2534E3);
    }

    /* JADX INFO: renamed from: J */
    public static Object m2539J(z3a z3aVar) throws ExecutionException {
        if (z3aVar.m12881i()) {
            return z3aVar.m12879g();
        }
        if (z3aVar.f42808d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(z3aVar.m12878f());
    }

    /* JADX INFO: renamed from: K */
    public static void m2540K(Object obj, Object obj2) {
        if (obj == null) {
            fr2.m3614m("null key in entry: null=".concat(String.valueOf(obj2)));
        } else {
            if (obj2 != null) {
                return;
            }
            fr2.m3614m(ml1.m7224l("null value in entry: ", obj.toString(), "=null"));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m2541a(int i, w73 w73Var, k93 k93Var) {
        int i2;
        w73Var.getClass();
        k93Var.m6067d0(514421832);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            b04.m763a((i2 << 3) & 112, 1, w73Var, k93Var, false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new n10(w73Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2542b(ik6 ik6Var, w73 w73Var, y73 y73Var, jo5 jo5Var, k93 k93Var, int i) {
        jo5 jo5Var2;
        jo5 jo5Var3;
        int i2;
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(496736833);
        int i3 = i | (k93Var.m6070f(ik6Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | 1024;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    jo5Var3 = (jo5) x11.m11772I(fk7.m3566a(jo5.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i2 = i3 & (-7169);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-7169);
                jo5Var3 = jo5Var;
            }
            k93Var.m6091q();
            boolean z = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                nk6 nk6Var = new nk6(ik6Var.f14710i, ik6Var.f14707f, ik6Var.f14708g, ik6Var.f14709h, ik6Var.f14706e, false);
                k93Var.m6083l0(nk6Var);
                objM6051Q = nk6Var;
            }
            m2543c((nk6) objM6051Q, w73Var, y73Var, jo5Var3, k93Var, (i2 & 1008) | 4096, 0);
            jo5Var2 = jo5Var3;
        } else {
            k93Var.m6056W();
            jo5Var2 = jo5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) ik6Var, w73Var, (Object) y73Var, (Object) jo5Var2, i, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX INFO: renamed from: c */
    public static final void m2543c(nk6 nk6Var, w73 w73Var, y73 y73Var, jo5 jo5Var, k93 k93Var, int i, int i2) {
        int i3;
        jo5 jo5Var2;
        Object rh6Var;
        int i4;
        int i5;
        jo5 jo5Var3 = jo5Var;
        nk6Var.getClass();
        Object obj = nk6Var.f23997a;
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(1899483478);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(nk6Var) : k93Var.m6074h(nk6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) != 0) {
                i5 = 1024;
            } else {
                if ((i & 4096) == 0 ? k93Var.m6070f(jo5Var3) : k93Var.m6074h(jo5Var3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            i3 |= i5;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    jo5Var3 = (jo5) x11.m11772I(fk7.m3566a(jo5.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i3 &= -7169;
                }
            }
            int i6 = i3;
            jo5 jo5Var4 = jo5Var3;
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(jo5Var4.f16519g, k93Var, 0);
            ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var, k93Var);
            boolean zM6070f = k93Var.m6070f(obj);
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (zM6070f || objM6051Q == obj2) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            int i7 = (i6 & 7168) ^ 3072;
            int i8 = i6 & 14;
            boolean zM6070f2 = ((i7 > 2048 && k93Var.m6074h(jo5Var4)) || (i6 & 3072) == 2048) | (i8 == 4 || ((i6 & 8) != 0 && k93Var.m6074h(nk6Var))) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj2) {
                i4 = i7;
                rh6Var = new rh6(jo5Var4, nk6Var, ef5VarM4851u, ef5Var, null, (byte) 3);
                ef5VarM4851u = ef5VarM4851u;
                ef5Var = ef5Var;
                k93Var.m6083l0(rh6Var);
            } else {
                rh6Var = objM6051Q2;
                i4 = i7;
            }
            ni0.m7558l(jo5Var4, obj, (m83) rh6Var, k93Var);
            boolean z = ((i4 > 2048 && k93Var.m6074h(jo5Var4)) || (
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x017c: ARITH (r0v14 'z' boolean) = (wrap boolean:?: TERNARY null = ((((r7v4 'i4' int) > (2048 int) && (wrap boolean:0x015e: INVOKE (r30v0 'k93Var' k93), (r1v9 'jo5Var4' jo5) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:351)) == true) || (wrap int:0x0164: ARITH (r0v7 int) & (3072 int) A[WRAPPED] (LINE:357)) == (2048 int))) ? true : false) | (wrap boolean:?: TERNARY null = (((r13v1 'i8' int) == (4 int) || ((wrap int:0x016f: ARITH (r25v0 'i6' int) & (8 int) A[WRAPPED] (LINE:368)) != (0 int) && (wrap boolean:0x0173: INVOKE (r30v0 'k93Var' k93), (r26v0 'nk6Var' nk6) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:372)) == true))) ? true : false) A[DECLARE_VAR] (LINE:381) in method: du4.c(nk6, w73, y73, jo5, k93, int, int):void, file: classes.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v7 int
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 694
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.du4.m2543c(nk6, w73, y73, jo5, k93, int, int):void");
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0053  */
        /* JADX WARN: Code duplicated, block: B:24:0x0055  */
        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        /* JADX WARN: Code duplicated, block: B:32:0x0074 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:33:0x0076  */
        /* JADX WARN: Code duplicated, block: B:36:0x007b  */
        /* JADX WARN: Code duplicated, block: B:38:0x0089  */
        /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d6 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:50:0x00db A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:52:0x00e0 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:57:0x0104  */
        /* JADX WARN: Code duplicated, block: B:62:0x0141  */
        /* JADX WARN: Code duplicated, block: B:64:0x0152  */
        /* JADX WARN: Code duplicated, block: B:67:0x015e  */
        /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
        /* JADX INFO: renamed from: d */
        public static final void m2544d(boolean z, ob5 ob5Var, boolean z2, ae7 ae7Var, k93 k93Var, int i, int i2) {
            boolean z3;
            int i3;
            ae7 ae7Var2;
            int i4;
            boolean z4;
            ob5 ob5Var2;
            boolean z5;
            hj7 hj7VarM6095u;
            int i5;
            lb5 lb5Var;
            ae7 ae7Var3;
            ae7 ae7Var4;
            boolean z6;
            ob5 ob5Var3;
            nc1 nc1Var;
            ae7 ae7Var5;
            float f;
            jg8 jg8VarM8872a;
            long j;
            jg8 jg8VarM4851u;
            boolean zM6070f;
            Object objM6051Q;
            k93 k93Var2 = k93Var;
            k93Var2.m6067d0(408580840);
            int i6 = i | (k93Var2.m6072g(z) ? 4 : 2);
            int i7 = i6 | 384;
            int i8 = i2 & 8;
            if (i8 != 0) {
                i3 = i6 | 3456;
                z3 = z2;
            } else {
                z3 = z2;
                i3 = i7 | (k93Var2.m6072g(z3) ? 2048 : 1024);
            }
            if ((i2 & 16) == 0) {
                ae7Var2 = ae7Var;
                int i9 = k93Var2.m6070f(ae7Var2) ? 16384 : 8192;
                i4 = i3 | i9 | 196608;
                if ((74899 & i4) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (k93Var2.m6053T(i4 & 1, z4)) {
                    k93Var2.m6058Y();
                    i5 = i & 1;
                    lb5Var = lb5.f19503i;
                    if (i5 != 0 || k93Var2.m6036B()) {
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            nc1Var = ((e15) k93Var2.m6078j(h15.f12043a)).f7018a;
                            ae7Var5 = nc1Var.f23588b0;
                            if (ae7Var5 == null) {
                                ae7Var3 = new ae7(pc1.m8381b(nc1Var, j15.f15528w), pc1.m8381b(nc1Var, j15.f15529x), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15525t)), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15526u)));
                                nc1Var.f23588b0 = ae7Var3;
                            } else {
                                ae7Var3 = ae7Var5;
                            }
                        } else {
                            ae7Var3 = ae7Var2;
                        }
                        ae7Var4 = ae7Var3;
                        z6 = z3;
                        ob5Var3 = lb5Var;
                    } else {
                        k93Var2.m6056W();
                        z6 = z3;
                        ae7Var4 = ae7Var2;
                        ob5Var3 = ob5Var;
                    }
                    k93Var2.m6091q();
                    if (z) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    jg8VarM8872a = AbstractC0622qr.m8872a(f, qu4.m8970z(pc5.f27110j, k93Var2), null, k93Var2, 0, 12);
                    ae7Var4.getClass();
                    if (z6) {
                        if (z) {
                            j = ae7Var4.f647a;
                        } else if (z) {
                            j = ae7Var4.f650d;
                        } else {
                            j = ae7Var4.f648b;
                        }
                    } else if (z) {
                        j = ae7Var4.f649c;
                    } else {
                        j = ae7Var4.f650d;
                    }
                    if (z6) {
                        k93Var2.m6065c0(1194671677);
                        jg8VarM4851u = ya8.m12565a(j, qu4.m8970z(pc5.f27111k, k93Var2), null, k93Var, 0, 12);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(1194849338);
                        jg8VarM4851u = i15.m4851u(new bc1(j), k93Var2);
                        k93Var2.m6090p(false);
                    }
                    ob5 ob5VarM7967k = ob8.m7967k(ni0.m7529P(ob8.m7979w(ob5Var3.mo6714D(lb5Var).mo6714D(lb5Var), 2), 2.0f), j15.f15527v);
                    zM6070f = k93Var2.m6070f(jg8VarM4851u) | k93Var2.m6070f(jg8VarM8872a);
                    objM6051Q = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new iy4(jg8VarM4851u, jg8VarM8872a, (byte) 4);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    z14.m12803a(ob5VarM7967k, (y73) objM6051Q, k93Var2, 0);
                    ob5Var2 = ob5Var3;
                    z5 = z6;
                    ae7Var2 = ae7Var4;
                } else {
                    k93Var2.m6056W();
                    ob5Var2 = ob5Var;
                    z5 = z3;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new wp5(z, ob5Var2, z5, ae7Var2, i, i2);
                }
            }
            ae7Var2 = ae7Var;
            i4 = i3 | i9 | 196608;
            if ((74899 & i4) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var2.m6053T(i4 & 1, z4)) {
                k93Var2.m6058Y();
                i5 = i & 1;
                lb5Var = lb5.f19503i;
                if (i5 != 0) {
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        nc1Var = ((e15) k93Var2.m6078j(h15.f12043a)).f7018a;
                        ae7Var5 = nc1Var.f23588b0;
                        if (ae7Var5 == null) {
                            ae7Var3 = new ae7(pc1.m8381b(nc1Var, j15.f15528w), pc1.m8381b(nc1Var, j15.f15529x), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15525t)), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15526u)));
                            nc1Var.f23588b0 = ae7Var3;
                        } else {
                            ae7Var3 = ae7Var5;
                        }
                    } else {
                        ae7Var3 = ae7Var2;
                    }
                    ae7Var4 = ae7Var3;
                    z6 = z3;
                    ob5Var3 = lb5Var;
                } else {
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        nc1Var = ((e15) k93Var2.m6078j(h15.f12043a)).f7018a;
                        ae7Var5 = nc1Var.f23588b0;
                        if (ae7Var5 == null) {
                            ae7Var3 = new ae7(pc1.m8381b(nc1Var, j15.f15528w), pc1.m8381b(nc1Var, j15.f15529x), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15525t)), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15526u)));
                            nc1Var.f23588b0 = ae7Var3;
                        } else {
                            ae7Var3 = ae7Var5;
                        }
                    } else {
                        ae7Var3 = ae7Var2;
                    }
                    ae7Var4 = ae7Var3;
                    z6 = z3;
                    ob5Var3 = lb5Var;
                }
                k93Var2.m6091q();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 0.0f;
                }
                jg8VarM8872a = AbstractC0622qr.m8872a(f, qu4.m8970z(pc5.f27110j, k93Var2), null, k93Var2, 0, 12);
                ae7Var4.getClass();
                if (z6) {
                    if (z) {
                        j = ae7Var4.f647a;
                    } else if (z) {
                        j = ae7Var4.f648b;
                    } else {
                        j = ae7Var4.f650d;
                    }
                } else if (z) {
                    j = ae7Var4.f649c;
                } else {
                    j = ae7Var4.f650d;
                }
                if (z6) {
                    k93Var2.m6065c0(1194671677);
                    jg8VarM4851u = ya8.m12565a(j, qu4.m8970z(pc5.f27111k, k93Var2), null, k93Var, 0, 12);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(1194849338);
                    jg8VarM4851u = i15.m4851u(new bc1(j), k93Var2);
                    k93Var2.m6090p(false);
                }
                ob5 ob5VarM7967k2 = ob8.m7967k(ni0.m7529P(ob8.m7979w(ob5Var3.mo6714D(lb5Var).mo6714D(lb5Var), 2), 2.0f), j15.f15527v);
                zM6070f = k93Var2.m6070f(jg8VarM4851u) | k93Var2.m6070f(jg8VarM8872a);
                objM6051Q = k93Var2.m6051Q();
                if (zM6070f) {
                    objM6051Q = new iy4(jg8VarM4851u, jg8VarM8872a, (byte) 4);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new iy4(jg8VarM4851u, jg8VarM8872a, (byte) 4);
                    k93Var2.m6083l0(objM6051Q);
                }
                z14.m12803a(ob5VarM7967k2, (y73) objM6051Q, k93Var2, 0);
                ob5Var2 = ob5Var3;
                z5 = z6;
                ae7Var2 = ae7Var4;
            } else {
                k93Var2.m6056W();
                ob5Var2 = ob5Var;
                z5 = z3;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new wp5(z, ob5Var2, z5, ae7Var2, i, i2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0063 A[LOOP:0: B:4:0x000d->B:34:0x0063, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:42:0x0066 A[EDGE_INSN: B:42:0x0066->B:35:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:34:0x0063], SYNTHETIC] */
        /* JADX INFO: renamed from: e */
        public static final h38 m2545e(te4 te4Var, boolean z) {
            nb5 nb5Var = (nb5) te4Var.f33828N.f13144g;
            j32 j32Var = null;
            if ((nb5Var.f23504l & 8) != 0) {
                loop0: while (nb5Var != null) {
                    if ((nb5Var.f23503k & 8) == 0) {
                        if ((nb5Var.f23504l & 8) != 0) {
                            break;
                            break;
                        }
                        nb5Var = nb5Var.f23506n;
                    } else {
                        nb5 nb5VarM11348K = nb5Var;
                        kf5 kf5Var = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof f38) {
                                j32Var = nb5VarM11348K;
                                break loop0;
                            }
                            if ((nb5VarM11348K.f23503k & 8) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i = 0;
                                for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                    if ((nb5Var2.f23503k & 8) != 0) {
                                        i++;
                                        if (i == 1) {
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
                                if (i != 1) {
                                }
                            }
                            nb5VarM11348K = C0823w5.m11348K(kf5Var);
                        }
                        if ((nb5Var.f23504l & 8) != 0) {
                            break;
                        }
                        nb5Var = nb5Var.f23506n;
                    }
                }
            }
            j32Var.getClass();
            nb5 nb5Var3 = ((nb5) ((f38) j32Var)).f23501i;
            c38 c38VarM10254w = te4Var.m10254w();
            if (c38VarM10254w == null) {
                c38VarM10254w = new c38();
            }
            return new h38(nb5Var3, z, te4Var, c38VarM10254w);
        }

        /* JADX INFO: renamed from: f */
        public static final hb8 m2546f(int i, int i2) {
            u82.m10658a(i);
            u82 u82Var = new u82(i);
            u82.m10658a(i2);
            return new hb8(u82Var, new u82(i2));
        }

        /* JADX WARN: Code duplicated, block: B:148:0x035b  */
        /* JADX WARN: Code duplicated, block: B:174:0x0417  */
        /* JADX WARN: Code duplicated, block: B:177:0x0422  */
        /* JADX WARN: Code duplicated, block: B:178:0x0425  */
        /* JADX WARN: Code duplicated, block: B:181:0x042f  */
        /* JADX WARN: Code duplicated, block: B:182:0x0432  */
        /* JADX WARN: Code duplicated, block: B:187:0x0456  */
        /* JADX WARN: Code duplicated, block: B:190:0x0498  */
        /* JADX WARN: Code duplicated, block: B:193:0x049d  */
        /* JADX WARN: Code duplicated, block: B:197:0x0512  */
        /* JADX WARN: Code duplicated, block: B:200:0x0522 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:202:0x0527  */
        /* JADX INFO: renamed from: g */
        public static final void m2547g(final j39 j39Var, w73 w73Var, final w73 w73Var2, final y73 y73Var, y73 y73Var2, wo6 wo6Var, id0 id0Var, k93 k93Var, int i, int i2) {
            int i3;
            y73 y73Var3;
            wo6 wo6Var2;
            id0 id0Var2;
            y73 y73Var4;
            wo6 wo6Var3;
            id0 id0Var3;
            int i4;
            ef5 ef5Var;
            ef5 ef5Var2;
            String str;
            wo6 wo6Var4;
            final long j;
            ef5 ef5Var3;
            final y73 y73Var5;
            int i5;
            boolean z;
            int i6;
            boolean z2;
            boolean z3;
            boolean z4;
            Object objM6051Q;
            boolean z5;
            boolean zM6070f;
            Object objM6051Q2;
            Object obj;
            final ef5 ef5Var4;
            final wo6 wo6Var5;
            boolean zM6070f2;
            Object objM6051Q3;
            final id0 id0Var4;
            String str2;
            wo6 wo6Var6;
            boolean z6;
            String strM2880a;
            boolean z7;
            w73Var.getClass();
            w73Var2.getClass();
            k93Var.m6067d0(-1979201804);
            if ((i & 6) == 0) {
                i3 = ((i & 8) == 0 ? k93Var.m6070f(j39Var) : k93Var.m6074h(j39Var) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            if ((i & 48) == 0) {
                i3 |= k93Var.m6074h(w73Var) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i3 |= k93Var.m6074h(w73Var2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= k93Var.m6074h(y73Var) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    y73Var3 = y73Var2;
                    int i7 = k93Var.m6074h(y73Var3) ? 16384 : 8192;
                    i3 |= i7;
                } else {
                    y73Var3 = y73Var2;
                }
                i3 |= i7;
            } else {
                y73Var3 = y73Var2;
            }
            if ((196608 & i) == 0) {
                i3 |= 65536;
            }
            if ((1572864 & i) == 0) {
                i3 |= 524288;
            }
            if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
                k93Var.m6058Y();
                int i8 = i & 1;
                C0769up c0769up = ti1.f33974a;
                if (i8 == 0 || k93Var.m6036B()) {
                    if ((i2 & 16) != 0) {
                        y73Var3 = (y73) k93Var.m6078j(o59.f24864a);
                        i3 &= -57345;
                    }
                    qx7 qx7VarM1626a = c84.m1626a(k93Var);
                    boolean zM6070f3 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q4 == c0769up) {
                        objM6051Q4 = ov6.m8183k(wo6.class, qx7VarM1626a, null, null, k93Var);
                    }
                    wo6Var3 = (wo6) objM6051Q4;
                    qx7 qx7VarM1626a2 = c84.m1626a(k93Var);
                    boolean zM6070f4 = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a2);
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (zM6070f4 || objM6051Q5 == c0769up) {
                        objM6051Q5 = ov6.m8183k(id0.class, qx7VarM1626a2, null, null, k93Var);
                    }
                    id0Var3 = (id0) objM6051Q5;
                    i4 = i3 & (-4128769);
                } else {
                    k93Var.m6056W();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    i4 = i3 & (-4128769);
                    wo6Var3 = wo6Var;
                    id0Var3 = id0Var;
                }
                k93Var.m6091q();
                String str3 = j39Var.f15651a;
                Object objM6051Q6 = k93Var.m6051Q();
                if (objM6051Q6 == c0769up) {
                    objM6051Q6 = ni0.m7578z(k93Var);
                    k93Var.m6083l0(objM6051Q6);
                }
                final zo1 zo1Var = (zo1) objM6051Q6;
                boolean zM6070f5 = k93Var.m6070f(str3) | k93Var.m6070f(id0Var3);
                Object objM6051Q7 = k93Var.m6051Q();
                if (zM6070f5 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new d99(id0Var3.m5004m(), Long.valueOf(id0Var3.m5005n()), id0Var3.f14322p.f32186i.getValue());
                    k93Var.m6083l0(objM6051Q7);
                }
                d99 d99Var = (d99) objM6051Q7;
                final String str4 = (String) d99Var.f5746i;
                long jLongValue = ((Number) d99Var.f5747j).longValue();
                final t07 t07Var = (t07) d99Var.f5748k;
                boolean zM6070f6 = k93Var.m6070f(str3);
                Object objM6051Q8 = k93Var.m6051Q();
                if (zM6070f6 || objM6051Q8 == c0769up) {
                    objM6051Q8 = i15.m4847q(wn2.f38991i);
                    k93Var.m6083l0(objM6051Q8);
                }
                ef5 ef5Var5 = (ef5) objM6051Q8;
                boolean zM6070f7 = k93Var.m6070f(str3);
                Object objM6051Q9 = k93Var.m6051Q();
                if (zM6070f7 || objM6051Q9 == c0769up) {
                    objM6051Q9 = i15.m4847q(xn2.f40641i);
                    k93Var.m6083l0(objM6051Q9);
                }
                ef5 ef5Var6 = (ef5) objM6051Q9;
                boolean zM6070f8 = k93Var.m6070f(str3);
                Object objM6051Q10 = k93Var.m6051Q();
                if (zM6070f8 || objM6051Q10 == c0769up) {
                    objM6051Q10 = i15.m4847q(co2.f4694i);
                    k93Var.m6083l0(objM6051Q10);
                }
                final ef5 ef5Var7 = (ef5) objM6051Q10;
                boolean zM6070f9 = k93Var.m6070f(str3);
                Object objM6051Q11 = k93Var.m6051Q();
                if (zM6070f9 || objM6051Q11 == c0769up) {
                    objM6051Q11 = i15.m4847q(Boolean.TRUE);
                    k93Var.m6083l0(objM6051Q11);
                }
                ef5 ef5Var8 = (ef5) objM6051Q11;
                boolean zM6070f10 = k93Var.m6070f(str3);
                Object objM6051Q12 = k93Var.m6051Q();
                if (zM6070f10 || objM6051Q12 == c0769up) {
                    objM6051Q12 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q12);
                }
                final ef5 ef5Var9 = (ef5) objM6051Q12;
                boolean zM6070f11 = k93Var.m6070f(str3);
                Object objM6051Q13 = k93Var.m6051Q();
                if (zM6070f11 || objM6051Q13 == c0769up) {
                    objM6051Q13 = i15.m4847q(null);
                    k93Var.m6083l0(objM6051Q13);
                }
                final ef5 ef5Var10 = (ef5) objM6051Q13;
                boolean zM6070f12 = k93Var.m6070f(str3);
                int i9 = i4;
                Object objM6051Q14 = k93Var.m6051Q();
                if (zM6070f12 || objM6051Q14 == c0769up) {
                    objM6051Q14 = new hy5(0);
                    k93Var.m6083l0(objM6051Q14);
                }
                final hy5 hy5Var = (hy5) objM6051Q14;
                boolean zM6070f13 = k93Var.m6070f(str3);
                Object objM6051Q15 = k93Var.m6051Q();
                if (zM6070f13 || objM6051Q15 == c0769up) {
                    objM6051Q15 = i15.m4847q(Boolean.FALSE);
                    k93Var.m6083l0(objM6051Q15);
                }
                final ef5 ef5Var11 = (ef5) objM6051Q15;
                Integer numValueOf = Integer.valueOf(hy5Var.m4727h());
                boolean zM6070f14 = k93Var.m6070f(ef5Var8) | k93Var.m6070f(ef5Var10) | k93Var.m6070f(str3) | k93Var.m6070f(str4) | k93Var.m6074h(id0Var3) | k93Var.m6068e(jLongValue) | k93Var.m6074h(wo6Var3) | k93Var.m6070f(ef5Var5) | k93Var.m6070f(ef5Var6);
                Object objM6051Q16 = k93Var.m6051Q();
                if (zM6070f14 || objM6051Q16 == c0769up) {
                    wo6 wo6Var7 = wo6Var3;
                    ef5Var = ef5Var5;
                    ef5Var2 = ef5Var8;
                    objM6051Q16 = new r59(str3, wo6Var7, ef5Var2, ef5Var10, str4, id0Var3, jLongValue, ef5Var, ef5Var6, null);
                    str = str3;
                    wo6Var4 = wo6Var7;
                    j = jLongValue;
                    ef5Var3 = ef5Var6;
                    k93Var.m6083l0(objM6051Q16);
                } else {
                    ef5Var = ef5Var5;
                    ef5Var2 = ef5Var8;
                    wo6Var4 = wo6Var3;
                    ef5Var3 = ef5Var6;
                    str = str3;
                    j = jLongValue;
                }
                ni0.m7560m(str, wo6Var4, numValueOf, (m83) objM6051Q16, k93Var);
                k93Var.m6065c0(657651650);
                List list = (List) ef5Var.getValue();
                final String str5 = str;
                final ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    gr6 gr6Var = (gr6) it.next();
                    jk4 jk4Var = gr6Var.f11690b;
                    jk4 jk4Var2 = gr6Var.f11690b;
                    boolean z8 = gr6Var.f11691c;
                    Iterator it2 = it;
                    boolean z9 = jk4Var.f16365o == lk4.f19990k;
                    Boolean bool = (Boolean) ((Map) ef5Var3.getValue()).get(gr6Var.f11689a);
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : z8;
                    String str6 = gr6Var.f11689a;
                    if (z9) {
                        k93Var.m6065c0(1128757095);
                        str2 = str6;
                        wo6Var6 = wo6Var4;
                        z6 = false;
                        strM2880a = ec4.m2880a((dl8) bk8.f2822I0.getValue(), new Object[0], k93Var);
                    } else {
                        str2 = str6;
                        wo6Var6 = wo6Var4;
                        z6 = false;
                        k93Var.m6065c0(631816147);
                        strM2880a = jk4Var2.f16353c;
                        if (nl8.m7654p0(strM2880a)) {
                            strM2880a = ec4.m2880a((dl8) kk8.f18187g0.getValue(), new Object[0], k93Var);
                        }
                    }
                    k93Var.m6090p(z6);
                    String str7 = strM2880a;
                    String str8 = jk4Var2.f16352b;
                    if (zBooleanValue == z8) {
                        gk4 gk4Var = jk4Var2.f16366p;
                        if (zBooleanValue ? gk4Var.f11324b : gk4Var.f11323a) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    } else {
                        z7 = true;
                    }
                    arrayList.add(new C0716t9(str2, str7, str8, z9, zBooleanValue, z7));
                    it = it2;
                    wo6Var4 = wo6Var6;
                }
                wo6 wo6Var8 = wo6Var4;
                k93Var.m6090p(false);
                boolean zBooleanValue2 = ((Boolean) ef5Var2.getValue()).booleanValue();
                boolean zBooleanValue3 = ((Boolean) ef5Var9.getValue()).booleanValue();
                String str9 = (String) 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0391: CHECK_CAST (r35v1 'str9' java.lang.String) = (java.lang.String) (wrap java.lang.Object:0x038b: INVOKE (r26v0 ?? I:??[OBJECT, ARRAY]) INTERFACE call: jg8.getValue():java.lang.Object A[MD:():java.lang.Object (m), WRAPPED] (LINE:908)) in method: du4.g(j39, w73, w73, y73, y73, wo6, id0, k93, int, int):void, file: classes.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1427
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.du4.m2547g(j39, w73, w73, y73, y73, wo6, id0, k93, int, int):void");
            }

            /* JADX INFO: renamed from: h */
            public static final boolean m2548h(String str, id0 id0Var, long j) {
                return str != null && !id0Var.f14301A && z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j;
            }

            /* JADX INFO: renamed from: i */
            public static rd9 m2549i(String str) {
                String str2 = hz5.f13543j;
                StringBuilder sb = new StringBuilder();
                sb.append("file:");
                if (str != null) {
                    sb.append(str);
                }
                return new rd9(sb.toString(), str2, "file", null, str);
            }

            /* JADX INFO: renamed from: j */
            public static Object m2550j(z3a z3aVar) throws InterruptedException {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    fr2.m3619r("Must not be called on the main application thread");
                    return null;
                }
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
                    fr2.m3619r("Must not be called on GoogleApiHandler thread.");
                    return null;
                }
                tt4.m10388n(z3aVar, "Task must not be null");
                if (z3aVar.m12880h()) {
                    return m2539J(z3aVar);
                }
                vk1 vk1Var = new vk1((byte) 25);
                m0a m0aVar = wq8.f39156b;
                z3aVar.m12875c(m0aVar, vk1Var);
                z3aVar.m12874b(m0aVar, vk1Var);
                z3aVar.f42806b.m4351l(new s2a(m0aVar, (wr5) vk1Var));
                z3aVar.m12886n();
                ((CountDownLatch) vk1Var.f37208i).await();
                return m2539J(z3aVar);
            }

            /* JADX INFO: renamed from: k */
            public static Object m2551k(z3a z3aVar, long j) throws TimeoutException {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    fr2.m3619r("Must not be called on the main application thread");
                    return null;
                }
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
                    fr2.m3619r("Must not be called on GoogleApiHandler thread.");
                    return null;
                }
                tt4.m10388n(z3aVar, "Task must not be null");
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt4.m10388n(timeUnit, "TimeUnit must not be null");
                if (z3aVar.m12880h()) {
                    return m2539J(z3aVar);
                }
                vk1 vk1Var = new vk1((byte) 25);
                m0a m0aVar = wq8.f39156b;
                z3aVar.m12875c(m0aVar, vk1Var);
                z3aVar.m12874b(m0aVar, vk1Var);
                z3aVar.f42806b.m4351l(new s2a(m0aVar, (wr5) vk1Var));
                z3aVar.m12886n();
                if (((CountDownLatch) vk1Var.f37208i).await(j, timeUnit)) {
                    return m2539J(z3aVar);
                }
                throw new TimeoutException("Timed out waiting for Task");
            }

            /* JADX INFO: renamed from: l */
            public static String m2552l(int i, String str, int i2) {
                if (i < 0) {
                    return m15.m7062w("%s (%s) must not be negative", str, Integer.valueOf(i));
                }
                if (i2 >= 0) {
                    return m15.m7062w("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
                }
                fr2.m3618q(ov6.m8185m(i2, "negative size: "));
                return null;
            }

            /* JADX INFO: renamed from: m */
            public static z3a m2553m(Executor executor, Callable callable) {
                tt4.m10388n(executor, "Executor must not be null");
                z3a z3aVar = new z3a();
                executor.execute(new a93(z3aVar, callable, (byte) 20));
                return z3aVar;
            }

            /* JADX INFO: renamed from: n */
            public static void m2554n(String str, boolean z) {
                if (z) {
                    return;
                }
                fr2.m3618q(str);
            }

            /* JADX INFO: renamed from: o */
            public static void m2555o(boolean z) {
                if (z) {
                    return;
                }
                px7.m8572i();
            }

            /* JADX INFO: renamed from: p */
            public static void m2556p(int i, int i2) {
                String strM7062w;
                if (i < 0 || i >= i2) {
                    if (i < 0) {
                        strM7062w = m15.m7062w("%s (%s) must not be negative", "index", Integer.valueOf(i));
                    } else {
                        if (i2 < 0) {
                            fr2.m3618q(ov6.m8185m(i2, "negative size: "));
                            return;
                        }
                        strM7062w = m15.m7062w("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
                    }
                    throw new IndexOutOfBoundsException(strM7062w);
                }
            }

            /* JADX INFO: renamed from: q */
            public static void m2557q(Object obj, String str) {
                if (obj != null) {
                    return;
                }
                fr2.m3614m(str);
            }

            /* JADX INFO: renamed from: r */
            public static void m2558r(int i, int i2) {
                if (i < 0 || i > i2) {
                    fr2.m3616o(m2552l(i, "index", i2));
                }
            }

            /* JADX INFO: renamed from: s */
            public static void m2559s(int i, int i2, int i3) {
                String strM2552l;
                if (i < 0 || i2 < i || i2 > i3) {
                    if (i < 0 || i > i3) {
                        strM2552l = m2552l(i, "start index", i3);
                    } else {
                        strM2552l = (i2 < 0 || i2 > i3) ? m2552l(i2, "end index", i3) : m15.m7062w("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
                    }
                    throw new IndexOutOfBoundsException(strM2552l);
                }
            }

            /* JADX INFO: renamed from: t */
            public static void m2560t(boolean z) {
                if (!z) {
                    throw new IllegalStateException();
                }
            }

            /* JADX INFO: renamed from: u */
            public static z3a m2561u(Exception exc) {
                z3a z3aVar = new z3a();
                z3aVar.m12883k(exc);
                return z3aVar;
            }

            /* JADX INFO: renamed from: v */
            public static z3a m2562v(Object obj) {
                z3a z3aVar = new z3a();
                z3aVar.m12882j(obj);
                return z3aVar;
            }

            /* JADX INFO: renamed from: w */
            public static final nw7 m2563w(View view) {
                view.getClass();
                while (view != null) {
                    Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
                    nw7 nw7Var = tag instanceof nw7 ? (nw7) tag : null;
                    if (nw7Var != null) {
                        return nw7Var;
                    }
                    Object objM5864l = jt4.m5864l(view);
                    view = objM5864l instanceof View ? (View) objM5864l : null;
                }
                return null;
            }

            /* JADX INFO: renamed from: x */
            public static final String m2564x(rd9 rd9Var) {
                List listM2531B = m2531B(rd9Var);
                String str = rd9Var.f30337b;
                if (listM2531B.isEmpty()) {
                    return null;
                }
                String str2 = rd9Var.f30340e;
                str2.getClass();
                if (!ul8.m10761Y(str2, str, false)) {
                    str = "";
                }
                return xb1.m12066q0(listM2531B, rd9Var.f30337b, str, null, null, 60);
            }

            /* JADX INFO: renamed from: y */
            public static final int m2565y(tw5 tw5Var) {
                return (int) (tw5Var.f34777e == bv5.f3294i ? tw5Var.m10422i() & 4294967295L : tw5Var.m10422i() >> 32);
            }

            /* JADX INFO: renamed from: z */
            public static final pr3 m2566z() {
                pr3 pr3Var = f6704b;
                if (pr3Var != null) {
                    return pr3Var;
                }
                or3 or3Var = new or3("Filled.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1VarM7216d = ml1.m7216d(12.0f, 8.0f);
                vk1VarM7216d.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                vk1VarM7216d.m11056J(-2.0f, 0.9f, -2.0f, 2.0f);
                vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                vk1VarM7216d.m11064w();
                vk1VarM7216d.m11052F(12.0f, 10.0f);
                vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                vk1VarM7216d.m11064w();
                vk1VarM7216d.m11052F(12.0f, 16.0f);
                vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                vk1VarM7216d.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                pr3 pr3VarM8125e = or3Var.m8125e();
                f6704b = pr3VarM8125e;
                return pr3VarM8125e;
            }
        }
