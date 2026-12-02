package p000;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s85 {

    /* JADX INFO: renamed from: a */
    public static pr3 f31790a;

    /* JADX INFO: renamed from: b */
    public static pr3 f31791b;

    /* JADX INFO: renamed from: c */
    public static pr3 f31792c;

    /* JADX INFO: renamed from: A */
    public static long m9646A(int i, int i2, int i3, int i4) {
        return ((long) (i & 32767)) | (((long) (i2 & 32767)) << 15) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: B */
    public static th9 m9647B(String str) {
        str.getClass();
        int length = str.length();
        int i = 0;
        if (length != 32) {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(str.length() <= 64 ? str : str.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(str.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long j = 0;
            while (i < 8) {
                long j2 = j << 4;
                char cCharAt = str.charAt(i);
                if ((cCharAt >>> '\b') == 0) {
                    long j3 = qf3.f28705c[cCharAt];
                    if (j3 >= 0) {
                        j = j2 | j3;
                        i++;
                    }
                }
                f95.m3332D(i, str, "a hexadecimal digit");
                throw null;
            }
            if (str.charAt(8) != '-') {
                f95.m3332D(8, str, "'-' (hyphen)");
                throw null;
            }
            int i2 = 9;
            long j4 = 0;
            while (true) {
                int i3 = 13;
                if (i2 >= 13) {
                    if (str.charAt(13) == '-') {
                        i2 = 14;
                        long j5 = 0;
                        while (true) {
                            i3 = 18;
                            if (i2 < 18) {
                                long j6 = j5 << 4;
                                char cCharAt2 = str.charAt(i2);
                                if ((cCharAt2 >>> '\b') != 0) {
                                    break;
                                }
                                long j7 = qf3.f28705c[cCharAt2];
                                if (j7 < 0) {
                                    break;
                                }
                                j5 = j6 | j7;
                                i2++;
                            } else if (str.charAt(18) == '-') {
                                i2 = 19;
                                long j8 = 0;
                                while (true) {
                                    i3 = 23;
                                    if (i2 < 23) {
                                        long j9 = j8 << 4;
                                        char cCharAt3 = str.charAt(i2);
                                        if ((cCharAt3 >>> '\b') != 0) {
                                            break;
                                        }
                                        long j10 = qf3.f28705c[cCharAt3];
                                        if (j10 < 0) {
                                            break;
                                        }
                                        j8 = j9 | j10;
                                        i2++;
                                    } else if (str.charAt(23) == '-') {
                                        i2 = 24;
                                        long j11 = 0;
                                        while (i2 < 36) {
                                            long j12 = j11 << 4;
                                            char cCharAt4 = str.charAt(i2);
                                            if ((cCharAt4 >>> '\b') != 0) {
                                                break;
                                            }
                                            long j13 = qf3.f28705c[cCharAt4];
                                            if (j13 < 0) {
                                                break;
                                            }
                                            j11 = j12 | j13;
                                            i2++;
                                        }
                                        long j14 = (j << 32) | (j4 << 16) | j5;
                                        long j15 = (j8 << 48) | j11;
                                        if (j14 != 0 || j15 != 0) {
                                            return new th9(j14, j15);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    f95.m3332D(i3, str, "'-' (hyphen)");
                    throw null;
                }
                long j16 = j4 << 4;
                char cCharAt5 = str.charAt(i2);
                if ((cCharAt5 >>> '\b') != 0) {
                    break;
                }
                long j17 = qf3.f28705c[cCharAt5];
                if (j17 < 0) {
                    break;
                }
                j4 = j16 | j17;
                i2++;
            }
            f95.m3332D(i2, str, "a hexadecimal digit");
            throw null;
        }
        long j18 = 0;
        while (i < 16) {
            long j19 = j18 << 4;
            char cCharAt6 = str.charAt(i);
            if ((cCharAt6 >>> '\b') == 0) {
                long j20 = qf3.f28705c[cCharAt6];
                if (j20 >= 0) {
                    j18 = j19 | j20;
                    i++;
                }
            }
            f95.m3332D(i, str, "a hexadecimal digit");
            throw null;
        }
        long j21 = 0;
        for (int i4 = 16; i4 < 32; i4++) {
            long j22 = j21 << 4;
            char cCharAt7 = str.charAt(i4);
            if ((cCharAt7 >>> '\b') == 0) {
                long j23 = qf3.f28705c[cCharAt7];
                if (j23 >= 0) {
                    j21 = j22 | j23;
                }
            }
            f95.m3332D(i4, str, "a hexadecimal digit");
            throw null;
        }
        if (j18 != 0 || j21 != 0) {
            return new th9(j18, j21);
        }
        return th9.f33968k;
    }

    /* JADX INFO: renamed from: C */
    public static ob5 m9648C(ob5 ob5Var, final w73 w73Var, final w73 w73Var2, final float f, final long j, float f2, w73 w73Var3, long j2, int i) {
        final float f3 = (i & 16) != 0 ? 20.0f : 2.5f;
        final float f4 = (i & 32) != 0 ? 0.65f : f2;
        final w73 ls7Var = (i & 64) != 0 ? new ls7((byte) 6) : w73Var3;
        final long jM1005c = (i & 128) != 0 ? bc1.m1005c(0.18f, bc1.f2448b) : j2;
        ob5Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        ls7Var.getClass();
        return ld0.m6765r(ob5Var, new y73() { // from class: bz7
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                m83 m83VarM10906q;
                long j3;
                w73 w73Var4;
                m83 me8Var;
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                dd3 dd3VarM10603a = u41Var.m10603a();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32));
                float fMo184b = u41Var.mo184b() * f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L));
                if (fMo184b > fIntBitsToFloat2) {
                    fMo184b = fIntBitsToFloat2;
                }
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMo184b)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                int i2 = Build.VERSION.SDK_INT;
                float f5 = f3;
                long j4 = j;
                long j5 = jM1005c;
                float f6 = f4;
                w73 w73Var5 = ls7Var;
                if (i2 >= 31 || gb2.m3990b(f5, 0.0f) <= 0 || gb2.m3990b(f5, 4.0f) > 0) {
                    m83VarM10906q = v15.m10906q(jFloatToRawIntBits, dd3VarM10603a, u41Var.m10603a(), u41Var.mo184b() * f5, j5, null, j4, f6, w73Var5, 32);
                    j3 = j4;
                    w73Var4 = w73Var5;
                } else {
                    j3 = j4;
                    w73Var4 = w73Var5;
                    m83VarM10906q = s85.m9662i(u41Var, jFloatToRawIntBits, dd3VarM10603a, u41Var.mo184b() * f5, j3, j5, null, f6, w73Var4, 32);
                }
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                float fMo184b2 = u41Var.mo184b() * 56.0f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                if (fMo184b2 > fIntBitsToFloat4) {
                    fMo184b2 = fIntBitsToFloat4;
                }
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fMo184b2)) & 4294967295L);
                if (bc1.m1006d(j3) == r14 || Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)) <= r14 || Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) <= 0) {
                    me8Var = new me8((byte) 8);
                } else {
                    uj7 uj7VarM9657d = s85.m9657d(0L, jFloatToRawIntBits2);
                    oo4 oo4VarM5812s = jo7.m5812s(jFloatToRawIntBits2, 0.071428575f, 1.0f);
                    C0617qm c0617qmM13028g = zl5.m13028g();
                    oo4VarM5812s.mo2272a(1.0f, jFloatToRawIntBits2, c0617qmM13028g);
                    c0617qmM13028g.m8760k(new yx0(j3, 5));
                    me8Var = new ne8(c0617qmM13028g, uj7VarM9657d, (byte) 1);
                }
                return u41Var.m10605d(new xi6(w73Var, w73Var2, dd3VarM10603a, m83VarM10906q, jFloatToRawIntBits, w73Var4, me8Var));
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public static final vv8 m9649D(String str, k93 k93Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        int length = str.length();
        long jM8900c = qr4.m8900c(length, length);
        Object[] objArr = new Object[0];
        hf3 hf3Var = hf3.f12680K;
        boolean z = ((((i & 14) ^ 6) > 4 && k93Var.m6070f(str)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && k93Var.m6068e(jM8900c)) || (i & 48) == 32);
        Object objM6051Q = k93Var.m6051Q();
        if (z || objM6051Q == ti1.f33974a) {
            objM6051Q = new C0473mq(str, jM8900c, (byte) 1);
            k93Var.m6083l0(objM6051Q);
        }
        return (vv8) cp4.m2008O(objArr, hf3Var, (w73) objM6051Q, k93Var, 48);
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m9650E(int i, C0643ra c0643ra, zz2 zz2Var, uj7 uj7Var) {
        zz2 zz2VarM9664k;
        kf5 kf5Var = new kf5(0, new zz2[16]);
        if (!zz2Var.f23501i.f23514v) {
            sy3.m9965b("visitChildren called on an unattached node");
        }
        kf5 kf5Var2 = new kf5(0, new nb5[16]);
        nb5 nb5Var = zz2Var.f23501i;
        nb5 nb5Var2 = nb5Var.f23506n;
        if (nb5Var2 == null) {
            C0823w5.m11371f(kf5Var2, nb5Var);
        } else {
            kf5Var2.m6248b(nb5Var2);
        }
        while (true) {
            int i2 = kf5Var2.f17778k;
            if (i2 == 0) {
                break;
            }
            nb5 nb5VarM11348K = (nb5) kf5Var2.m6257k(i2 - 1);
            if ((nb5VarM11348K.f23504l & 1024) == 0) {
                C0823w5.m11371f(kf5Var2, nb5VarM11348K);
            } else {
                while (nb5VarM11348K != null) {
                    if ((nb5VarM11348K.f23503k & 1024) != 0) {
                        kf5 kf5Var3 = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof zz2) {
                                zz2 zz2Var2 = (zz2) nb5VarM11348K;
                                if (zz2Var2.f23514v) {
                                    kf5Var.m6248b(zz2Var2);
                                }
                            } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i3 = 0;
                                for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                    if ((nb5Var3.f23503k & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nb5VarM11348K = nb5Var3;
                                        } else {
                                            if (kf5Var3 == null) {
                                                kf5Var3 = new kf5(0, new nb5[16]);
                                            }
                                            if (nb5VarM11348K != null) {
                                                kf5Var3.m6248b(nb5VarM11348K);
                                                nb5VarM11348K = null;
                                            }
                                            kf5Var3.m6248b(nb5Var3);
                                        }
                                    }
                                }
                                if (i3 != 1) {
                                }
                            }
                            nb5VarM11348K = C0823w5.m11348K(kf5Var3);
                        }
                        break;
                    }
                    nb5VarM11348K = nb5VarM11348K.f23506n;
                }
            }
        }
        while (kf5Var.f17778k != 0 && (zz2VarM9664k = m9664k(kf5Var, uj7Var, i)) != null) {
            if (zz2VarM9664k.m13181p1().f26510a) {
                return ((Boolean) c0643ra.mo37c(zz2VarM9664k)).booleanValue();
            }
            if (m9666m(i, c0643ra, zz2VarM9664k, uj7Var)) {
                return true;
            }
            kf5Var.m6256j(zz2VarM9664k);
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static final void m9651F(int i, int i2, g48 g48Var) {
        g48Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(g48Var.mo3928g(i4));
            }
            i3 >>>= 1;
        }
        String strMo3220a = g48Var.mo3220a();
        strMo3220a.getClass();
        throw new ya5(arrayList.size() == 1 ? ml1.m7225m(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", strMo3220a, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + strMo3220a + "', but they were missing", null, arrayList, strMo3220a);
    }

    /* JADX INFO: renamed from: G */
    public static final Boolean m9652G(int i, C0643ra c0643ra, zz2 zz2Var, uj7 uj7Var) {
        int iOrdinal = zz2Var.m13184s1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zz2 zz2VarM6472t = l14.m6472t(zz2Var);
                if (zz2VarM6472t == null) {
                    fr2.m3619r("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = zz2VarM6472t.m13184s1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolM9652G = m9652G(i, c0643ra, zz2VarM6472t, uj7Var);
                        if (!z14.m12812k(boolM9652G, Boolean.FALSE)) {
                            return boolM9652G;
                        }
                        if (uj7Var == null) {
                            if (zz2VarM6472t.m13184s1() != uz2.f36306j) {
                                fr2.m3619r("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            zz2 zz2VarM6469q = l14.m6469q(zz2VarM6472t);
                            if (zz2VarM6469q == null) {
                                fr2.m3619r("ActiveParent must have a focusedChild");
                                return null;
                            }
                            uj7Var = l14.m6471s(zz2VarM6469q);
                        }
                        return Boolean.valueOf(m9666m(i, c0643ra, zz2Var, uj7Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            fr2.m3615n();
                            return null;
                        }
                        fr2.m3619r("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (uj7Var == null) {
                    uj7Var = l14.m6471s(zz2VarM6472t);
                }
                return Boolean.valueOf(m9666m(i, c0643ra, zz2Var, uj7Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    fr2.m3615n();
                    return null;
                }
                if (zz2Var.m13181p1().f26510a) {
                    return (Boolean) c0643ra.mo37c(zz2Var);
                }
                return uj7Var == null ? Boolean.valueOf(m9665l(zz2Var, i, c0643ra)) : Boolean.valueOf(m9650E(i, c0643ra, zz2Var, uj7Var));
            }
        }
        return Boolean.valueOf(m9665l(zz2Var, i, c0643ra));
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m9653H(String str) {
        str.getClass();
        String string = nl8.m7639L0(str).toString();
        int i = 0;
        int i2 = 0;
        while (i < string.length() && i2 < 500) {
            int i3 = i + 1;
            i = (Character.isHighSurrogate(string.charAt(i)) && i3 < string.length() && Character.isLowSurrogate(string.charAt(i3))) ? i + 2 : i3;
            i2++;
        }
        return i2 > 0 && i == string.length();
    }

    /* JADX INFO: renamed from: a */
    public static final void m9654a(jz6 jz6Var, w73 w73Var, fz6 fz6Var, k93 k93Var, final int i) {
        final fz6 fz6Var2;
        int i2;
        fz6 fz6Var3;
        ef5 ef5Var;
        Object yp6Var;
        Object obj;
        fz6 fz6Var4;
        final jz6 jz6Var2 = jz6Var;
        final w73 w73Var2 = w73Var;
        w73Var2.getClass();
        k93Var.m6067d0(229133889);
        int i3 = i | (k93Var.m6070f(jz6Var2) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | 128;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-897);
                    fz6Var3 = (fz6) x11.m11772I(fk7.m3566a(fz6.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                fz6Var3 = fz6Var;
            }
            int i4 = i2;
            k93Var.m6091q();
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (objM6051Q == obj2) {
                objM6051Q = new jf5(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            jf5 jf5Var = (jf5) objM6051Q;
            int i5 = i4 & 14;
            boolean zM6074h = k93Var.m6074h(jf5Var) | (i5 == 4);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj2) {
                objM6051Q2 = new yk6(jf5Var, jz6Var2, null, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, jz6Var2);
            if (jz6Var2 == null && !((Boolean) jf5Var.f16159j.getValue()).booleanValue() && jf5Var.m5686G1()) {
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    final byte b = 0;
                    final fz6 fz6Var5 = fz6Var3;
                    hj7VarM6095u.f12920d = new m83(jz6Var2, w73Var2, fz6Var5, i, b) { // from class: uy6

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f36293i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ jz6 f36294j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ w73 f36295k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ fz6 f36296l;

                        {
                            this.f36293i = b;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj3, Object obj4) {
                            byte b2 = this.f36293i;
                            dc9 dc9Var = dc9.f5870a;
                            fz6 fz6Var6 = this.f36296l;
                            w73 w73Var3 = this.f36295k;
                            jz6 jz6Var3 = this.f36294j;
                            k93 k93Var2 = (k93) obj3;
                            ((Integer) obj4).getClass();
                            switch (b2) {
                                case 0:
                                    s85.m9654a(jz6Var3, w73Var3, fz6Var6, k93Var2, i15.m4828F(1));
                                    break;
                                default:
                                    s85.m9654a(jz6Var3, w73Var3, fz6Var6, k93Var2, i15.m4828F(1));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    return;
                }
                return;
            }
            fz6 fz6Var6 = fz6Var3;
            boolean zM6074h2 = (i5 == 4) | k93Var.m6074h(fz6Var6);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == obj2) {
                objM6051Q3 = new eg6(jz6Var2, fz6Var6, (byte) 17);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7547f(fz6Var6, jz6Var2, (y73) objM6051Q3, k93Var);
            ef5 ef5VarM3832u = fy5.m3832u(fz6Var6.f10269e, k93Var, 0);
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj2) {
                objM6051Q4 = i15.m4847q((az6) ef5VarM3832u.getValue());
                k93Var.m6083l0(objM6051Q4);
            }
            ef5 ef5Var2 = (ef5) objM6051Q4;
            az6 az6Var = (az6) ef5VarM3832u.getValue();
            boolean zM6070f = (i5 == 4) | k93Var.m6070f(ef5VarM3832u);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f || objM6051Q5 == obj2) {
                ef5Var = ef5Var2;
                yp6Var = new yp6(jz6Var2, ef5VarM3832u, ef5Var, null, (byte) 1);
                k93Var.m6083l0(yp6Var);
            } else {
                ef5Var = ef5Var2;
                yp6Var = objM6051Q5;
            }
            ni0.m7558l(az6Var, jz6Var2, (m83) yp6Var, k93Var);
            az6 az6Var2 = jz6Var2 == 0 ? (az6) ef5Var.getValue() : (az6) ef5VarM3832u.getValue();
            int i6 = (i4 >> 3) & 14;
            Object objM4851u = i15.m4851u(w73Var2, k93Var);
            Object objM4851u2 = i15.m4851u(jz6Var2, k93Var);
            Object objM4851u3 = i15.m4851u(y95.m12516M(k93Var), k93Var);
            Object objMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
            boolean zM6074h3 = k93Var.m6074h(objMo1185g) | k93Var.m6074h(fz6Var6) | k93Var.m6070f(objM4851u2) | k93Var.m6070f(objM4851u3) | k93Var.m6070f(objM4851u);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q6 == obj2) {
                obj = objMo1185g;
                fz6Var4 = fz6Var6;
                Object c0280hh = new C0280hh(obj, fz6Var4, objM4851u2, objM4851u3, objM4851u, (nn1) null, (byte) 23);
                k93Var.m6083l0(c0280hh);
                objM6051Q6 = c0280hh;
            } else {
                obj = objMo1185g;
                fz6Var4 = fz6Var6;
            }
            ni0.m7558l(fz6Var4, obj, (m83) objM6051Q6, k93Var);
            o82 o82VarM4850t = i15.m4850t();
            d20 d20Var = new d20(jf5Var, az6Var2, w73Var, fz6Var4, (byte) 29);
            w73Var2 = w73Var;
            b04.m765c(w73Var2, o82VarM4850t, e72.m2831y(-1553478262, d20Var, k93Var), k93Var, i6 | 384);
            fz6Var2 = fz6Var4;
        } else {
            jz6Var2 = jz6Var2;
            k93Var.m6056W();
            fz6Var2 = fz6Var;
        }
        hj7 hj7VarM6095u2 = k93Var.m6095u();
        if (hj7VarM6095u2 != null) {
            final byte b2 = 1;
            final jz6 jz6Var3 = jz6Var2;
            hj7VarM6095u2.f12920d = new m83(jz6Var3, w73Var2, fz6Var2, i, b2) { // from class: uy6

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f36293i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ jz6 f36294j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ w73 f36295k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ fz6 f36296l;

                {
                    this.f36293i = b2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    byte b3 = this.f36293i;
                    dc9 dc9Var = dc9.f5870a;
                    fz6 fz6Var7 = this.f36296l;
                    w73 w73Var3 = this.f36295k;
                    jz6 jz6Var4 = this.f36294j;
                    k93 k93Var2 = (k93) obj3;
                    ((Integer) obj4).getClass();
                    switch (b3) {
                        case 0:
                            s85.m9654a(jz6Var4, w73Var3, fz6Var7, k93Var2, i15.m4828F(1));
                            break;
                        default:
                            s85.m9654a(jz6Var4, w73Var3, fz6Var7, k93Var2, i15.m4828F(1));
                            break;
                    }
                    return dc9Var;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9655b(String str, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        w73 w73Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1242336772);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = AbstractC0100cn.m1818a();
                k93Var2.m6083l0(objM6051Q);
            }
            C0951zm c0951zm = (C0951zm) objM6051Q;
            ob5 ob5VarM2477S = ds7.m2477S(mr9.m7292C(ob5Var), "profile_presence_tooltip");
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2477S);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            long j = bc1.f2448b;
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(14);
            long jM8959o2 = qu4.m8959o(20);
            mt7 mt7VarM8136b = ot7.m8136b(24.0f);
            lb5 lb5Var = lb5.f19503i;
            pw8.m8565b(str, ni0.m7530Q(C0863x8.m11969p(e72.m2814h(lb5Var, mt7VarM8136b), bc1.f2451e, e65.f7205r), 14.0f, 9.0f), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 1, 0, null, null, k93Var2, (i2 & 14) | 24960, 24624, 243560);
            k93Var2 = k93Var2;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 7.0f);
            boolean zM6074h = k93Var2.m6074h(c0951zm);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q2 == c0769up) {
                w73Var2 = w73Var;
                objM6051Q2 = new eg6(w73Var2, c0951zm, (byte) 23);
                k93Var2.m6083l0(objM6051Q2);
            } else {
                w73Var2 = w73Var;
            }
            z14.m12803a(ob5VarM7964h, (y73) objM6051Q2, k93Var2, 6);
            k93Var2.m6090p(true);
        } else {
            w73Var2 = w73Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0165ed(str, w73Var2, ob5Var, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX INFO: renamed from: c */
    public static final void m9656c(String str, boolean z, v27 v27Var, boolean z2, ob5 ob5Var, boolean z3, Boolean bool, k93 k93Var, int i) {
        ob5 ob5Var2;
        ue9 ue9Var;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String strM2880a;
        boolean z4;
        f17 f17Var;
        String str2;
        C0769up c0769up;
        f17 f17Var2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        k93 k93Var2 = k93Var;
        str.getClass();
        k93Var2.m6067d0(634872934);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6072g(z) ? 32 : 16) | (k93Var2.m6070f(v27Var) ? 256 : 128) | (k93Var2.m6072g(z2) ? 2048 : 1024) | 24576;
        if ((i & 196608) == 0) {
            i2 |= k93Var2.m6072g(z3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= k93Var2.m6070f(bool) ? 1048576 : 524288;
        }
        if (k93Var2.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            k93Var2.m6061a0(227545711, str);
            if (v27Var != null) {
                ue9Var = v27Var.f36460a;
                if (!z14.m12812k(ue9Var.f35569a, str)) {
                    ue9Var = null;
                }
            } else {
                ue9Var = null;
            }
            if (ue9Var != null && !ue9Var.f35571c) {
                boolValueOf2 = null;
            } else if (z) {
                boolValueOf = Boolean.TRUE;
                if (z14.m12812k(bool, boolValueOf)) {
                    boolValueOf2 = boolValueOf;
                } else {
                    if (z14.m12812k(bool, Boolean.FALSE)) {
                        if (ue9Var != null) {
                            boolean z9 = ue9Var.f35570b;
                            boolValueOf2 = Boolean.valueOf(z9);
                            if (!z9) {
                            }
                        }
                    } else if (ue9Var != null) {
                        boolValueOf = Boolean.valueOf(ue9Var.f35570b);
                        boolValueOf2 = boolValueOf;
                    }
                    boolValueOf2 = null;
                }
            } else if (ue9Var != null) {
                boolValueOf = Boolean.valueOf(ue9Var.f35570b);
                boolValueOf2 = boolValueOf;
            } else {
                boolValueOf2 = null;
            }
            boolean z10 = boolValueOf2 != null;
            boolean z11 = z2 && z3;
            if (z14.m12812k(boolValueOf2, Boolean.TRUE)) {
                k93Var2.m6065c0(227555787);
                strM2880a = ec4.m2880a((dl8) kk8.f18210s.getValue(), new Object[0], k93Var2);
            } else {
                k93Var2.m6065c0(227557164);
                strM2880a = ec4.m2880a((dl8) kk8.f18202o.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            String str3 = strM2880a;
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                objM6051Q = ni0.m7578z(k93Var2);
                k93Var2.m6083l0(objM6051Q);
            }
            zo1 zo1Var = (zo1) objM6051Q;
            boolean zM6070f = k93Var2.m6070f(zo1Var);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up2) {
                objM6051Q2 = new f17(zo1Var);
                k93Var2.m6083l0(objM6051Q2);
            }
            f17 f17Var3 = (f17) objM6051Q2;
            boolean zM6074h = k93Var2.m6074h(f17Var3);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up2) {
                objM6051Q3 = new j17(f17Var3, (byte) 5);
                k93Var2.m6083l0(objM6051Q3);
            }
            ni0.m7542b(f17Var3, (y73) objM6051Q3, k93Var2);
            Object[] objArr = {Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z10), Boolean.valueOf(z)};
            boolean zM6074h2 = ((i2 & 7168) == 2048) | k93Var2.m6074h(f17Var3) | ((458752 & i2) == 131072) | k93Var2.m6072g(z10) | ((i2 & 112) == 32);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (zM6074h2 || objM6051Q4 == c0769up2) {
                z4 = z10;
                f17Var = f17Var3;
                objM6051Q4 = new u87(z2, f17Var, z3, z4, z, null);
                k93Var2.m6083l0(objM6051Q4);
            } else {
                z4 = z10;
                f17Var = f17Var3;
            }
            ni0.m7562n(objArr, (m83) objM6051Q4, k93Var2);
            e42 e42Var = (e42) k93Var2.m6078j(oj1.f25525h);
            Object objM6051Q5 = k93Var2.m6051Q();
            if (objM6051Q5 == c0769up2) {
                objM6051Q5 = new hy5(0);
                k93Var2.m6083l0(objM6051Q5);
            }
            hy5 hy5Var = (hy5) objM6051Q5;
            boolean zM6070f2 = k93Var2.m6070f(e42Var);
            Object objM6051Q6 = k93Var2.m6051Q();
            if (zM6070f2 || objM6051Q6 == c0769up2) {
                g17 g17Var = new g17(e42Var.mo849H0(8.0f), e42Var.mo849H0(2.0f), e42Var.mo849H0(28.0f), new qk4(hy5Var, (byte) 4));
                k93Var2.m6083l0(g17Var);
                objM6051Q6 = g17Var;
            }
            g17 g17Var2 = (g17) objM6051Q6;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 44.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            f17 f17Var4 = f17Var;
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7970n);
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
            if (z4) {
                k93Var2.m6065c0(-405709954);
                f17Var2 = f17Var4;
                boolean zM6072g = k93Var2.m6072g(z11) | k93Var2.m6074h(f17Var2);
                Object objM6051Q7 = k93Var2.m6051Q();
                if (zM6072g || objM6051Q7 == c0769up2) {
                    objM6051Q7 = new aw0(z11, f17Var2, (byte) 7);
                    k93Var2.m6083l0(objM6051Q7);
                }
                w73 w73Var = (w73) objM6051Q7;
                ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 44.0f);
                boolean zM6070f3 = k93Var2.m6070f(str3);
                Object objM6051Q8 = k93Var2.m6051Q();
                if (zM6070f3 || objM6051Q8 == c0769up2) {
                    z6 = false;
                    objM6051Q8 = new s87(str3, (byte) 0);
                    k93Var2.m6083l0(objM6051Q8);
                } else {
                    z6 = false;
                }
                str2 = str3;
                c0769up = c0769up2;
                z5 = true;
                z14.m12806d(w73Var, e38.m2744b(ob5VarM7970n2, z6, (y73) objM6051Q8), false, null, null, e72.m2831y(2069679250, new pt3(boolValueOf2, (byte) 17), k93Var2), k93Var2, 1572864, 60);
                k93Var2 = k93Var2;
                k93Var2.m6090p(z6);
            } else {
                str2 = str3;
                c0769up = c0769up2;
                f17Var2 = f17Var4;
                z5 = true;
                z6 = false;
                k93Var2.m6065c0(-405084343);
                k93Var2.m6090p(false);
            }
            jf5 jf5Var = (jf5) f17Var2.f8718b.getValue();
            if (z11 && z4 && (((Boolean) jf5Var.f16159j.getValue()).booleanValue() || ((Boolean) jf5Var.f16160k.getValue()).booleanValue() || !jf5Var.m5686G1())) {
                k93Var2.m6065c0(-404865142);
                boolean zM6074h3 = k93Var2.m6074h(f17Var2);
                Object objM6051Q9 = k93Var2.m6051Q();
                if (zM6074h3 || objM6051Q9 == c0769up) {
                    objM6051Q9 = new v57(0, f17Var2, f17.class, "dismiss", "dismiss()V", 0, (byte) 11);
                    k93Var2.m6083l0(objM6051Q9);
                }
                ru6 ru6Var = new ru6(26, z6, z5);
                bh1 bh1VarM2831y = e72.m2831y(-978931127, new rw6(jf5Var, str2, hy5Var, (byte) 4), k93Var2);
                z7 = z5;
                z8 = z6;
                AbstractC0841wn.m11589a(g17Var2, (w73) ((x83) objM6051Q9), ru6Var, bh1VarM2831y, k93Var2, 3456, 0);
                k93Var2.m6090p(z8);
            } else {
                z7 = z5;
                z8 = z6;
                k93Var2.m6065c0(-402990231);
                k93Var2.m6090p(z8);
            }
            k93Var2.m6090p(z7);
            k93Var2.m6090p(z8);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new bk6(str, z, v27Var, z2, ob5Var2, z3, bool, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final uj7 m9657d(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new uj7(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    /* JADX INFO: renamed from: e */
    public static void m9658e(StringBuilder sb, Object obj, y73 y73Var) {
        if (y73Var != null) {
            sb.append((CharSequence) y73Var.mo37c(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (r10 <= r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r9 >= r6) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (r8 <= r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r21 == 3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 4) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 3) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        r1 = r11 - r19.f35801c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        if (r21 != 4) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        r1 = r19.f35799a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r21 != 5) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        r1 = r9 - r19.f35802d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        r1 = r19.f35800b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r1 >= 0.0f) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006e, code lost:
    
        if (r21 != 3) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0070, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0072, code lost:
    
        if (r21 != 4) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0074, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        if (r21 != 5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007c, code lost:
    
        if (r21 != 6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        if (r11 >= 1.0f) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0086, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        if (r1 >= r11) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008d, code lost:
    
        p000.fr2.m3619r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0090, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0091, code lost:
    
        p000.fr2.m3619r("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0094, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (r11 >= r2) goto L22;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m9659f(p000.uj7 r18, p000.uj7 r19, p000.uj7 r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = m9660g(r3, r2, r0)
            float r5 = r2.f35800b
            float r6 = r2.f35802d
            float r7 = r2.f35799a
            float r2 = r2.f35801c
            float r8 = r0.f35802d
            float r9 = r0.f35800b
            float r10 = r0.f35801c
            float r11 = r0.f35799a
            r12 = 0
            if (r4 != 0) goto L99
            boolean r0 = m9660g(r3, r1, r0)
            if (r0 == 0) goto L99
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L34
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L95
            goto L48
        L34:
            if (r3 != r15) goto L3b
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L95
            goto L48
        L3b:
            if (r3 != r14) goto L42
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L95
            goto L48
        L42:
            if (r3 != r13) goto L96
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L95
        L48:
            if (r3 == r0) goto L4c
            if (r3 != r15) goto L4d
        L4c:
            return r18
        L4d:
            if (r3 != r0) goto L54
            float r1 = r1.f35801c
            float r1 = r11 - r1
            goto L66
        L54:
            if (r3 != r15) goto L5a
            float r1 = r1.f35799a
            float r1 = r1 - r10
            goto L66
        L5a:
            if (r3 != r14) goto L61
            float r1 = r1.f35802d
            float r1 = r9 - r1
            goto L66
        L61:
            if (r3 != r13) goto L91
            float r1 = r1.f35800b
            float r1 = r1 - r8
        L66:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L6e
            r1 = r16
        L6e:
            if (r3 != r0) goto L72
            float r11 = r11 - r7
            goto L80
        L72:
            if (r3 != r15) goto L77
            float r11 = r2 - r10
            goto L80
        L77:
            if (r3 != r14) goto L7c
            float r11 = r9 - r5
            goto L80
        L7c:
            if (r3 != r13) goto L8d
            float r11 = r6 - r8
        L80:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L87
            r11 = r0
        L87:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8c
            return r18
        L8c:
            return r12
        L8d:
            p000.fr2.m3619r(r4)
            return r12
        L91:
            p000.fr2.m3619r(r4)
            return r12
        L95:
            return r18
        L96:
            p000.fr2.m3619r(r4)
        L99:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.s85.m9659f(uj7, uj7, uj7, int):boolean");
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m9660g(int i, uj7 uj7Var, uj7 uj7Var2) {
        if (i == 3 || i == 4) {
            return uj7Var.f35802d > uj7Var2.f35800b && uj7Var.f35800b < uj7Var2.f35802d;
        }
        if (i == 5 || i == 6) {
            return uj7Var.f35801c > uj7Var2.f35799a && uj7Var.f35799a < uj7Var2.f35801c;
        }
        fr2.m3619r("This function should only be used for 2-D focus search");
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final void m9661h(zz2 zz2Var, kf5 kf5Var) {
        if (!zz2Var.f23501i.f23514v) {
            sy3.m9965b("visitChildren called on an unattached node");
        }
        kf5 kf5Var2 = new kf5(0, new nb5[16]);
        nb5 nb5Var = zz2Var.f23501i;
        nb5 nb5Var2 = nb5Var.f23506n;
        if (nb5Var2 == null) {
            C0823w5.m11371f(kf5Var2, nb5Var);
        } else {
            kf5Var2.m6248b(nb5Var2);
        }
        while (true) {
            int i = kf5Var2.f17778k;
            if (i == 0) {
                return;
            }
            nb5 nb5VarM11348K = (nb5) kf5Var2.m6257k(i - 1);
            if ((nb5VarM11348K.f23504l & 1024) == 0) {
                C0823w5.m11371f(kf5Var2, nb5VarM11348K);
            } else {
                while (nb5VarM11348K != null) {
                    if ((nb5VarM11348K.f23503k & 1024) != 0) {
                        kf5 kf5Var3 = null;
                        while (nb5VarM11348K != null) {
                            if (nb5VarM11348K instanceof zz2) {
                                zz2 zz2Var2 = (zz2) nb5VarM11348K;
                                if (zz2Var2.f23514v && !C0823w5.m11355R(zz2Var2).f33839Y) {
                                    if (zz2Var2.m13181p1().f26510a) {
                                        kf5Var.m6248b(zz2Var2);
                                    } else {
                                        m9661h(zz2Var2, kf5Var);
                                    }
                                }
                            } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                int i2 = 0;
                                for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                    if ((nb5Var3.f23503k & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nb5VarM11348K = nb5Var3;
                                        } else {
                                            if (kf5Var3 == null) {
                                                kf5Var3 = new kf5(0, new nb5[16]);
                                            }
                                            if (nb5VarM11348K != null) {
                                                kf5Var3.m6248b(nb5VarM11348K);
                                                nb5VarM11348K = null;
                                            }
                                            kf5Var3.m6248b(nb5Var3);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            nb5VarM11348K = C0823w5.m11348K(kf5Var3);
                        }
                        break;
                    }
                    nb5VarM11348K = nb5VarM11348K.f23506n;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static m83 m9662i(u41 u41Var, long j, final dd3 dd3Var, float f, final long j2, long j3, List list, float f2, w73 w73Var, int i) {
        List list2 = (i & 32) != 0 ? wn2.f38991i : list;
        float f3 = (i & 64) != 0 ? 0.65f : f2;
        w73 ls7Var = (i & 128) != 0 ? new ls7((byte) 7) : w73Var;
        dd3Var.getClass();
        final float fM7751j = nv4.m7751j(2.0f * f, 1.0f, u41Var.mo184b() * 16.0f);
        int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (j >> 32)) / fM7751j);
        if (iCeil < 1) {
            iCeil = 1;
        }
        int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (j & 4294967295L)) / fM7751j);
        if (iCeil2 < 1) {
            iCeil2 = 1;
        }
        final long j4 = (((long) iCeil) << 32) | (((long) iCeil2) & 4294967295L);
        final dd3 dd3VarM10603a = u41Var.m10603a();
        fd3 fd3Var = dd3VarM10603a.f5889a;
        if (fd3Var.mo3438l() != 1) {
            fd3Var.mo3418H(1);
        }
        return v15.m10905p(j, j3, list2, f3, ls7Var, new m83() { // from class: cz7
            @Override // p000.m83
            /* JADX INFO: renamed from: o */
            public final Object mo5o(Object obj, Object obj2) {
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                ((uj7) obj2).getClass();
                final long j5 = j2;
                final float f4 = fM7751j;
                final dd3 dd3Var2 = dd3Var;
                y73 y73Var = new y73() { // from class: dz7
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj3) {
                        dd3 dd3Var3 = dd3Var2;
                        md2 md2Var2 = (md2) obj3;
                        md2Var2.getClass();
                        long j6 = j5;
                        if (bc1.m1006d(j6) > 0.0f) {
                            md2.m7146Y(md2Var2, j6, 0L, 0L, 0.0f, null, null, 126);
                        }
                        float f5 = 1.0f / f4;
                        oa1 oa1VarMo194y0 = md2Var2.mo194y0();
                        long jM7889E = oa1VarMo194y0.m7889E();
                        oa1VarMo194y0.m7923v().mo9341i();
                        try {
                            ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, f5, f5);
                            b04.m781s(md2Var2, dd3Var3);
                            return dc9.f5870a;
                        } finally {
                            ov6.m8194v(oa1VarMo194y0, jM7889E);
                        }
                    }
                };
                long j6 = j4;
                dd3 dd3Var3 = dd3VarM10603a;
                md2Var.mo7156x(j6, y73Var, dd3Var3);
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, f4, f4);
                    b04.m781s(md2Var, dd3Var3);
                    return dc9.f5870a;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static final List m9663j(dx8 dx8Var, kf5 kf5Var) {
        if (kf5Var != null && kf5Var.f17778k != 0) {
            return xb1.m12040T0(kf5Var.m6252f());
        }
        if (dx8Var != null) {
            long j = dx8Var.f6870a;
            if (!dx8.m2611d(j)) {
                return zl5.m13004D(new C0662rt(dx8.m2614g(j), dx8.m2613f(j), new ff8(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, ms8.f22728c, null, 61439)));
            }
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: k */
    public static final zz2 m9664k(kf5 kf5Var, uj7 uj7Var, int i) {
        uj7 uj7VarM10738l;
        zz2 zz2Var = null;
        if (i == 3) {
            uj7VarM10738l = uj7Var.m10738l((uj7Var.f35801c - uj7Var.f35799a) + 1.0f, 0.0f);
        } else if (i == 4) {
            uj7VarM10738l = uj7Var.m10738l(-((uj7Var.f35801c - uj7Var.f35799a) + 1.0f), 0.0f);
        } else if (i == 5) {
            uj7VarM10738l = uj7Var.m10738l(0.0f, (uj7Var.f35802d - uj7Var.f35800b) + 1.0f);
        } else {
            if (i != 6) {
                fr2.m3619r("This function should only be used for 2-D focus search");
                return null;
            }
            uj7VarM10738l = uj7Var.m10738l(0.0f, -((uj7Var.f35802d - uj7Var.f35800b) + 1.0f));
        }
        Object[] objArr = kf5Var.f17776i;
        int i2 = kf5Var.f17778k;
        for (int i3 = 0; i3 < i2; i3++) {
            zz2 zz2Var2 = (zz2) objArr[i3];
            if (l14.m6476x(zz2Var2)) {
                uj7 uj7VarM6471s = l14.m6471s(zz2Var2);
                if (m9675v(uj7VarM6471s, uj7VarM10738l, uj7Var, i)) {
                    zz2Var = zz2Var2;
                    uj7VarM10738l = uj7VarM6471s;
                }
            }
        }
        return zz2Var;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m9665l(zz2 zz2Var, int i, y73 y73Var) {
        uj7 uj7Var;
        kf5 kf5Var = new kf5(0, new zz2[16]);
        m9661h(zz2Var, kf5Var);
        int i2 = kf5Var.f17778k;
        if (i2 <= 1) {
            zz2 zz2Var2 = (zz2) (i2 == 0 ? null : kf5Var.f17776i[0]);
            if (zz2Var2 != null) {
                return ((Boolean) y73Var.mo37c(zz2Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                uj7 uj7VarM6471s = l14.m6471s(zz2Var);
                float f = uj7VarM6471s.f35799a;
                float f2 = uj7VarM6471s.f35800b;
                uj7Var = new uj7(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    fr2.m3619r("This function should only be used for 2-D focus search");
                    return false;
                }
                uj7 uj7VarM6471s2 = l14.m6471s(zz2Var);
                float f3 = uj7VarM6471s2.f35801c;
                float f4 = uj7VarM6471s2.f35802d;
                uj7Var = new uj7(f3, f4, f3, f4);
            }
            zz2 zz2VarM9664k = m9664k(kf5Var, uj7Var, i);
            if (zz2VarM9664k != null) {
                return ((Boolean) y73Var.mo37c(zz2VarM9664k)).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m9666m(int i, C0643ra c0643ra, zz2 zz2Var, uj7 uj7Var) {
        if (m9650E(i, c0643ra, zz2Var, uj7Var)) {
            return true;
        }
        Boolean bool = (Boolean) dz0.m2650e0(zz2Var, i, new jt5(((mz2) C0823w5.m11356S(zz2Var).getFocusOwner()).m7376g(), zz2Var, uj7Var, i, c0643ra, (byte) 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static t85 m9667n(String str) {
        str.getClass();
        b15 b15VarM12220b = t85.f33531b.m12220b(0, str);
        if (b15VarM12220b == null) {
            fr2.m3618q(tc5.m10166i('\"', "No subtype found for: \"", str));
            return null;
        }
        String str2 = (String) ((z05) b15VarM12220b.m822a()).get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = ((String) ((z05) b15VarM12220b.m822a()).get(2)).toLowerCase(locale);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        int i = b15VarM12220b.m823b().f28186j;
        while (true) {
            int i2 = i + 1;
            if (i2 >= str.length()) {
                return new t85(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
            }
            b15 b15VarM12220b2 = t85.f33532c.m12220b(i2, str);
            if (b15VarM12220b2 == null) {
                b85.m940i("Parameter is not formatted correctly: \"", str.substring(i2), "\" for: \"", str, 34);
                return null;
            }
            a15 a15Var = b15VarM12220b2.f1952c;
            y05 y05VarM35c = a15Var.m35c(1);
            String str3 = y05VarM35c != null ? y05VarM35c.f41106a : null;
            if (str3 == null) {
                i = b15VarM12220b2.m823b().f28186j;
            } else {
                y05 y05VarM35c2 = a15Var.m35c(2);
                String strSubstring = y05VarM35c2 != null ? y05VarM35c2.f41106a : null;
                if (strSubstring == null) {
                    y05 y05VarM35c3 = a15Var.m35c(3);
                    y05VarM35c3.getClass();
                    strSubstring = y05VarM35c3.f41106a;
                } else if (nl8.m7630C0(strSubstring, '\'') && nl8.m7646h0(strSubstring, '\'') && strSubstring.length() > 2) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                arrayList.add(str3);
                arrayList.add(strSubstring);
                i = b15VarM12220b2.m823b().f28186j;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m9668o(uu1 uu1Var, int i) {
        uu1Var.getClass();
        if (i <= 16777215) {
            return String.valueOf(i);
        }
        try {
            Context context = uu1Var.f36134a;
            context.getClass();
            String resourceName = context.getResources().getResourceName(i);
            resourceName.getClass();
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }

    /* JADX INFO: renamed from: p */
    public static a48 m9669p(qi5 qi5Var) {
        qi5Var.getClass();
        return d48.m2224E0(new yx4((byte) 22), qi5Var);
    }

    /* JADX INFO: renamed from: q */
    public static final pr3 m9670q() {
        pr3 pr3Var = f31790a;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(12.0f, 6.0f);
        vk1VarM7216d.m11066y(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        vk1VarM7216d.m11056J(-0.9f, 2.0f, -2.0f, 2.0f);
        vk1VarM7216d.m11056J(-2.0f, -0.9f, -2.0f, -2.0f);
        vk1VarM7216d.m11056J(0.9f, -2.0f, 2.0f, -2.0f);
        vk1VarM7216d.m11053G(0.0f, 10.0f);
        vk1VarM7216d.m11066y(2.7f, 0.0f, 5.8f, 1.29f, 6.0f, 2.0f);
        vk1VarM7216d.m11049C(6.0f, 18.0f);
        vk1VarM7216d.m11066y(0.23f, -0.72f, 3.31f, -2.0f, 6.0f, -2.0f);
        vk1VarM7216d.m11053G(0.0f, -12.0f);
        vk1VarM7216d.m11065x(9.79f, 4.0f, 8.0f, 5.79f, 8.0f, 8.0f);
        vk1VarM7216d.m11056J(1.79f, 4.0f, 4.0f, 4.0f);
        vk1VarM7216d.m11056J(4.0f, -1.79f, 4.0f, -4.0f);
        vk1VarM7216d.m11056J(-1.79f, -4.0f, -4.0f, -4.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 14.0f);
        vk1VarM7216d.m11066y(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        vk1VarM7216d.m11061O(2.0f);
        vk1VarM7216d.m11048B(16.0f);
        vk1VarM7216d.m11061O(-2.0f);
        vk1VarM7216d.m11066y(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f31790a = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: r */
    public static final pr3 m9671r() {
        pr3 pr3Var = f31792c;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("AutoMirrored.Filled.Sort", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(3.0f, 18.0f);
        vk1Var.m11048B(6.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11049C(3.0f, 16.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(3.0f, 6.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(18.0f);
        vk1Var.m11049C(21.0f, 6.0f);
        vk1Var.m11049C(3.0f, 6.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(3.0f, 13.0f);
        vk1Var.m11048B(12.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11049C(3.0f, 11.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f31792c = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: s */
    public static final zv8 m9672s(us8 us8Var) {
        mx8 mx8Var = us8Var.f36092l;
        if (mx8Var != null) {
            return new zv8(new mx8(mx8Var, false), us8Var.f36091k.length());
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m9673t(qi5 qi5Var, p91 p91Var) {
        qi5Var.getClass();
        return ka5.m6143q(vz4.m11164A(p91Var)) == qi5Var.f28868j.f29492a;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m9674u(sa6 sa6Var, sa6 sa6Var2) {
        sa6Var.getClass();
        sa6Var2.getClass();
        if (sa6Var.f32007a != sa6Var2.f32007a || sa6Var.f32008b != sa6Var2.f32008b) {
            return false;
        }
        j39 j39VarM9709c = sa6Var.m9709c();
        String str = j39VarM9709c != null ? j39VarM9709c.f15651a : null;
        j39 j39VarM9709c2 = sa6Var2.m9709c();
        if (!z14.m12812k(str, j39VarM9709c2 != null ? j39VarM9709c2.f15651a : null)) {
            return false;
        }
        j39 j39VarM9709c3 = sa6Var.m9709c();
        String str2 = j39VarM9709c3 != null ? j39VarM9709c3.f15652b : null;
        j39 j39VarM9709c4 = sa6Var2.m9709c();
        return z14.m12812k(str2, j39VarM9709c4 != null ? j39VarM9709c4.f15652b : null);
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m9675v(uj7 uj7Var, uj7 uj7Var2, uj7 uj7Var3, int i) {
        if (!m9676w(i, uj7Var, uj7Var3)) {
            return false;
        }
        if (!m9676w(i, uj7Var2, uj7Var3) || m9659f(uj7Var3, uj7Var, uj7Var2, i)) {
            return true;
        }
        return !m9659f(uj7Var3, uj7Var2, uj7Var, i) && m9677x(i, uj7Var3, uj7Var) < m9677x(i, uj7Var3, uj7Var2);
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m9676w(int i, uj7 uj7Var, uj7 uj7Var2) {
        if (i == 3) {
            float f = uj7Var2.f35801c;
            float f2 = uj7Var2.f35799a;
            float f3 = uj7Var.f35801c;
            return (f > f3 || f2 >= f3) && f2 > uj7Var.f35799a;
        }
        if (i == 4) {
            float f4 = uj7Var2.f35799a;
            float f5 = uj7Var2.f35801c;
            float f6 = uj7Var.f35799a;
            return (f4 < f6 || f5 <= f6) && f5 < uj7Var.f35801c;
        }
        if (i == 5) {
            float f7 = uj7Var2.f35802d;
            float f8 = uj7Var2.f35800b;
            float f9 = uj7Var.f35802d;
            return (f7 > f9 || f8 >= f9) && f8 > uj7Var.f35800b;
        }
        if (i != 6) {
            fr2.m3619r("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = uj7Var2.f35800b;
        float f11 = uj7Var2.f35802d;
        float f12 = uj7Var.f35800b;
        return (f10 < f12 || f11 <= f12) && f11 < uj7Var.f35802d;
    }

    /* JADX INFO: renamed from: x */
    public static final long m9677x(int i, uj7 uj7Var, uj7 uj7Var2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (i == 3) {
            f = uj7Var.f35799a;
            f2 = uj7Var2.f35801c;
        } else if (i == 4) {
            f = uj7Var2.f35799a;
            f2 = uj7Var.f35801c;
        } else if (i == 5) {
            f = uj7Var.f35800b;
            f2 = uj7Var2.f35802d;
        } else {
            if (i != 6) {
                fr2.m3619r("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = uj7Var2.f35800b;
            f2 = uj7Var.f35802d;
        }
        float f6 = f - f2;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        long j = (long) f6;
        if (i == 3 || i == 4) {
            float f7 = uj7Var.f35800b;
            f3 = ((uj7Var.f35802d - f7) / 2.0f) + f7;
            f4 = uj7Var2.f35800b;
            f5 = uj7Var2.f35802d;
        } else {
            if (i != 5 && i != 6) {
                fr2.m3619r("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = uj7Var.f35799a;
            f3 = ((uj7Var.f35801c - f8) / 2.0f) + f8;
            f4 = uj7Var2.f35799a;
            f5 = uj7Var2.f35801c;
        }
        long j2 = (long) (f3 - (((f5 - f4) / 2.0f) + f4));
        return (j2 * j2) + (13 * j * j);
    }

    /* JADX INFO: renamed from: y */
    public static final g78 m9678y(g78 g78Var, g78 g78Var2, float f) {
        return new g78(jo7.m5779B(g78Var.f10682a, g78Var2.f10682a, f), k15.m5958o(g78Var.f10683b, g78Var2.f10683b, f), i15.m4843m(g78Var.f10684c, g78Var2.f10684c, f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static final void m9679z(f28 f28Var, long j, y73 y73Var) {
        is5 is5Var = new is5(j);
        hs5 hs5Var = hs5.f13277p;
        o99.m7877w(3, hs5Var);
        d28 d28Var = new d28(f28Var, is5Var, hs5Var, ih1.f14574k, dz0.f6928n, (zo8) y73Var, null);
        int i = f28.f8758o;
        f28Var.m3293i(d28Var, false);
    }
}
