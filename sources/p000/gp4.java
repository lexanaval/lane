package p000;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.util.Log;
import com.skiy.lane.R;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gp4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f11597a;

    /* JADX INFO: renamed from: A */
    public static final void m4222A(ue7 ue7Var, int i, m83 m83Var) throws IOException {
        s01 s01Var = ue7Var.f35567j;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                bf2.m1141l("bad zip: truncated header in extra field");
                return;
            }
            int iM10708t = ue7Var.m10708t() & 65535;
            long jM10708t = ((long) ue7Var.m10708t()) & 65535;
            long j2 = j - 4;
            if (j2 < jM10708t) {
                bf2.m1141l("bad zip: truncated value in extra field");
                return;
            }
            ue7Var.m10700V(jM10708t);
            long j3 = s01Var.f31374j;
            m83Var.mo5o(Integer.valueOf(iM10708t), Long.valueOf(jM10708t));
            long j4 = (s01Var.f31374j + jM10708t) - j3;
            if (j4 < 0) {
                bf2.m1141l(ov6.m8185m(iM10708t, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    s01Var.m9461K(j4);
                }
                j = j2 - jM10708t;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public static final ir9 m4223B(ue7 ue7Var, ir9 ir9Var) throws IOException {
        int iM10704j = ue7Var.m10704j();
        if (iM10704j != 67324752) {
            throw new IOException("bad zip: expected " + m4246o(67324752) + " but was " + m4246o(iM10704j));
        }
        ue7Var.m10711y(2L);
        short sM10708t = ue7Var.m10708t();
        int i = sM10708t & 65535;
        if ((sM10708t & 1) != 0) {
            bf2.m1141l("unsupported zip: general purpose bit flag=".concat(m4246o(i)));
            return null;
        }
        ue7Var.m10711y(18L);
        long jM10708t = ((long) ue7Var.m10708t()) & 65535;
        int iM10708t = ue7Var.m10708t() & 65535;
        ue7Var.m10711y(jM10708t);
        if (ir9Var == null) {
            ue7Var.m10711y(iM10708t);
            return null;
        }
        ck7 ck7Var = new ck7();
        ck7 ck7Var2 = new ck7();
        ck7 ck7Var3 = new ck7();
        m4222A(ue7Var, iM10708t, new kr9(ue7Var, ck7Var, ck7Var2, ck7Var3));
        return new ir9(ir9Var.f15079a, ir9Var.f15080b, ir9Var.f15081c, ir9Var.f15082d, ir9Var.f15083e, ir9Var.f15084f, ir9Var.f15085g, ir9Var.f15086h, ir9Var.f15087i, ir9Var.f15088j, ir9Var.f15089k, ir9Var.f15090l, ir9Var.f15091m, (Integer) ck7Var.f4584i, (Integer) ck7Var2.f4584i, (Integer) ck7Var3.f4584i);
    }

    /* JADX INFO: renamed from: C */
    public static final c98 m4224C(y73 y73Var, k93 k93Var, int i, int i2) {
        final byte b = 1;
        final byte b2 = 0;
        boolean z = (i2 & 1) == 0;
        int i3 = i2 & 2;
        Object obj = ti1.f33974a;
        if (i3 != 0) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = objM6051Q;
            if (objM6051Q == obj) {
                Object yx4Var = new yx4((byte) 7);
                k93Var.m6083l0(yx4Var);
                obj2 = yx4Var;
            }
            y73Var = (y73) obj2;
        }
        int i4 = (i & 14) | 384;
        float f = z88.f43022a;
        final float f2 = zy0.f44074c;
        final float f3 = zy0.f44075d;
        final e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        boolean zM6070f = k93Var.m6070f(e42Var) | k93Var.m6064c(f2);
        Object objM6051Q2 = k93Var.m6051Q();
        Object obj3 = objM6051Q2;
        if (zM6070f || objM6051Q2 == obj) {
            Object obj4 = new w73() { // from class: p88
                @Override // p000.w73
                /* JADX INFO: renamed from: b */
                public final Object mo240b() {
                    float fMo859r0;
                    byte b3 = b2;
                    float f4 = f2;
                    e42 e42Var2 = e42Var;
                    switch (b3) {
                        case 0:
                            fMo859r0 = e42Var2.mo859r0(f4);
                            break;
                        default:
                            fMo859r0 = e42Var2.mo859r0(f4);
                            break;
                    }
                    return Float.valueOf(fMo859r0);
                }
            };
            k93Var.m6083l0(obj4);
            obj3 = obj4;
        }
        w73 w73Var = (w73) obj3;
        boolean zM6070f2 = k93Var.m6070f(e42Var) | k93Var.m6064c(f3);
        Object objM6051Q3 = k93Var.m6051Q();
        Object obj5 = objM6051Q3;
        if (zM6070f2 || objM6051Q3 == obj) {
            Object obj6 = new w73() { // from class: p88
                @Override // p000.w73
                /* JADX INFO: renamed from: b */
                public final Object mo240b() {
                    float fMo859r0;
                    byte b3 = b;
                    float f4 = f3;
                    e42 e42Var2 = e42Var;
                    switch (b3) {
                        case 0:
                            fMo859r0 = e42Var2.mo859r0(f4);
                            break;
                        default:
                            fMo859r0 = e42Var2.mo859r0(f4);
                            break;
                    }
                    return Float.valueOf(fMo859r0);
                }
            };
            k93Var.m6083l0(obj6);
            obj5 = obj6;
        }
        w73 w73Var2 = (w73) obj5;
        Object[] objArr = {Boolean.valueOf(z), y73Var, Boolean.FALSE};
        d65 d65Var = new d65(new ww7((byte) 29), new C0753u9(z, w73Var, w73Var2, y73Var), (byte) 25);
        if ((((i4 & 14) ^ 6) <= 4 || !k93Var.m6072g(z)) && (i4 & 6) != 4) {
            b = 0;
        }
        boolean z2 = ((((b | (k93Var.m6070f(w73Var) ? 1 : 0)) == true ? 1 : 0) | (k93Var.m6070f(w73Var2) ? 1 : 0)) | (k93Var.m6070f(y73Var) ? 1 : 0) ? 1 : 0) | (k93Var.m6072g(false) ? 1 : 0);
        Object objM6051Q4 = k93Var.m6051Q();
        Object obj7 = objM6051Q4;
        if (z2 != 0 || objM6051Q4 == obj) {
            Object an0Var = new an0(z, w73Var, w73Var2, y73Var);
            k93Var.m6083l0(an0Var);
            obj7 = an0Var;
        }
        return (c98) cp4.m2008O(objArr, d65Var, (w73) obj7, k93Var, 0);
    }

    /* JADX INFO: renamed from: D */
    public static final r78 m4225D(Object obj, k93 k93Var) {
        Object objM6051Q = k93Var.m6051Q();
        Object obj2 = ti1.f33974a;
        if (objM6051Q == obj2) {
            objM6051Q = ni0.m7578z(k93Var);
            k93Var.m6083l0(objM6051Q);
        }
        zo1 zo1Var = (zo1) objM6051Q;
        boolean zM6070f = k93Var.m6070f(zo1Var) | k93Var.m6070f(obj);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f || objM6051Q2 == obj2) {
            objM6051Q2 = new r78(zo1Var);
            k93Var.m6083l0(objM6051Q2);
        }
        final r78 r78Var = (r78) objM6051Q2;
        boolean zM6074h = k93Var.m6074h(r78Var);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6074h || objM6051Q3 == obj2) {
            final byte b = 0;
            objM6051Q3 = new y73() { // from class: zl7
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj3) {
                    byte b2 = b;
                    r78 r78Var2 = r78Var;
                    switch (b2) {
                        case 0:
                            sn4 sn4Var = (sn4) obj3;
                            sn4Var.getClass();
                            if (!r78Var2.f30102e && !r78Var2.f30101d) {
                                r78Var2.f30101d = true;
                            }
                            return new C0710t3(sn4Var, r78Var2, (byte) 5);
                        default:
                            ((x92) obj3).getClass();
                            return new C0198f9(r78Var2, (byte) 27);
                    }
                }
            };
            k93Var.m6083l0(objM6051Q3);
        }
        fy5.m3817f(r78Var, null, (y73) objM6051Q3, k93Var, 8);
        boolean zM6074h2 = k93Var.m6074h(r78Var);
        Object objM6051Q4 = k93Var.m6051Q();
        if (zM6074h2 || objM6051Q4 == obj2) {
            final byte b2 = 1;
            objM6051Q4 = new y73() { // from class: zl7
                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj3) {
                    byte b3 = b2;
                    r78 r78Var2 = r78Var;
                    switch (b3) {
                        case 0:
                            sn4 sn4Var = (sn4) obj3;
                            sn4Var.getClass();
                            if (!r78Var2.f30102e && !r78Var2.f30101d) {
                                r78Var2.f30101d = true;
                            }
                            return new C0710t3(sn4Var, r78Var2, (byte) 5);
                        default:
                            ((x92) obj3).getClass();
                            return new C0198f9(r78Var2, (byte) 27);
                    }
                }
            };
            k93Var.m6083l0(objM6051Q4);
        }
        ni0.m7542b(r78Var, (y73) objM6051Q4, k93Var);
        return r78Var;
    }

    /* JADX INFO: renamed from: E */
    public static final zw8 m4226E(int i, int i2, int i3, k93 k93Var) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = 8;
        }
        j03 j03Var = (j03) k93Var.m6078j(oj1.f25528k);
        e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        ce4 ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
        boolean zM6070f = k93Var.m6070f(j03Var) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal());
        if ((((i2 & 14) ^ 6) <= 4 || !k93Var.m6066d(i)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean z2 = zM6070f | z;
        Object objM6051Q = k93Var.m6051Q();
        if (z2 || objM6051Q == ti1.f33974a) {
            objM6051Q = new zw8(j03Var, e42Var, ce4Var, i);
            k93Var.m6083l0(objM6051Q);
        }
        return (zw8) objM6051Q;
    }

    /* JADX INFO: renamed from: F */
    public static final ln7 m4227F(sa6 sa6Var) {
        String str;
        xa6 xa6Var = sa6Var.f32009c;
        boolean z = true;
        boolean z2 = xa6Var == xa6.f40016i || xa6Var == xa6.f40020m || xa6Var == xa6.f40021n;
        j39 j39VarM9709c = sa6Var.m9709c();
        String str2 = null;
        if (j39VarM9709c != null && (str = j39VarM9709c.f15651a) != null && !nl8.m7654p0(str) && !z2) {
            str2 = str;
        }
        if (str2 != null && sa6Var.f32011e) {
            z = false;
        }
        return new ln7(str2, z);
    }

    /* JADX INFO: renamed from: G */
    public static final ob5 m4228G(ob5 ob5Var) {
        return e38.m2744b(ob5Var, false, new sw7((byte) 14));
    }

    /* JADX INFO: renamed from: H */
    public static final void m4229H(ab9 ab9Var, String str) {
        List arrayList;
        ab9Var.getClass();
        str.getClass();
        if (nl8.m7654p0(str)) {
            arrayList = wn2.f38991i;
        } else {
            arrayList = str.equals("/") ? db9.f5820a : new ArrayList(nl8.m7664z0(str, new char[]{'/'}));
        }
        arrayList.getClass();
        ab9Var.f482h = arrayList;
    }

    /* JADX INFO: renamed from: I */
    public static final void m4230I(uu5 uu5Var, int i, Object obj) {
        uu5Var.f36148i[(uu5Var.f36149j - uu5Var.f36144e[uu5Var.f36145f - 1].f32893b) + i] = obj;
    }

    /* JADX INFO: renamed from: J */
    public static final void m4231J(uu5 uu5Var, int i, Object obj, int i2, Object obj2) {
        int i3 = uu5Var.f36149j - uu5Var.f36144e[uu5Var.f36145f - 1].f32893b;
        Object[] objArr = uu5Var.f36148i;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0184  */
    /* JADX WARN: Code duplicated, block: B:130:0x0187  */
    /* JADX WARN: Code duplicated, block: B:134:0x0193  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b1 A[PHI: r19
  0x01b1: PHI (r19v6 w73) = (r19v4 w73), (r19v8 w73) binds: [B:141:0x01af, B:139:0x01a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:143:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:147:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:154:0x022e  */
    /* JADX WARN: Code duplicated, block: B:156:0x023a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0240  */
    /* JADX WARN: Code duplicated, block: B:164:0x024d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0251  */
    /* JADX WARN: Code duplicated, block: B:168:0x0265  */
    /* JADX INFO: renamed from: a */
    public static final void m4232a(final w73 w73Var, final ob5 ob5Var, final c98 c98Var, final float f, final boolean z, final k78 k78Var, final long j, final long j2, final long j3, final bh1 bh1Var, final m83 m83Var, final gb5 gb5Var, final bh1 bh1Var2, k93 k93Var, final int i, final int i2) {
        int i3;
        int i4;
        k93 k93Var2;
        c98 c98Var2;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        boolean z4;
        Object objM6051Q;
        w73 w73Var2;
        w73 w73Var3;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objM6051Q2;
        int i7;
        boolean z8;
        Object objM6051Q3;
        k93Var.m6067d0(1904798512);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(c98Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6064c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6072g(z) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= k93Var.m6070f(k78Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= k93Var.m6068e(j) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var.m6068e(j2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var.m6064c(0.0f) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= k93Var.m6068e(j3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (k93Var.m6074h(bh1Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var.m6074h(m83Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6070f(gb5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6074h(bh1Var2) ? 2048 : 1024;
        }
        int i8 = i4;
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            Object objM6051Q4 = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q4 == c0769up) {
                objM6051Q4 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q4);
            }
            zo1 zo1Var = (zo1) objM6051Q4;
            int i9 = (i3 & 896) ^ 384;
            if (i9 <= 256 || !k93Var.m6070f(c98Var)) {
                i5 = i8;
                if ((i3 & 384) != 256) {
                    z2 = false;
                }
                boolean zM6074h = z2 | k93Var.m6074h(zo1Var);
                i6 = i3 & 14;
                if (i6 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zM6074h | z3;
                objM6051Q = k93Var.m6051Q();
                if (z4 || objM6051Q == c0769up) {
                    objM6051Q = new cb5(c98Var, zo1Var, w73Var, (byte) 0);
                    k93Var.m6083l0(objM6051Q);
                }
                w73Var2 = (w73) objM6051Q;
                if (i9 > 256 || !k93Var.m6070f(c98Var)) {
                    w73Var3 = w73Var2;
                    if ((i3 & 384) != 256) {
                        z5 = false;
                    }
                    boolean zM6074h2 = z5 | k93Var.m6074h(zo1Var);
                    if (i6 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zM6074h2 | z6;
                    objM6051Q2 = k93Var.m6051Q();
                    if (z7 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new cb5(c98Var, zo1Var, w73Var, (byte) 1);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    i7 = i3;
                    final w73 w73Var4 = w73Var3;
                    c98Var2 = c98Var;
                    k93Var2 = k93Var;
                    qp4.m8842a((w73) objM6051Q2, j2, gb5Var, e72.m2831y(-1328793519, new m83() { // from class: db5
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            k93 k93Var3 = (k93) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                ob5 ob5VarM5463s = j15.m5463s(ob8.m7960d(lb5.f19503i, 1.0f));
                                Object objM6051Q5 = k93Var3.m6051Q();
                                C0769up c0769up2 = ti1.f33974a;
                                if (objM6051Q5 == c0769up2) {
                                    objM6051Q5 = new yx4((byte) 8);
                                    k93Var3.m6083l0(objM6051Q5);
                                }
                                ob5 ob5VarM2744b = e38.m2744b(ob5VarM5463s, false, (y73) objM6051Q5);
                                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                                int iHashCode = Long.hashCode(k93Var3.f17470T);
                                n16 n16VarM6082l = k93Var3.m6082l();
                                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM2744b);
                                ni1.f23866d.getClass();
                                k93Var3.m6071f0();
                                if (k93Var3.f17469S) {
                                    k93Var3.m6080k(te4.f33812a0);
                                } else {
                                    k93Var3.m6089o0();
                                }
                                tt4.m10372G(fv7.f10075F, k93Var3, s15VarM9036c);
                                tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
                                tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
                                tt4.m10369D(k93Var3);
                                tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
                                c98 c98Var3 = c98Var;
                                boolean zM6070f = k93Var3.m6070f(c98Var3);
                                Object objM6051Q6 = k93Var3.m6051Q();
                                if (zM6070f || objM6051Q6 == c0769up2) {
                                    objM6051Q6 = new e98(c98Var3);
                                    k93Var3.m6083l0(objM6051Q6);
                                }
                                e98 e98Var = (e98) objM6051Q6;
                                Object objM6051Q7 = k93Var3.m6051Q();
                                if (objM6051Q7 == c0769up2) {
                                    objM6051Q7 = ae8.m271b(new yu0(c98Var3, (byte) 1));
                                    k93Var3.m6083l0(objM6051Q7);
                                }
                                jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) ((jg8) objM6051Q7).getValue()).booleanValue() ? 1.0f : 0.0f, qu4.m8970z(pc5.f27111k, k93Var3), "ScrimAlphaAnimation", k93Var3, 3072, 20);
                                String strM3346n = f95.m3346n(R.string.close_sheet, k93Var3);
                                gb5 gb5Var2 = gb5Var;
                                w73 w73Var5 = gb5Var2.f10816c ? w73Var4 : null;
                                boolean zM6070f2 = k93Var3.m6070f(jg8VarM8873b);
                                Object objM6051Q8 = k93Var3.m6051Q();
                                if (zM6070f2 || objM6051Q8 == c0769up2) {
                                    objM6051Q8 = new h50(jg8VarM8873b, (byte) 14);
                                    k93Var3.m6083l0(objM6051Q8);
                                }
                                k15.m5949f(strM3346n, null, w73Var5, (w73) objM6051Q8, j3, k93Var3, 0);
                                z88.m12900a(yb4.m12586p(uz0.f36301a.m10834b(ob5Var, fv7.f10106k), e98Var), c98Var3, w73Var, f, z, gb5Var2.f10815b, bh1Var, m83Var, k78Var, j, j2, 0.0f, bh1Var2, k93Var3, 0);
                                k93Var3.m6090p(true);
                            } else {
                                k93Var3.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var2), k93Var2, ((i7 >> 18) & 112) | 3072 | (i5 & 896));
                    if (c98Var2.f3937e.m10299c().m4810c(d98.f5743j)) {
                        k93Var2.m6065c0(748177042);
                        z8 = (i9 <= 256 && k93Var2.m6070f(c98Var2)) || (i7 & 384) == 256;
                        objM6051Q3 = k93Var2.m6051Q();
                        if (z8 || objM6051Q3 == c0769up) {
                            objM6051Q3 = new pc4(c98Var2, null, (byte) 1);
                            k93Var2.m6083l0(objM6051Q3);
                        }
                        ni0.m7556k((m83) objM6051Q3, k93Var2, c98Var2);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(748238546);
                        k93Var2.m6090p(false);
                    }
                } else {
                    w73Var3 = w73Var2;
                }
                z5 = true;
                boolean zM6074h3 = z5 | k93Var.m6074h(zo1Var);
                if (i6 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zM6074h3 | z6;
                objM6051Q2 = k93Var.m6051Q();
                if (z7) {
                    objM6051Q2 = new cb5(c98Var, zo1Var, w73Var, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new cb5(c98Var, zo1Var, w73Var, (byte) 1);
                    k93Var.m6083l0(objM6051Q2);
                }
                i7 = i3;
                final w73 w73Var5 = w73Var3;
                c98Var2 = c98Var;
                k93Var2 = k93Var;
                qp4.m8842a((w73) objM6051Q2, j2, gb5Var, e72.m2831y(-1328793519, new m83() { // from class: db5
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        k93 k93Var3 = (k93) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                            ob5 ob5VarM5463s = j15.m5463s(ob8.m7960d(lb5.f19503i, 1.0f));
                            Object objM6051Q5 = k93Var3.m6051Q();
                            C0769up c0769up2 = ti1.f33974a;
                            if (objM6051Q5 == c0769up2) {
                                objM6051Q5 = new yx4((byte) 8);
                                k93Var3.m6083l0(objM6051Q5);
                            }
                            ob5 ob5VarM2744b = e38.m2744b(ob5VarM5463s, false, (y73) objM6051Q5);
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                            int iHashCode = Long.hashCode(k93Var3.f17470T);
                            n16 n16VarM6082l = k93Var3.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM2744b);
                            ni1.f23866d.getClass();
                            k93Var3.m6071f0();
                            if (k93Var3.f17469S) {
                                k93Var3.m6080k(te4.f33812a0);
                            } else {
                                k93Var3.m6089o0();
                            }
                            tt4.m10372G(fv7.f10075F, k93Var3, s15VarM9036c);
                            tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
                            tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
                            tt4.m10369D(k93Var3);
                            tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
                            c98 c98Var3 = c98Var;
                            boolean zM6070f = k93Var3.m6070f(c98Var3);
                            Object objM6051Q6 = k93Var3.m6051Q();
                            if (zM6070f || objM6051Q6 == c0769up2) {
                                objM6051Q6 = new e98(c98Var3);
                                k93Var3.m6083l0(objM6051Q6);
                            }
                            e98 e98Var = (e98) objM6051Q6;
                            Object objM6051Q7 = k93Var3.m6051Q();
                            if (objM6051Q7 == c0769up2) {
                                objM6051Q7 = ae8.m271b(new yu0(c98Var3, (byte) 1));
                                k93Var3.m6083l0(objM6051Q7);
                            }
                            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) ((jg8) objM6051Q7).getValue()).booleanValue() ? 1.0f : 0.0f, qu4.m8970z(pc5.f27111k, k93Var3), "ScrimAlphaAnimation", k93Var3, 3072, 20);
                            String strM3346n = f95.m3346n(R.string.close_sheet, k93Var3);
                            gb5 gb5Var2 = gb5Var;
                            w73 w73Var6 = gb5Var2.f10816c ? w73Var5 : null;
                            boolean zM6070f2 = k93Var3.m6070f(jg8VarM8873b);
                            Object objM6051Q8 = k93Var3.m6051Q();
                            if (zM6070f2 || objM6051Q8 == c0769up2) {
                                objM6051Q8 = new h50(jg8VarM8873b, (byte) 14);
                                k93Var3.m6083l0(objM6051Q8);
                            }
                            k15.m5949f(strM3346n, null, w73Var6, (w73) objM6051Q8, j3, k93Var3, 0);
                            z88.m12900a(yb4.m12586p(uz0.f36301a.m10834b(ob5Var, fv7.f10106k), e98Var), c98Var3, w73Var, f, z, gb5Var2.f10815b, bh1Var, m83Var, k78Var, j, j2, 0.0f, bh1Var2, k93Var3, 0);
                            k93Var3.m6090p(true);
                        } else {
                            k93Var3.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var2), k93Var2, ((i7 >> 18) & 112) | 3072 | (i5 & 896));
                if (c98Var2.f3937e.m10299c().m4810c(d98.f5743j)) {
                    k93Var2.m6065c0(748177042);
                    if (i9 <= 256) {
                    }
                    objM6051Q3 = k93Var2.m6051Q();
                    if (z8) {
                        objM6051Q3 = new pc4(c98Var2, null, (byte) 1);
                        k93Var2.m6083l0(objM6051Q3);
                    } else {
                        objM6051Q3 = new pc4(c98Var2, null, (byte) 1);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    ni0.m7556k((m83) objM6051Q3, k93Var2, c98Var2);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(748238546);
                    k93Var2.m6090p(false);
                }
            } else {
                i5 = i8;
            }
            z2 = true;
            boolean zM6074h4 = z2 | k93Var.m6074h(zo1Var);
            i6 = i3 & 14;
            if (i6 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zM6074h4 | z3;
            objM6051Q = k93Var.m6051Q();
            if (z4) {
                objM6051Q = new cb5(c98Var, zo1Var, w73Var, (byte) 0);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new cb5(c98Var, zo1Var, w73Var, (byte) 0);
                k93Var.m6083l0(objM6051Q);
            }
            w73Var2 = (w73) objM6051Q;
            if (i9 > 256) {
                w73Var3 = w73Var2;
                if ((i3 & 384) != 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } else {
                w73Var3 = w73Var2;
                if ((i3 & 384) != 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            boolean zM6074h5 = z5 | k93Var.m6074h(zo1Var);
            if (i6 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = zM6074h5 | z6;
            objM6051Q2 = k93Var.m6051Q();
            if (z7) {
                objM6051Q2 = new cb5(c98Var, zo1Var, w73Var, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new cb5(c98Var, zo1Var, w73Var, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            i7 = i3;
            final w73 w73Var6 = w73Var3;
            c98Var2 = c98Var;
            k93Var2 = k93Var;
            qp4.m8842a((w73) objM6051Q2, j2, gb5Var, e72.m2831y(-1328793519, new m83() { // from class: db5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    k93 k93Var3 = (k93) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ob5 ob5VarM5463s = j15.m5463s(ob8.m7960d(lb5.f19503i, 1.0f));
                        Object objM6051Q5 = k93Var3.m6051Q();
                        C0769up c0769up2 = ti1.f33974a;
                        if (objM6051Q5 == c0769up2) {
                            objM6051Q5 = new yx4((byte) 8);
                            k93Var3.m6083l0(objM6051Q5);
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM5463s, false, (y73) objM6051Q5);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l = k93Var3.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM2744b);
                        ni1.f23866d.getClass();
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(te4.f33812a0);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var3, s15VarM9036c);
                        tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var3);
                        tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
                        c98 c98Var3 = c98Var;
                        boolean zM6070f = k93Var3.m6070f(c98Var3);
                        Object objM6051Q6 = k93Var3.m6051Q();
                        if (zM6070f || objM6051Q6 == c0769up2) {
                            objM6051Q6 = new e98(c98Var3);
                            k93Var3.m6083l0(objM6051Q6);
                        }
                        e98 e98Var = (e98) objM6051Q6;
                        Object objM6051Q7 = k93Var3.m6051Q();
                        if (objM6051Q7 == c0769up2) {
                            objM6051Q7 = ae8.m271b(new yu0(c98Var3, (byte) 1));
                            k93Var3.m6083l0(objM6051Q7);
                        }
                        jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) ((jg8) objM6051Q7).getValue()).booleanValue() ? 1.0f : 0.0f, qu4.m8970z(pc5.f27111k, k93Var3), "ScrimAlphaAnimation", k93Var3, 3072, 20);
                        String strM3346n = f95.m3346n(R.string.close_sheet, k93Var3);
                        gb5 gb5Var2 = gb5Var;
                        w73 w73Var7 = gb5Var2.f10816c ? w73Var6 : null;
                        boolean zM6070f2 = k93Var3.m6070f(jg8VarM8873b);
                        Object objM6051Q8 = k93Var3.m6051Q();
                        if (zM6070f2 || objM6051Q8 == c0769up2) {
                            objM6051Q8 = new h50(jg8VarM8873b, (byte) 14);
                            k93Var3.m6083l0(objM6051Q8);
                        }
                        k15.m5949f(strM3346n, null, w73Var7, (w73) objM6051Q8, j3, k93Var3, 0);
                        z88.m12900a(yb4.m12586p(uz0.f36301a.m10834b(ob5Var, fv7.f10106k), e98Var), c98Var3, w73Var, f, z, gb5Var2.f10815b, bh1Var, m83Var, k78Var, j, j2, 0.0f, bh1Var2, k93Var3, 0);
                        k93Var3.m6090p(true);
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var2), k93Var2, ((i7 >> 18) & 112) | 3072 | (i5 & 896));
            if (c98Var2.f3937e.m10299c().m4810c(d98.f5743j)) {
                k93Var2.m6065c0(748177042);
                if (i9 <= 256) {
                }
                objM6051Q3 = k93Var2.m6051Q();
                if (z8) {
                    objM6051Q3 = new pc4(c98Var2, null, (byte) 1);
                    k93Var2.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new pc4(c98Var2, null, (byte) 1);
                    k93Var2.m6083l0(objM6051Q3);
                }
                ni0.m7556k((m83) objM6051Q3, k93Var2, c98Var2);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(748238546);
                k93Var2.m6090p(false);
            }
        } else {
            k93Var2 = k93Var;
            c98Var2 = c98Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final c98 c98Var3 = c98Var2;
            hj7VarM6095u.f12920d = new m83() { // from class: eb5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    gp4.m4232a(w73Var, ob5Var, c98Var3, f, z, k78Var, j, j2, j3, bh1Var, m83Var, gb5Var, bh1Var2, (k93) obj, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4233b(final jk4 jk4Var, final List list, final w73 w73Var, ob5 ob5Var, k93 k93Var, final int i) {
        w73 w73Var2;
        final ob5 ob5Var2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        int size;
        lb5 lb5Var;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        boolean z;
        lb5 lb5Var2;
        k93 k93Var2 = k93Var;
        qh1 qh1Var4 = fv7.f10073D;
        qh1 qh1Var5 = fv7.f10076G;
        qh1 qh1Var6 = fv7.f10074E;
        qh1 qh1Var7 = fv7.f10075F;
        jk4Var.getClass();
        list.getClass();
        k93Var2.m6067d0(2100039085);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? k93Var2.m6070f(jk4Var) : k93Var2.m6074h(jk4Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var2.m6070f(list) : k93Var2.m6074h(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            w73Var2 = w73Var;
            i2 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
        } else {
            w73Var2 = w73Var;
        }
        int i3 = i2 | 3072;
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!nl8.m7654p0(((re9) obj).f30389g)) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                if (hashSet.add(((re9) obj2).f30389g)) {
                    arrayList2.add(obj2);
                }
            }
            if (list.isEmpty()) {
                ArrayList arrayListM12074y0 = xb1.m12074y0(jk4Var.f16364n, jk4Var.f16357g);
                ArrayList arrayList3 = new ArrayList();
                int size3 = arrayListM12074y0.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayListM12074y0.get(i5);
                    i5++;
                    if (!nl8.m7654p0((String) obj3)) {
                        arrayList3.add(obj3);
                    }
                }
                size = xb1.m12040T0(xb1.m12044X0(arrayList3)).size();
            } else {
                size = arrayList2.size();
            }
            final lb5 lb5Var3 = lb5.f19503i;
            if (size <= 1) {
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                final w73 w73Var3 = w73Var2;
                m83Var = new m83() { // from class: bi6
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj4, Object obj5) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i6 = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj5).getClass();
                                int iM4828F = i15.m4828F(i6 | 1);
                                gp4.m4233b(jk4Var, list, w73Var3, lb5Var3, (k93) obj4, iM4828F);
                                break;
                            default:
                                ((Integer) obj5).getClass();
                                int iM4828F2 = i15.m4828F(i6 | 1);
                                gp4.m4233b(jk4Var, list, w73Var3, lb5Var3, (k93) obj4, iM4828F2);
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                lb5 lb5Var4 = lb5Var3;
                String strM2880a = ec4.m2880a((dl8) kk8.f18191i0.getValue(), new Object[0], k93Var2);
                boolean zIsEmpty = arrayList2.isEmpty();
                List listM13007G = arrayList2;
                if (zIsEmpty) {
                    listM13007G = zl5.m13007G(jk4Var.f16363m);
                }
                List listM12033M0 = xb1.m12033M0(listM13007G, 3);
                int i6 = size;
                boolean z2 = false;
                boolean z3 = true;
                ob5 ob5VarM8834C = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var4, 1.0f), 44.0f, 0.0f, 2), 0.98f, false, null, new tr7(0), w73Var, 6);
                boolean zM6070f = k93Var2.m6070f(strM2880a);
                Object objM6051Q = k93Var2.m6051Q();
                if (zM6070f || objM6051Q == ti1.f33974a) {
                    objM6051Q = new li4(strM2880a, (byte) 12);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5 ob5VarM7531R = ni0.m7531R(e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q), 0.0f, 6.0f, 1);
                lx0 lx0Var = fv7.f10115t;
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                boolean z4 = k93Var2.f17469S;
                dc4 dc4Var = te4.f33812a0;
                if (z4) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var7, k93Var2, cu7VarM628a);
                tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l);
                ml1.m7232t(iHashCode, k93Var2, qh1Var5, k93Var2);
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                cu7 cu7VarM628a2 = au7.m628a(new C0964zz(-8.0f, true, new fr2((byte) 3)), lx0Var, k93Var2, 54);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, lb5Var4);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var7, k93Var2, cu7VarM628a2);
                tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var5, k93Var2);
                Iterator itM8190r = ov6.m8190r(k93Var2, ob5VarM11941P2, qh1Var4, -827029373, listM12033M0);
                while (itM8190r.hasNext()) {
                    re9 re9Var = (re9) itM8190r.next();
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var4, 25.0f);
                    mt7 mt7Var = ot7.f26218a;
                    ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), jo7.m5801h(4280558628L), e65.f7205r), 1.0f, jo7.m5801h(4279703319L), mt7Var);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, z2);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM6292o);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var7, k93Var2, s15VarM9036c);
                    tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var5, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                    if (nl8.m7654p0(re9Var.f30387e)) {
                        qh1Var = qh1Var4;
                        qh1Var2 = qh1Var5;
                        qh1Var3 = qh1Var6;
                        z = false;
                        k93Var2.m6065c0(16268116);
                        lb5Var2 = lb5Var4;
                        lq3.m6935a(C0863x8.m11934I(), null, ob8.m7970n(lb5Var2, 16.0f), jo7.m5801h(4287466893L), k93Var2, 3504, 0);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(139067250);
                        qh1Var = qh1Var4;
                        qh1Var2 = qh1Var5;
                        qh1Var3 = qh1Var6;
                        l14.m6457d(re9Var.f30387e, null, ob8.m7970n(lb5Var4, 25.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                        z = false;
                        k93Var2.m6090p(false);
                        lb5Var2 = lb5Var4;
                    }
                    k93Var2.m6090p(true);
                    z3 = true;
                    z2 = z;
                    lb5Var4 = lb5Var2;
                    qh1Var7 = qh1Var7;
                    qh1Var4 = qh1Var;
                    qh1Var5 = qh1Var2;
                    listM12033M0 = listM12033M0;
                    qh1Var6 = qh1Var3;
                    dc4Var = dc4Var;
                    i6 = i6;
                }
                lb5 lb5Var5 = lb5Var4;
                boolean z5 = z2;
                List list2 = listM12033M0;
                int i7 = i6;
                k93Var2.m6090p(z5);
                k93Var2.m6090p(z3);
                if (i7 > list2.size()) {
                    k93Var2.m6065c0(1053739965);
                    lb5Var = lb5Var5;
                    pw8.m8565b(ov6.m8185m(i7 - list2.size(), "+"), ni0.m7533T(lb5Var5, 7.0f, 0.0f, 0.0f, 0.0f, 14), bc1.f2451e, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 25008, 0, 261992);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(false);
                } else {
                    lb5Var = lb5Var5;
                    k93Var2.m6065c0(1053889881);
                    k93Var2.m6090p(z5);
                }
                xo4.m12268c(k93Var2, new if4(1.0f, true));
                pw8.m8565b(tb1.m10138f(i7), null, bc1.f2451e, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                ob5Var2 = lb5Var;
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var2.m6056W();
        ob5Var2 = ob5Var;
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final byte b2 = 1;
            m83Var = new m83() { // from class: bi6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj4, Object obj5) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    int i8 = i;
                    switch (b3) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iM4828F = i15.m4828F(i8 | 1);
                            gp4.m4233b(jk4Var, list, w73Var, ob5Var2, (k93) obj4, iM4828F);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iM4828F2 = i15.m4828F(i8 | 1);
                            gp4.m4233b(jk4Var, list, w73Var, ob5Var2, (k93) obj4, iM4828F2);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4234c(String str, Long l, w73 w73Var, w73 w73Var2, y73 y73Var, g39 g39Var, String str2, boolean z, w73 w73Var3, k93 k93Var, int i) {
        k93 k93Var2;
        g39 g39Var2;
        g39 g39Var3;
        int i2;
        td1 td1Var;
        g39 g39Var4;
        Long l2;
        ef5 ef5Var;
        String str3;
        ef5 ef5Var2;
        td1 td1Var2;
        g39 g39Var5;
        w73 w73Var4 = w73Var3;
        str.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        y73Var.getClass();
        k93Var.m6067d0(1178124447);
        int i3 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(l) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6074h(y73Var) ? 16384 : 8192) | 65536 | (k93Var.m6070f(str2) ? 1048576 : 524288) | (k93Var.m6072g(z) ? 8388608 : 4194304) | (k93Var.m6074h(w73Var4) ? 67108864 : 33554432);
        if (k93Var.m6053T(i3 & 1, (38347923 & i3) != 38347922)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    g39Var3 = (g39) x11.m11772I(fk7.m3566a(g39.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i2 = i3 & (-458753);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-458753);
                g39Var3 = g39Var;
            }
            int i4 = i2;
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(g39Var3.f10453c, k93Var, 0);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q);
            }
            zo1 zo1Var = (zo1) objM6051Q;
            qe8 qe8Var = (qe8) k93Var.m6078j(oj1.f25534q);
            int i5 = i4 & 14;
            boolean zM6070f = k93Var.m6070f(g39Var3) | (i5 == 4);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = new td1();
                k93Var.m6083l0(objM6051Q2);
            }
            td1 td1Var3 = (td1) objM6051Q2;
            boolean z2 = i5 == 4;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z2 || objM6051Q3 == c0769up) {
                objM6051Q3 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q3);
            }
            ef5 ef5Var3 = (ef5) objM6051Q3;
            ef5 ef5VarM4851u = i15.m4851u(w73Var2, k93Var);
            Object[] objArr = {g39Var3, str, str2, Boolean.valueOf(z)};
            boolean zM6074h = k93Var.m6074h(td1Var3) | k93Var.m6074h(g39Var3) | (i5 == 4) | ((i4 & 112) == 32) | ((3670016 & i4) == 1048576) | ((29360128 & i4) == 8388608);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == c0769up) {
                td1Var = td1Var3;
                g39 g39Var6 = g39Var3;
                objM6051Q4 = new co1(td1Var, g39Var6, str, l, str2, z);
                g39Var4 = g39Var6;
                k93Var.m6083l0(objM6051Q4);
            } else {
                td1Var = td1Var3;
                g39Var4 = g39Var3;
            }
            ni0.m7552i(objArr, (y73) objM6051Q4, k93Var);
            String str4 = ((d39) ef5VarM3832u.getValue()).f5447a;
            Long lValueOf = Long.valueOf(((d39) ef5VarM3832u.getValue()).f5437A);
            boolean zM6070f2 = k93Var.m6070f(ef5VarM3832u) | (i5 == 4) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q5 == c0769up) {
                l2 = lValueOf;
                ef5Var = ef5VarM3832u;
                str3 = str;
                vh6 vh6Var = new vh6(str3, ef5Var, ef5VarM4851u, null, (byte) 1);
                k93Var.m6083l0(vh6Var);
                objM6051Q5 = vh6Var;
            } else {
                l2 = lValueOf;
                ef5Var = ef5VarM3832u;
                str3 = str;
            }
            ni0.m7560m(str3, str4, l2, (m83) objM6051Q5, k93Var);
            Boolean boolValueOf = Boolean.valueOf(((d39) ef5Var.getValue()).f5441E != null);
            boolean zM6070f3 = k93Var.m6070f(ef5Var) | k93Var.m6070f(qe8Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q6 == c0769up) {
                objM6051Q6 = new yk6(qe8Var, ef5Var, null, (byte) 14);
                k93Var.m6083l0(objM6051Q6);
            }
            ni0.m7556k((m83) objM6051Q6, k93Var, boolValueOf);
            boolean zM6074h2 = k93Var.m6074h(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0257: ARITH (r0v62 'zM6074h2' boolean) = (wrap boolean:0x024f: ARITH (wrap boolean:0x024a: ARITH (wrap boolean:0x0245: ARITH (wrap boolean:0x023d: INVOKE (r67v0 'k93Var' k93), (r63v1 java.lang.Object) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:574)) | (wrap boolean:0x0241: INVOKE (r67v0 'k93Var' k93), (r1v6 'td1Var' td1) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:578)) A[DONT_WRAP, WRAPPED] (LINE:582)) | (wrap boolean:0x0246: INVOKE (r67v0 'k93Var' k93), (r23v0 ef5) VIRTUAL call: k93.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:583)) A[DONT_WRAP, WRAPPED] (LINE:587)) | (wrap boolean:0x024b: INVOKE (r67v0 'k93Var' k93), (r6v12 'g39Var4' g39) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:588)) A[DONT_WRAP, WRAPPED] (LINE:592)) | (wrap boolean:?: TERNARY null = ((r4v1 'i5' int) == (4 int)) ? true : false) A[DECLARE_VAR] (LINE:600) in method: gp4.c(java.lang.String, java.lang.Long, w73, w73, y73, g39, java.lang.String, boolean, w73, k93, int):void, file: classes.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r63v1 java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 962
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.gp4.m4234c(java.lang.String, java.lang.Long, w73, w73, y73, g39, java.lang.String, boolean, w73, k93, int):void");
        }

        /* JADX INFO: renamed from: d */
        public static final void m4235d(ef5 ef5Var, boolean z) {
            ef5Var.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: renamed from: e */
        public static final void m4236e(rg2 rg2Var, nt6 nt6Var) {
            hv4 hv4Var = (hv4) rg2Var.f30433j;
            yi9 yi9Var = (yi9) hv4Var.f13377c;
            yi9 yi9Var2 = (yi9) hv4Var.f13376b;
            boolean zM2037t = cp4.m2037t(nt6Var);
            long j = nt6Var.f24344b;
            if (zM2037t) {
                zu1[] zu1VarArr = yi9Var2.f41951d;
                r00.m9052D(0, zu1VarArr.length, null, zu1VarArr);
                yi9Var2.f41952e = 0;
                zu1[] zu1VarArr2 = yi9Var.f41951d;
                r00.m9052D(0, zu1VarArr2.length, null, zu1VarArr2);
                yi9Var.f41952e = 0;
                hv4Var.f13375a = 0L;
            }
            if (!cp4.m2039v(nt6Var)) {
                List listM7708b = nt6Var.m7708b();
                int size = listM7708b.size();
                for (int i = 0; i < size; i++) {
                    uf3 uf3Var = (uf3) listM7708b.get(i);
                    hv4Var.m4717a(uf3Var.f35597a, nq5.m7695g(uf3Var.f35601e, 0L));
                }
                hv4Var.m4717a(j, nq5.m7695g(nt6Var.f24356n, 0L));
            }
            if (cp4.m2039v(nt6Var) && j - hv4Var.f13375a > 40) {
                zu1[] zu1VarArr3 = yi9Var2.f41951d;
                r00.m9052D(0, zu1VarArr3.length, null, zu1VarArr3);
                yi9Var2.f41952e = 0;
                zu1[] zu1VarArr4 = yi9Var.f41951d;
                r00.m9052D(0, zu1VarArr4.length, null, zu1VarArr4);
                yi9Var.f41952e = 0;
                hv4Var.f13375a = 0L;
            }
            hv4Var.f13375a = j;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: f */
        public static final void m4237f(ab9 ab9Var, StringBuilder sb) {
            List listM13004D;
            sb.append(ab9Var.m221d().f7443i);
            String str = ab9Var.m221d().f7443i;
            switch (str.hashCode()) {
                case -1081572750:
                    if (str.equals("mailto")) {
                        StringBuilder sb2 = new StringBuilder();
                        String str2 = ab9Var.f479e;
                        String str3 = ab9Var.f480f;
                        if (str2 != null) {
                            sb2.append(str2);
                            if (str3 != null) {
                                sb2.append(':');
                                sb2.append(str3);
                            }
                            sb2.append("@");
                        }
                        CharSequence string = sb2.toString();
                        CharSequence charSequence = ab9Var.f475a;
                        sb.append(":");
                        sb.append(string);
                        sb.append(charSequence);
                        return;
                    }
                    break;
                case 114715:
                    if (str.equals("tel")) {
                        CharSequence charSequence2 = ab9Var.f475a;
                        sb.append(":");
                        sb.append(charSequence2);
                        return;
                    }
                    break;
                case 3076010:
                    if (str.equals("data")) {
                        CharSequence charSequence3 = ab9Var.f475a;
                        sb.append(":");
                        sb.append(charSequence3);
                        return;
                    }
                    break;
                case 3143036:
                    if (str.equals("file")) {
                        CharSequence charSequence4 = ab9Var.f475a;
                        String strM4245n = m4245n(ab9Var);
                        sb.append("://");
                        sb.append(charSequence4);
                        if (!nl8.m7630C0(strM4245n, '/')) {
                            sb.append('/');
                        }
                        sb.append((CharSequence) strM4245n);
                        return;
                    }
                    break;
                case 92611469:
                    if (str.equals("about")) {
                        CharSequence charSequence5 = ab9Var.f475a;
                        sb.append(":");
                        sb.append(charSequence5);
                        return;
                    }
                    break;
            }
            sb.append("://");
            sb.append(m4244m(ab9Var));
            String strM4245n2 = m4245n(ab9Var);
            cf3 cf3Var = ab9Var.f483i;
            boolean z = ab9Var.f476b;
            strM4245n2.getClass();
            if (!nl8.m7654p0(strM4245n2) && !ul8.m10761Y(strM4245n2, "/", false)) {
                sb.append('/');
            }
            sb.append((CharSequence) strM4245n2);
            if (!((Map) cf3Var.f15247i).isEmpty() || z) {
                sb.append("?");
            }
            Set<Map.Entry> setMo5288a = cf3Var.mo5288a();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : setMo5288a) {
                String str4 = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (list.isEmpty()) {
                    listM13004D = zl5.m13004D(new ox5(str4, null));
                } else {
                    ArrayList arrayList2 = new ArrayList(yb1.m12566V(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new ox5(str4, (String) it.next()));
                    }
                    listM13004D = arrayList2;
                }
                xb1.m12045Y(arrayList, listM13004D);
            }
            xb1.m12065p0(arrayList, sb, "&", new z59((byte) 5), 60);
            if (ab9Var.f481g.length() > 0) {
                sb.append('#');
                sb.append(ab9Var.f481g);
            }
        }

        /* JADX INFO: renamed from: g */
        public static final LinkedHashMap m4238g(ArrayList arrayList) {
            String str = hz5.f13543j;
            hz5 hz5VarM6871q = C0431ll.m6871q("/");
            ox5[] ox5VarArr = {new ox5(hz5VarM6871q, new ir9(hz5VarM6871q, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
            LinkedHashMap linkedHashMap = new LinkedHashMap(s05.m9521t(1));
            s05.m9487B(linkedHashMap, ox5VarArr);
            for (ir9 ir9Var : xb1.m12032L0(arrayList, new vk4((byte) 23))) {
                if (((ir9) linkedHashMap.put(ir9Var.f15079a, ir9Var)) == null) {
                    while (true) {
                        hz5 hz5Var = ir9Var.f15079a;
                        hz5 hz5VarM4802c = hz5Var.m4802c();
                        if (hz5VarM4802c == null) {
                            break;
                        }
                        ir9 ir9Var2 = (ir9) linkedHashMap.get(hz5VarM4802c);
                        if (ir9Var2 != null) {
                            ir9Var2.f15095q.add(hz5Var);
                            break;
                        }
                        ir9 ir9Var3 = new ir9(hz5VarM4802c, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                        linkedHashMap.put(hz5VarM4802c, ir9Var3);
                        ir9Var3.f15095q.add(hz5Var);
                        ir9Var = ir9Var3;
                    }
                }
            }
            return linkedHashMap;
        }

        /* JADX INFO: renamed from: h */
        public static final void m4239h(int i, int i2) {
            if (i < 0 || i >= i2) {
                fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            }
        }

        /* JADX INFO: renamed from: i */
        public static final void m4240i(int i, int i2) {
            if (i < 0 || i > i2) {
                fr2.m3616o(tc5.m10167j(i, i2, "index: ", ", size: "));
            }
        }

        /* JADX INFO: renamed from: j */
        public static final void m4241j(int i, int i2, int i3) {
            if (i < 0 || i2 > i3) {
                b85.m934c(i3, tc5.m10178u("fromIndex: ", i, ", toIndex: ", i2, ", size: "));
            } else {
                if (i <= i2) {
                    return;
                }
                fr2.m3618q(tc5.m10167j(i, i2, "fromIndex: ", " > toIndex: "));
            }
        }

        /* JADX WARN: Code duplicated, block: B:55:0x0103  */
        /* JADX INFO: renamed from: k */
        public static final a74 m4242k(p91 p91Var, a74... a74VarArr) {
            Object obj;
            a74 a74Var;
            Field field;
            Object obj2;
            a74 a74VarM4249r;
            Field field2;
            l48 l48Var;
            p91Var.getClass();
            Class clsM59m = a25.m59m(p91Var);
            a74[] a74VarArr2 = (a74[]) Arrays.copyOf(a74VarArr, a74VarArr.length);
            if (clsM59m.isEnum() && clsM59m.getAnnotation(l48.class) == null && clsM59m.getAnnotation(wt6.class) == null) {
                Object[] enumConstants = clsM59m.getEnumConstants();
                String canonicalName = clsM59m.getCanonicalName();
                canonicalName.getClass();
                enumConstants.getClass();
                return new dq2(canonicalName, (Enum[]) enumConstants);
            }
            a74[] a74VarArr3 = (a74[]) Arrays.copyOf(a74VarArr2, a74VarArr2.length);
            yt6 yt6Var = null;
            try {
                Field declaredField = clsM59m.getDeclaredField("Companion");
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
            } catch (Throwable unused) {
                obj = null;
            }
            a74 a74VarM4249r2 = obj == null ? null : m4249r(obj, (a74[]) Arrays.copyOf(a74VarArr3, a74VarArr3.length));
            if (a74VarM4249r2 != null) {
                return a74VarM4249r2;
            }
            String canonicalName2 = clsM59m.getCanonicalName();
            if (canonicalName2 == null || ul8.m10761Y(canonicalName2, "java.", false) || ul8.m10761Y(canonicalName2, "kotlin.", false)) {
                a74Var = null;
            } else {
                Field[] declaredFields = clsM59m.getDeclaredFields();
                declaredFields.getClass();
                int length = declaredFields.length;
                Field field3 = null;
                int i = 0;
                boolean z = false;
                while (true) {
                    if (i >= length) {
                        if (!z) {
                            break;
                        }
                        break;
                    }
                    Field field4 = declaredFields[i];
                    if (z14.m12812k(field4.getName(), "INSTANCE") && z14.m12812k(field4.getType(), clsM59m) && Modifier.isStatic(field4.getModifiers())) {
                        if (!z) {
                            z = true;
                            field3 = field4;
                        }
                    }
                    i++;
                    field3 = null;
                    break;
                }
                if (field3 != null) {
                    Object obj3 = field3.get(null);
                    Method[] methods = clsM59m.getMethods();
                    methods.getClass();
                    int length2 = methods.length;
                    Method method = null;
                    int i2 = 0;
                    boolean z2 = false;
                    while (true) {
                        if (i2 >= length2) {
                            if (!z2) {
                                break;
                            }
                            break;
                        }
                        Method method2 = methods[i2];
                        if (z14.m12812k(method2.getName(), "serializer")) {
                            Class<?>[] parameterTypes = method2.getParameterTypes();
                            parameterTypes.getClass();
                            if (parameterTypes.length == 0 && z14.m12812k(method2.getReturnType(), a74.class)) {
                                if (!z2) {
                                    z2 = true;
                                    method = method2;
                                }
                            }
                        }
                        i2++;
                        method = null;
                        break;
                    }
                    if (method != null) {
                        Object objInvoke = method.invoke(obj3, null);
                        if (objInvoke instanceof a74) {
                            a74Var = (a74) objInvoke;
                        } else {
                            a74Var = null;
                        }
                    } else {
                        a74Var = null;
                    }
                } else {
                    a74Var = null;
                }
            }
            if (a74Var != null) {
                return a74Var;
            }
            a74[] a74VarArr4 = (a74[]) Arrays.copyOf(a74VarArr2, a74VarArr2.length);
            Field[] declaredFields2 = clsM59m.getDeclaredFields();
            declaredFields2.getClass();
            int length3 = declaredFields2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    field = null;
                    break;
                }
                field = declaredFields2[i3];
                if (Modifier.isStatic(field.getModifiers()) && field.getType().getAnnotation(ag5.class) != null) {
                    break;
                }
                i3++;
            }
            if (field != null) {
                try {
                    field.setAccessible(true);
                    obj2 = field.get(null);
                } catch (Throwable unused2) {
                    obj2 = null;
                }
            } else {
                obj2 = null;
            }
            if (obj2 == null || (a74VarM4249r = m4249r(obj2, (a74[]) Arrays.copyOf(a74VarArr4, a74VarArr4.length))) == null) {
                try {
                    Class<?>[] declaredClasses = clsM59m.getDeclaredClasses();
                    declaredClasses.getClass();
                    int length4 = declaredClasses.length;
                    Class<?> cls = null;
                    int i4 = 0;
                    boolean z3 = false;
                    while (true) {
                        if (i4 >= length4) {
                            if (!z3) {
                                break;
                            }
                            break;
                        }
                        Class<?> cls2 = declaredClasses[i4];
                        if (cls2.getSimpleName().equals("$serializer")) {
                            if (!z3) {
                                z3 = true;
                                cls = cls2;
                            }
                        }
                        i4++;
                        cls = null;
                        break;
                    }
                    Object obj4 = (cls == null || (field2 = cls.getField("INSTANCE")) == null) ? null : field2.get(null);
                    a74VarM4249r = obj4 instanceof a74 ? (a74) obj4 : null;
                } catch (NoSuchFieldException unused3) {
                }
            }
            a74 a74Var2 = a74VarM4249r;
            if (a74Var2 != null) {
                return a74Var2;
            }
            if (clsM59m.getAnnotation(wt6.class) != null || ((l48Var = (l48) clsM59m.getAnnotation(l48.class)) != null && fk7.m3566a(l48Var.with()).equals(fk7.m3566a(yt6.class)))) {
                yt6Var = new yt6(fk7.m3566a(clsM59m));
            }
            return yt6Var;
        }

        /* JADX INFO: renamed from: l */
        public static final float m4243l(float[] fArr, float[] fArr2) {
            int length = fArr.length;
            float f = 0.0f;
            for (int i = 0; i < length; i++) {
                f += fArr[i] * fArr2[i];
            }
            return f;
        }

        /* JADX INFO: renamed from: m */
        public static final String m4244m(ab9 ab9Var) {
            StringBuilder sb = new StringBuilder();
            String str = ab9Var.f479e;
            String str2 = ab9Var.f480f;
            if (str != null) {
                sb.append(str);
                if (str2 != null) {
                    sb.append(':');
                    sb.append(str2);
                }
                sb.append("@");
            }
            StringBuilder sb2 = new StringBuilder(sb.toString());
            sb2.append(ab9Var.f475a);
            int i = ab9Var.f477c;
            if (i != 0 && i != ab9Var.m221d().f7444j) {
                sb2.append(":");
                sb2.append(String.valueOf(ab9Var.f477c));
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: n */
        public static final String m4245n(ab9 ab9Var) {
            List list = ab9Var.f482h;
            if (list.isEmpty()) {
                return "";
            }
            if (list.size() == 1) {
                return ((CharSequence) xb1.m12058i0(list)).length() == 0 ? "/" : (String) xb1.m12058i0(list);
            }
            return xb1.m12066q0(list, "/", null, null, null, 62);
        }

        /* JADX INFO: renamed from: o */
        public static final String m4246o(int i) {
            vv6.m11125k(16);
            String string = Integer.toString(i, 16);
            string.getClass();
            return "0x".concat(string);
        }

        /* JADX INFO: renamed from: p */
        public static final boolean m4247p(Spanned spanned, Class cls) {
            return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
        }

        /* JADX INFO: renamed from: q */
        public static void m4248q(final Context context) {
            final boolean z;
            ApplicationInfo applicationInfo;
            Bundle bundle;
            if (qp4.m8858q(context).getBoolean("proxy_notification_initialized", false)) {
                return;
            }
            try {
                Context applicationContext = context.getApplicationContext();
                PackageManager packageManager = applicationContext.getPackageManager();
                z = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? true : applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (Build.VERSION.SDK_INT < 29) {
                du4.m2562v(null);
            } else {
                final vq8 vq8Var = new vq8();
                new Runnable() { // from class: jb7
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        vq8 vq8Var2 = vq8Var;
                        try {
                            if (Binder.getCallingUid() == context2.getApplicationInfo().uid) {
                                SharedPreferences.Editor editorEdit = qp4.m8858q(context2).edit();
                                editorEdit.putBoolean("proxy_notification_initialized", true);
                                editorEdit.apply();
                                NotificationManager notificationManager = (NotificationManager) context2.getSystemService(NotificationManager.class);
                                if (z) {
                                    notificationManager.setNotificationDelegate("com.google.android.gms");
                                } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                                    notificationManager.setNotificationDelegate(null);
                                }
                            } else {
                                Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context2.getPackageName());
                            }
                        } finally {
                            vq8Var2.m11096d(null);
                        }
                    }
                }.run();
            }
        }

        /* JADX INFO: renamed from: r */
        public static final a74 m4249r(Object obj, a74... a74VarArr) throws IllegalAccessException, InvocationTargetException {
            Class[] clsArr;
            try {
                if (a74VarArr.length == 0) {
                    clsArr = new Class[0];
                } else {
                    int length = a74VarArr.length;
                    Class[] clsArr2 = new Class[length];
                    for (int i = 0; i < length; i++) {
                        clsArr2[i] = a74.class;
                    }
                    clsArr = clsArr2;
                }
                Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(a74VarArr, a74VarArr.length));
                if (objInvoke instanceof a74) {
                    return (a74) objInvoke;
                }
                return null;
            } catch (NoSuchMethodException unused) {
                return null;
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                String message = cause.getMessage();
                if (message == null) {
                    message = e.getMessage();
                }
                throw new InvocationTargetException(cause, message);
            }
        }

        /* JADX INFO: renamed from: s */
        public static final boolean m4250s(String str) {
            Object oq7Var;
            if (ul8.m10761Y(str, "https://", true) || ul8.m10761Y(str, "http://", true)) {
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt > ' ' && cCharAt != '\\' && cCharAt != 127) {
                    }
                }
                String strM7631D0 = nl8.m7631D0(str, "://", str);
                int length = strM7631D0.length();
                for (int i2 = 0; i2 < length; i2++) {
                    if (nl8.m7642d0("/?#", strM7631D0.charAt(i2))) {
                        strM7631D0 = strM7631D0.substring(0, i2);
                        break;
                    }
                }
                if (!nl8.m7654p0(strM7631D0)) {
                    try {
                        oq7Var = qp4.m8844c(str);
                    } catch (Throwable th) {
                        oq7Var = new oq7(th);
                    }
                    if (oq7Var instanceof oq7) {
                        oq7Var = null;
                    }
                    vd9 vd9Var = (vd9) oq7Var;
                    if (vd9Var != null) {
                        return r00.m9108q0(new String[]{"http", "https"}).contains(vd9Var.f36928r.f7443i) && !nl8.m7654p0(vd9Var.f36919i);
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001c  */
        /* JADX INFO: renamed from: t */
        public static final float m4251t(k36 k36Var, boolean z, lk3[] lk3VarArr, float f) {
            float f2 = Float.NaN;
            for (lk3 lk3Var : lk3VarArr) {
                float fMo6003a = k36Var.mo6003a(lk3Var);
                if (Float.isNaN(f2)) {
                    f2 = fMo6003a;
                } else if (z == (fMo6003a > f2)) {
                    f2 = fMo6003a;
                }
            }
            return Float.isNaN(f2) ? f : f2;
        }

        /* JADX INFO: renamed from: u */
        public static final ej5 m4252u(y73 y73Var) {
            int i;
            boolean z;
            boolean z2;
            fj5 fj5Var = new fj5();
            y73Var.mo37c(fj5Var);
            boolean z3 = fj5Var.f9509b;
            boolean z4 = fj5Var.f9510c;
            p91 p91Var = fj5Var.f9514g;
            op3 op3Var = fj5Var.f9508a;
            if (p91Var != null) {
                z = fj5Var.f9512e;
                z2 = fj5Var.f9513f;
                op3Var.f26041k = p91Var;
                i = -1;
            } else {
                i = fj5Var.f9511d;
                z = fj5Var.f9512e;
                z2 = fj5Var.f9513f;
            }
            boolean z5 = z2;
            boolean z6 = z;
            int i2 = i;
            p91 p91Var2 = (p91) op3Var.f26041k;
            int i3 = op3Var.f26039i;
            if (p91Var2 == null) {
                return new ej5(z3, z4, i2, z6, z5, i3, op3Var.f26040j);
            }
            ej5 ej5Var = new ej5(z3, z4, ka5.m6143q(vz4.m11164A(p91Var2)), z6, z5, i3, op3Var.f26040j);
            ej5Var.f7845h = p91Var2;
            return ej5Var;
        }

        /* JADX INFO: renamed from: v */
        public static final h17 m4253v(h17 h17Var) {
            List list = h17Var.f12050a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!nl8.m7654p0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List listM12033M0 = xb1.m12033M0(xb1.m12031K0(xb1.m12040T0(xb1.m12044X0(arrayList))), 10);
            List list2 = h17Var.f12051b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (!nl8.m7654p0((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            return new h17(listM12033M0, xb1.m12033M0(xb1.m12031K0(xb1.m12040T0(xb1.m12044X0(arrayList2))), 100));
        }

        /* JADX WARN: Code duplicated, block: B:94:0x01a3 A[Catch: all -> 0x01e7, TRY_LEAVE, TryCatch #2 {all -> 0x01e7, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:65:0x0148, B:62:0x0142, B:66:0x0149, B:94:0x01a3, B:97:0x01b0, B:92:0x019e, B:101:0x01b8, B:103:0x01c2, B:104:0x01c9, B:106:0x01cb, B:107:0x01ce, B:109:0x01d1, B:110:0x01e6, B:59:0x013d, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:99:0x01b2, B:100:0x01b7, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:49:0x012b, B:46:0x0125, B:51:0x012e, B:52:0x0133, B:89:0x0199), top: B:124:0x000d, inners: #0, #4, #11, #12 }] */
        /* JADX WARN: Code duplicated, block: B:97:0x01b0 A[Catch: all -> 0x01e7, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01e7, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:65:0x0148, B:62:0x0142, B:66:0x0149, B:94:0x01a3, B:97:0x01b0, B:92:0x019e, B:101:0x01b8, B:103:0x01c2, B:104:0x01c9, B:106:0x01cb, B:107:0x01ce, B:109:0x01d1, B:110:0x01e6, B:59:0x013d, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:99:0x01b2, B:100:0x01b7, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:49:0x012b, B:46:0x0125, B:51:0x012e, B:52:0x0133, B:89:0x0199), top: B:124:0x000d, inners: #0, #4, #11, #12 }] */
        /* JADX INFO: renamed from: w */
        public static final jr9 m4254w(hz5 hz5Var, ku2 ku2Var, y73 y73Var) {
            ue7 ue7Var;
            Throwable th;
            Throwable th2;
            Throwable th3;
            ku2Var.getClass();
            n64 n64VarMo3975H = ku2Var.mo3975H(hz5Var);
            try {
                long size = n64VarMo3975H.size();
                long j = size - 22;
                long j2 = 0;
                if (j < 0) {
                    throw new IOException("not a zip: size=" + n64VarMo3975H.size());
                }
                long jMax = Math.max(size - 65558, 0L);
                do {
                    ue7 ue7Var2 = new ue7(n64VarMo3975H.m7421g(j));
                    try {
                        if (ue7Var2.m10704j() == 101010256) {
                            int iM10708t = ue7Var2.m10708t() & 65535;
                            int iM10708t2 = ue7Var2.m10708t() & 65535;
                            long jM10708t = ue7Var2.m10708t() & 65535;
                            if (jM10708t != (ue7Var2.m10708t() & 65535) || iM10708t != 0 || iM10708t2 != 0) {
                                throw new IOException("unsupported zip: spanned");
                            }
                            ue7Var2.m10711y(4L);
                            long jM10704j = ((long) ue7Var2.m10704j()) & 4294967295L;
                            int iM10708t3 = ue7Var2.m10708t() & 65535;
                            fq2 fq2Var = new fq2(jM10708t, iM10708t3, jM10704j);
                            ue7Var2.m10709u(iM10708t3);
                            ue7Var2.close();
                            long j3 = j - 20;
                            if (j3 > 0) {
                                ue7 ue7Var3 = new ue7(n64VarMo3975H.m7421g(j3));
                                try {
                                    if (ue7Var3.m10704j() == 117853008) {
                                        int iM10704j = ue7Var3.m10704j();
                                        long jM10705l = ue7Var3.m10705l();
                                        if (ue7Var3.m10704j() != 1 || iM10704j != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        ue7 ue7Var4 = new ue7(n64VarMo3975H.m7421g(jM10705l));
                                        try {
                                            int iM10704j2 = ue7Var4.m10704j();
                                            if (iM10704j2 != 101075792) {
                                                throw new IOException("bad zip: expected " + m4246o(101075792) + " but was " + m4246o(iM10704j2));
                                            }
                                            ue7Var4.m10711y(12L);
                                            int iM10704j3 = ue7Var4.m10704j();
                                            int iM10704j4 = ue7Var4.m10704j();
                                            long jM10705l2 = ue7Var4.m10705l();
                                            if (jM10705l2 != ue7Var4.m10705l() || iM10704j3 != 0 || iM10704j4 != 0) {
                                                throw new IOException("unsupported zip: spanned");
                                            }
                                            ue7Var4.m10711y(8L);
                                            fq2 fq2Var2 = new fq2(jM10705l2, iM10708t3, ue7Var4.m10705l());
                                            try {
                                                ue7Var4.close();
                                                th3 = null;
                                            } catch (Throwable th4) {
                                                th3 = th4;
                                            }
                                            fq2Var = fq2Var2;
                                            if (th3 != null) {
                                                throw th3;
                                            }
                                        } catch (Throwable th5) {
                                            try {
                                                ue7Var4.close();
                                            } catch (Throwable th6) {
                                                kf2.m6228h(th5, th6);
                                            }
                                            th3 = th5;
                                        }
                                    }
                                    try {
                                        ue7Var3.close();
                                        th2 = null;
                                    } catch (Throwable th7) {
                                        th2 = th7;
                                    }
                                } catch (Throwable th8) {
                                    try {
                                        ue7Var3.close();
                                    } catch (Throwable th9) {
                                        kf2.m6228h(th8, th9);
                                    }
                                    th2 = th8;
                                }
                                if (th2 != null) {
                                    throw th2;
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            ue7 ue7Var5 = new ue7(n64VarMo3975H.m7421g(fq2Var.f9799b));
                            try {
                                long j4 = fq2Var.f9798a;
                                while (j2 < j4) {
                                    ir9 ir9VarM4257z = m4257z(ue7Var5);
                                    ue7Var = ue7Var5;
                                    try {
                                        if (ir9VarM4257z.f15086h >= fq2Var.f9799b) {
                                            throw new IOException("bad zip: local file header offset >= central directory offset");
                                        }
                                        if (((Boolean) y73Var.mo37c(ir9VarM4257z)).booleanValue()) {
                                            arrayList.add(ir9VarM4257z);
                                        }
                                        j2++;
                                        ue7Var5 = ue7Var;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        th = th;
                                        try {
                                            ue7Var.close();
                                        } catch (Throwable th11) {
                                            kf2.m6228h(th, th11);
                                        }
                                        if (th == null) {
                                            throw th;
                                        }
                                        jr9 jr9Var = new jr9(hz5Var, ku2Var, m4238g(arrayList));
                                        try {
                                            n64VarMo3975H.close();
                                        } catch (Throwable unused) {
                                        }
                                        return jr9Var;
                                    }
                                }
                                try {
                                    ue7Var5.close();
                                    th = null;
                                } catch (Throwable th12) {
                                    th = th12;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                ue7Var = ue7Var5;
                            }
                            if (th == null) {
                                throw th;
                            }
                            jr9 jr9Var2 = new jr9(hz5Var, ku2Var, m4238g(arrayList));
                            n64VarMo3975H.close();
                            return jr9Var2;
                        }
                        ue7Var2.close();
                        j--;
                    } catch (Throwable th14) {
                        ue7Var2.close();
                        throw th14;
                    }
                } while (j >= jMax);
                throw new IOException("not a zip: end of central directory signature not found");
            } catch (Throwable th15) {
                if (n64VarMo3975H == null) {
                    throw th15;
                }
                try {
                    n64VarMo3975H.close();
                    throw th15;
                } catch (Throwable th16) {
                    kf2.m6228h(th15, th16);
                    throw th15;
                }
            }
        }

        /* JADX INFO: renamed from: x */
        public static ob5 m4255x(ob5 ob5Var, C0470mn c0470mn) {
            return ob5Var.mo6714D(new it6(c0470mn));
        }

        /* JADX INFO: renamed from: y */
        public static final void m4256y(float[] fArr, float[] fArr2, int i, float[] fArr3) {
            if (i == 0) {
                sy3.m9964a("At least one point must be provided");
            }
            int i2 = 2 >= i ? i - 1 : 2;
            int i3 = i2 + 1;
            float[][] fArr4 = new float[i3][];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr4[i4] = new float[i];
            }
            for (int i5 = 0; i5 < i; i5++) {
                fArr4[0][i5] = 1.0f;
                for (int i6 = 1; i6 < i3; i6++) {
                    fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
                }
            }
            float[][] fArr5 = new float[i3][];
            for (int i7 = 0; i7 < i3; i7++) {
                fArr5[i7] = new float[i];
            }
            float[][] fArr6 = new float[i3][];
            for (int i8 = 0; i8 < i3; i8++) {
                fArr6[i8] = new float[i3];
            }
            int i9 = 0;
            while (i9 < i3) {
                float[] fArr7 = fArr5[i9];
                r00.m9113t(fArr4[i9], fArr7, 0, 0, i);
                for (int i10 = 0; i10 < i9; i10++) {
                    float[] fArr8 = fArr5[i10];
                    float fM4243l = m4243l(fArr7, fArr8);
                    for (int i11 = 0; i11 < i; i11++) {
                        fArr7[i11] = fArr7[i11] - (fArr8[i11] * fM4243l);
                    }
                }
                float fSqrt = (float) Math.sqrt(m4243l(fArr7, fArr7));
                if (fSqrt < 1.0E-6f) {
                    fSqrt = 1.0E-6f;
                }
                float f = 1.0f / fSqrt;
                for (int i12 = 0; i12 < i; i12++) {
                    fArr7[i12] = fArr7[i12] * f;
                }
                float[] fArr9 = fArr6[i9];
                int i13 = 0;
                while (i13 < i3) {
                    fArr9[i13] = i13 < i9 ? 0.0f : m4243l(fArr7, fArr4[i13]);
                    i13++;
                }
                i9++;
            }
            for (int i14 = i2; -1 < i14; i14--) {
                float fM4243l2 = m4243l(fArr5[i14], fArr2);
                float[] fArr10 = fArr6[i14];
                int i15 = i14 + 1;
                if (i15 <= i2) {
                    int i16 = i2;
                    while (true) {
                        fM4243l2 -= fArr10[i16] * fArr3[i16];
                        if (i16 != i15) {
                            i16--;
                        }
                    }
                }
                fArr3[i14] = fM4243l2 / fArr10[i14];
            }
        }

        /* JADX INFO: renamed from: z */
        public static final ir9 m4257z(final ue7 ue7Var) throws IOException {
            int iM10704j = ue7Var.m10704j();
            if (iM10704j != 33639248) {
                throw new IOException("bad zip: expected " + m4246o(33639248) + " but was " + m4246o(iM10704j));
            }
            ue7Var.m10711y(4L);
            short sM10708t = ue7Var.m10708t();
            int i = sM10708t & 65535;
            if ((sM10708t & 1) != 0) {
                bf2.m1141l("unsupported zip: general purpose bit flag=".concat(m4246o(i)));
                return null;
            }
            int iM10708t = ue7Var.m10708t() & 65535;
            int iM10708t2 = ue7Var.m10708t() & 65535;
            int iM10708t3 = ue7Var.m10708t() & 65535;
            long jM10704j = ((long) ue7Var.m10704j()) & 4294967295L;
            final bk7 bk7Var = new bk7();
            bk7Var.f2804i = ((long) ue7Var.m10704j()) & 4294967295L;
            final bk7 bk7Var2 = new bk7();
            bk7Var2.f2804i = ((long) ue7Var.m10704j()) & 4294967295L;
            int iM10708t4 = ue7Var.m10708t() & 65535;
            int iM10708t5 = ue7Var.m10708t() & 65535;
            int iM10708t6 = ue7Var.m10708t() & 65535;
            ue7Var.m10711y(8L);
            final bk7 bk7Var3 = new bk7();
            bk7Var3.f2804i = ((long) ue7Var.m10704j()) & 4294967295L;
            String strM10709u = ue7Var.m10709u(iM10708t4);
            if (nl8.m7642d0(strM10709u, (char) 0)) {
                bf2.m1141l("bad zip: filename contains 0x00");
                return null;
            }
            long j = bk7Var2.f2804i == 4294967295L ? 8L : 0L;
            if (bk7Var.f2804i == 4294967295L) {
                j += 8;
            }
            if (bk7Var3.f2804i == 4294967295L) {
                j += 8;
            }
            final long j2 = j;
            final ck7 ck7Var = new ck7();
            final ck7 ck7Var2 = new ck7();
            final ck7 ck7Var3 = new ck7();
            final xj7 xj7Var = new xj7();
            m4222A(ue7Var, iM10708t5, new m83() { // from class: lr9
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) throws IOException {
                    int iIntValue = ((Integer) obj).intValue();
                    long jLongValue = ((Long) obj2).longValue();
                    ue7 ue7Var2 = ue7Var;
                    if (iIntValue == 1) {
                        xj7 xj7Var2 = xj7Var;
                        if (xj7Var2.f40405i) {
                            bf2.m1141l("bad zip: zip64 extra repeated");
                            return null;
                        }
                        xj7Var2.f40405i = true;
                        if (jLongValue < j2) {
                            bf2.m1141l("bad zip: zip64 extra too short");
                            return null;
                        }
                        bk7 bk7Var4 = bk7Var2;
                        long jM10705l = bk7Var4.f2804i;
                        if (jM10705l == 4294967295L) {
                            jM10705l = ue7Var2.m10705l();
                        }
                        bk7Var4.f2804i = jM10705l;
                        bk7 bk7Var5 = bk7Var;
                        bk7Var5.f2804i = bk7Var5.f2804i == 4294967295L ? ue7Var2.m10705l() : 0L;
                        bk7 bk7Var6 = bk7Var3;
                        bk7Var6.f2804i = bk7Var6.f2804i == 4294967295L ? ue7Var2.m10705l() : 0L;
                    } else if (iIntValue == 10) {
                        if (jLongValue < 4) {
                            bf2.m1141l("bad zip: NTFS extra too short");
                            return null;
                        }
                        ue7Var2.m10711y(4L);
                        gp4.m4222A(ue7Var2, (int) (jLongValue - 4), new kr9(ck7Var, ue7Var2, ck7Var2, ck7Var3));
                    }
                    return dc9.f5870a;
                }
            });
            if (j2 > 0 && !xj7Var.f40405i) {
                bf2.m1141l("bad zip: zip64 extra required but absent");
                return null;
            }
            String strM10709u2 = ue7Var.m10709u(iM10708t6);
            String str = hz5.f13543j;
            return new ir9(C0431ll.m6871q("/").m4804e(strM10709u), ul8.m10754R(strM10709u, "/", false), strM10709u2, jM10704j, bk7Var.f2804i, bk7Var2.f2804i, iM10708t, bk7Var3.f2804i, iM10708t3, iM10708t2, (Long) ck7Var.f4584i, (Long) ck7Var2.f4584i, (Long) ck7Var3.f4584i, 57344);
        }
    }
