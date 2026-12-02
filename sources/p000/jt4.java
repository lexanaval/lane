package p000;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.window.BackEvent;
import com.skiy.lane.R;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jt4 {

    /* JADX INFO: renamed from: a */
    public static pr3 f16761a;

    /* JADX INFO: renamed from: b */
    public static pr3 f16762b;

    /* JADX INFO: renamed from: c */
    public static pr3 f16763c;

    /* JADX INFO: renamed from: A */
    public static void m5845A(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iM5849E = m5849E(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m5850F(parcel, iM5849E);
    }

    /* JADX INFO: renamed from: B */
    public static void m5846B(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int iM5849E = m5849E(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m5850F(parcel, iM5849E);
    }

    /* JADX INFO: renamed from: C */
    public static void m5847C(int i, int i2) {
        String strM10374I;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM10374I = tt4.m10374I("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    fr2.m3618q(ov6.m8185m(i2, "negative size: "));
                    return;
                }
                strM10374I = tt4.m10374I("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM10374I);
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m5848D(Parcel parcel, int i, int i2) {
        parcel.writeInt((i2 << 16) | i);
    }

    /* JADX INFO: renamed from: E */
    public static int m5849E(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: F */
    public static void m5850F(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: G */
    public static void m5851G(int i, int i2, int i3) {
        String strM5852H;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM5852H = m5852H(i, "start index", i3);
            } else {
                strM5852H = (i2 < 0 || i2 > i3) ? m5852H(i2, "end index", i3) : tt4.m10374I("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM5852H);
        }
    }

    /* JADX INFO: renamed from: H */
    public static String m5852H(int i, String str, int i2) {
        if (i < 0) {
            return tt4.m10374I("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return tt4.m10374I("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        fr2.m3618q(ov6.m8185m(i2, "negative size: "));
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static final kj5 m5853a(BackEvent backEvent) {
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new kj5(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0095  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x010c  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x031d  */
    /* JADX WARN: Code duplicated, block: B:79:0x033f  */
    /* JADX WARN: Code duplicated, block: B:81:0x034f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0352 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0354  */
    /* JADX WARN: Code duplicated, block: B:84:0x0357  */
    /* JADX WARN: Code duplicated, block: B:87:0x03be  */
    /* JADX WARN: Code duplicated, block: B:90:0x03da  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m5854b(final String str, final y73 y73Var, final ob5 ob5Var, final boolean z, lx8 lx8Var, final bh1 bh1Var, bh1 bh1Var2, final bh1 bh1Var3, px7 px7Var, u74 u74Var, s74 s74Var, boolean z2, int i, int i2, k78 k78Var, ws8 ws8Var, k93 k93Var, final int i3, final int i4, final int i5) {
        bh1 bh1Var4;
        int i6;
        int i7;
        int i8;
        boolean z3;
        boolean z4;
        k93 k93Var2;
        final lx8 lx8Var2;
        final px7 px7Var2;
        final s74 s74Var2;
        final int i9;
        final int i10;
        final k78 k78Var2;
        final ws8 ws8Var2;
        final bh1 bh1Var5;
        final boolean z5;
        final u74 u74Var2;
        hj7 hj7VarM6095u;
        int i11;
        nc1 nc1Var;
        ws8 ws8Var3;
        fx8 fx8Var;
        fx8 fx8Var2;
        fx8 fx8Var3;
        bh1 bh1Var6;
        lx8 lx8Var3;
        u74 u74Var3;
        s74 s74Var3;
        int i12;
        k78 k78Var3;
        ws8 ws8Var4;
        int i13;
        px7 px7Var3;
        Object objM6051Q;
        ee5 ee5Var;
        boolean z6;
        long jM7014c;
        boolean zBooleanValue;
        k93Var.m6067d0(1901501544);
        int i14 = i3 | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6072g(z) ? 2048 : 1024);
        int i15 = 90112 | i14;
        int i16 = i5 & 128;
        if (i16 == 0) {
            if ((i3 & 12582912) == 0) {
                bh1Var4 = bh1Var2;
                i15 |= k93Var.m6074h(bh1Var4) ? 8388608 : 4194304;
            }
            i6 = i15 | 905969664;
            i7 = i4 | 1797174;
            i8 = 131072 & i5;
            if (i8 != 0) {
                if ((i4 & 12582912) == 0) {
                    z3 = z2;
                    i7 |= k93Var.m6072g(z3) ? 8388608 : 4194304;
                }
                int i17 = i7 | 838860800;
                if ((i6 & 306783379) == 306783378 || (i17 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (k93Var.m6053T(i6 & 1, z4)) {
                    k93Var.m6058Y();
                    if ((i3 & 1) != 0 || k93Var.m6036B()) {
                        lx8 lx8Var4 = (lx8) k93Var.m6078j(pw8.f28031a);
                        if (i16 != 0) {
                            bh1Var4 = null;
                        }
                        px7 px7Var4 = ko3.f18353M;
                        u74 u74Var4 = u74.f35241e;
                        s74 s74Var4 = s74.f31729d;
                        if (i8 != 0) {
                            z3 = false;
                        }
                        if (z3) {
                            i11 = 1;
                        } else {
                            i11 = Integer.MAX_VALUE;
                        }
                        k78 k78VarM8320a = p78.m8320a(ld0.f19579n, k93Var);
                        nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                        ws8Var3 = nc1Var.f23594e0;
                        if (ws8Var3 == null) {
                            k93Var.m6065c0(390452338);
                            k93Var.m6090p(false);
                            ws8Var3 = null;
                        } else {
                            fx8Var = ws8Var3.f39231k;
                            k93Var.m6065c0(390452339);
                            fx8Var2 = (fx8) k93Var.m6078j(gx8.f11915a);
                            if (!z14.m12812k(fx8Var, fx8Var2)) {
                                long j = ws8Var3.f39221a;
                                long j2 = ws8Var3.f39222b;
                                long j3 = ws8Var3.f39223c;
                                long j4 = ws8Var3.f39224d;
                                long j5 = ws8Var3.f39225e;
                                long j6 = ws8Var3.f39226f;
                                long j7 = ws8Var3.f39227g;
                                long j8 = ws8Var3.f39228h;
                                long j9 = ws8Var3.f39229i;
                                long j10 = ws8Var3.f39230j;
                                long j11 = ws8Var3.f39232l;
                                long j12 = ws8Var3.f39233m;
                                long j13 = ws8Var3.f39234n;
                                long j14 = ws8Var3.f39235o;
                                long j15 = ws8Var3.f39236p;
                                long j16 = ws8Var3.f39237q;
                                long j17 = ws8Var3.f39238r;
                                long j18 = ws8Var3.f39239s;
                                long j19 = ws8Var3.f39240t;
                                long j20 = ws8Var3.f39241u;
                                long j21 = ws8Var3.f39242v;
                                long j22 = ws8Var3.f39243w;
                                long j23 = ws8Var3.f39244x;
                                long j24 = ws8Var3.f39245y;
                                long j25 = ws8Var3.f39246z;
                                long j26 = ws8Var3.f39204A;
                                long j27 = ws8Var3.f39205B;
                                long j28 = ws8Var3.f39206C;
                                long j29 = ws8Var3.f39207D;
                                long j30 = ws8Var3.f39208E;
                                long j31 = ws8Var3.f39209F;
                                long j32 = ws8Var3.f39210G;
                                long j33 = ws8Var3.f39211H;
                                long j34 = ws8Var3.f39212I;
                                long j35 = ws8Var3.f39213J;
                                long j36 = ws8Var3.f39214K;
                                long j37 = ws8Var3.f39215L;
                                long j38 = ws8Var3.f39216M;
                                long j39 = ws8Var3.f39217N;
                                long j40 = ws8Var3.f39218O;
                                long j41 = ws8Var3.f39219P;
                                long j42 = ws8Var3.f39220Q;
                                if (fx8Var2 == null) {
                                    fx8Var3 = fx8Var;
                                } else {
                                    fx8Var3 = fx8Var2;
                                }
                                ws8 ws8Var5 = new ws8(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, fx8Var3, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42);
                                nc1Var.f23594e0 = ws8Var5;
                                ws8Var3 = ws8Var5;
                            }
                            k93Var.m6090p(false);
                        }
                        if (ws8Var3 == null) {
                            k93Var.m6065c0(-1788321191);
                            long jM8381b = pc1.m8381b(nc1Var, ld0.f19548B);
                            long jM8381b2 = pc1.m8381b(nc1Var, ld0.f19554H);
                            oc1 oc1Var = ld0.f19580o;
                            long jM1005c = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var));
                            long jM8381b3 = pc1.m8381b(nc1Var, ld0.f19587v);
                            long j43 = bc1.f2454h;
                            long jM8381b4 = pc1.m8381b(nc1Var, ld0.f19578m);
                            long jM8381b5 = pc1.m8381b(nc1Var, ld0.f19586u);
                            fx8 fx8Var4 = (fx8) k93Var.m6078j(gx8.f11915a);
                            long jM8381b6 = pc1.m8381b(nc1Var, ld0.f19551E);
                            long jM8381b7 = pc1.m8381b(nc1Var, ld0.f19560N);
                            long jM1005c2 = bc1.m1005c(0.12f, pc1.m8381b(nc1Var, ld0.f19583r));
                            long jM8381b8 = pc1.m8381b(nc1Var, ld0.f19590y);
                            long jM8381b9 = pc1.m8381b(nc1Var, ld0.f19550D);
                            long jM8381b10 = pc1.m8381b(nc1Var, ld0.f19559M);
                            long jM1005c3 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19582q));
                            long jM8381b11 = pc1.m8381b(nc1Var, ld0.f19589x);
                            long jM8381b12 = pc1.m8381b(nc1Var, ld0.f19553G);
                            long jM8381b13 = pc1.m8381b(nc1Var, ld0.f19562P);
                            long jM1005c4 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19585t));
                            long jM8381b14 = pc1.m8381b(nc1Var, ld0.f19547A);
                            long jM8381b15 = pc1.m8381b(nc1Var, ld0.f19549C);
                            long jM8381b16 = pc1.m8381b(nc1Var, ld0.f19558L);
                            long jM1005c5 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19581p));
                            long jM8381b17 = pc1.m8381b(nc1Var, ld0.f19588w);
                            oc1 oc1Var2 = ld0.f19555I;
                            long jM8381b18 = pc1.m8381b(nc1Var, oc1Var2);
                            long jM8381b19 = pc1.m8381b(nc1Var, oc1Var2);
                            long jM1005c6 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var));
                            long jM8381b20 = pc1.m8381b(nc1Var, oc1Var2);
                            long jM8381b21 = pc1.m8381b(nc1Var, ld0.f19552F);
                            long jM8381b22 = pc1.m8381b(nc1Var, ld0.f19561O);
                            long jM1005c7 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19584s));
                            long jM8381b23 = pc1.m8381b(nc1Var, ld0.f19591z);
                            oc1 oc1Var3 = ld0.f19556J;
                            long jM8381b24 = pc1.m8381b(nc1Var, oc1Var3);
                            long jM8381b25 = pc1.m8381b(nc1Var, oc1Var3);
                            long jM1005c8 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var3));
                            long jM8381b26 = pc1.m8381b(nc1Var, oc1Var3);
                            oc1 oc1Var4 = ld0.f19557K;
                            ws8 ws8Var6 = new ws8(jM8381b, jM8381b2, jM1005c, jM8381b3, j43, j43, j43, j43, jM8381b4, jM8381b5, fx8Var4, jM8381b6, jM8381b7, jM1005c2, jM8381b8, jM8381b9, jM8381b10, jM1005c3, jM8381b11, jM8381b12, jM8381b13, jM1005c4, jM8381b14, jM8381b15, jM8381b16, jM1005c5, jM8381b17, jM8381b18, jM8381b19, jM1005c6, jM8381b20, jM8381b21, jM8381b22, jM1005c7, jM8381b23, jM8381b24, jM8381b25, jM1005c8, jM8381b26, pc1.m8381b(nc1Var, oc1Var4), pc1.m8381b(nc1Var, oc1Var4), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var4)), pc1.m8381b(nc1Var, oc1Var4));
                            nc1Var.f23594e0 = ws8Var6;
                            k93Var.m6090p(false);
                            ws8Var3 = ws8Var6;
                        } else {
                            k93Var.m6065c0(-1788515437);
                            k93Var.m6090p(false);
                        }
                        bh1Var6 = bh1Var4;
                        lx8Var3 = lx8Var4;
                        u74Var3 = u74Var4;
                        s74Var3 = s74Var4;
                        i12 = i11;
                        k78Var3 = k78VarM8320a;
                        ws8Var4 = ws8Var3;
                        i13 = 1;
                        px7Var3 = px7Var4;
                    } else {
                        k93Var.m6056W();
                        lx8Var3 = lx8Var;
                        px7Var3 = px7Var;
                        u74Var3 = u74Var;
                        s74Var3 = s74Var;
                        i12 = i;
                        i13 = i2;
                        k78Var3 = k78Var;
                        bh1Var6 = bh1Var4;
                        ws8Var4 = ws8Var;
                    }
                    k93Var.m6091q();
                    k93Var.m6065c0(1310000147);
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new ee5();
                        k93Var.m6083l0(objM6051Q);
                    }
                    ee5Var = (ee5) objM6051Q;
                    z6 = false;
                    k93Var.m6090p(false);
                    k93Var.m6065c0(1981926178);
                    jM7014c = lx8Var3.m7014c();
                    if (jM7014c == 16) {
                        zBooleanValue = ((Boolean) C0860x5.m11859m(ee5Var, k93Var, 0).getValue()).booleanValue();
                        if (!z) {
                            jM7014c = ws8Var4.f39223c;
                        } else if (zBooleanValue) {
                            jM7014c = ws8Var4.f39221a;
                        } else {
                            jM7014c = ws8Var4.f39222b;
                        }
                        z6 = false;
                    }
                    long j44 = jM7014c;
                    k93Var.m6090p(z6);
                    k78 k78Var4 = k78Var3;
                    k93Var2 = k93Var;
                    yb4.m12572b(gx8.f11915a.mo1659a(ws8Var4.f39231k), e72.m2831y(1874034984, new nv5(ob5Var, bh1Var, ws8Var4, str, y73Var, z, lx8Var3.m7016e(new lx8(j44, 0L, null, null, null, 0L, null, null, 0, 0, 0L, null, 16777214)), u74Var3, s74Var3, z3, i12, i13, px7Var3, ee5Var, bh1Var6, bh1Var3, k78Var4), k93Var2), k93Var2, 56);
                    int i18 = i12;
                    s74Var2 = s74Var3;
                    px7Var2 = px7Var3;
                    i9 = i18;
                    ws8Var2 = ws8Var4;
                    i10 = i13;
                    bh1Var5 = bh1Var6;
                    k78Var2 = k78Var4;
                    lx8Var2 = lx8Var3;
                    z5 = z3;
                    u74Var2 = u74Var3;
                } else {
                    k93Var2 = k93Var;
                    k93Var2.m6056W();
                    lx8Var2 = lx8Var;
                    px7Var2 = px7Var;
                    s74Var2 = s74Var;
                    i9 = i;
                    i10 = i2;
                    k78Var2 = k78Var;
                    ws8Var2 = ws8Var;
                    bh1Var5 = bh1Var4;
                    z5 = z3;
                    u74Var2 = u74Var;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: ov5
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i3 | 1);
                            int iM4828F2 = i15.m4828F(i4);
                            String str2 = str;
                            y73 y73Var2 = y73Var;
                            ob5 ob5Var2 = ob5Var;
                            boolean z7 = z;
                            lx8 lx8Var5 = lx8Var2;
                            bh1 bh1Var7 = bh1Var;
                            bh1 bh1Var8 = bh1Var5;
                            bh1 bh1Var9 = bh1Var3;
                            px7 px7Var5 = px7Var2;
                            u74 u74Var5 = u74Var2;
                            s74 s74Var5 = s74Var2;
                            boolean z8 = z5;
                            int i19 = i9;
                            boolean z9 = i10;
                            k78 k78Var5 = k78Var2;
                            ws8 ws8Var7 = ws8Var2;
                            int i20 = i5;
                            jt4.m5854b(str2, y73Var2, ob5Var2, z7, lx8Var5, bh1Var7, bh1Var8, bh1Var9, px7Var5, u74Var5, s74Var5, z8, i19, z9 ? 1 : 0, k78Var5, ws8Var7, (k93) obj, iM4828F, iM4828F2, i20);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i7 = 14380470;
            z3 = z2;
            int i19 = i7 | 838860800;
            if ((i6 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (k93Var.m6053T(i6 & 1, z4)) {
                k93Var.m6058Y();
                if ((i3 & 1) != 0) {
                    lx8 lx8Var5 = (lx8) k93Var.m6078j(pw8.f28031a);
                    if (i16 != 0) {
                        bh1Var4 = null;
                    }
                    px7 px7Var5 = ko3.f18353M;
                    u74 u74Var5 = u74.f35241e;
                    s74 s74Var5 = s74.f31729d;
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i11 = 1;
                    } else {
                        i11 = Integer.MAX_VALUE;
                    }
                    k78 k78VarM8320a2 = p78.m8320a(ld0.f19579n, k93Var);
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    ws8Var3 = nc1Var.f23594e0;
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(390452338);
                        k93Var.m6090p(false);
                        ws8Var3 = null;
                    } else {
                        fx8Var = ws8Var3.f39231k;
                        k93Var.m6065c0(390452339);
                        fx8Var2 = (fx8) k93Var.m6078j(gx8.f11915a);
                        if (!z14.m12812k(fx8Var, fx8Var2)) {
                            long j45 = ws8Var3.f39221a;
                            long j46 = ws8Var3.f39222b;
                            long j47 = ws8Var3.f39223c;
                            long j48 = ws8Var3.f39224d;
                            long j49 = ws8Var3.f39225e;
                            long j50 = ws8Var3.f39226f;
                            long j51 = ws8Var3.f39227g;
                            long j52 = ws8Var3.f39228h;
                            long j53 = ws8Var3.f39229i;
                            long j110 = ws8Var3.f39230j;
                            long j111 = ws8Var3.f39232l;
                            long j112 = ws8Var3.f39233m;
                            long j113 = ws8Var3.f39234n;
                            long j114 = ws8Var3.f39235o;
                            long j115 = ws8Var3.f39236p;
                            long j116 = ws8Var3.f39237q;
                            long j117 = ws8Var3.f39238r;
                            long j118 = ws8Var3.f39239s;
                            long j119 = ws8Var3.f39240t;
                            long j210 = ws8Var3.f39241u;
                            long j211 = ws8Var3.f39242v;
                            long j212 = ws8Var3.f39243w;
                            long j213 = ws8Var3.f39244x;
                            long j214 = ws8Var3.f39245y;
                            long j215 = ws8Var3.f39246z;
                            long j216 = ws8Var3.f39204A;
                            long j217 = ws8Var3.f39205B;
                            long j218 = ws8Var3.f39206C;
                            long j219 = ws8Var3.f39207D;
                            long j310 = ws8Var3.f39208E;
                            long j311 = ws8Var3.f39209F;
                            long j312 = ws8Var3.f39210G;
                            long j313 = ws8Var3.f39211H;
                            long j314 = ws8Var3.f39212I;
                            long j315 = ws8Var3.f39213J;
                            long j316 = ws8Var3.f39214K;
                            long j317 = ws8Var3.f39215L;
                            long j318 = ws8Var3.f39216M;
                            long j319 = ws8Var3.f39217N;
                            long j410 = ws8Var3.f39218O;
                            long j411 = ws8Var3.f39219P;
                            long j412 = ws8Var3.f39220Q;
                            if (fx8Var2 == null) {
                                fx8Var3 = fx8Var;
                            } else {
                                fx8Var3 = fx8Var2;
                            }
                            ws8 ws8Var7 = new ws8(j45, j46, j47, j48, j49, j50, j51, j52, j53, j110, fx8Var3, j111, j112, j113, j114, j115, j116, j117, j118, j119, j210, j211, j212, j213, j214, j215, j216, j217, j218, j219, j310, j311, j312, j313, j314, j315, j316, j317, j318, j319, j410, j411, j412);
                            nc1Var.f23594e0 = ws8Var7;
                            ws8Var3 = ws8Var7;
                        }
                        k93Var.m6090p(false);
                    }
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(-1788321191);
                        long jM8381b27 = pc1.m8381b(nc1Var, ld0.f19548B);
                        long jM8381b28 = pc1.m8381b(nc1Var, ld0.f19554H);
                        oc1 oc1Var5 = ld0.f19580o;
                        long jM1005c9 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var5));
                        long jM8381b29 = pc1.m8381b(nc1Var, ld0.f19587v);
                        long j413 = bc1.f2454h;
                        long jM8381b30 = pc1.m8381b(nc1Var, ld0.f19578m);
                        long jM8381b31 = pc1.m8381b(nc1Var, ld0.f19586u);
                        fx8 fx8Var5 = (fx8) k93Var.m6078j(gx8.f11915a);
                        long jM8381b32 = pc1.m8381b(nc1Var, ld0.f19551E);
                        long jM8381b33 = pc1.m8381b(nc1Var, ld0.f19560N);
                        long jM1005c10 = bc1.m1005c(0.12f, pc1.m8381b(nc1Var, ld0.f19583r));
                        long jM8381b34 = pc1.m8381b(nc1Var, ld0.f19590y);
                        long jM8381b35 = pc1.m8381b(nc1Var, ld0.f19550D);
                        long jM8381b110 = pc1.m8381b(nc1Var, ld0.f19559M);
                        long jM1005c11 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19582q));
                        long jM8381b111 = pc1.m8381b(nc1Var, ld0.f19589x);
                        long jM8381b112 = pc1.m8381b(nc1Var, ld0.f19553G);
                        long jM8381b113 = pc1.m8381b(nc1Var, ld0.f19562P);
                        long jM1005c12 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19585t));
                        long jM8381b114 = pc1.m8381b(nc1Var, ld0.f19547A);
                        long jM8381b115 = pc1.m8381b(nc1Var, ld0.f19549C);
                        long jM8381b116 = pc1.m8381b(nc1Var, ld0.f19558L);
                        long jM1005c13 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19581p));
                        long jM8381b117 = pc1.m8381b(nc1Var, ld0.f19588w);
                        oc1 oc1Var6 = ld0.f19555I;
                        long jM8381b118 = pc1.m8381b(nc1Var, oc1Var6);
                        long jM8381b119 = pc1.m8381b(nc1Var, oc1Var6);
                        long jM1005c14 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var5));
                        long jM8381b210 = pc1.m8381b(nc1Var, oc1Var6);
                        long jM8381b211 = pc1.m8381b(nc1Var, ld0.f19552F);
                        long jM8381b212 = pc1.m8381b(nc1Var, ld0.f19561O);
                        long jM1005c15 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19584s));
                        long jM8381b213 = pc1.m8381b(nc1Var, ld0.f19591z);
                        oc1 oc1Var7 = ld0.f19556J;
                        long jM8381b214 = pc1.m8381b(nc1Var, oc1Var7);
                        long jM8381b215 = pc1.m8381b(nc1Var, oc1Var7);
                        long jM1005c16 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var7));
                        long jM8381b216 = pc1.m8381b(nc1Var, oc1Var7);
                        oc1 oc1Var8 = ld0.f19557K;
                        ws8 ws8Var8 = new ws8(jM8381b27, jM8381b28, jM1005c9, jM8381b29, j413, j413, j413, j413, jM8381b30, jM8381b31, fx8Var5, jM8381b32, jM8381b33, jM1005c10, jM8381b34, jM8381b35, jM8381b110, jM1005c11, jM8381b111, jM8381b112, jM8381b113, jM1005c12, jM8381b114, jM8381b115, jM8381b116, jM1005c13, jM8381b117, jM8381b118, jM8381b119, jM1005c14, jM8381b210, jM8381b211, jM8381b212, jM1005c15, jM8381b213, jM8381b214, jM8381b215, jM1005c16, jM8381b216, pc1.m8381b(nc1Var, oc1Var8), pc1.m8381b(nc1Var, oc1Var8), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var8)), pc1.m8381b(nc1Var, oc1Var8));
                        nc1Var.f23594e0 = ws8Var8;
                        k93Var.m6090p(false);
                        ws8Var3 = ws8Var8;
                    } else {
                        k93Var.m6065c0(-1788515437);
                        k93Var.m6090p(false);
                    }
                    bh1Var6 = bh1Var4;
                    lx8Var3 = lx8Var5;
                    u74Var3 = u74Var5;
                    s74Var3 = s74Var5;
                    i12 = i11;
                    k78Var3 = k78VarM8320a2;
                    ws8Var4 = ws8Var3;
                    i13 = 1;
                    px7Var3 = px7Var5;
                } else {
                    lx8 lx8Var6 = (lx8) k93Var.m6078j(pw8.f28031a);
                    if (i16 != 0) {
                        bh1Var4 = null;
                    }
                    px7 px7Var6 = ko3.f18353M;
                    u74 u74Var6 = u74.f35241e;
                    s74 s74Var6 = s74.f31729d;
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i11 = 1;
                    } else {
                        i11 = Integer.MAX_VALUE;
                    }
                    k78 k78VarM8320a3 = p78.m8320a(ld0.f19579n, k93Var);
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    ws8Var3 = nc1Var.f23594e0;
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(390452338);
                        k93Var.m6090p(false);
                        ws8Var3 = null;
                    } else {
                        fx8Var = ws8Var3.f39231k;
                        k93Var.m6065c0(390452339);
                        fx8Var2 = (fx8) k93Var.m6078j(gx8.f11915a);
                        if (!z14.m12812k(fx8Var, fx8Var2)) {
                            long j414 = ws8Var3.f39221a;
                            long j415 = ws8Var3.f39222b;
                            long j416 = ws8Var3.f39223c;
                            long j417 = ws8Var3.f39224d;
                            long j418 = ws8Var3.f39225e;
                            long j54 = ws8Var3.f39226f;
                            long j55 = ws8Var3.f39227g;
                            long j56 = ws8Var3.f39228h;
                            long j57 = ws8Var3.f39229i;
                            long j1110 = ws8Var3.f39230j;
                            long j1111 = ws8Var3.f39232l;
                            long j1112 = ws8Var3.f39233m;
                            long j1113 = ws8Var3.f39234n;
                            long j1114 = ws8Var3.f39235o;
                            long j1115 = ws8Var3.f39236p;
                            long j1116 = ws8Var3.f39237q;
                            long j1117 = ws8Var3.f39238r;
                            long j1118 = ws8Var3.f39239s;
                            long j1119 = ws8Var3.f39240t;
                            long j2110 = ws8Var3.f39241u;
                            long j2111 = ws8Var3.f39242v;
                            long j2112 = ws8Var3.f39243w;
                            long j2113 = ws8Var3.f39244x;
                            long j2114 = ws8Var3.f39245y;
                            long j2115 = ws8Var3.f39246z;
                            long j2116 = ws8Var3.f39204A;
                            long j2117 = ws8Var3.f39205B;
                            long j2118 = ws8Var3.f39206C;
                            long j2119 = ws8Var3.f39207D;
                            long j3110 = ws8Var3.f39208E;
                            long j3111 = ws8Var3.f39209F;
                            long j3112 = ws8Var3.f39210G;
                            long j3113 = ws8Var3.f39211H;
                            long j3114 = ws8Var3.f39212I;
                            long j3115 = ws8Var3.f39213J;
                            long j3116 = ws8Var3.f39214K;
                            long j3117 = ws8Var3.f39215L;
                            long j3118 = ws8Var3.f39216M;
                            long j3119 = ws8Var3.f39217N;
                            long j419 = ws8Var3.f39218O;
                            long j4110 = ws8Var3.f39219P;
                            long j4111 = ws8Var3.f39220Q;
                            if (fx8Var2 == null) {
                                fx8Var3 = fx8Var;
                            } else {
                                fx8Var3 = fx8Var2;
                            }
                            ws8 ws8Var9 = new ws8(j414, j415, j416, j417, j418, j54, j55, j56, j57, j1110, fx8Var3, j1111, j1112, j1113, j1114, j1115, j1116, j1117, j1118, j1119, j2110, j2111, j2112, j2113, j2114, j2115, j2116, j2117, j2118, j2119, j3110, j3111, j3112, j3113, j3114, j3115, j3116, j3117, j3118, j3119, j419, j4110, j4111);
                            nc1Var.f23594e0 = ws8Var9;
                            ws8Var3 = ws8Var9;
                        }
                        k93Var.m6090p(false);
                    }
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(-1788321191);
                        long jM8381b217 = pc1.m8381b(nc1Var, ld0.f19548B);
                        long jM8381b218 = pc1.m8381b(nc1Var, ld0.f19554H);
                        oc1 oc1Var9 = ld0.f19580o;
                        long jM1005c17 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var9));
                        long jM8381b219 = pc1.m8381b(nc1Var, ld0.f19587v);
                        long j4112 = bc1.f2454h;
                        long jM8381b36 = pc1.m8381b(nc1Var, ld0.f19578m);
                        long jM8381b37 = pc1.m8381b(nc1Var, ld0.f19586u);
                        fx8 fx8Var6 = (fx8) k93Var.m6078j(gx8.f11915a);
                        long jM8381b38 = pc1.m8381b(nc1Var, ld0.f19551E);
                        long jM8381b39 = pc1.m8381b(nc1Var, ld0.f19560N);
                        long jM1005c18 = bc1.m1005c(0.12f, pc1.m8381b(nc1Var, ld0.f19583r));
                        long jM8381b310 = pc1.m8381b(nc1Var, ld0.f19590y);
                        long jM8381b311 = pc1.m8381b(nc1Var, ld0.f19550D);
                        long jM8381b1110 = pc1.m8381b(nc1Var, ld0.f19559M);
                        long jM1005c19 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19582q));
                        long jM8381b1111 = pc1.m8381b(nc1Var, ld0.f19589x);
                        long jM8381b1112 = pc1.m8381b(nc1Var, ld0.f19553G);
                        long jM8381b1113 = pc1.m8381b(nc1Var, ld0.f19562P);
                        long jM1005c110 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19585t));
                        long jM8381b1114 = pc1.m8381b(nc1Var, ld0.f19547A);
                        long jM8381b1115 = pc1.m8381b(nc1Var, ld0.f19549C);
                        long jM8381b1116 = pc1.m8381b(nc1Var, ld0.f19558L);
                        long jM1005c111 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19581p));
                        long jM8381b1117 = pc1.m8381b(nc1Var, ld0.f19588w);
                        oc1 oc1Var10 = ld0.f19555I;
                        long jM8381b1118 = pc1.m8381b(nc1Var, oc1Var10);
                        long jM8381b1119 = pc1.m8381b(nc1Var, oc1Var10);
                        long jM1005c112 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var9));
                        long jM8381b2110 = pc1.m8381b(nc1Var, oc1Var10);
                        long jM8381b2111 = pc1.m8381b(nc1Var, ld0.f19552F);
                        long jM8381b2112 = pc1.m8381b(nc1Var, ld0.f19561O);
                        long jM1005c113 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19584s));
                        long jM8381b2113 = pc1.m8381b(nc1Var, ld0.f19591z);
                        oc1 oc1Var11 = ld0.f19556J;
                        long jM8381b2114 = pc1.m8381b(nc1Var, oc1Var11);
                        long jM8381b2115 = pc1.m8381b(nc1Var, oc1Var11);
                        long jM1005c114 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var11));
                        long jM8381b2116 = pc1.m8381b(nc1Var, oc1Var11);
                        oc1 oc1Var12 = ld0.f19557K;
                        ws8 ws8Var10 = new ws8(jM8381b217, jM8381b218, jM1005c17, jM8381b219, j4112, j4112, j4112, j4112, jM8381b36, jM8381b37, fx8Var6, jM8381b38, jM8381b39, jM1005c18, jM8381b310, jM8381b311, jM8381b1110, jM1005c19, jM8381b1111, jM8381b1112, jM8381b1113, jM1005c110, jM8381b1114, jM8381b1115, jM8381b1116, jM1005c111, jM8381b1117, jM8381b1118, jM8381b1119, jM1005c112, jM8381b2110, jM8381b2111, jM8381b2112, jM1005c113, jM8381b2113, jM8381b2114, jM8381b2115, jM1005c114, jM8381b2116, pc1.m8381b(nc1Var, oc1Var12), pc1.m8381b(nc1Var, oc1Var12), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var12)), pc1.m8381b(nc1Var, oc1Var12));
                        nc1Var.f23594e0 = ws8Var10;
                        k93Var.m6090p(false);
                        ws8Var3 = ws8Var10;
                    } else {
                        k93Var.m6065c0(-1788515437);
                        k93Var.m6090p(false);
                    }
                    bh1Var6 = bh1Var4;
                    lx8Var3 = lx8Var6;
                    u74Var3 = u74Var6;
                    s74Var3 = s74Var6;
                    i12 = i11;
                    k78Var3 = k78VarM8320a3;
                    ws8Var4 = ws8Var3;
                    i13 = 1;
                    px7Var3 = px7Var6;
                }
                k93Var.m6091q();
                k93Var.m6065c0(1310000147);
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new ee5();
                    k93Var.m6083l0(objM6051Q);
                }
                ee5Var = (ee5) objM6051Q;
                z6 = false;
                k93Var.m6090p(false);
                k93Var.m6065c0(1981926178);
                jM7014c = lx8Var3.m7014c();
                if (jM7014c == 16) {
                    zBooleanValue = ((Boolean) C0860x5.m11859m(ee5Var, k93Var, 0).getValue()).booleanValue();
                    if (!z) {
                        jM7014c = ws8Var4.f39223c;
                    } else if (zBooleanValue) {
                        jM7014c = ws8Var4.f39221a;
                    } else {
                        jM7014c = ws8Var4.f39222b;
                    }
                    z6 = false;
                }
                long j420 = jM7014c;
                k93Var.m6090p(z6);
                k78 k78Var5 = k78Var3;
                k93Var2 = k93Var;
                yb4.m12572b(gx8.f11915a.mo1659a(ws8Var4.f39231k), e72.m2831y(1874034984, new nv5(ob5Var, bh1Var, ws8Var4, str, y73Var, z, lx8Var3.m7016e(new lx8(j420, 0L, null, null, null, 0L, null, null, 0, 0, 0L, null, 16777214)), u74Var3, s74Var3, z3, i12, i13, px7Var3, ee5Var, bh1Var6, bh1Var3, k78Var5), k93Var2), k93Var2, 56);
                int i110 = i12;
                s74Var2 = s74Var3;
                px7Var2 = px7Var3;
                i9 = i110;
                ws8Var2 = ws8Var4;
                i10 = i13;
                bh1Var5 = bh1Var6;
                k78Var2 = k78Var5;
                lx8Var2 = lx8Var3;
                z5 = z3;
                u74Var2 = u74Var3;
            } else {
                k93Var2 = k93Var;
                k93Var2.m6056W();
                lx8Var2 = lx8Var;
                px7Var2 = px7Var;
                s74Var2 = s74Var;
                i9 = i;
                i10 = i2;
                k78Var2 = k78Var;
                ws8Var2 = ws8Var;
                bh1Var5 = bh1Var4;
                z5 = z3;
                u74Var2 = u74Var;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ov5
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i3 | 1);
                        int iM4828F2 = i15.m4828F(i4);
                        String str2 = str;
                        y73 y73Var2 = y73Var;
                        ob5 ob5Var2 = ob5Var;
                        boolean z7 = z;
                        lx8 lx8Var7 = lx8Var2;
                        bh1 bh1Var7 = bh1Var;
                        bh1 bh1Var8 = bh1Var5;
                        bh1 bh1Var9 = bh1Var3;
                        px7 px7Var7 = px7Var2;
                        u74 u74Var7 = u74Var2;
                        s74 s74Var7 = s74Var2;
                        boolean z8 = z5;
                        int i111 = i9;
                        boolean z9 = i10;
                        k78 k78Var6 = k78Var2;
                        ws8 ws8Var11 = ws8Var2;
                        int i20 = i5;
                        jt4.m5854b(str2, y73Var2, ob5Var2, z7, lx8Var7, bh1Var7, bh1Var8, bh1Var9, px7Var7, u74Var7, s74Var7, z8, i111, z9 ? 1 : 0, k78Var6, ws8Var11, (k93) obj, iM4828F, iM4828F2, i20);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i15 = 12673024 | i14;
        bh1Var4 = bh1Var2;
        i6 = i15 | 905969664;
        i7 = i4 | 1797174;
        i8 = 131072 & i5;
        if (i8 != 0) {
            if ((i4 & 12582912) == 0) {
                z3 = z2;
                i7 |= k93Var.m6072g(z3) ? 8388608 : 4194304;
            }
            int i111 = i7 | 838860800;
            if ((i6 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (k93Var.m6053T(i6 & 1, z4)) {
                k93Var.m6058Y();
                if ((i3 & 1) != 0) {
                    lx8 lx8Var7 = (lx8) k93Var.m6078j(pw8.f28031a);
                    if (i16 != 0) {
                        bh1Var4 = null;
                    }
                    px7 px7Var7 = ko3.f18353M;
                    u74 u74Var7 = u74.f35241e;
                    s74 s74Var7 = s74.f31729d;
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i11 = 1;
                    } else {
                        i11 = Integer.MAX_VALUE;
                    }
                    k78 k78VarM8320a4 = p78.m8320a(ld0.f19579n, k93Var);
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    ws8Var3 = nc1Var.f23594e0;
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(390452338);
                        k93Var.m6090p(false);
                        ws8Var3 = null;
                    } else {
                        fx8Var = ws8Var3.f39231k;
                        k93Var.m6065c0(390452339);
                        fx8Var2 = (fx8) k93Var.m6078j(gx8.f11915a);
                        if (!z14.m12812k(fx8Var, fx8Var2)) {
                            long j4113 = ws8Var3.f39221a;
                            long j4114 = ws8Var3.f39222b;
                            long j4115 = ws8Var3.f39223c;
                            long j4116 = ws8Var3.f39224d;
                            long j4117 = ws8Var3.f39225e;
                            long j58 = ws8Var3.f39226f;
                            long j59 = ws8Var3.f39227g;
                            long j510 = ws8Var3.f39228h;
                            long j511 = ws8Var3.f39229i;
                            long j11110 = ws8Var3.f39230j;
                            long j11111 = ws8Var3.f39232l;
                            long j11112 = ws8Var3.f39233m;
                            long j11113 = ws8Var3.f39234n;
                            long j11114 = ws8Var3.f39235o;
                            long j11115 = ws8Var3.f39236p;
                            long j11116 = ws8Var3.f39237q;
                            long j11117 = ws8Var3.f39238r;
                            long j11118 = ws8Var3.f39239s;
                            long j11119 = ws8Var3.f39240t;
                            long j21110 = ws8Var3.f39241u;
                            long j21111 = ws8Var3.f39242v;
                            long j21112 = ws8Var3.f39243w;
                            long j21113 = ws8Var3.f39244x;
                            long j21114 = ws8Var3.f39245y;
                            long j21115 = ws8Var3.f39246z;
                            long j21116 = ws8Var3.f39204A;
                            long j21117 = ws8Var3.f39205B;
                            long j21118 = ws8Var3.f39206C;
                            long j21119 = ws8Var3.f39207D;
                            long j31110 = ws8Var3.f39208E;
                            long j31111 = ws8Var3.f39209F;
                            long j31112 = ws8Var3.f39210G;
                            long j31113 = ws8Var3.f39211H;
                            long j31114 = ws8Var3.f39212I;
                            long j31115 = ws8Var3.f39213J;
                            long j31116 = ws8Var3.f39214K;
                            long j31117 = ws8Var3.f39215L;
                            long j31118 = ws8Var3.f39216M;
                            long j31119 = ws8Var3.f39217N;
                            long j4118 = ws8Var3.f39218O;
                            long j4119 = ws8Var3.f39219P;
                            long j41110 = ws8Var3.f39220Q;
                            if (fx8Var2 == null) {
                                fx8Var3 = fx8Var;
                            } else {
                                fx8Var3 = fx8Var2;
                            }
                            ws8 ws8Var11 = new ws8(j4113, j4114, j4115, j4116, j4117, j58, j59, j510, j511, j11110, fx8Var3, j11111, j11112, j11113, j11114, j11115, j11116, j11117, j11118, j11119, j21110, j21111, j21112, j21113, j21114, j21115, j21116, j21117, j21118, j21119, j31110, j31111, j31112, j31113, j31114, j31115, j31116, j31117, j31118, j31119, j4118, j4119, j41110);
                            nc1Var.f23594e0 = ws8Var11;
                            ws8Var3 = ws8Var11;
                        }
                        k93Var.m6090p(false);
                    }
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(-1788321191);
                        long jM8381b2117 = pc1.m8381b(nc1Var, ld0.f19548B);
                        long jM8381b2118 = pc1.m8381b(nc1Var, ld0.f19554H);
                        oc1 oc1Var13 = ld0.f19580o;
                        long jM1005c115 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var13));
                        long jM8381b2119 = pc1.m8381b(nc1Var, ld0.f19587v);
                        long j41111 = bc1.f2454h;
                        long jM8381b312 = pc1.m8381b(nc1Var, ld0.f19578m);
                        long jM8381b313 = pc1.m8381b(nc1Var, ld0.f19586u);
                        fx8 fx8Var7 = (fx8) k93Var.m6078j(gx8.f11915a);
                        long jM8381b314 = pc1.m8381b(nc1Var, ld0.f19551E);
                        long jM8381b315 = pc1.m8381b(nc1Var, ld0.f19560N);
                        long jM1005c116 = bc1.m1005c(0.12f, pc1.m8381b(nc1Var, ld0.f19583r));
                        long jM8381b316 = pc1.m8381b(nc1Var, ld0.f19590y);
                        long jM8381b317 = pc1.m8381b(nc1Var, ld0.f19550D);
                        long jM8381b11110 = pc1.m8381b(nc1Var, ld0.f19559M);
                        long jM1005c117 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19582q));
                        long jM8381b11111 = pc1.m8381b(nc1Var, ld0.f19589x);
                        long jM8381b11112 = pc1.m8381b(nc1Var, ld0.f19553G);
                        long jM8381b11113 = pc1.m8381b(nc1Var, ld0.f19562P);
                        long jM1005c118 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19585t));
                        long jM8381b11114 = pc1.m8381b(nc1Var, ld0.f19547A);
                        long jM8381b11115 = pc1.m8381b(nc1Var, ld0.f19549C);
                        long jM8381b11116 = pc1.m8381b(nc1Var, ld0.f19558L);
                        long jM1005c119 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19581p));
                        long jM8381b11117 = pc1.m8381b(nc1Var, ld0.f19588w);
                        oc1 oc1Var14 = ld0.f19555I;
                        long jM8381b11118 = pc1.m8381b(nc1Var, oc1Var14);
                        long jM8381b11119 = pc1.m8381b(nc1Var, oc1Var14);
                        long jM1005c1110 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var13));
                        long jM8381b21110 = pc1.m8381b(nc1Var, oc1Var14);
                        long jM8381b21111 = pc1.m8381b(nc1Var, ld0.f19552F);
                        long jM8381b21112 = pc1.m8381b(nc1Var, ld0.f19561O);
                        long jM1005c1111 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19584s));
                        long jM8381b21113 = pc1.m8381b(nc1Var, ld0.f19591z);
                        oc1 oc1Var15 = ld0.f19556J;
                        long jM8381b21114 = pc1.m8381b(nc1Var, oc1Var15);
                        long jM8381b21115 = pc1.m8381b(nc1Var, oc1Var15);
                        long jM1005c1112 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var15));
                        long jM8381b21116 = pc1.m8381b(nc1Var, oc1Var15);
                        oc1 oc1Var16 = ld0.f19557K;
                        ws8 ws8Var12 = new ws8(jM8381b2117, jM8381b2118, jM1005c115, jM8381b2119, j41111, j41111, j41111, j41111, jM8381b312, jM8381b313, fx8Var7, jM8381b314, jM8381b315, jM1005c116, jM8381b316, jM8381b317, jM8381b11110, jM1005c117, jM8381b11111, jM8381b11112, jM8381b11113, jM1005c118, jM8381b11114, jM8381b11115, jM8381b11116, jM1005c119, jM8381b11117, jM8381b11118, jM8381b11119, jM1005c1110, jM8381b21110, jM8381b21111, jM8381b21112, jM1005c1111, jM8381b21113, jM8381b21114, jM8381b21115, jM1005c1112, jM8381b21116, pc1.m8381b(nc1Var, oc1Var16), pc1.m8381b(nc1Var, oc1Var16), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var16)), pc1.m8381b(nc1Var, oc1Var16));
                        nc1Var.f23594e0 = ws8Var12;
                        k93Var.m6090p(false);
                        ws8Var3 = ws8Var12;
                    } else {
                        k93Var.m6065c0(-1788515437);
                        k93Var.m6090p(false);
                    }
                    bh1Var6 = bh1Var4;
                    lx8Var3 = lx8Var7;
                    u74Var3 = u74Var7;
                    s74Var3 = s74Var7;
                    i12 = i11;
                    k78Var3 = k78VarM8320a4;
                    ws8Var4 = ws8Var3;
                    i13 = 1;
                    px7Var3 = px7Var7;
                } else {
                    lx8 lx8Var8 = (lx8) k93Var.m6078j(pw8.f28031a);
                    if (i16 != 0) {
                        bh1Var4 = null;
                    }
                    px7 px7Var8 = ko3.f18353M;
                    u74 u74Var8 = u74.f35241e;
                    s74 s74Var8 = s74.f31729d;
                    if (i8 != 0) {
                        z3 = false;
                    }
                    if (z3) {
                        i11 = 1;
                    } else {
                        i11 = Integer.MAX_VALUE;
                    }
                    k78 k78VarM8320a5 = p78.m8320a(ld0.f19579n, k93Var);
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    ws8Var3 = nc1Var.f23594e0;
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(390452338);
                        k93Var.m6090p(false);
                        ws8Var3 = null;
                    } else {
                        fx8Var = ws8Var3.f39231k;
                        k93Var.m6065c0(390452339);
                        fx8Var2 = (fx8) k93Var.m6078j(gx8.f11915a);
                        if (!z14.m12812k(fx8Var, fx8Var2)) {
                            long j41112 = ws8Var3.f39221a;
                            long j41113 = ws8Var3.f39222b;
                            long j41114 = ws8Var3.f39223c;
                            long j41115 = ws8Var3.f39224d;
                            long j41116 = ws8Var3.f39225e;
                            long j512 = ws8Var3.f39226f;
                            long j513 = ws8Var3.f39227g;
                            long j514 = ws8Var3.f39228h;
                            long j515 = ws8Var3.f39229i;
                            long j111110 = ws8Var3.f39230j;
                            long j111111 = ws8Var3.f39232l;
                            long j111112 = ws8Var3.f39233m;
                            long j111113 = ws8Var3.f39234n;
                            long j111114 = ws8Var3.f39235o;
                            long j111115 = ws8Var3.f39236p;
                            long j111116 = ws8Var3.f39237q;
                            long j111117 = ws8Var3.f39238r;
                            long j111118 = ws8Var3.f39239s;
                            long j111119 = ws8Var3.f39240t;
                            long j211110 = ws8Var3.f39241u;
                            long j211111 = ws8Var3.f39242v;
                            long j211112 = ws8Var3.f39243w;
                            long j211113 = ws8Var3.f39244x;
                            long j211114 = ws8Var3.f39245y;
                            long j211115 = ws8Var3.f39246z;
                            long j211116 = ws8Var3.f39204A;
                            long j211117 = ws8Var3.f39205B;
                            long j211118 = ws8Var3.f39206C;
                            long j211119 = ws8Var3.f39207D;
                            long j311110 = ws8Var3.f39208E;
                            long j311111 = ws8Var3.f39209F;
                            long j311112 = ws8Var3.f39210G;
                            long j311113 = ws8Var3.f39211H;
                            long j311114 = ws8Var3.f39212I;
                            long j311115 = ws8Var3.f39213J;
                            long j311116 = ws8Var3.f39214K;
                            long j311117 = ws8Var3.f39215L;
                            long j311118 = ws8Var3.f39216M;
                            long j311119 = ws8Var3.f39217N;
                            long j41117 = ws8Var3.f39218O;
                            long j41118 = ws8Var3.f39219P;
                            long j41119 = ws8Var3.f39220Q;
                            if (fx8Var2 == null) {
                                fx8Var3 = fx8Var;
                            } else {
                                fx8Var3 = fx8Var2;
                            }
                            ws8 ws8Var13 = new ws8(j41112, j41113, j41114, j41115, j41116, j512, j513, j514, j515, j111110, fx8Var3, j111111, j111112, j111113, j111114, j111115, j111116, j111117, j111118, j111119, j211110, j211111, j211112, j211113, j211114, j211115, j211116, j211117, j211118, j211119, j311110, j311111, j311112, j311113, j311114, j311115, j311116, j311117, j311118, j311119, j41117, j41118, j41119);
                            nc1Var.f23594e0 = ws8Var13;
                            ws8Var3 = ws8Var13;
                        }
                        k93Var.m6090p(false);
                    }
                    if (ws8Var3 == null) {
                        k93Var.m6065c0(-1788321191);
                        long jM8381b21117 = pc1.m8381b(nc1Var, ld0.f19548B);
                        long jM8381b21118 = pc1.m8381b(nc1Var, ld0.f19554H);
                        oc1 oc1Var17 = ld0.f19580o;
                        long jM1005c1113 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var17));
                        long jM8381b21119 = pc1.m8381b(nc1Var, ld0.f19587v);
                        long j411110 = bc1.f2454h;
                        long jM8381b318 = pc1.m8381b(nc1Var, ld0.f19578m);
                        long jM8381b319 = pc1.m8381b(nc1Var, ld0.f19586u);
                        fx8 fx8Var8 = (fx8) k93Var.m6078j(gx8.f11915a);
                        long jM8381b3110 = pc1.m8381b(nc1Var, ld0.f19551E);
                        long jM8381b3111 = pc1.m8381b(nc1Var, ld0.f19560N);
                        long jM1005c1114 = bc1.m1005c(0.12f, pc1.m8381b(nc1Var, ld0.f19583r));
                        long jM8381b3112 = pc1.m8381b(nc1Var, ld0.f19590y);
                        long jM8381b3113 = pc1.m8381b(nc1Var, ld0.f19550D);
                        long jM8381b111110 = pc1.m8381b(nc1Var, ld0.f19559M);
                        long jM1005c1115 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19582q));
                        long jM8381b111111 = pc1.m8381b(nc1Var, ld0.f19589x);
                        long jM8381b111112 = pc1.m8381b(nc1Var, ld0.f19553G);
                        long jM8381b111113 = pc1.m8381b(nc1Var, ld0.f19562P);
                        long jM1005c1116 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19585t));
                        long jM8381b111114 = pc1.m8381b(nc1Var, ld0.f19547A);
                        long jM8381b111115 = pc1.m8381b(nc1Var, ld0.f19549C);
                        long jM8381b111116 = pc1.m8381b(nc1Var, ld0.f19558L);
                        long jM1005c1117 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19581p));
                        long jM8381b111117 = pc1.m8381b(nc1Var, ld0.f19588w);
                        oc1 oc1Var18 = ld0.f19555I;
                        long jM8381b111118 = pc1.m8381b(nc1Var, oc1Var18);
                        long jM8381b111119 = pc1.m8381b(nc1Var, oc1Var18);
                        long jM1005c1118 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var17));
                        long jM8381b211110 = pc1.m8381b(nc1Var, oc1Var18);
                        long jM8381b211111 = pc1.m8381b(nc1Var, ld0.f19552F);
                        long jM8381b211112 = pc1.m8381b(nc1Var, ld0.f19561O);
                        long jM1005c1119 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19584s));
                        long jM8381b211113 = pc1.m8381b(nc1Var, ld0.f19591z);
                        oc1 oc1Var19 = ld0.f19556J;
                        long jM8381b211114 = pc1.m8381b(nc1Var, oc1Var19);
                        long jM8381b211115 = pc1.m8381b(nc1Var, oc1Var19);
                        long jM1005c11110 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var19));
                        long jM8381b211116 = pc1.m8381b(nc1Var, oc1Var19);
                        oc1 oc1Var110 = ld0.f19557K;
                        ws8 ws8Var14 = new ws8(jM8381b21117, jM8381b21118, jM1005c1113, jM8381b21119, j411110, j411110, j411110, j411110, jM8381b318, jM8381b319, fx8Var8, jM8381b3110, jM8381b3111, jM1005c1114, jM8381b3112, jM8381b3113, jM8381b111110, jM1005c1115, jM8381b111111, jM8381b111112, jM8381b111113, jM1005c1116, jM8381b111114, jM8381b111115, jM8381b111116, jM1005c1117, jM8381b111117, jM8381b111118, jM8381b111119, jM1005c1118, jM8381b211110, jM8381b211111, jM8381b211112, jM1005c1119, jM8381b211113, jM8381b211114, jM8381b211115, jM1005c11110, jM8381b211116, pc1.m8381b(nc1Var, oc1Var110), pc1.m8381b(nc1Var, oc1Var110), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var110)), pc1.m8381b(nc1Var, oc1Var110));
                        nc1Var.f23594e0 = ws8Var14;
                        k93Var.m6090p(false);
                        ws8Var3 = ws8Var14;
                    } else {
                        k93Var.m6065c0(-1788515437);
                        k93Var.m6090p(false);
                    }
                    bh1Var6 = bh1Var4;
                    lx8Var3 = lx8Var8;
                    u74Var3 = u74Var8;
                    s74Var3 = s74Var8;
                    i12 = i11;
                    k78Var3 = k78VarM8320a5;
                    ws8Var4 = ws8Var3;
                    i13 = 1;
                    px7Var3 = px7Var8;
                }
                k93Var.m6091q();
                k93Var.m6065c0(1310000147);
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new ee5();
                    k93Var.m6083l0(objM6051Q);
                }
                ee5Var = (ee5) objM6051Q;
                z6 = false;
                k93Var.m6090p(false);
                k93Var.m6065c0(1981926178);
                jM7014c = lx8Var3.m7014c();
                if (jM7014c == 16) {
                    zBooleanValue = ((Boolean) C0860x5.m11859m(ee5Var, k93Var, 0).getValue()).booleanValue();
                    if (!z) {
                        jM7014c = ws8Var4.f39223c;
                    } else if (zBooleanValue) {
                        jM7014c = ws8Var4.f39221a;
                    } else {
                        jM7014c = ws8Var4.f39222b;
                    }
                    z6 = false;
                }
                long j421 = jM7014c;
                k93Var.m6090p(z6);
                k78 k78Var6 = k78Var3;
                k93Var2 = k93Var;
                yb4.m12572b(gx8.f11915a.mo1659a(ws8Var4.f39231k), e72.m2831y(1874034984, new nv5(ob5Var, bh1Var, ws8Var4, str, y73Var, z, lx8Var3.m7016e(new lx8(j421, 0L, null, null, null, 0L, null, null, 0, 0, 0L, null, 16777214)), u74Var3, s74Var3, z3, i12, i13, px7Var3, ee5Var, bh1Var6, bh1Var3, k78Var6), k93Var2), k93Var2, 56);
                int i112 = i12;
                s74Var2 = s74Var3;
                px7Var2 = px7Var3;
                i9 = i112;
                ws8Var2 = ws8Var4;
                i10 = i13;
                bh1Var5 = bh1Var6;
                k78Var2 = k78Var6;
                lx8Var2 = lx8Var3;
                z5 = z3;
                u74Var2 = u74Var3;
            } else {
                k93Var2 = k93Var;
                k93Var2.m6056W();
                lx8Var2 = lx8Var;
                px7Var2 = px7Var;
                s74Var2 = s74Var;
                i9 = i;
                i10 = i2;
                k78Var2 = k78Var;
                ws8Var2 = ws8Var;
                bh1Var5 = bh1Var4;
                z5 = z3;
                u74Var2 = u74Var;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ov5
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i3 | 1);
                        int iM4828F2 = i15.m4828F(i4);
                        String str2 = str;
                        y73 y73Var2 = y73Var;
                        ob5 ob5Var2 = ob5Var;
                        boolean z7 = z;
                        lx8 lx8Var9 = lx8Var2;
                        bh1 bh1Var7 = bh1Var;
                        bh1 bh1Var8 = bh1Var5;
                        bh1 bh1Var9 = bh1Var3;
                        px7 px7Var9 = px7Var2;
                        u74 u74Var9 = u74Var2;
                        s74 s74Var9 = s74Var2;
                        boolean z8 = z5;
                        int i113 = i9;
                        boolean z9 = i10;
                        k78 k78Var7 = k78Var2;
                        ws8 ws8Var15 = ws8Var2;
                        int i20 = i5;
                        jt4.m5854b(str2, y73Var2, ob5Var2, z7, lx8Var9, bh1Var7, bh1Var8, bh1Var9, px7Var9, u74Var9, s74Var9, z8, i113, z9 ? 1 : 0, k78Var7, ws8Var15, (k93) obj, iM4828F, iM4828F2, i20);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i7 = 14380470;
        z3 = z2;
        int i113 = i7 | 838860800;
        if ((i6 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (k93Var.m6053T(i6 & 1, z4)) {
            k93Var.m6058Y();
            if ((i3 & 1) != 0) {
                lx8 lx8Var9 = (lx8) k93Var.m6078j(pw8.f28031a);
                if (i16 != 0) {
                    bh1Var4 = null;
                }
                px7 px7Var9 = ko3.f18353M;
                u74 u74Var9 = u74.f35241e;
                s74 s74Var9 = s74.f31729d;
                if (i8 != 0) {
                    z3 = false;
                }
                if (z3) {
                    i11 = 1;
                } else {
                    i11 = Integer.MAX_VALUE;
                }
                k78 k78VarM8320a6 = p78.m8320a(ld0.f19579n, k93Var);
                nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                ws8Var3 = nc1Var.f23594e0;
                if (ws8Var3 == null) {
                    k93Var.m6065c0(390452338);
                    k93Var.m6090p(false);
                    ws8Var3 = null;
                } else {
                    fx8Var = ws8Var3.f39231k;
                    k93Var.m6065c0(390452339);
                    fx8Var2 = (fx8) k93Var.m6078j(gx8.f11915a);
                    if (!z14.m12812k(fx8Var, fx8Var2)) {
                        long j411111 = ws8Var3.f39221a;
                        long j411112 = ws8Var3.f39222b;
                        long j411113 = ws8Var3.f39223c;
                        long j411114 = ws8Var3.f39224d;
                        long j411115 = ws8Var3.f39225e;
                        long j516 = ws8Var3.f39226f;
                        long j517 = ws8Var3.f39227g;
                        long j518 = ws8Var3.f39228h;
                        long j519 = ws8Var3.f39229i;
                        long j1111110 = ws8Var3.f39230j;
                        long j1111111 = ws8Var3.f39232l;
                        long j1111112 = ws8Var3.f39233m;
                        long j1111113 = ws8Var3.f39234n;
                        long j1111114 = ws8Var3.f39235o;
                        long j1111115 = ws8Var3.f39236p;
                        long j1111116 = ws8Var3.f39237q;
                        long j1111117 = ws8Var3.f39238r;
                        long j1111118 = ws8Var3.f39239s;
                        long j1111119 = ws8Var3.f39240t;
                        long j2111110 = ws8Var3.f39241u;
                        long j2111111 = ws8Var3.f39242v;
                        long j2111112 = ws8Var3.f39243w;
                        long j2111113 = ws8Var3.f39244x;
                        long j2111114 = ws8Var3.f39245y;
                        long j2111115 = ws8Var3.f39246z;
                        long j2111116 = ws8Var3.f39204A;
                        long j2111117 = ws8Var3.f39205B;
                        long j2111118 = ws8Var3.f39206C;
                        long j2111119 = ws8Var3.f39207D;
                        long j3111110 = ws8Var3.f39208E;
                        long j3111111 = ws8Var3.f39209F;
                        long j3111112 = ws8Var3.f39210G;
                        long j3111113 = ws8Var3.f39211H;
                        long j3111114 = ws8Var3.f39212I;
                        long j3111115 = ws8Var3.f39213J;
                        long j3111116 = ws8Var3.f39214K;
                        long j3111117 = ws8Var3.f39215L;
                        long j3111118 = ws8Var3.f39216M;
                        long j3111119 = ws8Var3.f39217N;
                        long j411116 = ws8Var3.f39218O;
                        long j411117 = ws8Var3.f39219P;
                        long j411118 = ws8Var3.f39220Q;
                        if (fx8Var2 == null) {
                            fx8Var3 = fx8Var;
                        } else {
                            fx8Var3 = fx8Var2;
                        }
                        ws8 ws8Var15 = new ws8(j411111, j411112, j411113, j411114, j411115, j516, j517, j518, j519, j1111110, fx8Var3, j1111111, j1111112, j1111113, j1111114, j1111115, j1111116, j1111117, j1111118, j1111119, j2111110, j2111111, j2111112, j2111113, j2111114, j2111115, j2111116, j2111117, j2111118, j2111119, j3111110, j3111111, j3111112, j3111113, j3111114, j3111115, j3111116, j3111117, j3111118, j3111119, j411116, j411117, j411118);
                        nc1Var.f23594e0 = ws8Var15;
                        ws8Var3 = ws8Var15;
                    }
                    k93Var.m6090p(false);
                }
                if (ws8Var3 == null) {
                    k93Var.m6065c0(-1788321191);
                    long jM8381b211117 = pc1.m8381b(nc1Var, ld0.f19548B);
                    long jM8381b211118 = pc1.m8381b(nc1Var, ld0.f19554H);
                    oc1 oc1Var111 = ld0.f19580o;
                    long jM1005c11111 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var111));
                    long jM8381b211119 = pc1.m8381b(nc1Var, ld0.f19587v);
                    long j411119 = bc1.f2454h;
                    long jM8381b3114 = pc1.m8381b(nc1Var, ld0.f19578m);
                    long jM8381b3115 = pc1.m8381b(nc1Var, ld0.f19586u);
                    fx8 fx8Var9 = (fx8) k93Var.m6078j(gx8.f11915a);
                    long jM8381b3116 = pc1.m8381b(nc1Var, ld0.f19551E);
                    long jM8381b3117 = pc1.m8381b(nc1Var, ld0.f19560N);
                    long jM1005c11112 = bc1.m1005c(0.12f, pc1.m8381b(nc1Var, ld0.f19583r));
                    long jM8381b3118 = pc1.m8381b(nc1Var, ld0.f19590y);
                    long jM8381b3119 = pc1.m8381b(nc1Var, ld0.f19550D);
                    long jM8381b1111110 = pc1.m8381b(nc1Var, ld0.f19559M);
                    long jM1005c11113 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19582q));
                    long jM8381b1111111 = pc1.m8381b(nc1Var, ld0.f19589x);
                    long jM8381b1111112 = pc1.m8381b(nc1Var, ld0.f19553G);
                    long jM8381b1111113 = pc1.m8381b(nc1Var, ld0.f19562P);
                    long jM1005c11114 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19585t));
                    long jM8381b1111114 = pc1.m8381b(nc1Var, ld0.f19547A);
                    long jM8381b1111115 = pc1.m8381b(nc1Var, ld0.f19549C);
                    long jM8381b1111116 = pc1.m8381b(nc1Var, ld0.f19558L);
                    long jM1005c11115 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19581p));
                    long jM8381b1111117 = pc1.m8381b(nc1Var, ld0.f19588w);
                    oc1 oc1Var112 = ld0.f19555I;
                    long jM8381b1111118 = pc1.m8381b(nc1Var, oc1Var112);
                    long jM8381b1111119 = pc1.m8381b(nc1Var, oc1Var112);
                    long jM1005c11116 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var111));
                    long jM8381b2111110 = pc1.m8381b(nc1Var, oc1Var112);
                    long jM8381b2111111 = pc1.m8381b(nc1Var, ld0.f19552F);
                    long jM8381b2111112 = pc1.m8381b(nc1Var, ld0.f19561O);
                    long jM1005c11117 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19584s));
                    long jM8381b2111113 = pc1.m8381b(nc1Var, ld0.f19591z);
                    oc1 oc1Var113 = ld0.f19556J;
                    long jM8381b2111114 = pc1.m8381b(nc1Var, oc1Var113);
                    long jM8381b2111115 = pc1.m8381b(nc1Var, oc1Var113);
                    long jM1005c11118 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var113));
                    long jM8381b2111116 = pc1.m8381b(nc1Var, oc1Var113);
                    oc1 oc1Var114 = ld0.f19557K;
                    ws8 ws8Var16 = new ws8(jM8381b211117, jM8381b211118, jM1005c11111, jM8381b211119, j411119, j411119, j411119, j411119, jM8381b3114, jM8381b3115, fx8Var9, jM8381b3116, jM8381b3117, jM1005c11112, jM8381b3118, jM8381b3119, jM8381b1111110, jM1005c11113, jM8381b1111111, jM8381b1111112, jM8381b1111113, jM1005c11114, jM8381b1111114, jM8381b1111115, jM8381b1111116, jM1005c11115, jM8381b1111117, jM8381b1111118, jM8381b1111119, jM1005c11116, jM8381b2111110, jM8381b2111111, jM8381b2111112, jM1005c11117, jM8381b2111113, jM8381b2111114, jM8381b2111115, jM1005c11118, jM8381b2111116, pc1.m8381b(nc1Var, oc1Var114), pc1.m8381b(nc1Var, oc1Var114), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var114)), pc1.m8381b(nc1Var, oc1Var114));
                    nc1Var.f23594e0 = ws8Var16;
                    k93Var.m6090p(false);
                    ws8Var3 = ws8Var16;
                } else {
                    k93Var.m6065c0(-1788515437);
                    k93Var.m6090p(false);
                }
                bh1Var6 = bh1Var4;
                lx8Var3 = lx8Var9;
                u74Var3 = u74Var9;
                s74Var3 = s74Var9;
                i12 = i11;
                k78Var3 = k78VarM8320a6;
                ws8Var4 = ws8Var3;
                i13 = 1;
                px7Var3 = px7Var9;
            } else {
                lx8 lx8Var10 = (lx8) k93Var.m6078j(pw8.f28031a);
                if (i16 != 0) {
                    bh1Var4 = null;
                }
                px7 px7Var10 = ko3.f18353M;
                u74 u74Var10 = u74.f35241e;
                s74 s74Var10 = s74.f31729d;
                if (i8 != 0) {
                    z3 = false;
                }
                if (z3) {
                    i11 = 1;
                } else {
                    i11 = Integer.MAX_VALUE;
                }
                k78 k78VarM8320a7 = p78.m8320a(ld0.f19579n, k93Var);
                nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                ws8Var3 = nc1Var.f23594e0;
                if (ws8Var3 == null) {
                    k93Var.m6065c0(390452338);
                    k93Var.m6090p(false);
                    ws8Var3 = null;
                } else {
                    fx8Var = ws8Var3.f39231k;
                    k93Var.m6065c0(390452339);
                    fx8Var2 = (fx8) k93Var.m6078j(gx8.f11915a);
                    if (!z14.m12812k(fx8Var, fx8Var2)) {
                        long j4111110 = ws8Var3.f39221a;
                        long j4111111 = ws8Var3.f39222b;
                        long j4111112 = ws8Var3.f39223c;
                        long j4111113 = ws8Var3.f39224d;
                        long j4111114 = ws8Var3.f39225e;
                        long j5110 = ws8Var3.f39226f;
                        long j5111 = ws8Var3.f39227g;
                        long j5112 = ws8Var3.f39228h;
                        long j5113 = ws8Var3.f39229i;
                        long j11111110 = ws8Var3.f39230j;
                        long j11111111 = ws8Var3.f39232l;
                        long j11111112 = ws8Var3.f39233m;
                        long j11111113 = ws8Var3.f39234n;
                        long j11111114 = ws8Var3.f39235o;
                        long j11111115 = ws8Var3.f39236p;
                        long j11111116 = ws8Var3.f39237q;
                        long j11111117 = ws8Var3.f39238r;
                        long j11111118 = ws8Var3.f39239s;
                        long j11111119 = ws8Var3.f39240t;
                        long j21111110 = ws8Var3.f39241u;
                        long j21111111 = ws8Var3.f39242v;
                        long j21111112 = ws8Var3.f39243w;
                        long j21111113 = ws8Var3.f39244x;
                        long j21111114 = ws8Var3.f39245y;
                        long j21111115 = ws8Var3.f39246z;
                        long j21111116 = ws8Var3.f39204A;
                        long j21111117 = ws8Var3.f39205B;
                        long j21111118 = ws8Var3.f39206C;
                        long j21111119 = ws8Var3.f39207D;
                        long j31111110 = ws8Var3.f39208E;
                        long j31111111 = ws8Var3.f39209F;
                        long j31111112 = ws8Var3.f39210G;
                        long j31111113 = ws8Var3.f39211H;
                        long j31111114 = ws8Var3.f39212I;
                        long j31111115 = ws8Var3.f39213J;
                        long j31111116 = ws8Var3.f39214K;
                        long j31111117 = ws8Var3.f39215L;
                        long j31111118 = ws8Var3.f39216M;
                        long j31111119 = ws8Var3.f39217N;
                        long j4111115 = ws8Var3.f39218O;
                        long j4111116 = ws8Var3.f39219P;
                        long j4111117 = ws8Var3.f39220Q;
                        if (fx8Var2 == null) {
                            fx8Var3 = fx8Var;
                        } else {
                            fx8Var3 = fx8Var2;
                        }
                        ws8 ws8Var17 = new ws8(j4111110, j4111111, j4111112, j4111113, j4111114, j5110, j5111, j5112, j5113, j11111110, fx8Var3, j11111111, j11111112, j11111113, j11111114, j11111115, j11111116, j11111117, j11111118, j11111119, j21111110, j21111111, j21111112, j21111113, j21111114, j21111115, j21111116, j21111117, j21111118, j21111119, j31111110, j31111111, j31111112, j31111113, j31111114, j31111115, j31111116, j31111117, j31111118, j31111119, j4111115, j4111116, j4111117);
                        nc1Var.f23594e0 = ws8Var17;
                        ws8Var3 = ws8Var17;
                    }
                    k93Var.m6090p(false);
                }
                if (ws8Var3 == null) {
                    k93Var.m6065c0(-1788321191);
                    long jM8381b2111117 = pc1.m8381b(nc1Var, ld0.f19548B);
                    long jM8381b2111118 = pc1.m8381b(nc1Var, ld0.f19554H);
                    oc1 oc1Var115 = ld0.f19580o;
                    long jM1005c11119 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var115));
                    long jM8381b2111119 = pc1.m8381b(nc1Var, ld0.f19587v);
                    long j4111118 = bc1.f2454h;
                    long jM8381b31110 = pc1.m8381b(nc1Var, ld0.f19578m);
                    long jM8381b31111 = pc1.m8381b(nc1Var, ld0.f19586u);
                    fx8 fx8Var10 = (fx8) k93Var.m6078j(gx8.f11915a);
                    long jM8381b31112 = pc1.m8381b(nc1Var, ld0.f19551E);
                    long jM8381b31113 = pc1.m8381b(nc1Var, ld0.f19560N);
                    long jM1005c111110 = bc1.m1005c(0.12f, pc1.m8381b(nc1Var, ld0.f19583r));
                    long jM8381b31114 = pc1.m8381b(nc1Var, ld0.f19590y);
                    long jM8381b31115 = pc1.m8381b(nc1Var, ld0.f19550D);
                    long jM8381b11111110 = pc1.m8381b(nc1Var, ld0.f19559M);
                    long jM1005c111111 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19582q));
                    long jM8381b11111111 = pc1.m8381b(nc1Var, ld0.f19589x);
                    long jM8381b11111112 = pc1.m8381b(nc1Var, ld0.f19553G);
                    long jM8381b11111113 = pc1.m8381b(nc1Var, ld0.f19562P);
                    long jM1005c111112 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19585t));
                    long jM8381b11111114 = pc1.m8381b(nc1Var, ld0.f19547A);
                    long jM8381b11111115 = pc1.m8381b(nc1Var, ld0.f19549C);
                    long jM8381b11111116 = pc1.m8381b(nc1Var, ld0.f19558L);
                    long jM1005c111113 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19581p));
                    long jM8381b11111117 = pc1.m8381b(nc1Var, ld0.f19588w);
                    oc1 oc1Var116 = ld0.f19555I;
                    long jM8381b11111118 = pc1.m8381b(nc1Var, oc1Var116);
                    long jM8381b11111119 = pc1.m8381b(nc1Var, oc1Var116);
                    long jM1005c111114 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var115));
                    long jM8381b21111110 = pc1.m8381b(nc1Var, oc1Var116);
                    long jM8381b21111111 = pc1.m8381b(nc1Var, ld0.f19552F);
                    long jM8381b21111112 = pc1.m8381b(nc1Var, ld0.f19561O);
                    long jM1005c111115 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, ld0.f19584s));
                    long jM8381b21111113 = pc1.m8381b(nc1Var, ld0.f19591z);
                    oc1 oc1Var117 = ld0.f19556J;
                    long jM8381b21111114 = pc1.m8381b(nc1Var, oc1Var117);
                    long jM8381b21111115 = pc1.m8381b(nc1Var, oc1Var117);
                    long jM1005c111116 = bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var117));
                    long jM8381b21111116 = pc1.m8381b(nc1Var, oc1Var117);
                    oc1 oc1Var118 = ld0.f19557K;
                    ws8 ws8Var18 = new ws8(jM8381b2111117, jM8381b2111118, jM1005c11119, jM8381b2111119, j4111118, j4111118, j4111118, j4111118, jM8381b31110, jM8381b31111, fx8Var10, jM8381b31112, jM8381b31113, jM1005c111110, jM8381b31114, jM8381b31115, jM8381b11111110, jM1005c111111, jM8381b11111111, jM8381b11111112, jM8381b11111113, jM1005c111112, jM8381b11111114, jM8381b11111115, jM8381b11111116, jM1005c111113, jM8381b11111117, jM8381b11111118, jM8381b11111119, jM1005c111114, jM8381b21111110, jM8381b21111111, jM8381b21111112, jM1005c111115, jM8381b21111113, jM8381b21111114, jM8381b21111115, jM1005c111116, jM8381b21111116, pc1.m8381b(nc1Var, oc1Var118), pc1.m8381b(nc1Var, oc1Var118), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, oc1Var118)), pc1.m8381b(nc1Var, oc1Var118));
                    nc1Var.f23594e0 = ws8Var18;
                    k93Var.m6090p(false);
                    ws8Var3 = ws8Var18;
                } else {
                    k93Var.m6065c0(-1788515437);
                    k93Var.m6090p(false);
                }
                bh1Var6 = bh1Var4;
                lx8Var3 = lx8Var10;
                u74Var3 = u74Var10;
                s74Var3 = s74Var10;
                i12 = i11;
                k78Var3 = k78VarM8320a7;
                ws8Var4 = ws8Var3;
                i13 = 1;
                px7Var3 = px7Var10;
            }
            k93Var.m6091q();
            k93Var.m6065c0(1310000147);
            objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ee5();
                k93Var.m6083l0(objM6051Q);
            }
            ee5Var = (ee5) objM6051Q;
            z6 = false;
            k93Var.m6090p(false);
            k93Var.m6065c0(1981926178);
            jM7014c = lx8Var3.m7014c();
            if (jM7014c == 16) {
                zBooleanValue = ((Boolean) C0860x5.m11859m(ee5Var, k93Var, 0).getValue()).booleanValue();
                if (!z) {
                    jM7014c = ws8Var4.f39223c;
                } else if (zBooleanValue) {
                    jM7014c = ws8Var4.f39221a;
                } else {
                    jM7014c = ws8Var4.f39222b;
                }
                z6 = false;
            }
            long j422 = jM7014c;
            k93Var.m6090p(z6);
            k78 k78Var7 = k78Var3;
            k93Var2 = k93Var;
            yb4.m12572b(gx8.f11915a.mo1659a(ws8Var4.f39231k), e72.m2831y(1874034984, new nv5(ob5Var, bh1Var, ws8Var4, str, y73Var, z, lx8Var3.m7016e(new lx8(j422, 0L, null, null, null, 0L, null, null, 0, 0, 0L, null, 16777214)), u74Var3, s74Var3, z3, i12, i13, px7Var3, ee5Var, bh1Var6, bh1Var3, k78Var7), k93Var2), k93Var2, 56);
            int i114 = i12;
            s74Var2 = s74Var3;
            px7Var2 = px7Var3;
            i9 = i114;
            ws8Var2 = ws8Var4;
            i10 = i13;
            bh1Var5 = bh1Var6;
            k78Var2 = k78Var7;
            lx8Var2 = lx8Var3;
            z5 = z3;
            u74Var2 = u74Var3;
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
            lx8Var2 = lx8Var;
            px7Var2 = px7Var;
            s74Var2 = s74Var;
            i9 = i;
            i10 = i2;
            k78Var2 = k78Var;
            ws8Var2 = ws8Var;
            bh1Var5 = bh1Var4;
            z5 = z3;
            u74Var2 = u74Var;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ov5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i3 | 1);
                    int iM4828F2 = i15.m4828F(i4);
                    String str2 = str;
                    y73 y73Var2 = y73Var;
                    ob5 ob5Var2 = ob5Var;
                    boolean z7 = z;
                    lx8 lx8Var11 = lx8Var2;
                    bh1 bh1Var7 = bh1Var;
                    bh1 bh1Var8 = bh1Var5;
                    bh1 bh1Var9 = bh1Var3;
                    px7 px7Var11 = px7Var2;
                    u74 u74Var11 = u74Var2;
                    s74 s74Var11 = s74Var2;
                    boolean z8 = z5;
                    int i115 = i9;
                    boolean z9 = i10;
                    k78 k78Var8 = k78Var2;
                    ws8 ws8Var19 = ws8Var2;
                    int i20 = i5;
                    jt4.m5854b(str2, y73Var2, ob5Var2, z7, lx8Var11, bh1Var7, bh1Var8, bh1Var9, px7Var11, u74Var11, s74Var11, z8, i115, z9 ? 1 : 0, k78Var8, ws8Var19, (k93) obj, iM4828F, iM4828F2, i20);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:262:0x0567  */
    /* JADX WARN: Code duplicated, block: B:265:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:266:0x05a9  */
    /* JADX INFO: renamed from: c */
    public static final void m5855c(final m83 m83Var, bh1 bh1Var, bh1 bh1Var2, final bh1 bh1Var3, final bh1 bh1Var4, final bh1 bh1Var5, final bh1 bh1Var6, final boolean z, final cu8 cu8Var, final zt8 zt8Var, final zt8 zt8Var2, final zt8 zt8Var3, final y73 y73Var, final bh1 bh1Var7, bh1 bh1Var8, iw5 iw5Var, k93 k93Var, final int i, final int i2) {
        int i3;
        int i4;
        bh1 bh1Var9;
        bh1 bh1Var10;
        iw5 iw5Var2;
        bh1 bh1Var11;
        k93 k93Var2;
        float f;
        Object sv5Var;
        boolean z2;
        mx0 mx0Var;
        m83 m83Var2;
        qh1 qh1Var;
        boolean z3;
        zt8 zt8Var4;
        boolean z4;
        Object objM6051Q;
        mx0 mx0Var2 = fv7.f10109n;
        mx0 mx0Var3 = fv7.f10105j;
        k93Var.m6067d0(-401536574);
        int i5 = i & 6;
        lb5 lb5Var = lb5.f19503i;
        if (i5 == 0) {
            i3 = i | (k93Var.m6070f(lb5Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6074h(m83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6074h(bh1Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6074h(bh1Var3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= k93Var.m6074h(bh1Var4) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= k93Var.m6074h(bh1Var5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var.m6074h(bh1Var6) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var.m6072g(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= k93Var.m6070f(cu8Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | ((i2 & 8) == 0 ? k93Var.m6070f(zt8Var) : k93Var.m6074h(zt8Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? k93Var.m6070f(zt8Var2) : k93Var.m6074h(zt8Var2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? k93Var.m6070f(zt8Var3) : k93Var.m6074h(zt8Var3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6074h(y73Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= k93Var.m6074h(bh1Var7) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= k93Var.m6074h(bh1Var8) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= k93Var.m6070f(iw5Var) ? 1048576 : 524288;
        }
        int i6 = i4;
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (599187 & i6) == 599186) ? false : true)) {
            float f2 = ((gb2) k93Var.m6078j(e14.f7017c)).f10801i;
            if (Float.isNaN(f2)) {
                f2 = 0.0f;
            }
            float f3 = (f2 - b04.f1925w) / 2.0f;
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            int i7 = i6 & 14;
            boolean zM6064c = ((i6 & 7168) == 2048) | ((i3 & 234881024) == 67108864) | ((i3 & 1879048192) == 536870912) | (i7 == 4 || ((i6 & 8) != 0 && k93Var.m6070f(zt8Var))) | ((i6 & 112) == 32 || ((i6 & 64) != 0 && k93Var.m6070f(zt8Var2))) | ((i6 & 896) == 256 || ((i6 & 512) != 0 && k93Var.m6070f(zt8Var3))) | ((3670016 & i6) == 1048576) | k93Var.m6064c(f3);
            Object objM6051Q2 = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6064c || objM6051Q2 == c0769up) {
                f = f3;
                k93Var2 = k93Var;
                sv5Var = new sv5(y73Var, z, cu8Var, zt8Var, zt8Var2, zt8Var3, iw5Var, f);
                k93Var2.m6083l0(sv5Var);
            } else {
                float f4 = f3;
                sv5Var = objM6051Q2;
                f = f4;
                k93Var2 = k93Var;
            }
            sv5 sv5Var2 = (sv5) sv5Var;
            ce4 ce4Var = (ce4) k93Var2.m6078j(oj1.f25531n);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5Var);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z5 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z5) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var2, sv5Var2);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P);
            bh1Var7.mo5o(k93Var2, Integer.valueOf((i6 >> 12) & 14));
            va5 va5Var = va5.f36806i;
            if (bh1Var3 != null) {
                k93Var2.m6065c0(-832882071);
                ob5 ob5VarMo6714D = C0860x5.m11837F(lb5Var, "Leading").mo6714D(va5Var);
                s15 s15VarM9036c = qz0.m9036c(mx0Var2, false);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var2, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, qh1Var4, k93Var2);
                tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P2);
                bh1Var3.mo5o(k93Var2, Integer.valueOf((i3 >> 12) & 14));
                k93Var2.m6090p(true);
                z2 = false;
                k93Var2.m6090p(false);
            } else {
                z2 = false;
                k93Var2.m6065c0(-832636055);
                k93Var2.m6090p(false);
            }
            if (bh1Var4 != null) {
                k93Var2.m6065c0(-832593337);
                ob5 ob5VarMo6714D2 = C0860x5.m11837F(lb5Var, "Trailing").mo6714D(va5Var);
                s15 s15VarM9036c2 = qz0.m9036c(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0349: INVOKE (r1v45 's15VarM9036c2' s15) = (r16v0 ?? I:??[OBJECT, ARRAY]), (r10v8 'z2' boolean) STATIC call: qz0.c(rf, boolean):s15 A[DECLARE_VAR, MD:(rf, boolean):s15 (m)] (LINE:842) in method: jt4.c(m83, bh1, bh1, bh1, bh1, bh1, bh1, boolean, cu8, zt8, zt8, zt8, y73, bh1, bh1, iw5, k93, int, int):void, file: classes.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1682
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.jt4.m5855c(m83, bh1, bh1, bh1, bh1, bh1, bh1, boolean, cu8, zt8, zt8, zt8, y73, bh1, bh1, iw5, k93, int, int):void");
            }

            /* JADX INFO: renamed from: d */
            public static final void m5856d(w73 w73Var, float f, pa6 pa6Var, k93 k93Var, int i) {
                pa6 pa6Var2;
                pa6 pa6Var3;
                int i2;
                w73Var.getClass();
                k93Var.m6067d0(82961985);
                int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128;
                if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var.m6058Y();
                    if ((i & 1) == 0 || k93Var.m6036B()) {
                        pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                        if (pk9VarM13103a == null) {
                            fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                            return;
                        } else {
                            pa6Var3 = (pa6) x11.m11772I(fk7.m3566a(pa6.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                            i2 = i3 & (-897);
                        }
                    } else {
                        k93Var.m6056W();
                        i2 = i3 & (-897);
                        pa6Var3 = pa6Var;
                    }
                    k93Var.m6091q();
                    ef5 ef5VarM3832u = fy5.m3832u(pa6Var3.f27011c, k93Var, 0);
                    boolean zM6070f = k93Var.m6070f(pa6Var3);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new oy4(pa6Var3, (byte) 16);
                        k93Var.m6083l0(objM6051Q);
                    }
                    fy5.m3817f(pa6Var3, null, (y73) objM6051Q, k93Var, 0);
                    int i4 = i2 << 6;
                    na6.m7459c((oa6) ef5VarM3832u.getValue(), pa6Var3, w73Var, f, null, null, k93Var, oa6.f25082e | (i4 & 896) | (i4 & 7168));
                    pa6Var2 = pa6Var3;
                } else {
                    k93Var.m6056W();
                    pa6Var2 = pa6Var;
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0425lf(w73Var, f, pa6Var2, i, (byte) 2);
                }
            }

            /* JADX INFO: renamed from: e */
            public static final z37 m5857e(af9 af9Var, b47 b47Var) {
                af9Var.getClass();
                boolean z = af9Var.f716g;
                boolean z2 = af9Var.f713d;
                int iOrdinal = b47Var.ordinal();
                if (iOrdinal == 0) {
                    z37 z37Var = af9Var.f717h;
                    if (z37Var != null) {
                        return z37Var;
                    }
                    if (z2) {
                        return z ? z37.f42798k : z37.f42797j;
                    }
                    return z37.f42799l;
                }
                if (iOrdinal == 1) {
                    z37 z37Var2 = af9Var.f718i;
                    if (z37Var2 != null) {
                        return z37Var2;
                    }
                    if (z2 && af9Var.f714e) {
                        return z ? z37.f42798k : z37.f42797j;
                    }
                    return z37.f42799l;
                }
                if (iOrdinal == 2) {
                    z37 z37Var3 = af9Var.f719j;
                    if (z37Var3 == null) {
                        return af9Var.f710a ? z37.f42797j : z37.f42799l;
                    }
                    return z37Var3;
                }
                if (iOrdinal == 3) {
                    z37 z37Var4 = af9Var.f720k;
                    if (z37Var4 == null) {
                        return af9Var.f712c ? z37.f42797j : z37.f42799l;
                    }
                    return z37Var4;
                }
                if (iOrdinal != 4) {
                    fr2.m3615n();
                    return null;
                }
                z37 z37Var5 = af9Var.f721l;
                if (z37Var5 == null) {
                    return af9Var.f711b ? z37.f42797j : z37.f42799l;
                }
                return z37Var5;
            }

            /* JADX INFO: renamed from: f */
            public static final kd9 m5858f(af9 af9Var, b47 b47Var, z37 z37Var) {
                af9Var.getClass();
                if (af9Var.m288a()) {
                    int iOrdinal = b47Var.ordinal();
                    if (iOrdinal == 0) {
                        return new kd9(null, null, null, z37Var, null, null, null, null, 3967);
                    }
                    if (iOrdinal == 1) {
                        return new kd9(null, null, null, null, z37Var, null, null, null, 3839);
                    }
                    if (iOrdinal == 2) {
                        return new kd9(null, null, null, null, null, z37Var, null, null, 3583);
                    }
                    if (iOrdinal == 3) {
                        return new kd9(null, null, null, null, null, null, z37Var, null, 3071);
                    }
                    if (iOrdinal == 4) {
                        return new kd9(null, null, null, null, null, null, null, z37Var, 2047);
                    }
                    fr2.m3615n();
                    return null;
                }
                if (!m5859g(af9Var, b47Var, z37Var)) {
                    fr2.m3618q("Failed requirement.");
                    return null;
                }
                boolean z = z37Var == z37.f42797j;
                int iOrdinal2 = b47Var.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    fr2.m3619r("Presence audiences require server support");
                    return null;
                }
                if (iOrdinal2 == 2) {
                    return new kd9(Boolean.valueOf(z), null, null, null, null, null, null, null, 4094);
                }
                if (iOrdinal2 == 3) {
                    return new kd9(null, null, Boolean.valueOf(z), null, null, null, null, null, 4091);
                }
                if (iOrdinal2 == 4) {
                    return new kd9(null, Boolean.valueOf(z), null, null, null, null, null, null, 4093);
                }
                fr2.m3615n();
                return null;
            }

            /* JADX INFO: renamed from: g */
            public static final boolean m5859g(af9 af9Var, b47 b47Var, z37 z37Var) {
                af9Var.getClass();
                z37Var.getClass();
                if (!af9Var.m288a()) {
                    int iOrdinal = b47Var.ordinal();
                    if (iOrdinal != 0 && iOrdinal != 1) {
                        if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                            fr2.m3615n();
                            return false;
                        }
                        if (z37Var == z37.f42798k) {
                        }
                    }
                    return false;
                }
                return true;
            }

            /* JADX INFO: renamed from: h */
            public static final String m5860h(long j) {
                String strM7223k;
                if (j <= -999500000) {
                    strM7223k = ml1.m7223k((j - 500000000) / 1000000000, " s ", new StringBuilder());
                } else if (j <= -999500) {
                    strM7223k = ml1.m7223k((j - 500000) / 1000000, " ms", new StringBuilder());
                } else if (j <= 0) {
                    strM7223k = ml1.m7223k((j - 500) / 1000, " µs", new StringBuilder());
                } else if (j < 999500) {
                    strM7223k = ml1.m7223k((j + 500) / 1000, " µs", new StringBuilder());
                } else if (j < 999500000) {
                    strM7223k = ml1.m7223k((j + 500000) / 1000000, " ms", new StringBuilder());
                } else {
                    strM7223k = ml1.m7223k((j + 500000000) / 1000000000, " s ", new StringBuilder());
                }
                return String.format("%6s", Arrays.copyOf(new Object[]{strM7223k}, 1));
            }

            /* JADX INFO: renamed from: i */
            public static final pr3 m5861i() {
                pr3 pr3Var = f16761a;
                if (pr3Var != null) {
                    return pr3Var;
                }
                or3 or3Var = new or3("Outlined.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1Var = new vk1((byte) 14);
                vk1Var.m11052F(18.0f, 8.0f);
                vk1Var.m11048B(-1.0f);
                vk1Var.m11049C(17.0f, 6.0f);
                vk1Var.m11066y(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                vk1Var.m11055I(7.0f, 3.24f, 7.0f, 6.0f);
                vk1Var.m11061O(2.0f);
                vk1Var.m11049C(6.0f, 8.0f);
                vk1Var.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1Var.m11061O(10.0f);
                vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                vk1Var.m11048B(12.0f);
                vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                vk1Var.m11049C(20.0f, 10.0f);
                vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(9.0f, 6.0f);
                vk1Var.m11066y(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
                vk1Var.m11056J(3.0f, 1.34f, 3.0f, 3.0f);
                vk1Var.m11061O(2.0f);
                vk1Var.m11049C(9.0f, 8.0f);
                vk1Var.m11049C(9.0f, 6.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(18.0f, 20.0f);
                vk1Var.m11049C(6.0f, 20.0f);
                vk1Var.m11049C(6.0f, 10.0f);
                vk1Var.m11048B(12.0f);
                vk1Var.m11061O(10.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(12.0f, 17.0f);
                vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                vk1Var.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                vk1Var.m11056J(-2.0f, 0.9f, -2.0f, 2.0f);
                vk1Var.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                vk1Var.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                pr3 pr3VarM8125e = or3Var.m8125e();
                f16761a = pr3VarM8125e;
                return pr3VarM8125e;
            }

            /* JADX INFO: renamed from: j */
            public static final pr3 m5862j() {
                pr3 pr3Var = f16762b;
                if (pr3Var != null) {
                    return pr3Var;
                }
                or3 or3Var = new or3("Outlined.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1VarM7216d = ml1.m7216d(6.0f, 10.0f);
                vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                vk1VarM7216d.m11064w();
                vk1VarM7216d.m11052F(18.0f, 10.0f);
                vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                vk1VarM7216d.m11064w();
                vk1VarM7216d.m11052F(12.0f, 10.0f);
                vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                vk1VarM7216d.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                pr3 pr3VarM8125e = or3Var.m8125e();
                f16762b = pr3VarM8125e;
                return pr3VarM8125e;
            }

            /* JADX INFO: renamed from: k */
            public static final Object m5863k(c38 c38Var, n38 n38Var) {
                Object objM12116g = c38Var.f3627i.m12116g(n38Var);
                if (objM12116g == null) {
                    return null;
                }
                return objM12116g;
            }

            /* JADX INFO: renamed from: l */
            public static final ViewParent m5864l(View view) {
                view.getClass();
                ViewParent parent = view.getParent();
                if (parent != null) {
                    return parent;
                }
                Object tag = view.getTag(R.id.view_tree_disjoint_parent);
                if (tag instanceof ViewParent) {
                    return (ViewParent) tag;
                }
                return null;
            }

            /* JADX INFO: renamed from: m */
            public static final long m5865m(sw8 sw8Var, int i, boolean z, boolean z2) {
                fd5 fd5Var = sw8Var.f32983b;
                long j = sw8Var.f32984c;
                int iM3456d = fd5Var.m3456d(i);
                if (iM3456d >= fd5Var.f9236f) {
                    return 9205357640488583168L;
                }
                return (((long) Float.floatToRawIntBits(nv4.m7751j(sw8Var.m9953f(i, sw8Var.m9948a((!z ? !z2 : z2) ? Math.max(i + (-1), 0) : i) == sw8Var.m9957j(i)), 0.0f, (int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(nv4.m7751j(fd5Var.m3454b(iM3456d), 0.0f, (int) (j & 4294967295L)))) & 4294967295L);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x006e  */
            /* JADX WARN: Code duplicated, block: B:19:0x0074  */
            /* JADX WARN: Code duplicated, block: B:21:0x0098 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:22:0x0099  */
            /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:29:0x00be  */
            /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
            /* JADX WARN: Code duplicated, block: B:33:0x00d2  */
            /* JADX WARN: Code duplicated, block: B:35:0x00e4 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
            /* JADX WARN: Code duplicated, block: B:47:0x0106  */
            /* JADX WARN: Code duplicated, block: B:51:0x0110  */
            /* JADX WARN: Code duplicated, block: B:54:0x0119  */
            /* JADX WARN: Code duplicated, block: B:57:0x012e  */
            /* JADX WARN: Code duplicated, block: B:59:0x013b  */
            /* JADX WARN: Code duplicated, block: B:61:0x014f  */
            /* JADX WARN: Code duplicated, block: B:63:0x0155  */
            /* JADX WARN: Code duplicated, block: B:7:0x0015  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0099 -> B:23:0x009e). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            /* JADX INFO: renamed from: n */
            public static final java.lang.Object m5866n(p000.w73 r19, p000.n83 r20, p000.pn1 r21) {
                /*
                    Method dump skipped, instruction units count: 381
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.jt4.m5866n(w73, n83, pn1):java.lang.Object");
            }

            /* JADX INFO: renamed from: o */
            public static final void m5867o(Logger logger, sq8 sq8Var, yq8 yq8Var, String str) {
                logger.fine(yq8Var.f42253b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + sq8Var.f32741a);
            }

            /* JADX INFO: renamed from: p */
            public static C0950zl m5868p(String str) throws ProtocolException {
                int i;
                String strSubstring;
                boolean zM10761Y = ul8.m10761Y(str, "HTTP/1.", false);
                bb7 bb7Var = bb7.f2426k;
                bb7 bb7Var2 = bb7.f2427l;
                if (zM10761Y) {
                    i = 9;
                    if (str.length() < 9 || str.charAt(8) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                    int iCharAt = str.charAt(7) - '0';
                    if (iCharAt != 0) {
                        if (iCharAt != 1) {
                            throw new ProtocolException("Unexpected status line: ".concat(str));
                        }
                        bb7Var = bb7Var2;
                    }
                } else if (ul8.m10761Y(str, "ICY ", false)) {
                    i = 4;
                } else {
                    if (!ul8.m10761Y(str, "SOURCETABLE ", false)) {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                    i = 12;
                    bb7Var = bb7Var2;
                }
                int i2 = i + 3;
                if (str.length() < i2) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                Integer numM10762Z = ul8.m10762Z(str.substring(i, i2));
                if (numM10762Z == null) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                int iIntValue = numM10762Z.intValue();
                if (str.length() <= i2) {
                    strSubstring = "";
                } else {
                    if (str.charAt(i2) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                    strSubstring = str.substring(i + 4);
                }
                return new C0950zl(bb7Var, iIntValue, strSubstring);
            }

            /* JADX WARN: Code duplicated, block: B:114:0x02ae A[PHI: r14 r15
  0x02ae: PHI (r14v4 java.util.List) = (r14v3 java.util.List), (r14v5 java.util.List) binds: [B:100:0x0262, B:113:0x02ac] A[DONT_GENERATE, DONT_INLINE]
  0x02ae: PHI (r15v6 int) = (r15v5 int), (r15v7 int) binds: [B:100:0x0262, B:113:0x02ac] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:116:0x02b2 A[LOOP:3: B:99:0x0254->B:116:0x02b2, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:117:0x02b9  */
            /* JADX WARN: Code duplicated, block: B:176:0x03b5  */
            /* JADX WARN: Code duplicated, block: B:180:0x03bd  */
            /* JADX WARN: Code duplicated, block: B:183:0x03cd  */
            /* JADX WARN: Code duplicated, block: B:186:0x03d4  */
            /* JADX WARN: Code duplicated, block: B:188:0x03de A[LOOP:5: B:187:0x03dc->B:188:0x03de, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:197:0x0420  */
            /* JADX WARN: Code duplicated, block: B:202:0x0436  */
            /* JADX WARN: Code duplicated, block: B:227:0x02ba A[EDGE_INSN: B:227:0x02ba->B:118:0x02ba BREAK  A[LOOP:3: B:99:0x0254->B:116:0x02b2], SYNTHETIC] */
            /* JADX WARN: Instruction removed from duplicated block: B:188:0x03de, please report this as an issue */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v17, types: [boolean] */
            /* JADX WARN: Type inference failed for: r38v0 */
            /* JADX WARN: Type inference failed for: r38v1, types: [int] */
            /* JADX WARN: Type inference failed for: r38v12 */
            /* JADX WARN: Type inference failed for: r42v0, types: [android.view.ViewStructure] */
            /* JADX INFO: renamed from: q */
            public static final void m5869q(ViewStructure viewStructure, te4 te4Var, AutofillId autofillId, String str, vj7 vj7Var) {
                ?? r38;
                long j;
                long j2;
                char c;
                long j3;
                boolean zBooleanValue;
                C0319ik c0319ik;
                C0699st c0699st;
                C0210fl c0210fl;
                vz8 vz8Var;
                tr7 tr7Var;
                boolean z;
                bn1 bn1Var;
                Boolean bool;
                boolean z2;
                Integer num;
                Object obj;
                List list;
                Integer numValueOf;
                boolean z3;
                boolean z4;
                boolean z5;
                String strM1331E;
                int size;
                String str2;
                int i;
                String[] strArrM2461C;
                String[] strArrM2461C2;
                int i2;
                int i3;
                int i4;
                boolean z6;
                C0319ik c0319ik2;
                vz8 vz8Var2;
                C0699st c0699st2;
                C0210fl c0210fl2;
                tr7 tr7Var2;
                boolean z7;
                n38 n38Var = l38.f19071a;
                n38 n38Var2 = b38.f2015a;
                c38 c38VarM10254w = te4Var.m10254w();
                boolean z8 = true;
                if (c38VarM10254w != null) {
                    xe5 xe5Var = c38VarM10254w.f3627i;
                    j = 128;
                    Object[] objArr = xe5Var.f40201b;
                    Object[] objArr2 = xe5Var.f40202c;
                    long[] jArr = xe5Var.f40200a;
                    j2 = 255;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        zBooleanValue = true;
                        int i5 = 0;
                        c0319ik2 = null;
                        z = false;
                        vz8Var2 = null;
                        c0699st2 = null;
                        c0210fl2 = null;
                        bn1Var = null;
                        bool = null;
                        tr7Var2 = null;
                        z2 = false;
                        num = null;
                        obj = null;
                        c = 7;
                        while (true) {
                            long j4 = jArr[i5];
                            j3 = -9187201950435737472L;
                            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8 - ((~(i5 - length)) >>> 31);
                                int i7 = 0;
                                while (i7 < i6) {
                                    if ((j4 & 255) < 128) {
                                        int i8 = (i5 << 3) + i7;
                                        Object obj2 = objArr[i8];
                                        Object obj3 = objArr2[i8];
                                        n38 n38Var3 = (n38) obj2;
                                        if (z14.m12812k(n38Var3, l38.f19089s)) {
                                            obj3.getClass();
                                            c0319ik2 = (C0319ik) obj3;
                                        } else if (z14.m12812k(n38Var3, l38.f19071a)) {
                                            obj3.getClass();
                                            String str3 = (String) xb1.m12060k0((List) obj3);
                                            if (str3 != null) {
                                                viewStructure.setContentDescription(str3);
                                            }
                                        } else if (z14.m12812k(n38Var3, l38.f19088r)) {
                                            obj3.getClass();
                                            bn1Var = (bn1) obj3;
                                        } else if (z14.m12812k(n38Var3, l38.f19090t)) {
                                            obj3.getClass();
                                            c0210fl2 = (C0210fl) obj3;
                                        } else if (z14.m12812k(n38Var3, l38.f19058G)) {
                                            obj3.getClass();
                                            c0699st2 = (C0699st) obj3;
                                        } else if (z14.m12812k(n38Var3, l38.f19082l)) {
                                            obj3.getClass();
                                            viewStructure.setFocused(((Boolean) obj3).booleanValue());
                                        } else if (z14.m12812k(n38Var3, l38.f19069R)) {
                                            obj3.getClass();
                                            num = (Integer) obj3;
                                        } else if (z14.m12812k(n38Var3, l38.f19065N)) {
                                            z2 = z8;
                                        } else if (z14.m12812k(n38Var3, l38.f19085o)) {
                                            obj3.getClass();
                                            zBooleanValue = ((Boolean) obj3).booleanValue();
                                        } else if (z14.m12812k(n38Var3, l38.f19096z)) {
                                            obj3.getClass();
                                            tr7Var2 = (tr7) obj3;
                                        } else if (z14.m12812k(n38Var3, l38.f19062K)) {
                                            obj3.getClass();
                                            bool = (Boolean) obj3;
                                        } else if (z14.m12812k(n38Var3, l38.f19063L)) {
                                            obj3.getClass();
                                            vz8Var2 = (vz8) obj3;
                                        } else if (z14.m12812k(n38Var3, b38.f2016b)) {
                                            viewStructure.setClickable(z8);
                                        } else if (z14.m12812k(n38Var3, b38.f2017c)) {
                                            viewStructure.setLongClickable(z8);
                                        } else if (z14.m12812k(n38Var3, b38.f2037w)) {
                                            viewStructure.setFocusable(z8);
                                        } else if (z14.m12812k(n38Var3, b38.f2025k)) {
                                            z = z8;
                                        }
                                        z7 = z8;
                                        if (Build.VERSION.SDK_INT >= 34 && z14.m12812k(n38Var3, C0823w5.f38219n)) {
                                            obj = obj3;
                                        }
                                    } else {
                                        z7 = z8;
                                    }
                                    j4 >>= 8;
                                    i7++;
                                    z8 = z7;
                                }
                                z6 = z8;
                                z6 = z6;
                                if (i6 != 8) {
                                    break;
                                }
                            } else {
                                z6 = z8 ? 1 : 0;
                            }
                            if (i5 == length) {
                                break;
                            }
                            i5++;
                            z8 = z6 ? 1 : 0;
                        }
                    } else {
                        z6 = true;
                        c = 7;
                        j3 = -9187201950435737472L;
                        zBooleanValue = true;
                        c0319ik2 = null;
                        z = false;
                        vz8Var2 = null;
                        c0699st2 = null;
                        c0210fl2 = null;
                        bn1Var = null;
                        bool = null;
                        tr7Var2 = null;
                        z2 = false;
                        num = null;
                        obj = null;
                    }
                    c0319ik = c0319ik2;
                    vz8Var = vz8Var2;
                    c0699st = c0699st2;
                    c0210fl = c0210fl2;
                    tr7Var = tr7Var2;
                    r38 = z6;
                } else {
                    r38 = 1;
                    j = 128;
                    j2 = 255;
                    c = 7;
                    j3 = -9187201950435737472L;
                    zBooleanValue = true;
                    c0319ik = null;
                    c0699st = null;
                    c0210fl = null;
                    vz8Var = null;
                    tr7Var = null;
                    z = false;
                    bn1Var = null;
                    bool = null;
                    z2 = false;
                    num = null;
                    obj = null;
                }
                c38 c38VarM10254w2 = te4Var.m10254w();
                if (c38VarM10254w2 != null && c38VarM10254w2.f3629k && !c38VarM10254w2.f3630l) {
                    c38VarM10254w2 = c38VarM10254w2.m1516c();
                    pe5 pe5Var = new pe5(((kf5) ((ne5) te4Var.m10245n()).f23723j).f17778k);
                    pe5Var.m8395c(te4Var.m10245n());
                    while (pe5Var.m8402j()) {
                        te4 te4Var2 = (te4) pe5Var.m8404l(pe5Var.f27194b - 1);
                        c38 c38VarM10254w3 = te4Var2.m10254w();
                        if (c38VarM10254w3 != null && !c38VarM10254w3.f3629k) {
                            c38VarM10254w2.m1518g(c38VarM10254w3);
                            if (!c38VarM10254w3.f3630l) {
                                pe5Var.m8395c(te4Var2.m10245n());
                            }
                        }
                    }
                }
                if (c38VarM10254w2 != null) {
                    xe5 xe5Var2 = c38VarM10254w2.f3627i;
                    Object[] objArr3 = xe5Var2.f40201b;
                    Object[] objArr4 = xe5Var2.f40202c;
                    long[] jArr2 = xe5Var2.f40200a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i9 = 8;
                        list = null;
                        int i10 = 0;
                        while (true) {
                            long j5 = jArr2[i10];
                            long[] jArr3 = jArr2;
                            Object[] objArr5 = objArr3;
                            if ((((~j5) << c) & j5 & j3) == j3) {
                                i2 = i10;
                                if (i2 != length2) {
                                    break;
                                    break;
                                } else {
                                    i10 = i2 + 1;
                                    objArr3 = objArr5;
                                    jArr2 = jArr3;
                                }
                            } else {
                                int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                int i12 = 0;
                                while (i12 < i11) {
                                    if ((j5 & j2) < j) {
                                        int i13 = (i10 << 3) + i12;
                                        Object obj4 = objArr5[i13];
                                        Object obj5 = objArr4[i13];
                                        i4 = i9;
                                        n38 n38Var4 = (n38) obj4;
                                        i3 = i12;
                                        if (z14.m12812k(n38Var4, l38.f19080j)) {
                                            viewStructure.setEnabled(false);
                                        } else if (z14.m12812k(n38Var4, l38.f19054C)) {
                                            obj5.getClass();
                                            list = (List) obj5;
                                        }
                                    } else {
                                        i3 = i12;
                                        i4 = i9;
                                    }
                                    j5 >>= i4;
                                    i12 = i3 + 1;
                                    i9 = i4;
                                }
                                if (i11 != i9) {
                                    break;
                                }
                                i2 = i10;
                                if (i2 != length2) {
                                    break;
                                }
                                i10 = i2 + 1;
                                objArr3 = objArr5;
                                jArr2 = jArr3;
                            }
                        }
                    } else {
                        list = null;
                    }
                } else {
                    list = null;
                }
                Integer numValueOf2 = Integer.valueOf(te4Var.f33841j);
                if (te4Var.m10252u() == null) {
                    numValueOf2 = null;
                }
                int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
                viewStructure.setAutofillId(autofillId, iIntValue);
                viewStructure.setId(iIntValue, str, null, null);
                if (c0319ik != null) {
                    numValueOf = Integer.valueOf(c0319ik.f14698a);
                } else if (z) {
                    numValueOf = Integer.valueOf((int) r38);
                } else {
                    numValueOf = vz8Var != null ? 2 : null;
                }
                if (numValueOf != null) {
                    viewStructure.setAutofillType(numValueOf.intValue());
                }
                if (c0699st != null) {
                    viewStructure.setAutofillValue(AutofillValue.forText(kg3.m6279P(c0699st.f32825j)));
                }
                if (c0210fl != null) {
                    viewStructure.setAutofillValue(c0210fl.f9544a);
                }
                if (bn1Var != null && (strArrM2461C2 = ds7.m2461C(bn1Var)) != null) {
                    viewStructure.setAutofillHints(strArrM2461C2);
                }
                te4 te4Var3 = (te4) vj7Var.f37181a.m7396b(te4Var.f33841j);
                if (te4Var3 != null && te4Var3.f33846o != -4) {
                    C0950zl c0950zl = vj7Var.f37183c;
                    int iM11039d = vj7Var.m11039d(te4Var3);
                    long[] jArr4 = (long[]) c0950zl.f43517k;
                    long j6 = jArr4[iM11039d];
                    long j7 = jArr4[iM11039d + 1];
                    int i14 = (int) (j6 >> 32);
                    int i15 = (int) j6;
                    viewStructure.setDimens(i14, i15, 0, 0, ((int) (j7 >> 32)) - i14, ((int) j7) - i15);
                }
                if (bool != null) {
                    viewStructure.setSelected(bool.booleanValue());
                }
                if (vz8Var != null) {
                    viewStructure.setCheckable(r38);
                    viewStructure.setChecked(vz8Var == vz8.f37858i);
                } else if (bool != null && (tr7Var == null || tr7Var.f34579a != 4)) {
                    viewStructure.setCheckable(true);
                    viewStructure.setChecked(bool.booleanValue());
                }
                bn1.f2960a.getClass();
                String[] strArrM2461C3 = ds7.m2461C(xm1.f40590b);
                strArrM2461C3.getClass();
                if (strArrM2461C3.length == 0) {
                    px7.m8571h("Array is empty.");
                    return;
                }
                String str4 = strArrM2461C3[0];
                if (bn1Var != null && (strArrM2461C = ds7.m2461C(bn1Var)) != null) {
                    boolean zM9097l = r00.m9097l(strArrM2461C, str4);
                    z3 = true;
                    boolean z9 = zM9097l;
                    if (!z2 || z9) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                    if (!z4 || zBooleanValue) {
                        z5 = z3;
                    } else {
                        z5 = false;
                    }
                    viewStructure.setDataIsSensitive(z5);
                    viewStructure.setVisibility(((im5) te4Var.f33828N.f13142e).m5184s1() ? 4 : 0);
                    if (list != null) {
                        size = list.size();
                        str2 = "";
                        for (i = 0; i < size; i++) {
                            str2 = ((Object) str2) + ((C0699st) list.get(i)).f32825j + "\n";
                        }
                        viewStructure.setText(str2);
                        viewStructure.setClassName("android.widget.TextView");
                    }
                    if (((ne5) te4Var.m10245n()).isEmpty() && tr7Var != null && (strM1331E = bv4.m1331E(tr7Var.f34579a)) != null) {
                        viewStructure.setClassName(strM1331E);
                    }
                    if (z) {
                        viewStructure.setClassName("android.widget.EditText");
                        if (Build.VERSION.SDK_INT >= 28 && num != null) {
                            viewStructure.setMaxTextLength(num.intValue());
                        }
                        if (z4) {
                            viewStructure.setInputType(129);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 35 || obj == null) {
                    }
                    px7.m8567c();
                    return;
                }
                z3 = true;
                if (z2) {
                    z4 = z3;
                } else {
                    z4 = z3;
                }
                if (z4) {
                    z5 = z3;
                } else {
                    z5 = z3;
                }
                viewStructure.setDataIsSensitive(z5);
                viewStructure.setVisibility(((im5) te4Var.f33828N.f13142e).m5184s1() ? 4 : 0);
                if (list != null) {
                    size = list.size();
                    str2 = "";
                    while (i < size) {
                        str2 = ((Object) str2) + ((C0699st) list.get(i)).f32825j + "\n";
                    }
                    viewStructure.setText(str2);
                    viewStructure.setClassName("android.widget.TextView");
                }
                if (((ne5) te4Var.m10245n()).isEmpty()) {
                    viewStructure.setClassName(strM1331E);
                }
                if (z) {
                    viewStructure.setClassName("android.widget.EditText");
                    if (Build.VERSION.SDK_INT >= 28) {
                        viewStructure.setMaxTextLength(num.intValue());
                    }
                    if (z4) {
                        viewStructure.setInputType(129);
                    }
                }
                if (Build.VERSION.SDK_INT >= 35) {
                }
            }

            /* JADX INFO: renamed from: r */
            public static final Object m5870r(qn4 qn4Var, en4 en4Var, m83 m83Var, zo8 zo8Var) {
                Object objM5370t;
                if (en4Var != en4.f8024j) {
                    return (qn4Var.f29073h == en4.f8023i || (objM5370t = iz1.m5370t(new rh6(qn4Var, en4Var, m83Var, null, (byte) 8), zo8Var)) != ap1.f1423i) ? dc9.f5870a : objM5370t;
                }
                fr2.m3618q("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
                return null;
            }

            /* JADX INFO: renamed from: s */
            public static final void m5871s(y73 y73Var, k93 k93Var, int i) {
                k93Var.m6067d0(505499498);
                if (k93Var.m6053T(i & 1, (i & 3) != 2)) {
                    db8 db8Var = new db8(y73Var);
                    AtomicReference atomicReference = ab8.f473a;
                    Object obj = atomicReference.get();
                    if (obj instanceof ff7) {
                        bb8 bb8Var = cb8.f4047a;
                        if (((ff7) obj).f9312a.f6058b.f43759e.f39193a.get(cb8.f4048b) != null) {
                            fr2.m3619r("The singleton image loader has already been created. This indicates that 'setSafe' is being called after the first 'get' call. Ensure that 'setSafe' is called before any Coil API usages (e.g. `load`, `AsyncImage`, `rememberAsyncImagePainter`, etc.).");
                            return;
                        }
                    } else {
                        while (!atomicReference.compareAndSet(obj, db8Var) && atomicReference.get() == obj) {
                        }
                    }
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new rf4(y73Var, i);
                }
            }

            /* JADX WARN: Code duplicated, block: B:36:0x0074 A[EDGE_INSN: B:36:0x0074->B:38:0x007a BREAK  A[LOOP:0: B:12:0x0025->B:49:0x0025]] */
            /* JADX INFO: renamed from: t */
            public static final k59 m5872t(List list, sa6 sa6Var, s96 s96Var) {
                String str;
                String str2;
                list.getClass();
                sa6Var.getClass();
                j39 j39VarM9709c = sa6Var.m9709c();
                k59 k59Var = k59.f17346i;
                if (j39VarM9709c == null) {
                    return k59Var;
                }
                String str3 = j39VarM9709c.f15651a;
                if (!nl8.m7654p0(str3)) {
                    boolean zM12812k = true;
                    if (s96Var != null) {
                        boolean z = s96Var instanceof r96;
                        s96 s96Var2 = sa6Var.f32015i;
                        if (z) {
                            r96 r96Var = s96Var2 instanceof r96 ? (r96) s96Var2 : null;
                            if (r96Var == null) {
                                zM12812k = false;
                                break;
                            }
                            r96 r96Var2 = (r96) s96Var;
                            if (!z14.m12812k(r96Var.f30179a, r96Var2.f30179a) || r96Var.f30180b != r96Var2.f30180b || ((str = r96Var.f30181c) != null && (str2 = r96Var2.f30181c) != null && !str.equals(str2))) {
                                zM12812k = false;
                                break;
                            }
                        } else {
                            zM12812k = z14.m12812k(s96Var2, s96Var);
                        }
                    } else if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zM12812k = false;
                                break;
                            }
                            j39 j39Var = (j39) it.next();
                            if (z14.m12812k(j39Var.f15651a, str3) && z14.m12812k(j39Var.f15652b, j39VarM9709c.f15652b)) {
                                break;
                            }
                        }
                    } else {
                        zM12812k = false;
                        break;
                    }
                    if (zM12812k) {
                        return sa6Var.f32011e ? k59.f17347j : k59.f17348k;
                    }
                }
                return k59Var;
            }

            /* JADX INFO: renamed from: u */
            public static final double m5873u(long j) {
                return ((j >>> 11) * 2048.0d) + (j & 2047);
            }

            /* JADX INFO: renamed from: v */
            public static final String m5874v(int i, long j) {
                if (j >= 0) {
                    vv6.m11125k(i);
                    String string = Long.toString(j, i);
                    string.getClass();
                    return string;
                }
                long j2 = i;
                long j3 = ((j >>> 1) / j2) << 1;
                long j4 = j - (j3 * j2);
                if (j4 >= j2) {
                    j4 -= j2;
                    j3++;
                }
                vv6.m11125k(i);
                String string2 = Long.toString(j3, i);
                string2.getClass();
                vv6.m11125k(i);
                String string3 = Long.toString(j4, i);
                string3.getClass();
                return string2.concat(string3);
            }

            /* JADX INFO: renamed from: w */
            public static void m5875w(Parcel parcel, int i, Bundle bundle) {
                if (bundle == null) {
                    return;
                }
                int iM5849E = m5849E(parcel, i);
                parcel.writeBundle(bundle);
                m5850F(parcel, iM5849E);
            }

            /* JADX INFO: renamed from: x */
            public static void m5876x(Parcel parcel, int i, byte[] bArr) {
                if (bArr == null) {
                    return;
                }
                int iM5849E = m5849E(parcel, i);
                parcel.writeByteArray(bArr);
                m5850F(parcel, iM5849E);
            }

            /* JADX INFO: renamed from: y */
            public static void m5877y(Parcel parcel, int i, Parcelable parcelable, int i2) {
                if (parcelable == null) {
                    return;
                }
                int iM5849E = m5849E(parcel, i);
                parcelable.writeToParcel(parcel, i2);
                m5850F(parcel, iM5849E);
            }

            /* JADX INFO: renamed from: z */
            public static void m5878z(Parcel parcel, int i, String str) {
                if (str == null) {
                    return;
                }
                int iM5849E = m5849E(parcel, i);
                parcel.writeString(str);
                m5850F(parcel, iM5849E);
            }
        }
