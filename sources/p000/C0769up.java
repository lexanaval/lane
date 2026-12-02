package p000;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: up */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0769up implements e32, InterfaceC0927yz, b00, c79, um1, za1, po1, vp3, wq5, l56, l87 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35971i;

    public /* synthetic */ C0769up(byte b) {
        this.f35971i = b;
    }

    /* JADX INFO: renamed from: n */
    public static bi5 m10775n(uu1 uu1Var, qi5 qi5Var, Bundle bundle, en4 en4Var, ji5 ji5Var) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        qi5Var.getClass();
        en4Var.getClass();
        return new bi5(uu1Var, qi5Var, bundle, en4Var, ji5Var, string, null);
    }

    /* JADX INFO: renamed from: p */
    public static Typeface m10776p(String str, p13 p13Var, int i) {
        if (i == 0 && z14.m12812k(p13Var, p13.f26601m) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        if (i == 0 && z14.m12812k(p13Var, p13.f26604p) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), p13Var.f26607i, i == 1);
    }

    /* JADX INFO: renamed from: q */
    public static qt7 m10777q(C0769up c0769up, List list, int i, int i2) {
        long j;
        char c;
        List listM13034m;
        char c2;
        int i3 = 0;
        float f = 360.0f;
        long j2 = 4539628425446424576L;
        if ((i2 & 8) == 0) {
            bp4 bp4VarM13037p = zl5.m13037p();
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                c15 c15Var = (c15) list.get(i4);
                C0769up c0769up2 = d15.f5344a;
                long jM7694f = nq5.m7694f(c15Var.f3532a, 4539628425446424576L);
                arrayList.add(Float.valueOf((((float) Math.atan2(Float.intBitsToFloat((int) (jM7694f & 4294967295L)), Float.intBitsToFloat((int) (jM7694f >> 32)))) * 180.0f) / 3.1415927f));
            }
            char c3 = ' ';
            j = 4294967295L;
            ArrayList arrayList2 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i5 = 0; i5 < size2; i5++) {
                arrayList2.add(Float.valueOf(nq5.m7692d(nq5.m7694f(((c15) list.get(i5)).f3532a, 4539628425446424576L))));
            }
            int i6 = i << 1;
            float f2 = 360.0f / i6;
            int i7 = 0;
            while (i7 < i6) {
                Iterator it = zl5.m13045x(list).iterator();
                while (((r04) it).f29677k) {
                    int iNextInt = ((l04) it).nextInt();
                    int i8 = i7 % 2;
                    if (i8 != 0) {
                        iNextInt = (list.size() - 1) - iNextInt;
                    }
                    if (iNextInt > 0 || i8 == 0) {
                        C0769up c0769up3 = d15.f5344a;
                        double dFloatValue = (((i7 * f2) + (i8 == 0 ? ((Number) arrayList.get(iNextInt)).floatValue() : (((Number) arrayList.get(i3)).floatValue() * 2.0f) + (f2 - ((Number) arrayList.get(iNextInt)).floatValue()))) / 360.0f) * 2.0f * 3.1415927f;
                        c2 = c3;
                        bp4VarM13037p.add(new c15(nq5.m7695g(nq5.m7696h(((Number) arrayList2.get(iNextInt)).floatValue(), (((long) Float.floatToRawIntBits((float) Math.cos(dFloatValue))) << c2) | (((long) Float.floatToRawIntBits((float) Math.sin(dFloatValue))) & 4294967295L)), 4539628425446424576L), ((c15) list.get(iNextInt)).f3533b));
                    } else {
                        c2 = c3;
                    }
                    c3 = c2;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            c = c3;
            listM13034m = zl5.m13034m(bp4VarM13037p);
        } else {
            j = 4294967295L;
            c = ' ';
            int size3 = list.size();
            s04 s04VarM7740D = nv4.m7740D(0, size3 * i);
            ArrayList arrayList3 = new ArrayList(yb1.m12566V(s04VarM7740D, 10));
            Iterator it2 = s04VarM7740D.iterator();
            while (((r04) it2).f29677k) {
                int iNextInt2 = ((l04) it2).nextInt();
                C0769up c0769up4 = d15.f5344a;
                int i9 = iNextInt2 % size3;
                long jM7694f2 = nq5.m7694f(((c15) list.get(i9)).f3532a, j2);
                int i10 = (int) (jM7694f2 >> 32);
                ArrayList arrayList4 = arrayList3;
                double d = ((((iNextInt2 / size3) * f) / i) / f) * 2.0f * 3.1415927f;
                int i11 = (int) (jM7694f2 & 4294967295L);
                arrayList4.add(new c15(nq5.m7695g((((long) Float.floatToRawIntBits((Float.intBitsToFloat(i10) * ((float) Math.cos(d))) - (Float.intBitsToFloat(i11) * ((float) Math.sin(d))))) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat(i11) * ((float) Math.cos(d))) + (Float.intBitsToFloat(i10) * ((float) Math.sin(d))))) & 4294967295L), 4539628425446424576L), ((c15) list.get(i9)).f3533b));
                j2 = 4539628425446424576L;
                arrayList3 = arrayList4;
                f = 360.0f;
            }
            listM13034m = arrayList3;
        }
        int size4 = listM13034m.size() << 1;
        float[] fArr = new float[size4];
        for (int i12 = 0; i12 < size4; i12++) {
            long j3 = ((c15) listM13034m.get(i12 / 2)).f3532a;
            fArr[i12] = Float.intBitsToFloat((int) (i12 % 2 == 0 ? j3 >> c : j3 & j));
        }
        bp4 bp4VarM13037p2 = zl5.m13037p();
        Iterator it3 = listM13034m.iterator();
        while (it3.hasNext()) {
            bp4VarM13037p2.add(((c15) it3.next()).f3533b);
        }
        return y95.m12529g(fArr, mo1.f22541b, zl5.m13034m(bp4VarM13037p2), Float.intBitsToFloat(1056964608), Float.intBitsToFloat(1056964608));
    }

    /* JADX INFO: renamed from: r */
    public static k41 m10778r(String str) {
        if (str.length() % 2 != 0) {
            fr2.m3611j("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i << 1;
            bArr[i] = (byte) (mr9.m7307o(str.charAt(i2 + 1)) + (mr9.m7307o(str.charAt(i2)) << 4));
        }
        return new k41(bArr);
    }

    /* JADX INFO: renamed from: s */
    public static k41 m10779s(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(z81.f43002a);
        bytes.getClass();
        k41 k41Var = new k41(bytes);
        k41Var.f17261k = str;
        return k41Var;
    }

    /* JADX INFO: renamed from: x */
    public static m91 m10780x(String str) {
        m91 m91Var = new m91(str);
        m91.f21043d.put(str, m91Var);
        return m91Var;
    }

    /* JADX INFO: renamed from: y */
    public static k41 m10781y(byte[] bArr) {
        int length = bArr.length;
        bArr.getClass();
        ni0.m7575w(bArr.length, 0L, length);
        return new k41(r00.m9120y(bArr, 0, length));
    }

    @Override // p000.InterfaceC0927yz, p000.b00
    /* JADX INFO: renamed from: a */
    public final float mo734a() {
        return 0.0f;
    }

    @Override // p000.e32
    /* JADX INFO: renamed from: b */
    public final boolean mo2179b(SSLSocket sSLSocket) {
        return ul8.m10761Y(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // p000.um1
    /* JADX INFO: renamed from: d */
    public final long mo5888d(long j, long j2) {
        switch (this.f35971i) {
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
                return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
            default:
                float fM11126l = vv6.m11126l(j, j2);
                return (((long) Float.floatToRawIntBits(fM11126l)) << 32) | (((long) Float.floatToRawIntBits(fM11126l)) & 4294967295L);
        }
    }

    @Override // p000.l56
    /* JADX INFO: renamed from: f */
    public final Typeface mo6539f(p13 p13Var, int i) {
        return m10776p(null, p13Var, i);
    }

    @Override // p000.vp3
    /* JADX INFO: renamed from: g */
    public final qt4 mo5766g(String str) {
        return yf5.f41814i;
    }

    @Override // p000.e32
    /* JADX INFO: renamed from: h */
    public final ke8 mo2180h(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new C0806vp(superclass);
    }

    @Override // p000.InterfaceC0927yz
    /* JADX INFO: renamed from: i */
    public final void mo6875i(e42 e42Var, int i, int[] iArr, ce4 ce4Var, int[] iArr2) {
        if (ce4Var == ce4.f4130i) {
            r00.m9080c0(i, iArr, iArr2, false);
        } else {
            r00.m9080c0(i, iArr, iArr2, true);
        }
    }

    @Override // p000.l56
    /* JADX INFO: renamed from: k */
    public final Typeface mo6540k(x93 x93Var, p13 p13Var, int i) {
        return m10776p(x93Var.f39979n, p13Var, i);
    }

    @Override // p000.za1
    /* JADX INFO: renamed from: m */
    public final a04 mo6876m() {
        a04 a04Var = a04.f11k;
        return C0958zt.m13112r(System.currentTimeMillis());
    }

    @Override // p000.b00
    /* JADX INFO: renamed from: o */
    public final void mo735o(e42 e42Var, int i, int[] iArr, int[] iArr2) {
        r00.m9080c0(i, iArr, iArr2, false);
    }

    /* JADX INFO: renamed from: t */
    public final synchronized m91 m10784t(String str) {
        m91 m91Var;
        String strConcat;
        str.getClass();
        LinkedHashMap linkedHashMap = m91.f21043d;
        m91Var = (m91) linkedHashMap.get(str);
        if (m91Var == null) {
            if (ul8.m10761Y(str, "TLS_", false)) {
                strConcat = "SSL_".concat(str.substring(4));
            } else {
                strConcat = ul8.m10761Y(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
            }
            m91Var = (m91) linkedHashMap.get(strConcat);
            if (m91Var == null) {
                m91Var = new m91(str);
            }
            linkedHashMap.put(str, m91Var);
        }
        return m91Var;
    }

    public final String toString() {
        switch (this.f35971i) {
            case 2:
                return "Arrangement#SpaceEvenly";
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return "Empty";
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m10785u(kc3 kc3Var, ga3 ga3Var, CancellationSignal cancellationSignal, Executor executor, vl7 vl7Var) throws PackageManager.NameNotFoundException {
        nr1 nr1VarM5742m;
        jl9 jl9Var = new jl9(kc3Var, (byte) 6);
        if (ga3Var != "androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL") {
            for (na3 na3Var : ga3Var.f10757a) {
            }
            kc3 kc3Var2 = (kc3) jl9Var.f16407j;
            if (kc3Var2.getPackageManager().hasSystemFeature("android.software.leanback") || kc3Var2.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                nr1VarM5742m = jl9Var.m5742m();
            } else {
                int i = Build.VERSION.SDK_INT;
                nr1VarM5742m = null;
                if (i >= 34) {
                    tr1 tr1Var = new tr1(kc3Var2);
                    nr1VarM5742m = tr1Var.isAvailableOnDevice() ? tr1Var : null;
                    if (nr1VarM5742m == null) {
                        nr1VarM5742m = jl9Var.m5742m();
                    }
                } else if (i <= 33) {
                    nr1VarM5742m = jl9Var.m5742m();
                }
            }
        } else {
            nr1VarM5742m = jl9Var.m5742m();
        }
        nr1 nr1Var = nr1VarM5742m;
        if (nr1Var == null) {
            vl7Var.mo6981a(new ea3("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 2));
        } else {
            nr1Var.onGetCredential(kc3Var, ga3Var, cancellationSignal, executor, vl7Var);
        }
    }

    /* JADX INFO: renamed from: v */
    public Signature[] mo5390v(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX INFO: renamed from: w */
    public final qt7 m10786w() {
        qt7 qt7Var = d15.f5356m;
        if (qt7Var != null) {
            return qt7Var;
        }
        qt7 qt7VarM8935a = m10777q(this, zl5.m13005E(new c15(4487170498044482290L, new mo1(2, 0.053f)), new c15(4482270580290176942L, new mo1(2, 0.053f))), 10, 12).m8935a();
        d15.f5356m = qt7VarM8935a;
        return qt7VarM8935a;
    }

    @Override // p000.l87
    /* JADX INFO: renamed from: j */
    public final void mo2119j() {
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: c */
    public final int mo10782c(int i) {
        return i;
    }

    @Override // p000.wq5
    /* JADX INFO: renamed from: l */
    public final int mo10783l(int i) {
        return i;
    }

    @Override // p000.l87
    /* JADX INFO: renamed from: e */
    public final void mo2115e(int i, Serializable serializable) {
    }
}
