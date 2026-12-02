package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ds7 {

    /* JADX INFO: renamed from: n */
    public static final kt2 f6632n;

    /* JADX INFO: renamed from: o */
    public static final kt2[] f6633o;

    /* JADX INFO: renamed from: p */
    public static pr3 f6634p;

    /* JADX INFO: renamed from: q */
    public static pr3 f6635q;

    /* JADX INFO: renamed from: r */
    public static pr3 f6636r;

    /* JADX INFO: renamed from: s */
    public static pr3 f6637s;

    /* JADX INFO: renamed from: a */
    public static final bh1 f6619a = new bh1(-1571120048, false, new gh1((byte) 0));

    /* JADX INFO: renamed from: b */
    public static final bh1 f6620b = new bh1(-1455401925, false, new dh1((byte) 23));

    /* JADX INFO: renamed from: c */
    public static final bh1 f6621c = new bh1(1589844648, false, new mh1((byte) 4));

    /* JADX INFO: renamed from: d */
    public static final bh1 f6622d = new bh1(-2131336809, false, new mh1((byte) 5));

    /* JADX INFO: renamed from: e */
    public static final bh1 f6623e = new bh1(145729006, false, new ph1((byte) 3));

    /* JADX INFO: renamed from: f */
    public static final Class[] f6624f = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: g */
    public static final int[] f6625g = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: h */
    public static final int[] f6626h = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: i */
    public static final int[] f6627i = {3, 6};

    /* JADX INFO: renamed from: j */
    public static final int[] f6628j = {1, 2, 4, 5, 7, 8};

    /* JADX INFO: renamed from: k */
    public static final kj7 f6629k = new kj7((byte) 1);

    /* JADX INFO: renamed from: l */
    public static final gm7 f6630l = new gm7((byte) 1);

    /* JADX INFO: renamed from: m */
    public static final de7 f6631m = new de7((byte) 2);

    static {
        kt2 kt2Var = new kt2(1L, "GET_CREDENTIAL");
        f6632n = kt2Var;
        f6633o = new kt2[]{kt2Var, new kt2(1L, "CREDENTIAL_REGISTRY"), new kt2(2L, "CLEAR_REGISTRY"), new kt2(1L, "CLEAR_CREATION_OPTIONS"), new kt2(1L, "CLEAR_CREDENTIAL_STATE"), new kt2(3L, "CREATE_CREDENTIAL"), new kt2(1L, "REGISTER_CREATION_OPTIONS"), new kt2(1L, "REGISTER_EXPORT"), new kt2(1L, "IMPORT_CREDENTIALS"), new kt2(1L, "SIGNAL_CREDENTIAL_STATE"), new kt2(1L, "CLEAR_EXPORT"), new kt2(3L, "IMPORT_CREDENTIALS_FOR_DEVICE_SETUP"), new kt2(3L, "EXPORT_CREDENTIALS_TO_DEVICE_SETUP"), new kt2(3L, "GET_CREDENTIAL_TRANSFER_CAPABILITIES")};
    }

    /* JADX INFO: renamed from: A */
    public static final void m2459A(StringBuilder sb, StringBuilder sb2, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb2.append(i);
    }

    /* JADX INFO: renamed from: B */
    public static final pr3 m2460B() {
        pr3 pr3Var = f6634p;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.ChatBubbleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(20.0f, 2.0f);
        vk1Var.m11049C(4.0f, 2.0f);
        vk1Var.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        vk1Var.m11061O(18.0f);
        vk1Var.m11050D(4.0f, -4.0f);
        vk1Var.m11048B(14.0f);
        vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        vk1Var.m11049C(22.0f, 4.0f);
        vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(20.0f, 16.0f);
        vk1Var.m11049C(6.0f, 16.0f);
        vk1Var.m11050D(-2.0f, 2.0f);
        vk1Var.m11049C(4.0f, 4.0f);
        vk1Var.m11048B(16.0f);
        vk1Var.m11061O(12.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f6634p = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: C */
    public static final String[] m2461C(bn1 bn1Var) {
        bn1Var.getClass();
        return (String[]) ((C0355jk) bn1Var).f16340b.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: D */
    public static final qo1 m2462D(cs7 cs7Var, boolean z, nn1 nn1Var) {
        d79 d79Var = (d79) nn1Var.mo914q().mo89O(d79.f5642j);
        qo1 qo1Var = d79Var != null ? d79Var.f5643i : null;
        if (!cs7Var.m2104g()) {
            q41 q41Var = cs7Var.f5047a;
            if (q41Var == null) {
                z14.m12800N("coroutineScope");
                throw null;
            }
            qo1 qo1Var2 = q41Var.f28327j;
            if (qo1Var == null) {
                qo1Var = tn2.f34412i;
            }
            return qo1Var2.mo88J(qo1Var);
        }
        if (qo1Var != null) {
            q41 q41Var2 = cs7Var.f5047a;
            if (q41Var2 != null) {
                return q41Var2.f28327j.mo88J(qo1Var);
            }
            z14.m12800N("coroutineScope");
            throw null;
        }
        if (z) {
            qo1 qo1Var3 = cs7Var.f5048b;
            if (qo1Var3 != null) {
                return qo1Var3;
            }
            z14.m12800N("transactionContext");
            throw null;
        }
        q41 q41Var3 = cs7Var.f5047a;
        if (q41Var3 != null) {
            return q41Var3.f28327j;
        }
        z14.m12800N("coroutineScope");
        throw null;
    }

    /* JADX INFO: renamed from: E */
    public static final pr3 m2463E() {
        pr3 pr3Var = f6635q;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Download", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(19.0f, 9.0f);
        vk1Var.m11048B(-4.0f);
        vk1Var.m11049C(15.0f, 3.0f);
        vk1Var.m11049C(9.0f, 3.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11049C(5.0f, 9.0f);
        vk1Var.m11050D(7.0f, 7.0f);
        vk1Var.m11050D(7.0f, -7.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(11.0f, 11.0f);
        vk1Var.m11049C(11.0f, 5.0f);
        vk1Var.m11048B(2.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(1.17f);
        vk1Var.m11049C(12.0f, 13.17f);
        vk1Var.m11049C(9.83f, 11.0f);
        vk1Var.m11049C(11.0f, 11.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(5.0f, 18.0f);
        vk1Var.m11048B(14.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11049C(5.0f, 20.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f6635q = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: F */
    public static final pr3 m2464F() {
        pr3 pr3Var = f6636r;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.HeartBroken", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(16.5f, 3.0f);
        vk1VarM7216d.m11066y(-0.96f, 0.0f, -1.9f, 0.25f, -2.73f, 0.69f);
        vk1VarM7216d.m11049C(12.0f, 9.0f);
        vk1VarM7216d.m11048B(3.0f);
        vk1VarM7216d.m11050D(-3.0f, 10.0f);
        vk1VarM7216d.m11050D(1.0f, -9.0f);
        vk1VarM7216d.m11048B(-3.0f);
        vk1VarM7216d.m11050D(1.54f, -5.39f);
        vk1VarM7216d.m11065x(10.47f, 3.61f, 9.01f, 3.0f, 7.5f, 3.0f);
        vk1VarM7216d.m11065x(4.42f, 3.0f, 2.0f, 5.42f, 2.0f, 8.5f);
        vk1VarM7216d.m11066y(0.0f, 4.13f, 4.16f, 7.18f, 10.0f, 12.5f);
        vk1VarM7216d.m11066y(5.47f, -4.94f, 10.0f, -8.26f, 10.0f, -12.5f);
        vk1VarM7216d.m11065x(22.0f, 5.42f, 19.58f, 3.0f, 16.5f, 3.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(10.24f, 16.73f);
        vk1VarM7216d.m11065x(6.45f, 13.34f, 4.0f, 11.0f, 4.0f, 8.5f);
        vk1VarM7216d.m11065x(4.0f, 6.54f, 5.54f, 5.0f, 7.5f, 5.0f);
        vk1VarM7216d.m11066y(0.59f, 0.0f, 1.19f, 0.15f, 1.73f, 0.42f);
        vk1VarM7216d.m11049C(7.35f, 12.0f);
        vk1VarM7216d.m11048B(3.42f);
        vk1VarM7216d.m11049C(10.24f, 16.73f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(15.13f, 15.53f);
        vk1VarM7216d.m11049C(17.69f, 7.0f);
        vk1VarM7216d.m11048B(-2.91f);
        vk1VarM7216d.m11050D(0.61f, -1.82f);
        vk1VarM7216d.m11065x(15.75f, 5.06f, 16.13f, 5.0f, 16.5f, 5.0f);
        vk1VarM7216d.m11065x(18.46f, 5.0f, 20.0f, 6.54f, 20.0f, 8.5f);
        vk1VarM7216d.m11065x(20.0f, 10.71f, 17.98f, 12.93f, 15.13f, 15.53f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f6636r = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: G */
    public static final pr3 m2465G() {
        pr3 pr3Var = f6637s;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(11.0f, 7.0f);
        vk1Var.m11048B(2.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(-2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(11.0f, 11.0f);
        vk1Var.m11048B(2.0f);
        vk1Var.m11061O(6.0f);
        vk1Var.m11048B(-2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(12.0f, 2.0f);
        vk1Var.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        vk1Var.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
        vk1Var.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
        vk1Var.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(12.0f, 20.0f);
        vk1Var.m11066y(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        vk1Var.m11056J(3.59f, -8.0f, 8.0f, -8.0f);
        vk1Var.m11056J(8.0f, 3.59f, 8.0f, 8.0f);
        vk1Var.m11056J(-3.59f, 8.0f, -8.0f, 8.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f6637s = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: H */
    public static final long m2466H(KeyEvent keyEvent) {
        return mr9.m7295c(keyEvent.getKeyCode());
    }

    /* JADX INFO: renamed from: I */
    public static final jw7 m2467I(pk9 pk9Var) {
        hw7 hw7Var = new hw7();
        kr1 kr1VarMo1182c = pk9Var instanceof qe3 ? ((qe3) pk9Var).mo1182c() : ir1.f15048b;
        kr1VarMo1182c.getClass();
        ok9 ok9VarMo1183e = pk9Var.mo1183e();
        ok9VarMo1183e.getClass();
        return (jw7) new s58(ok9VarMo1183e, hw7Var, kr1VarMo1182c).m9604M(fk7.m3566a(jw7.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* JADX INFO: renamed from: J */
    public static final int m2468J(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m2469K(KeyEvent keyEvent) {
        long jM2466H = m2466H(keyEvent);
        int i = i74.f13968O;
        return i74.m4898a(jM2466H, i74.f13976h) || i74.m4898a(jM2466H, i74.f13986r) || i74.m4898a(jM2466H, i74.f13958E) || i74.m4898a(jM2466H, i74.f13985q);
    }

    /* JADX INFO: renamed from: L */
    public static final ob5 m2470L(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new zr5(y73Var));
    }

    /* JADX INFO: renamed from: M */
    public static final ep3 m2471M(String str, String str2, int i, y73 y73Var) {
        char cCharAt = str.charAt(i);
        if (((Boolean) y73Var.mo37c(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return m2472N(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i);
    }

    /* JADX INFO: renamed from: N */
    public static final ep3 m2472N(String str, String str2) {
        return new ep3(str2 + " when parsing an Instant from \"" + m2479U(64, str) + '\"', str, (byte) 13);
    }

    /* JADX INFO: renamed from: O */
    public static final int m2473O(int i, String str) {
        return (str.charAt(i + 1) - '0') + ((str.charAt(i) - '0') * 10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public static final Object m2474P(nn1 nn1Var, y73 y73Var, cs7 cs7Var) {
        pu1 pu1Var;
        y73 y73Var2;
        if (nn1Var instanceof pu1) {
            pu1Var = (pu1) nn1Var;
            int i = pu1Var.f27884o;
            if ((i & Integer.MIN_VALUE) != 0) {
                pu1Var.f27884o = i - Integer.MIN_VALUE;
            } else {
                pu1Var = new pu1(nn1Var);
            }
        } else {
            pu1Var = new pu1(nn1Var);
        }
        Object objM2462D = pu1Var.f27883n;
        int i2 = pu1Var.f27884o;
        Object obj = ap1.f1423i;
        if (i2 != 0) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    y73 y73Var3 = (y73) pu1Var.f27882m;
                    cs7Var = pu1Var.f27881l;
                    yy4.m12769w(objM2462D);
                    y73Var2 = y73Var3;
                } else if (i2 != 4) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            yy4.m12769w(objM2462D);
            return objM2462D;
        }
        yy4.m12769w(objM2462D);
        if (cs7Var.m2104g()) {
            C0007a6 c0007a6 = new C0007a6(cs7Var, y73Var, null, (byte) 11);
            pu1Var.f27884o = 1;
            Object objM2481W = m2481W(pu1Var, c0007a6, cs7Var);
            if (objM2481W != obj) {
                return objM2481W;
            }
        } else if (cs7Var.m2104g() && cs7Var.m2107j() && cs7Var.m2105h()) {
            ru1 ru1Var = new ru1(cs7Var, null, y73Var, (byte) 1);
            pu1Var.f27884o = 2;
            Object objM2108k = cs7Var.m2108k(false, ru1Var, pu1Var);
            if (objM2108k != obj) {
                return objM2108k;
            }
        } else {
            pu1Var.f27881l = cs7Var;
            pu1Var.f27882m = (zo8) y73Var;
            pu1Var.f27884o = 3;
            objM2462D = m2462D(cs7Var, true, pu1Var);
            y73Var2 = y73Var;
            if (objM2462D != obj) {
            }
        }
        eo1 eo1Var = new eo1((nn1) null, y73Var2, cs7Var);
        pu1Var.f27881l = null;
        pu1Var.f27882m = null;
        pu1Var.f27884o = 4;
        Object objM2782O = e65.m2782O((qo1) objM2462D, eo1Var, pu1Var);
        return objM2782O == obj ? obj : objM2782O;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: Q */
    public static final Object m2475Q(nn1 nn1Var, y73 y73Var, cs7 cs7Var, boolean z, boolean z2) {
        su1 su1Var;
        boolean z3;
        y73 y73Var2;
        cs7 cs7Var2;
        boolean z4;
        if (nn1Var instanceof su1) {
            su1Var = (su1) nn1Var;
            int i = su1Var.f32881q;
            if ((i & Integer.MIN_VALUE) != 0) {
                su1Var.f32881q = i - Integer.MIN_VALUE;
            } else {
                su1Var = new su1(nn1Var);
            }
        } else {
            su1Var = new su1(nn1Var);
        }
        su1 su1Var2 = su1Var;
        Object obj = su1Var2.f32880p;
        int i2 = su1Var2.f32881q;
        ap1 ap1Var = ap1.f1423i;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    z3 = su1Var2.f32879o;
                    boolean z5 = su1Var2.f32878n;
                    y73 y73Var3 = su1Var2.f32877m;
                    cs7 cs7Var3 = su1Var2.f32876l;
                    yy4.m12769w(obj);
                    z4 = z5;
                    y73Var2 = y73Var3;
                    cs7Var2 = cs7Var3;
                } else if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            yy4.m12769w(obj);
            return obj;
        }
        yy4.m12769w(obj);
        if (cs7Var.m2104g() && cs7Var.m2107j() && cs7Var.m2105h()) {
            tu1 tu1Var = new tu1(null, y73Var, cs7Var, z2, z);
            su1Var2.f32881q = 1;
            Object objM2108k = cs7Var.m2108k(z, tu1Var, su1Var2);
            if (objM2108k != ap1Var) {
                return objM2108k;
            }
        } else {
            z3 = z2;
            su1Var2.f32876l = cs7Var;
            su1Var2.f32877m = y73Var;
            su1Var2.f32878n = z;
            su1Var2.f32879o = z3;
            su1Var2.f32881q = 2;
            qo1 qo1VarM2462D = m2462D(cs7Var, z3, su1Var2);
            if (qo1VarM2462D != ap1Var) {
                y73Var2 = y73Var;
                cs7Var2 = cs7Var;
                obj = qo1VarM2462D;
                z4 = z;
            }
        }
        vu0 vu0Var = new vu0((nn1) null, y73Var2, cs7Var2, z4, z3);
        su1Var2.f32876l = null;
        su1Var2.f32877m = null;
        su1Var2.f32881q = 3;
        Object objM2782O = e65.m2782O((qo1) obj, vu0Var, su1Var2);
        return objM2782O == ap1Var ? ap1Var : objM2782O;
    }

    /* JADX INFO: renamed from: R */
    public static final w73 m2476R(m83 m83Var, k93 k93Var) {
        m83Var.getClass();
        cb7 cb7Var = AbstractC0097ck.f4513b;
        Context context = (Context) k93Var.m6078j(cb7Var);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (objM6051Q == obj) {
            objM6051Q = context.getContentResolver();
            k93Var.m6083l0(objM6051Q);
        }
        Object obj2 = (ContentResolver) objM6051Q;
        Object c0863x8 = new C0863x8((byte) 0);
        boolean zM6074h = k93Var.m6074h(obj2) | k93Var.m6070f(m83Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == obj) {
            objM6051Q2 = new sa3(obj2, m83Var, (byte) 7);
            k93Var.m6083l0(objM6051Q2);
        }
        i15.m4851u(c0863x8, k93Var);
        Object objM4851u = i15.m4851u((y73) objM6051Q2, k93Var);
        Object[] objArr = new Object[0];
        Object objM6051Q3 = k93Var.m6051Q();
        if (objM6051Q3 == obj) {
            objM6051Q3 = new C0450m3((byte) 18);
            k93Var.m6083l0(objM6051Q3);
        }
        String str = (String) cp4.m2007N(objArr, (w73) objM6051Q3, k93Var, 48);
        InterfaceC0235g9 interfaceC0235g9 = (InterfaceC0235g9) k93Var.m6078j(vr4.f37485a);
        if (interfaceC0235g9 == null) {
            k93Var.m6065c0(1213380307);
            Object baseContext = (Context) k93Var.m6078j(cb7Var);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof InterfaceC0235g9) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            interfaceC0235g9 = (InterfaceC0235g9) baseContext;
        } else {
            k93Var.m6065c0(1213379439);
        }
        k93Var.m6090p(false);
        if (interfaceC0235g9 == null) {
            fr2.m3619r("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        Object objMo3973d = interfaceC0235g9.mo3973d();
        Object objM6051Q4 = k93Var.m6051Q();
        if (objM6051Q4 == obj) {
            objM6051Q4 = new C0900y8();
            k93Var.m6083l0(objM6051Q4);
        }
        C0900y8 c0900y8 = (C0900y8) objM6051Q4;
        Object objM6051Q5 = k93Var.m6051Q();
        if (objM6051Q5 == obj) {
            objM6051Q5 = new a05(c0900y8);
            k93Var.m6083l0(objM6051Q5);
        }
        a05 a05Var = (a05) objM6051Q5;
        boolean zM6074h2 = k93Var.m6074h(c0900y8) | k93Var.m6074h(objMo3973d) | k93Var.m6070f(str) | k93Var.m6074h(c0863x8) | k93Var.m6070f(objM4851u);
        Object objM6051Q6 = k93Var.m6051Q();
        if (zM6074h2 || objM6051Q6 == obj) {
            Object c0125d9 = new C0125d9(c0900y8, objMo3973d, str, c0863x8, objM4851u, (byte) 0);
            k93Var.m6083l0(c0125d9);
            objM6051Q6 = c0125d9;
        }
        ni0.m7550h(objMo3973d, str, c0863x8, (y73) objM6051Q6, k93Var);
        Object objM6051Q7 = k93Var.m6051Q();
        if (objM6051Q7 == obj) {
            objM6051Q7 = new xh2(a05Var, (byte) 11);
            k93Var.m6083l0(objM6051Q7);
        }
        return (w73) objM6051Q7;
    }

    /* JADX INFO: renamed from: S */
    public static final ob5 m2477S(ob5 ob5Var, String str) {
        return ob5Var.mo6714D(new gr8(str));
    }

    /* JADX INFO: renamed from: T */
    public static String m2478T(long j) {
        if (m2506y(j, 12884901888L)) {
            return "Rgb";
        }
        if (m2506y(j, 12884901889L)) {
            return "Xyz";
        }
        if (m2506y(j, 12884901890L)) {
            return "Lab";
        }
        return m2506y(j, 17179869187L) ? "Cmyk" : "Unknown";
    }

    /* JADX INFO: renamed from: U */
    public static final String m2479U(int i, String str) {
        if (str.length() <= i) {
            return str.toString();
        }
        return str.subSequence(0, i).toString() + "...";
    }

    /* JADX INFO: renamed from: V */
    public static final void m2480V(EditorInfo editorInfo, CharSequence charSequence, long j, zr3 zr3Var) {
        int i;
        int i2;
        boolean z;
        int i3 = zr3Var.f43810e;
        int i4 = zr3Var.f43809d;
        boolean z2 = zr3Var.f43806a;
        if (i3 == 1) {
            i = !z2 ? 0 : 6;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                fr2.m3619r("invalid ImeAction");
                return;
            }
        }
        editorInfo.imeOptions = i;
        bt4 bt4Var = zr3Var.f43811f;
        if (z14.m12812k(bt4Var, bt4.f3227k)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(yb1.m12566V(bt4Var, 10));
            Iterator it = bt4Var.f3228i.iterator();
            while (it.hasNext()) {
                arrayList.add(((at4) it.next()).f1636a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i4 == 1) {
            i2 = 1;
        } else if (i4 == 2) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i2 = 1;
        } else if (i4 == 3) {
            i2 = 2;
        } else if (i4 == 4) {
            i2 = 3;
        } else {
            i2 = 17;
            if (i4 != 5) {
                if (i4 == 6) {
                    i2 = 33;
                } else if (i4 == 7) {
                    i2 = 129;
                } else if (i4 == 8) {
                    i2 = 18;
                } else if (i4 == 9) {
                    i2 = 8194;
                } else if (i4 == 10) {
                    i2 = 145;
                } else if (i4 == 11) {
                    i2 = 113;
                } else if (i4 == 12) {
                    i2 = 97;
                } else if (i4 == 13) {
                    i2 = 49;
                } else if (i4 == 14) {
                    i2 = 65;
                } else if (i4 == 15) {
                    i2 = 81;
                } else if (i4 == 16) {
                    i2 = 177;
                } else if (i4 == 17) {
                    i2 = 193;
                } else if (i4 == 18) {
                    i2 = 4;
                } else {
                    i2 = 20;
                    if (i4 != 19) {
                        if (i4 == 20) {
                            i2 = 36;
                        } else if (i4 == 21) {
                            i2 = 4098;
                        } else if (i4 == 22) {
                            i2 = 12290;
                        } else if (i4 == 23) {
                            i2 = 8210;
                        } else if (i4 == 24) {
                            i2 = 4114;
                        } else {
                            if (i4 != 25) {
                                fr2.m3619r("Invalid Keyboard Type");
                                return;
                            }
                            i2 = 12306;
                        }
                    }
                }
            }
        }
        editorInfo.inputType = i2;
        if (!z2 && (i2 & 15) == 1) {
            i2 |= 131072;
            editorInfo.inputType = i2;
            if (zr3Var.f43810e == 1) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((i2 & 15) == 1) {
            int i5 = zr3Var.f43807b;
            if (i5 == 1) {
                i2 |= 4096;
                editorInfo.inputType = i2;
            } else if (i5 == 2) {
                i2 |= 8192;
                editorInfo.inputType = i2;
            } else if (i5 == 3) {
                i2 |= 16384;
                editorInfo.inputType = i2;
            }
            if (zr3Var.f43808c) {
                i2 |= 32768;
                editorInfo.inputType = i2;
            }
            if (Build.VERSION.SDK_INT >= 37) {
                editorInfo.inputType = i2 | 2097152;
            }
        }
        int i6 = dx8.f6869c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        jo7.m5791N(editorInfo, charSequence);
        editorInfo.imeOptions |= 33554432;
        if (!mm8.f22489a || i4 == 7 || i4 == 10 || i4 == 8 || i4 == 23 || i4 == 24 || i4 == 25) {
            if (Build.VERSION.SDK_INT >= 35) {
                z = false;
                mm2.m7238b(editorInfo, false);
            } else {
                z = false;
            }
            Bundle bundle = editorInfo.extras;
            if (bundle == null) {
                bundle = new Bundle();
                editorInfo.extras = bundle;
            }
            bundle.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z);
            return;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mm2.m7238b(editorInfo, true);
        }
        Bundle bundle2 = editorInfo.extras;
        if (bundle2 == null) {
            bundle2 = new Bundle();
            editorInfo.extras = bundle2;
        }
        bundle2.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
        editorInfo.setSupportedHandwritingGestures(zl5.m13005E(AbstractC0023am.m401j(), AbstractC0023am.m414w(), AbstractC0023am.m411t(), AbstractC0023am.m413v(), AbstractC0023am.m415x(), AbstractC0023am.m416y(), AbstractC0023am.m417z()));
        editorInfo.setSupportedHandwritingGesturePreviews(r00.m9108q0(new Class[]{AbstractC0023am.m401j(), AbstractC0023am.m414w(), AbstractC0023am.m411t(), AbstractC0023am.m413v()}));
    }

    /* JADX INFO: renamed from: W */
    public static final Object m2481W(nn1 nn1Var, y73 y73Var, cs7 cs7Var) {
        qu1 qu1Var = new qu1(null, y73Var);
        d79 d79Var = (d79) nn1Var.mo914q().mo89O(d79.f5642j);
        so1 so1Var = d79Var != null ? d79Var.f5643i : null;
        if (so1Var != null) {
            return e65.m2782O(so1Var, qu1Var, nn1Var);
        }
        t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
        t61Var.m10088v();
        try {
            f79 f79Var = cs7Var.f5050d;
            if (f79Var != null) {
                f79Var.execute(new RunnableC0579pl(t61Var, cs7Var, qu1Var, (byte) 2));
                return t61Var.m10086t();
            }
            z14.m12800N("internalTransactionExecutor");
            throw null;
        } catch (RejectedExecutionException e) {
            t61Var.mo9633a(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v26 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    /* JADX INFO: renamed from: a */
    public static final void m2482a(java.lang.String r36, java.lang.String r37, p000.w73 r38, p000.y60 r39, p000.k93 r40, int r41) {
        /*
            Method dump skipped, instruction units count: 1159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ds7.m2482a(java.lang.String, java.lang.String, w73, y60, k93, int):void");
    }

    /* JADX INFO: renamed from: b */
    public static final C0355jk m2483b(String str) {
        return new C0355jk(i15.m4855y(str));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36451. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: c */
    public static final void m2484c(p000.ae6 r67, p000.y73 r68, p000.m83 r69, p000.y73 r70, p000.n83 r71, p000.u73 r72, p000.l86 r73, p000.v78 r74, p000.r39 r75, p000.m83 r76, p000.w73 r77, boolean r78, p000.k93 r79, int r80) {
        /*
            Method dump skipped, instruction units count: 3645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ds7.m2484c(ae6, y73, m83, y73, n83, u73, l86, v78, r39, m83, w73, boolean, k93, int):void");
    }

    /* JADX INFO: renamed from: d */
    public static final i73 m2485d(ef5 ef5Var) {
        return (i73) ef5Var.getValue();
    }

    /* JADX INFO: renamed from: e */
    public static final void m2486e(ef5 ef5Var, ef5 ef5Var2, C0568pa c0568pa) {
        ef5Var.setValue(null);
        ((m83) ef5Var2.getValue()).mo5o(c0568pa.f26978a, c0568pa.f26981d);
    }

    /* JADX INFO: renamed from: f */
    public static final long m2487f(int i) {
        if (!(i > 0)) {
            vy3.m11157a("The span value should be higher than 0");
        }
        return i;
    }

    /* JADX INFO: renamed from: g */
    public static final void m2488g(yq5 yq5Var, InterfaceC0648rf interfaceC0648rf, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1090171650);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(yq5Var) : k93Var.m6074h(yq5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(interfaceC0648rf) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6070f(yq5Var)));
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new de3(interfaceC0648rf, yq5Var);
                k93Var.m6083l0(objM6051Q);
            }
            AbstractC0841wn.m11589a((de3) objM6051Q, null, new ru6(false, true, true, false), bh1Var, k93Var, ((i2 << 3) & 7168) | 384, 2);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 1, i, yq5Var, interfaceC0648rf, bh1Var);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m2489h(Integer num, w73 w73Var, y73 y73Var, k93 k93Var, int i) {
        k93Var.m6067d0(1657724561);
        int i2 = i | (k93Var.m6070f(num) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 0, 3);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), jo7.m5801h(4279308561L), bc1.f2451e, 0L, null, null, null, e72.m2831y(-929912411, new C0645rc(num, bz0VarM5341K, i15.m4851u(y73Var, k93Var), (byte) 14), k93Var), k93Var, 905969670, 196608, 31864);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 13, i, num, w73Var, y73Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX INFO: renamed from: i */
    public static final void m2490i(final yq5 yq5Var, final boolean z, final co7 co7Var, final boolean z2, long j, final float f, final ob5 ob5Var, k93 k93Var, final int i, final int i2) {
        long j2;
        boolean z3;
        k93Var.m6067d0(-466280168);
        int i3 = (k93Var.m6070f(yq5Var) ? 4 : 2) | i | (k93Var.m6066d(co7Var.ordinal()) ? 256 : 128) | (k93Var.m6072g(z2) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j2 = j;
                int i4 = k93Var.m6068e(j2) ? 16384 : 8192;
                i3 |= i4;
            } else {
                j2 = j;
            }
            i3 |= i4;
        } else {
            j2 = j;
        }
        int i5 = i3 | (k93Var.m6070f(ob5Var) ? 1048576 : 524288);
        if (k93Var.m6053T(i5 & 1, (533651 & i5) != 533650)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
                if ((i2 & 16) != 0) {
                    i5 &= -57345;
                }
            } else if ((i2 & 16) != 0) {
                i5 &= -57345;
                j2 = 9205357640488583168L;
            }
            k93Var.m6091q();
            co7 co7Var2 = co7.f4707j;
            co7 co7Var3 = co7.f4706i;
            if (z) {
                n38 n38Var = w28.f38054a;
                if ((co7Var != co7Var3 || z2) && !(co7Var == co7Var2 && z2)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else {
                n38 n38Var2 = w28.f38054a;
                if ((co7Var != co7Var3 || z2) && !(co7Var == co7Var2 && z2)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            jx0 jx0Var = z3 ? ld0.f19567b : ld0.f19566a;
            int i6 = i5 & 14;
            boolean zM6072g = (i6 == 4) | k93Var.m6072g(z3);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6072g || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0398kp(yq5Var, z, z3);
                k93Var.m6083l0(objM6051Q);
            }
            m2488g(yq5Var, jx0Var, e72.m2831y(1365123137, new C0472mp((zj9) k93Var.m6078j(oj1.f25537t), j2, z3, e38.m2744b(ob5Var, false, (y73) objM6051Q), yq5Var), k93Var), k93Var, i6 | 384);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final long j3 = j2;
            hj7VarM6095u.f12920d = new m83() { // from class: np
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ds7.m2490i(yq5Var, z, co7Var, z2, j3, f, ob5Var, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m2491j(int i, w73 w73Var, k93 k93Var, ob5 ob5Var, boolean z) {
        int i2;
        k93Var.m6067d0(2111672474);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128);
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            n38 n38Var = w28.f38054a;
            xo4.m12268c(k93Var, C0863x8.m11976w(ob8.m7971o(ob5Var, 25.0f, 25.0f), new C0658rp((byte) 0, w73Var, z)));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0620qp(w73Var, z, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: k */
    public static ex2 m2492k(ex2 ex2Var, int i) {
        v01 v01Var;
        if (i < 0 && i != -2 && i != -1) {
            fr2.m3611j(ov6.m8185m(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i == -1) {
            i = 0;
            v01Var = v01.f36343j;
        } else {
            v01Var = v01.f36342i;
        }
        boolean z = ex2Var instanceof y83;
        tn2 tn2Var = tn2.f34412i;
        return z ? ((y83) ex2Var).mo2841b(tn2Var, i, v01Var) : new z71(ex2Var, tn2Var, i, v01Var);
    }

    /* JADX INFO: renamed from: l */
    public static final Bundle m2493l(ox5... ox5VarArr) {
        Bundle bundle = new Bundle(ox5VarArr.length);
        for (ox5 ox5Var : ox5VarArr) {
            String str = (String) ox5Var.f26456i;
            Object obj = ox5Var.f26457j;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        b85.m949s("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, 34);
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    b85.m949s("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, 34);
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m2494m(Object obj) {
        if (obj instanceof xd8) {
            xd8 xd8Var = (xd8) obj;
            if (xd8Var.mo4323d() == ko3.f18341A || xd8Var.mo4323d() == fv7.f10100e0 || xd8Var.mo4323d() == fv7.f10092W) {
                Object value = xd8Var.getValue();
                if (value != null) {
                    return m2494m(value);
                }
                return true;
            }
        } else if (!(obj instanceof i83) || !(obj instanceof Serializable)) {
            for (int i = 0; i < 7; i++) {
                if (f6624f[i].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final void m2495n(int i) {
        if (i >= 1) {
            return;
        }
        fr2.m3611j(ov6.m8185m(i, "Expected positive parallelism level, but got "));
    }

    /* JADX INFO: renamed from: o */
    public static final ob5 m2496o(ob5 ob5Var, ee5 ee5Var, nx3 nx3Var, boolean z, String str, tr7 tr7Var, w73 w73Var) {
        ob5 ob5VarMo6714D;
        if (nx3Var != null) {
            ob5VarMo6714D = new da1(ee5Var, nx3Var, false, z, str, tr7Var, w73Var);
        } else if (nx3Var == null) {
            ob5VarMo6714D = new da1(ee5Var, null, false, z, str, tr7Var, w73Var);
        } else {
            lb5 lb5Var = lb5.f19503i;
            ob5VarMo6714D = ee5Var != null ? kx3.m6415a(lb5Var, ee5Var, nx3Var).mo6714D(new da1(ee5Var, null, false, z, str, tr7Var, w73Var)) : C0863x8.m11976w(lb5Var, new ea1(nx3Var, z, str, tr7Var, w73Var));
        }
        return ob5Var.mo6714D(ob5VarMo6714D);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ ob5 m2497p(ob5 ob5Var, ee5 ee5Var, sr7 sr7Var, boolean z, tr7 tr7Var, w73 w73Var, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            tr7Var = null;
        }
        return m2496o(ob5Var, ee5Var, sr7Var, z2, null, tr7Var, w73Var);
    }

    /* JADX INFO: renamed from: q */
    public static ob5 m2498q(ob5 ob5Var, boolean z, String str, tr7 tr7Var, w73 w73Var, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return ob5Var.mo6714D(new da1(null, null, true, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : tr7Var, w73Var));
    }

    /* JADX INFO: renamed from: r */
    public static ob5 m2499r(ob5 ob5Var, ee5 ee5Var, g37 g37Var, String str, tr7 tr7Var, String str2, w73 w73Var, w73 w73Var2, int i) {
        ob5 ob5VarM11976w;
        String str3 = (i & 8) != 0 ? null : str;
        tr7 tr7Var2 = (i & 16) != 0 ? null : tr7Var;
        String str4 = (i & 32) != 0 ? null : str2;
        w73 w73Var3 = (i & 64) != 0 ? null : w73Var;
        if (g37Var != null) {
            ob5VarM11976w = new dd1(w73Var2, w73Var3, ee5Var, g37Var, tr7Var2, str3, str4, false);
        } else if (g37Var == null) {
            ob5VarM11976w = new dd1(w73Var2, w73Var3, ee5Var, null, tr7Var2, str3, str4, false);
        } else {
            lb5 lb5Var = lb5.f19503i;
            if (ee5Var != null) {
                ob5VarM11976w = kx3.m6415a(lb5Var, ee5Var, g37Var).mo6714D(new dd1(w73Var2, w73Var3, ee5Var, null, tr7Var2, str3, str4, false));
            } else {
                ob5VarM11976w = C0863x8.m11976w(lb5Var, new fa1(g37Var, str3, tr7Var2, w73Var2, str4, w73Var3));
            }
        }
        return ob5Var.mo6714D(ob5VarM11976w);
    }

    /* JADX INFO: renamed from: s */
    public static ob5 m2500s(String str, tr7 tr7Var, String str2, w73 w73Var, w73 w73Var2) {
        return new dd1(w73Var2, w73Var, null, null, tr7Var, str, str2, true);
    }

    /* JADX INFO: renamed from: t */
    public static final Object m2501t(nn1 nn1Var, y73 y73Var, cs7 cs7Var) {
        if (cs7Var.m2104g() && cs7Var.m2107j() && cs7Var.m2105h()) {
            return y73Var.mo37c(nn1Var);
        }
        return nn1Var.mo914q().mo89O(w61.f38280k) == null ? y73Var.mo37c(nn1Var) : m2481W(nn1Var, y73Var, cs7Var);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX INFO: renamed from: u */
    public static final C0765ul m2502u(u41 u41Var, float f) {
        int iCeil = ((int) Math.ceil(f)) << 1;
        C0765ul c0765ulM13025d = j15.f15503J;
        C0725ti c0725tiM10713a = j15.f15504K;
        a71 a71Var = j15.f15505L;
        if (c0765ulM13025d == null || c0725tiM10713a == null) {
            c0765ulM13025d = zl5.m13025d(iCeil, iCeil, 1, 24);
            j15.f15503J = c0765ulM13025d;
            c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
            j15.f15504K = c0725tiM10713a;
        } else {
            Bitmap bitmap = c0765ulM13025d.f35826a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c0765ulM13025d = zl5.m13025d(iCeil, iCeil, 1, 24);
                j15.f15503J = c0765ulM13025d;
                c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
                j15.f15504K = c0725tiM10713a;
            }
        }
        C0765ul c0765ul = c0765ulM13025d;
        C0725ti c0725ti = c0725tiM10713a;
        if (a71Var == null) {
            a71Var = new a71();
            j15.f15505L = a71Var;
        }
        a71 a71Var2 = a71Var;
        z61 z61Var = a71Var2.f300i;
        ce4 layoutDirection = u41Var.f35073i.getLayoutDirection();
        Bitmap bitmap2 = c0765ul.f35826a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        e42 e42Var = z61Var.f42957a;
        ce4 ce4Var = z61Var.f42958b;
        x61 x61Var = z61Var.f42959c;
        long j = z61Var.f42960d;
        z61Var.f42957a = u41Var;
        z61Var.f42958b = layoutDirection;
        z61Var.f42959c = c0725ti;
        z61Var.f42960d = jFloatToRawIntBits;
        c0725ti.mo9341i();
        md2.m7146Y(a71Var2, bc1.f2448b, 0L, a71Var2.mo7155h(), 0.0f, null, null, 58);
        md2.m7146Y(a71Var2, jo7.m5801h(4278190080L), 0L, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), 0.0f, null, null, 120);
        md2.m7150h0(a71Var2, jo7.m5801h(4278190080L), f, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), 0.0f, null, 120);
        c0725ti.mo9349q();
        z61Var.f42957a = e42Var;
        z61Var.f42958b = ce4Var;
        z61Var.f42959c = x61Var;
        z61Var.f42960d = j;
        return c0765ul;
    }

    /* JADX INFO: renamed from: v */
    public static final ew7 m2503v(kr1 kr1Var) {
        ew7 ew7Var;
        kr1Var.getClass();
        nw7 nw7Var = (nw7) kr1Var.mo6377a(f6629k);
        Bundle bundle = null;
        if (nw7Var == null) {
            fr2.m3618q("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        pk9 pk9Var = (pk9) kr1Var.mo6377a(f6630l);
        if (pk9Var == null) {
            fr2.m3618q("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) kr1Var.mo6377a(f6631m);
        String str = (String) kr1Var.mo6377a(b04.f1926x);
        if (str == null) {
            fr2.m3618q("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        lw7 lw7VarM3100N = nw7Var.mo1184f().m3100N("androidx.lifecycle.internal.SavedStateHandlesProvider");
        iw7 iw7Var = lw7VarM3100N instanceof iw7 ? (iw7) lw7VarM3100N : null;
        if (iw7Var == null) {
            fr2.m3619r("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = m2467I(pk9Var).f16866b;
        ew7 ew7Var2 = (ew7) linkedHashMap.get(str);
        if (ew7Var2 != null) {
            return ew7Var2;
        }
        iw7Var.m5324b();
        Bundle bundle3 = iw7Var.f15318c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = m2493l((ox5[]) Arrays.copyOf(new ox5[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                iw7Var.f15318c = null;
            }
            bundle = bundle4;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            ew7Var = new ew7();
        } else {
            ClassLoader classLoader = ew7.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            g05 g05Var = new g05(bundle2.size());
            for (String str2 : bundle2.keySet()) {
                str2.getClass();
                g05Var.put(str2, bundle2.get(str2));
            }
            ew7Var = new ew7(g05Var.m3887c());
        }
        linkedHashMap.put(str, ew7Var);
        return ew7Var;
    }

    /* JADX INFO: renamed from: w */
    public static final void m2504w(nw7 nw7Var) {
        en4 en4Var = nw7Var.mo1185g().f29073h;
        if (en4Var == en4.f8024j || en4Var == en4.f8025k) {
            if (nw7Var.mo1184f().m3100N("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
                iw7 iw7Var = new iw7(nw7Var.mo1184f(), (pk9) nw7Var);
                nw7Var.mo1184f().m3109W("androidx.lifecycle.internal.SavedStateHandlesProvider", iw7Var);
                nw7Var.mo1185g().m8800a(new tj7(iw7Var, (byte) 3));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Failed to enable `SavedStateHandle` for `" + nw7Var + "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `" + en4Var + "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.").toString());
    }

    /* JADX INFO: renamed from: x */
    public static String m2505x(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m2506y(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: z */
    public static final ArrayList m2507z(String str, List list) {
        list.getClass();
        str.getClass();
        String string = nl8.m7639L0(str).toString();
        jx3 jx3VarM12048Z0 = xb1.m12048Z0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = jx3VarM12048Z0.iterator();
        while (true) {
            ke2 ke2Var = (ke2) it;
            if (!ke2Var.f17718j.hasNext()) {
                return arrayList;
            }
            Object next = ke2Var.next();
            j39 j39Var = (j39) ((ix3) next).f15338b;
            if (string.length() == 0 || nl8.m7641c0(j39Var.f15653c, string, true) || nl8.m7641c0(j39Var.f15654d, string, true)) {
                arrayList.add(next);
            }
        }
    }
}
