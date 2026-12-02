package p000;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: zt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0958zt implements InterfaceC0927yz, b00, h41, po1, um1, hb7, zm3, oe3, gp1, l56, l87 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43873i;

    public /* synthetic */ C0958zt(byte b) {
        this.f43873i = b;
    }

    /* JADX INFO: renamed from: A */
    public static oo4 m13104A(ox5[] ox5VarArr, long j, long j2) {
        ArrayList arrayList = new ArrayList(ox5VarArr.length);
        for (ox5 ox5Var : ox5VarArr) {
            bc1 bc1Var = (bc1) ox5Var.f26457j;
            long j3 = bc1Var.f2457a;
            arrayList.add(bc1Var);
        }
        ArrayList arrayList2 = new ArrayList(ox5VarArr.length);
        for (ox5 ox5Var2 : ox5VarArr) {
            arrayList2.add(Float.valueOf(((Number) ox5Var2.f26456i).floatValue()));
        }
        return new oo4(arrayList, arrayList2, j, j2, 0);
    }

    /* JADX INFO: renamed from: B */
    public static yd7 m13105B(List list, long j, float f, int i) {
        if ((i & 2) != 0) {
            j = 9205357640488583168L;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        return new yd7(list, null, j2, f, 0);
    }

    /* JADX INFO: renamed from: C */
    public static yd7 m13106C(ox5[] ox5VarArr, long j, float f) {
        ArrayList arrayList = new ArrayList(ox5VarArr.length);
        for (ox5 ox5Var : ox5VarArr) {
            bc1 bc1Var = (bc1) ox5Var.f26457j;
            long j2 = bc1Var.f2457a;
            arrayList.add(bc1Var);
        }
        ArrayList arrayList2 = new ArrayList(ox5VarArr.length);
        for (ox5 ox5Var2 : ox5VarArr) {
            arrayList2.add(Float.valueOf(((Number) ox5Var2.f26456i).floatValue()));
        }
        return new yd7(arrayList, arrayList2, j, f, 0);
    }

    /* JADX INFO: renamed from: D */
    public static void m13107D(ResultReceiver resultReceiver, String str, String str2) {
        resultReceiver.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
    }

    /* JADX INFO: renamed from: E */
    public static oo4 m13108E(ox5[] ox5VarArr, float f, int i) {
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        return m13104A((ox5[]) Arrays.copyOf(ox5VarArr, ox5VarArr.length), ((long) Float.floatToRawIntBits(0.0f)) & 4294967295L, ((long) Float.floatToRawIntBits(f)) & 4294967295L);
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList m13109m(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((bb7) obj) != bb7.f2426k) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((bb7) obj2).f2434i);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m13110p(List list) {
        s01 s01Var = new s01();
        ArrayList arrayListM13109m = m13109m(list);
        int size = arrayListM13109m.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM13109m.get(i);
            i++;
            String str = (String) obj;
            s01Var.m9466Z(str.length());
            s01Var.m9471e0(str);
        }
        return s01Var.m9480t(s01Var.f31374j);
    }

    /* JADX INFO: renamed from: q */
    public static Typeface m13111q(String str, p13 p13Var, int i) {
        if (i == 0 && z14.m12812k(p13Var, p13.f26601m) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iM11931F = C0863x8.m11931F(p13Var, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iM11931F) : Typeface.create(str, iM11931F);
    }

    /* JADX INFO: renamed from: r */
    public static a04 m13112r(long j) {
        long j2 = j / 1000;
        if ((j ^ 1000) < 0 && j2 * 1000 != j) {
            j2--;
        }
        long j3 = j % 1000;
        int i = (int) ((j3 + ((((j3 ^ 1000) & ((-j3) | j3)) >> 63) & 1000)) * 1000000);
        if (j2 < -31557014167219200L) {
            return a04.f11k;
        }
        return j2 > 31556889864403199L ? a04.f12l : m13113s(j2, i);
    }

    /* JADX INFO: renamed from: s */
    public static a04 m13113s(long j, long j2) {
        long j3 = j2 / 1000000000;
        if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
            j3--;
        }
        long j4 = j + j3;
        if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
            return j > 0 ? a04.f12l : a04.f11k;
        }
        if (j4 < -31557014167219200L) {
            return a04.f11k;
        }
        if (j4 > 31556889864403199L) {
            return a04.f12l;
        }
        long j5 = j2 % 1000000000;
        return new a04(j4, (int) (j5 + ((((j5 ^ 1000000000) & ((-j5) | j5)) >> 63) & 1000000000)));
    }

    /* JADX INFO: renamed from: t */
    public static bb7 m13114t(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return bb7.f2426k;
        }
        if (str.equals("http/1.1")) {
            return bb7.f2427l;
        }
        if (str.equals("h2_prior_knowledge")) {
            return bb7.f2430o;
        }
        if (str.equals("h2")) {
            return bb7.f2429n;
        }
        if (str.equals("spdy/3.1")) {
            return bb7.f2428m;
        }
        if (str.equals("quic")) {
            return bb7.f2431p;
        }
        if (ul8.m10761Y(str, "h3", false)) {
            return bb7.f2432q;
        }
        bf2.m1141l("Unexpected protocol: ".concat(str));
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static fa3 m13115u(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1567968963) {
                if (iHashCode != -154594663) {
                    if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new ea3(str2, (byte) 4);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new ea3(str2, (byte) 1);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new ba3(str2);
            }
        }
        return new ea3(str2, (byte) 3);
    }

    /* JADX INFO: renamed from: v */
    public static oo4 m13116v(ox5[] ox5VarArr) {
        return m13104A((ox5[]) Arrays.copyOf(ox5VarArr, ox5VarArr.length), ((long) Float.floatToRawIntBits(0.0f)) << 32, ((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32);
    }

    /* JADX INFO: renamed from: w */
    public static long m13117w(float f, float f2, float f3) {
        int i = bc1.f2456j;
        ir7 ir7Var = sc1.f32081e;
        if (0.0f > f || f > 360.0f || 0.0f > f2 || f2 > 1.0f || 0.0f > f3 || f3 > 1.0f) {
            StringBuilder sbM7227o = ml1.m7227o("HSL (", f, ", ", f2, ", ");
            sbM7227o.append(f3);
            sbM7227o.append(") must be in range (0..360, 0..1, 0..1)");
            ry3.m9449a(sbM7227o.toString());
        }
        return jo7.m5798e(m13118x(0, f, f2, f3), m13118x(8, f, f2, f3), m13118x(4, f, f2, f3), 1.0f, ir7Var);
    }

    /* JADX INFO: renamed from: x */
    public static float m13118x(int i, float f, float f2, float f3) {
        float f4 = ((f / 30.0f) + i) % 12.0f;
        return f3 - (Math.max(-1.0f, Math.min(f4 - 3.0f, Math.min(9.0f - f4, 1.0f))) * (Math.min(f3, 1.0f - f3) * f2));
    }

    /* JADX INFO: renamed from: y */
    public static long m13119y(float f, float f2, float f3) {
        int i = bc1.f2456j;
        ir7 ir7Var = sc1.f32081e;
        if (0.0f > f || f > 360.0f || 0.0f > f2 || f2 > 1.0f || 0.0f > f3 || f3 > 1.0f) {
            StringBuilder sbM7227o = ml1.m7227o("HSV (", f, ", ", f2, ", ");
            sbM7227o.append(f3);
            sbM7227o.append(") must be in range (0..360, 0..1, 0..1)");
            ry3.m9449a(sbM7227o.toString());
        }
        return jo7.m5798e(m13120z(5, f, f2, f3), m13120z(3, f, f2, f3), m13120z(1, f, f2, f3), 1.0f, ir7Var);
    }

    /* JADX INFO: renamed from: z */
    public static float m13120z(int i, float f, float f2, float f3) {
        float f4 = ((f / 60.0f) + i) % 6.0f;
        return f3 - (Math.max(0.0f, Math.min(f4, Math.min(4.0f - f4, 1.0f))) * (f2 * f3));
    }

    @Override // p000.InterfaceC0927yz, p000.b00
    /* JADX INFO: renamed from: a */
    public final float mo734a() {
        return 0.0f;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: b */
    public final boolean mo7991b(hb8 hb8Var) {
        w82 w82Var = hb8Var.f12502a;
        if ((w82Var instanceof u82 ? ((u82) w82Var).f35270a : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        w82 w82Var2 = hb8Var.f12503b;
        return (w82Var2 instanceof u82 ? ((u82) w82Var2).f35270a : Integer.MAX_VALUE) > 100;
    }

    @Override // p000.h41
    /* JADX INFO: renamed from: c */
    public final byte[] mo4379c(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // p000.um1
    /* JADX INFO: renamed from: d */
    public final long mo5888d(long j, long j2) {
        switch (this.f43873i) {
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
                return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
            default:
                if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                    return 4575657222473777152L;
                }
                float fM11126l = vv6.m11126l(j, j2);
                return (((long) Float.floatToRawIntBits(fM11126l)) << 32) | (((long) Float.floatToRawIntBits(fM11126l)) & 4294967295L);
        }
    }

    @Override // p000.l87
    /* JADX INFO: renamed from: e */
    public final void mo2115e(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // p000.l56
    /* JADX INFO: renamed from: f */
    public final Typeface mo6539f(p13 p13Var, int i) {
        return m13111q(null, p13Var, i);
    }

    @Override // p000.hb7
    public final Object get() {
        return new cv7(Executors.newSingleThreadExecutor(), (byte) 0);
    }

    @Override // p000.zm3
    public final i90 getKey() {
        return zo3.f43681c;
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: h */
    public final void mo6320h(Object obj, km3 km3Var) {
        zo3 zo3Var = (zo3) obj;
        zo3Var.getClass();
        km3Var.f18267l.m99g(bo3.f3012m, new yo3(zo3Var, km3Var, null));
    }

    @Override // p000.InterfaceC0927yz
    /* JADX INFO: renamed from: i */
    public final void mo6875i(e42 e42Var, int i, int[] iArr, ce4 ce4Var, int[] iArr2) {
        if (ce4Var == ce4.f4130i) {
            r00.m9073Y(i, iArr, iArr2, false);
        } else {
            r00.m9073Y(i, iArr, iArr2, true);
        }
    }

    @Override // p000.l87
    /* JADX INFO: renamed from: j */
    public final void mo2119j() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p000.l56
    /* JADX INFO: renamed from: k */
    public final Typeface mo6540k(x93 x93Var, p13 p13Var, int i) {
        String strConcat = x93Var.f39979n;
        int i2 = p13Var.f26607i / 100;
        if (i2 >= 0 && i2 < 2) {
            strConcat = strConcat.concat("-thin");
        } else if (2 <= i2 && i2 < 4) {
            strConcat = strConcat.concat("-light");
        } else if (i2 != 4) {
            if (i2 == 5) {
                strConcat = strConcat.concat("-medium");
            } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                strConcat = strConcat.concat("-black");
            }
        }
        Typeface typeface = null;
        if (strConcat.length() != 0) {
            Typeface typefaceM13111q = m13111q(strConcat, p13Var, i);
            if (!z14.m12812k(typefaceM13111q, Typeface.create(Typeface.DEFAULT, C0863x8.m11931F(p13Var, i))) && !z14.m12812k(typefaceM13111q, m13111q(null, p13Var, i))) {
                typeface = typefaceM13111q;
            }
        }
        return typeface == null ? m13111q(x93Var.f39979n, p13Var, i) : typeface;
    }

    @Override // p000.oe3
    /* JADX INFO: renamed from: l */
    public final boolean mo7992l() {
        boolean z;
        synchronized (wt2.f39267a) {
            int i = wt2.f39269c;
            wt2.f39269c = i + 1;
            if (i >= 30 || SystemClock.uptimeMillis() > wt2.f39270d + 30000) {
                wt2.f39269c = 0;
                wt2.f39270d = SystemClock.uptimeMillis();
                String[] list = wt2.f39268b.list();
                if (list == null) {
                    list = new String[0];
                }
                wt2.f39271e = list.length < 800;
            }
            z = wt2.f39271e;
        }
        return z;
    }

    @Override // p000.zm3
    /* JADX INFO: renamed from: n */
    public final Object mo6321n(y73 y73Var) {
        y73Var.mo37c(new C0769up((byte) 17));
        return new zo3();
    }

    @Override // p000.b00
    /* JADX INFO: renamed from: o */
    public final void mo735o(e42 e42Var, int i, int[] iArr, int[] iArr2) {
        r00.m9073Y(i, iArr, iArr2, false);
    }

    public final String toString() {
        switch (this.f43873i) {
            case 1:
                return "Arrangement#Center";
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    @Override // p000.gp1
    /* JADX INFO: renamed from: g */
    public final Object mo4221g(fp1 fp1Var) throws fp1 {
        throw fp1Var;
    }
}
