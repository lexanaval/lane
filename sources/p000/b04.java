package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import com.skiy.lane.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b04 {

    /* JADX INFO: renamed from: A */
    public static Boolean f1900A;

    /* JADX INFO: renamed from: B */
    public static Boolean f1901B;

    /* JADX INFO: renamed from: C */
    public static Boolean f1902C;

    /* JADX INFO: renamed from: a */
    public static Context f1903a;

    /* JADX INFO: renamed from: b */
    public static Boolean f1904b;

    /* JADX INFO: renamed from: y */
    public static pr3 f1927y;

    /* JADX INFO: renamed from: z */
    public static Boolean f1928z;

    /* JADX INFO: renamed from: c */
    public static final bh1 f1905c = new bh1(-599128445, false, new dh1((byte) 0));

    /* JADX INFO: renamed from: d */
    public static final bh1 f1906d = new bh1(52103162, false, new dh1((byte) 1));

    /* JADX INFO: renamed from: e */
    public static final bh1 f1907e = new bh1(-1536981876, false, new ch1((byte) 1));

    /* JADX INFO: renamed from: f */
    public static final bh1 f1908f = new bh1(-1262188653, false, new hm0((byte) 21));

    /* JADX INFO: renamed from: g */
    public static final bh1 f1909g = new bh1(783716837, false, new hm0((byte) 22));

    /* JADX INFO: renamed from: h */
    public static final bh1 f1910h = new bh1(-556158853, false, new dh1((byte) 2));

    /* JADX INFO: renamed from: i */
    public static final bh1 f1911i = new bh1(-1237778018, false, new kh1((byte) 16));

    /* JADX INFO: renamed from: j */
    public static final bh1 f1912j = new bh1(878160440, false, new kh1((byte) 17));

    /* JADX INFO: renamed from: k */
    public static final bh1 f1913k = new bh1(-888337340, false, new kh1((byte) 18));

    /* JADX INFO: renamed from: l */
    public static final bh1 f1914l = new bh1(1750492864, false, new kh1((byte) 19));

    /* JADX INFO: renamed from: m */
    public static final bh1 f1915m = new bh1(-767089649, false, new lh1((byte) 3));

    /* JADX INFO: renamed from: n */
    public static final bh1 f1916n = new bh1(722873405, false, new gh1((byte) 2));

    /* JADX INFO: renamed from: o */
    public static final bh1 f1917o = new bh1(1239306390, false, new ph1((byte) 29));

    /* JADX INFO: renamed from: p */
    public static final bh1 f1918p = new bh1(1875130494, false, new rh1((byte) 0));

    /* JADX INFO: renamed from: q */
    public static final bh1 f1919q = new bh1(-1460566373, false, new rh1((byte) 1));

    /* JADX INFO: renamed from: r */
    public static final tf8 f1920r = new tf8(1.0f, 3600.0f, Float.valueOf(1.0E-4f));

    /* JADX INFO: renamed from: s */
    public static final byte[] f1921s = {112, 114, 111, 0};

    /* JADX INFO: renamed from: t */
    public static final byte[] f1922t = {112, 114, 109, 0};

    /* JADX INFO: renamed from: u */
    public static final m78 f1923u = m78.f20990l;

    /* JADX INFO: renamed from: v */
    public static final float f1924v = 8.0f;

    /* JADX INFO: renamed from: w */
    public static final float f1925w = 24.0f;

    /* JADX INFO: renamed from: x */
    public static final gm7 f1926x = new gm7((byte) 11);

    /* JADX INFO: renamed from: A */
    public static final p34 m737A(qo1 qo1Var) {
        p34 p34Var = (p34) qo1Var.mo89O(ko3.f18367w);
        if (p34Var != null) {
            return p34Var;
        }
        fr2.m3613l(qo1Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static final int m738B(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i) {
            return (lineEnd != i || z) ? lineForOffset : lineForOffset + 1;
        }
        return z ? lineForOffset - 1 : lineForOffset;
    }

    /* JADX INFO: renamed from: C */
    public static final t61 m739C(nn1 nn1Var) {
        Unsafe unsafe;
        t61 t61Var;
        t61 t61Var2;
        if (!(nn1Var instanceof j92)) {
            return new t61(1, nn1Var);
        }
        j92 j92Var = (j92) nn1Var;
        jl9 jl9Var = jo7.f16537k;
        long j = j92.f15913p;
        loop0: while (true) {
            unsafe = t00.f33165a;
            Object objectVolatile = unsafe.getObjectVolatile(j92Var, j);
            t61Var = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(j92Var, j, jl9Var);
                t61Var2 = null;
                break;
            }
            if (objectVolatile instanceof t61) {
                do {
                    unsafe = t00.f33165a;
                    if (unsafe.compareAndSwapObject(j92Var, j92.f15913p, objectVolatile, jl9Var)) {
                        t61Var2 = (t61) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(j92Var, j) == objectVolatile);
            } else if (objectVolatile != jl9Var && !(objectVolatile instanceof Throwable)) {
                fr2.m3619r(ov6.m8186n(objectVolatile, "Inconsistent state "));
                return null;
            }
        }
        if (t61Var2 != null) {
            long j2 = t61.f33422p;
            Object objectVolatile2 = unsafe.getObjectVolatile(t61Var2, j2);
            if (!(objectVolatile2 instanceof mf1) || ((mf1) objectVolatile2).f22134d == null) {
                unsafe.putIntVolatile(t61Var2, t61.f33420n, 536870911);
                unsafe.putObjectVolatile(t61Var2, j2, C0748u4.f35069i);
                t61Var = t61Var2;
            } else {
                t61Var2.m10084o();
            }
            if (t61Var != null) {
                return t61Var;
            }
        }
        return new t61(2, nn1Var);
    }

    /* JADX INFO: renamed from: D */
    public static final void m740D(m83 m83Var, k93 k93Var) {
        m83Var.getClass();
        o99.m7877w(2, m83Var);
        m83Var.mo5o(k93Var, 1);
    }

    /* JADX INFO: renamed from: E */
    public static final z92 m741E(p34 p34Var, boolean z, s34 s34Var) {
        return p34Var instanceof b44 ? ((b44) p34Var).m886a0(z, s34Var) : p34Var.mo900l(s34Var.mo995m(), z, new w52(1, s34Var, s34.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, (byte) 15));
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m742F(qo1 qo1Var) {
        p34 p34Var = (p34) qo1Var.mo89O(ko3.f18367w);
        if (p34Var != null) {
            return p34Var.mo892g();
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m743G(int i, int i2, long j) {
        int iM7605j = nl1.m7605j(j);
        if (i > nl1.m7603h(j) || iM7605j > i) {
            return false;
        }
        return i2 <= nl1.m7602g(j) && nl1.m7604i(j) <= i2;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m744H(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f1928z == null) {
            f1928z = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        Boolean boolValueOf = f1900A;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            f1900A = boolValueOf;
        }
        return boolValueOf.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    /* JADX INFO: renamed from: I */
    public static final ob5 m745I(ob5 ob5Var, C0174em c0174em, sj4 sj4Var, yu8 yu8Var) {
        return ob5Var.mo6714D(new kj4(c0174em, sj4Var, yu8Var));
    }

    /* JADX INFO: renamed from: J */
    public static float m746J(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            float f7 = fArr2[fArr.length - 1];
            if (f6 == 0.0f) {
                return 0.0f;
            }
            return (f7 / f6) * f;
        }
        if (i2 == -1) {
            float f8 = fArr[0];
            f4 = fArr2[0];
            f5 = f8;
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            float f9 = fArr[i2];
            float f10 = fArr[i];
            f2 = fArr2[i2];
            f3 = f9;
            f4 = fArr2[i];
            f5 = f10;
        }
        return (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2) * fSignum;
    }

    /* JADX INFO: renamed from: K */
    public static int[] m747K(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iM7546e0 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iM7546e0 += (int) ni0.m7546e0(byteArrayInputStream, 2);
            iArr[i2] = iM7546e0;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: L */
    public static y52[] m748L(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, y52[] y52VarArr) throws IOException {
        byte[] bArr3 = C0863x8.f39938q;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, C0863x8.f39939r)) {
                fr2.m3619r("Unsupported meta version");
                return null;
            }
            int iM7546e0 = (int) ni0.m7546e0(fileInputStream, 2);
            byte[] bArrM7543b0 = ni0.m7543b0(fileInputStream, (int) ni0.m7546e0(fileInputStream, 4), (int) ni0.m7546e0(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                fr2.m3619r("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM7543b0);
            try {
                y52[] y52VarArrM750N = m750N(byteArrayInputStream, bArr2, iM7546e0, y52VarArr);
                byteArrayInputStream.close();
                return y52VarArrM750N;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(C0863x8.f39933l, bArr2)) {
            fr2.m3619r("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            fr2.m3619r("Unsupported meta version");
            return null;
        }
        int iM7546e1 = (int) ni0.m7546e0(fileInputStream, 1);
        byte[] bArrM7543b1 = ni0.m7543b0(fileInputStream, (int) ni0.m7546e0(fileInputStream, 4), (int) ni0.m7546e0(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            fr2.m3619r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM7543b1);
        try {
            y52[] y52VarArrM749M = m749M(byteArrayInputStream2, iM7546e1, y52VarArr);
            byteArrayInputStream2.close();
            return y52VarArrM749M;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: M */
    public static y52[] m749M(ByteArrayInputStream byteArrayInputStream, int i, y52[] y52VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new y52[0];
        }
        if (i != y52VarArr.length) {
            fr2.m3619r("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM7546e0 = (int) ni0.m7546e0(byteArrayInputStream, 2);
            iArr[i2] = (int) ni0.m7546e0(byteArrayInputStream, 2);
            strArr[i2] = new String(ni0.m7538Y(byteArrayInputStream, iM7546e0), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            y52 y52Var = y52VarArr[i3];
            if (!y52Var.f41336b.equals(strArr[i3])) {
                fr2.m3619r("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            y52Var.f41339e = i4;
            y52Var.f41342h = m747K(byteArrayInputStream, i4);
        }
        return y52VarArr;
    }

    /* JADX INFO: renamed from: N */
    public static y52[] m750N(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, y52[] y52VarArr) throws IOException {
        y52 y52Var;
        if (byteArrayInputStream.available() == 0) {
            return new y52[0];
        }
        if (i != y52VarArr.length) {
            fr2.m3619r("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            ni0.m7546e0(byteArrayInputStream, 2);
            String str = new String(ni0.m7538Y(byteArrayInputStream, (int) ni0.m7546e0(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM7546e0 = ni0.m7546e0(byteArrayInputStream, 4);
            int iM7546e0 = (int) ni0.m7546e0(byteArrayInputStream, 2);
            if (y52VarArr.length <= 0) {
                y52Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i3 = 0;
            while (true) {
                if (i3 >= y52VarArr.length) {
                    y52Var = null;
                    break;
                }
                if (y52VarArr[i3].f41336b.equals(strSubstring)) {
                    y52Var = y52VarArr[i3];
                    break;
                }
                i3++;
            }
            if (y52Var == null) {
                fr2.m3619r("Missing profile key: ".concat(str));
                return null;
            }
            y52Var.f41338d = jM7546e0;
            int[] iArrM747K = m747K(byteArrayInputStream, iM7546e0);
            if (Arrays.equals(bArr, C0863x8.f39937p)) {
                y52Var.f41339e = iM7546e0;
                y52Var.f41342h = iArrM747K;
            }
        }
        return y52VarArr;
    }

    /* JADX INFO: renamed from: O */
    public static y52[] m751O(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, C0863x8.f39934m)) {
            fr2.m3619r("Unsupported version");
            return null;
        }
        int iM7546e0 = (int) ni0.m7546e0(fileInputStream, 1);
        byte[] bArrM7543b0 = ni0.m7543b0(fileInputStream, (int) ni0.m7546e0(fileInputStream, 4), (int) ni0.m7546e0(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            fr2.m3619r("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM7543b0);
        try {
            y52[] y52VarArrM753Q = m753Q(byteArrayInputStream, str, iM7546e0);
            byteArrayInputStream.close();
            return y52VarArrM753Q;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: P */
    public static Object m752P(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public static y52[] m753Q(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new y52[0];
        }
        y52[] y52VarArr = new y52[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iM7546e0 = (int) ni0.m7546e0(byteArrayInputStream, 2);
            int iM7546e1 = (int) ni0.m7546e0(byteArrayInputStream, 2);
            y52VarArr[i3] = new y52(str, new String(ni0.m7538Y(byteArrayInputStream, iM7546e0), StandardCharsets.UTF_8), ni0.m7546e0(byteArrayInputStream, 4), iM7546e1, (int) ni0.m7546e0(byteArrayInputStream, 4), (int) ni0.m7546e0(byteArrayInputStream, 4), new int[iM7546e1], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            y52 y52Var = y52VarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = y52Var.f41340f;
            int i6 = y52Var.f41341g;
            TreeMap treeMap = y52Var.f41343i;
            int i7 = iAvailable - i5;
            int iM7546e2 = i2;
            while (byteArrayInputStream.available() > i7) {
                iM7546e2 += (int) ni0.m7546e0(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM7546e2), 1);
                int iM7546e3 = (int) ni0.m7546e0(byteArrayInputStream, 2);
                while (iM7546e3 > 0) {
                    ni0.m7546e0(byteArrayInputStream, 2);
                    int iM7546e4 = (int) ni0.m7546e0(byteArrayInputStream, 1);
                    if (iM7546e4 != 6 && iM7546e4 != 7) {
                        while (iM7546e4 > 0) {
                            ni0.m7546e0(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iM7546e5 = (int) ni0.m7546e0(byteArrayInputStream, 1); iM7546e5 > 0; iM7546e5--) {
                                ni0.m7546e0(byteArrayInputStream, 2);
                            }
                            iM7546e4--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iM7546e3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                fr2.m3619r("Read too much data during profile line parse");
                return null;
            }
            y52Var.f41342h = m747K(byteArrayInputStream, y52Var.f41339e);
            BitSet bitSetValueOf = BitSet.valueOf(ni0.m7538Y(byteArrayInputStream, (((i6 << 1) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(numValueOf.intValue() | i13));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return y52VarArr;
    }

    /* JADX INFO: renamed from: R */
    public static final eh6 m754R(se7 se7Var, k93 k93Var, int i) {
        int i2 = (i & 14) ^ 6;
        boolean z = (i2 > 4 && k93Var.m6070f(se7Var)) || (i & 6) == 4;
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (z || objM6051Q == obj) {
            objM6051Q = new eh6();
            k93Var.m6083l0(objM6051Q);
        }
        eh6 eh6Var = (eh6) objM6051Q;
        boolean zM6074h = ((i2 > 4 && k93Var.m6074h(se7Var)) || (i & 6) == 4) | k93Var.m6074h(eh6Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == obj) {
            objM6051Q2 = new eo1(se7Var, eh6Var, null, (byte) 18);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7558l(se7Var, eh6Var, (m83) objM6051Q2, k93Var);
        boolean zM6074h2 = k93Var.m6074h(eh6Var);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6074h2 || objM6051Q3 == obj) {
            objM6051Q3 = new C0045b4(eh6Var, null, (byte) 21);
            k93Var.m6083l0(objM6051Q3);
        }
        ni0.m7556k((m83) objM6051Q3, k93Var, eh6Var);
        return eh6Var;
    }

    /* JADX INFO: renamed from: S */
    public static final long m755S(v02 v02Var, long j) {
        String strMo5733e = v02Var.mo671a().mo5733e("Retry-After");
        if (strMo5733e == null) {
            return 0L;
        }
        Long lM10763a0 = ul8.m10763a0(10, strMo5733e);
        if (lM10763a0 != null) {
            return nv4.m7754m(lM10763a0.longValue(), 0L, 604800L) * 1000;
        }
        try {
            return nv4.m7754m(az1.m708a(strMo5733e).f5706q - j, 0L, 604800000L);
        } catch (IllegalArgumentException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: T */
    public static final long m756T(float f, long j) {
        if (j15.m5435C(f / 90.0f) % 2 == 0) {
            return j;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: U */
    public static boolean m757U(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, y52[] y52VarArr) throws IOException {
        int i;
        int length;
        byte[] bArr2 = C0863x8.f39937p;
        byte[] bArr3 = C0863x8.f39936o;
        byte[] bArr4 = C0863x8.f39933l;
        int i2 = 0;
        if (Arrays.equals(bArr, bArr4)) {
            ArrayList arrayList = new ArrayList(3);
            ArrayList arrayList2 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                ni0.m7569q0(byteArrayOutputStream2, y52VarArr.length);
                int i3 = 2;
                for (y52 y52Var : y52VarArr) {
                    ni0.m7567p0(byteArrayOutputStream2, y52Var.f41337c, 4);
                    ni0.m7567p0(byteArrayOutputStream2, y52Var.f41338d, 4);
                    ni0.m7567p0(byteArrayOutputStream2, y52Var.f41341g, 4);
                    String strM786x = m786x(bArr4, y52Var.f41335a, y52Var.f41336b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = strM786x.getBytes(charset).length;
                    ni0.m7569q0(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(strM786x.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 != byteArray.length) {
                    throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
                }
                mq9 mq9Var = new mq9(1, byteArray, false);
                byteArrayOutputStream2.close();
                arrayList.add(mq9Var);
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                int i4 = 0;
                int i5 = 0;
                while (i4 < y52VarArr.length) {
                    try {
                        y52 y52Var2 = y52VarArr[i4];
                        ni0.m7569q0(byteArrayOutputStream3, i4);
                        ni0.m7569q0(byteArrayOutputStream3, y52Var2.f41339e);
                        i5 = i5 + 4 + (y52Var2.f41339e << 1);
                        int[] iArr = y52Var2.f41342h;
                        int length3 = iArr.length;
                        int i6 = i2;
                        while (i2 < length3) {
                            int i7 = iArr[i2];
                            ni0.m7569q0(byteArrayOutputStream3, i7 - i6);
                            i2++;
                            i6 = i7;
                        }
                        i4++;
                        i2 = 0;
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream3.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                int i8 = 2;
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                if (i5 != byteArray2.length) {
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                mq9 mq9Var2 = new mq9(3, byteArray2, true);
                byteArrayOutputStream3.close();
                arrayList.add(mq9Var2);
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                int i9 = 0;
                int i10 = 0;
                while (i9 < y52VarArr.length) {
                    try {
                        y52 y52Var3 = y52VarArr[i9];
                        Iterator it = y52Var3.f41343i.entrySet().iterator();
                        int iIntValue = 0;
                        while (it.hasNext()) {
                            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                        }
                        ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                        try {
                            m760X(byteArrayOutputStream5, iIntValue, y52Var3);
                            byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                            byteArrayOutputStream5.close();
                            ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                            try {
                                m761Y(byteArrayOutputStream6, y52Var3);
                                byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                                byteArrayOutputStream6.close();
                                ni0.m7569q0(byteArrayOutputStream4, i9);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i11 = i10 + 6;
                                int i12 = i9;
                                ni0.m7567p0(byteArrayOutputStream4, length4, 4);
                                ni0.m7569q0(byteArrayOutputStream4, iIntValue);
                                byteArrayOutputStream4.write(byteArray3);
                                byteArrayOutputStream4.write(byteArray4);
                                i10 = i11 + length4;
                                i9 = i12 + 1;
                            } catch (Throwable th3) {
                                try {
                                    byteArrayOutputStream6.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                byteArrayOutputStream5.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } catch (Throwable th7) {
                        try {
                            byteArrayOutputStream4.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                }
                byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
                if (i10 != byteArray5.length) {
                    throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                }
                mq9 mq9Var3 = new mq9(4, byteArray5, true);
                byteArrayOutputStream4.close();
                arrayList.add(mq9Var3);
                long size = 12 + ((long) (arrayList.size() << 4));
                ni0.m7567p0(byteArrayOutputStream, arrayList.size(), 4);
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    mq9 mq9Var4 = (mq9) arrayList.get(i13);
                    int i14 = mq9Var4.f22646a;
                    byte[] bArr5 = mq9Var4.f22647b;
                    if (i14 == 1) {
                        i = 0;
                    } else if (i14 == i8) {
                        i = 1;
                    } else if (i14 == 3) {
                        i = 2;
                    } else if (i14 == 4) {
                        i = 3;
                    } else {
                        if (i14 != 5) {
                            throw null;
                        }
                        i = 4;
                    }
                    ni0.m7567p0(byteArrayOutputStream, i, 4);
                    ni0.m7567p0(byteArrayOutputStream, size, 4);
                    if (mq9Var4.f22648c) {
                        long length5 = bArr5.length;
                        byte[] bArrM7576x = ni0.m7576x(bArr5);
                        arrayList2.add(bArrM7576x);
                        ni0.m7567p0(byteArrayOutputStream, bArrM7576x.length, 4);
                        ni0.m7567p0(byteArrayOutputStream, length5, 4);
                        length = bArrM7576x.length;
                    } else {
                        arrayList2.add(bArr5);
                        ni0.m7567p0(byteArrayOutputStream, bArr5.length, 4);
                        ni0.m7567p0(byteArrayOutputStream, 0L, 4);
                        length = bArr5.length;
                    }
                    size += (long) length;
                    i13++;
                    i8 = 2;
                }
                for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                    byteArrayOutputStream.write((byte[]) arrayList2.get(i15));
                }
            } catch (Throwable th9) {
                try {
                    byteArrayOutputStream2.close();
                    throw th9;
                } catch (Throwable th10) {
                    th9.addSuppressed(th10);
                    throw th9;
                }
            }
        } else {
            byte[] bArr6 = C0863x8.f39934m;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrM777o = m777o(y52VarArr, bArr6);
                ni0.m7567p0(byteArrayOutputStream, y52VarArr.length, 1);
                ni0.m7567p0(byteArrayOutputStream, bArrM777o.length, 4);
                byte[] bArrM7576x2 = ni0.m7576x(bArrM777o);
                ni0.m7567p0(byteArrayOutputStream, bArrM7576x2.length, 4);
                byteArrayOutputStream.write(bArrM7576x2);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                ni0.m7567p0(byteArrayOutputStream, y52VarArr.length, 1);
                for (y52 y52Var4 : y52VarArr) {
                    int size2 = y52Var4.f41343i.size() << 2;
                    String strM786x2 = m786x(bArr3, y52Var4.f41335a, y52Var4.f41336b);
                    Charset charset2 = StandardCharsets.UTF_8;
                    ni0.m7569q0(byteArrayOutputStream, strM786x2.getBytes(charset2).length);
                    ni0.m7569q0(byteArrayOutputStream, y52Var4.f41342h.length);
                    ni0.m7567p0(byteArrayOutputStream, size2, 4);
                    ni0.m7567p0(byteArrayOutputStream, y52Var4.f41337c, 4);
                    byteArrayOutputStream.write(strM786x2.getBytes(charset2));
                    Iterator it2 = y52Var4.f41343i.keySet().iterator();
                    while (it2.hasNext()) {
                        ni0.m7569q0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                        ni0.m7569q0(byteArrayOutputStream, 0);
                    }
                    for (int i16 : y52Var4.f41342h) {
                        ni0.m7569q0(byteArrayOutputStream, i16);
                    }
                }
            } else {
                byte[] bArr7 = C0863x8.f39935n;
                if (Arrays.equals(bArr, bArr7)) {
                    byte[] bArrM777o2 = m777o(y52VarArr, bArr7);
                    ni0.m7567p0(byteArrayOutputStream, y52VarArr.length, 1);
                    ni0.m7567p0(byteArrayOutputStream, bArrM777o2.length, 4);
                    byte[] bArrM7576x3 = ni0.m7576x(bArrM777o2);
                    ni0.m7567p0(byteArrayOutputStream, bArrM7576x3.length, 4);
                    byteArrayOutputStream.write(bArrM7576x3);
                    return true;
                }
                if (!Arrays.equals(bArr, bArr2)) {
                    return false;
                }
                ni0.m7569q0(byteArrayOutputStream, y52VarArr.length);
                for (y52 y52Var5 : y52VarArr) {
                    String str = y52Var5.f41335a;
                    TreeMap treeMap = y52Var5.f41343i;
                    String strM786x3 = m786x(bArr2, str, y52Var5.f41336b);
                    Charset charset3 = StandardCharsets.UTF_8;
                    ni0.m7569q0(byteArrayOutputStream, strM786x3.getBytes(charset3).length);
                    ni0.m7569q0(byteArrayOutputStream, treeMap.size());
                    ni0.m7569q0(byteArrayOutputStream, y52Var5.f41342h.length);
                    ni0.m7567p0(byteArrayOutputStream, y52Var5.f41337c, 4);
                    byteArrayOutputStream.write(strM786x3.getBytes(charset3));
                    Iterator it3 = treeMap.keySet().iterator();
                    while (it3.hasNext()) {
                        ni0.m7569q0(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                    }
                    for (int i17 : y52Var5.f41342h) {
                        ni0.m7569q0(byteArrayOutputStream, i17);
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: V */
    public static void m758V(ByteArrayOutputStream byteArrayOutputStream, y52 y52Var) throws IOException {
        m761Y(byteArrayOutputStream, y52Var);
        int i = y52Var.f41341g;
        int[] iArr = y52Var.f41342h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            ni0.m7569q0(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : y52Var.f41343i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) (bArr[i7] | (1 << (i6 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: W */
    public static void m759W(ByteArrayOutputStream byteArrayOutputStream, y52 y52Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        ni0.m7569q0(byteArrayOutputStream, str.getBytes(charset).length);
        ni0.m7569q0(byteArrayOutputStream, y52Var.f41339e);
        ni0.m7567p0(byteArrayOutputStream, y52Var.f41340f, 4);
        ni0.m7567p0(byteArrayOutputStream, y52Var.f41337c, 4);
        ni0.m7567p0(byteArrayOutputStream, y52Var.f41341g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: X */
    public static void m760X(ByteArrayOutputStream byteArrayOutputStream, int i, y52 y52Var) throws IOException {
        int i2 = y52Var.f41341g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : y52Var.f41343i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) (bArr[i6] | (1 << (i5 % 8)));
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: Y */
    public static void m761Y(ByteArrayOutputStream byteArrayOutputStream, y52 y52Var) throws IOException {
        int i = 0;
        for (Map.Entry entry : y52Var.f41343i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ni0.m7569q0(byteArrayOutputStream, iIntValue - i);
                ni0.m7569q0(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m762Z(Parcel parcel, Bundle bundle) {
        if (bundle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle.writeToParcel(parcel, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m763a(int i, int i2, w73 w73Var, k93 k93Var, boolean z) {
        int i3;
        boolean z2;
        k93Var.m6067d0(-361453782);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            z2 = i4 != 0 ? true : z;
            Object objM8492a = ps4.m8492a(k93Var);
            if (objM8492a == null) {
                k93Var.m6065c0(535274673);
                objM8492a = qs4.m8926a(k93Var);
            } else {
                k93Var.m6065c0(535271790);
            }
            k93Var.m6090p(false);
            if (objM8492a == null) {
                fr2.m3619r("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zM6070f = k93Var.m6070f(objM8492a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                lj5 lj5Var = objM8492a instanceof lj5 ? (lj5) objM8492a : null;
                s58 s58VarMo6261a = lj5Var != null ? lj5Var.mo6261a() : null;
                vr5 vr5Var = objM8492a instanceof vr5 ? (vr5) objM8492a : null;
                objM6051Q = new xh0(s58VarMo6261a, vr5Var != null ? vr5Var.mo6262b() : null);
                k93Var.m6083l0(objM6051Q);
            }
            Object obj2 = (xh0) objM6051Q;
            long j = k93Var.f17470T;
            boolean zM6070f2 = k93Var.m6070f(obj2) | k93Var.m6068e(j);
            Object objM6051Q2 = k93Var.m6051Q();
            Object obj3 = objM6051Q2;
            if (zM6070f2 || objM6051Q2 == obj) {
                sh1 sh1Var = new sh1(new yh0(j, objM8492a));
                sh1Var.f32269l = new gp0((byte) 25);
                k93Var.m6083l0(sh1Var);
                obj3 = sh1Var;
            }
            sh1 sh1Var2 = (sh1) obj3;
            k93Var.m6065c0(-585307852);
            boolean zM6074h = k93Var.m6074h(sh1Var2) | ((i3 & 112) == 32);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == obj) {
                objM6051Q3 = new C0058bh(sh1Var2, w73Var, (byte) 13);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7568q((w73) objM6051Q3, k93Var);
            Boolean boolValueOf = Boolean.valueOf(z2);
            int i5 = i3 & 14;
            boolean zM6074h2 = k93Var.m6074h(sh1Var2) | (i5 == 4);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q4 == obj) {
                objM6051Q4 = new zh0(sh1Var2, z2, (byte) 0);
                k93Var.m6083l0(objM6051Q4);
            }
            fy5.m3822k(boolValueOf, sh1Var2, null, (y73) objM6051Q4, k93Var, i5);
            boolean zM6074h3 = k93Var.m6074h(obj2) | k93Var.m6074h(sh1Var2);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q5 == obj) {
                objM6051Q5 = new C0483n(obj2, sh1Var2, (byte) 10);
                k93Var.m6083l0(objM6051Q5);
            }
            ni0.m7547f(obj2, sh1Var2, (y73) objM6051Q5, k93Var);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
            z2 = z;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0720td(i, i2, w73Var, z2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final wy0 m764b(float f, long j) {
        return new wy0(f, new te8(j));
    }

    /* JADX INFO: renamed from: c */
    public static final void m765c(w73 w73Var, o82 o82Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        k93Var.m6067d0(826668973);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(o82Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
            i93 i93VarM6246z = kf2.m6246z(k93Var);
            ef5 ef5VarM4851u = i15.m4851u(bh1Var, k93Var);
            Object[] objArr = new Object[0];
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new C0061bk((byte) 2);
                k93Var.m6083l0(objM6051Q);
            }
            UUID uuid = (UUID) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            boolean zM6070f = k93Var.m6070f(view) | k93Var.m6070f(e42Var) | k93Var.m6066d(o82Var.f24980g) | k93Var.m6070f(null);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                r82 r82Var = new r82(w73Var, o82Var, view, ce4Var, e42Var, uuid);
                z = true;
                bh1 bh1Var2 = new bh1(-1338939603, true, new C0347jc(ef5VarM4851u, (byte) 2));
                l82 l82Var = r82Var.f30122p;
                l82Var.setParentCompositionContext(i93VarM6246z);
                l82Var.f19294s.setValue(bh1Var2);
                l82Var.f19298w = true;
                l82Var.m726d();
                k93Var.m6083l0(r82Var);
                objM6051Q2 = r82Var;
            } else {
                z = true;
            }
            r82 r82Var2 = (r82) objM6051Q2;
            boolean zM6074h = k93Var.m6074h(r82Var2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == obj) {
                z2 = false;
                objM6051Q3 = new C0690sk(r82Var2, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            } else {
                z2 = false;
            }
            ni0.m7542b(r82Var2, (y73) objM6051Q3, k93Var);
            boolean zM6074h2 = k93Var.m6074h(r82Var2) | ((i3 & 14) == 4 ? z : z2) | ((i3 & 112) == 32 ? z : z2) | k93Var.m6066d(ce4Var.ordinal());
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q4 == obj) {
                objM6051Q4 = new C0533oc(r82Var2, w73Var, o82Var, ce4Var, (byte) 2);
                k93Var.m6083l0(objM6051Q4);
            }
            ni0.m7568q((w73) objM6051Q4, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 0, i, w73Var, o82Var, bh1Var);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m766d(ob5 ob5Var, m83 m83Var, k93 k93Var, int i) {
        k93Var.m6067d0(1090521195);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6074h(m83Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = C0801vk.f37194b;
                k93Var.m6083l0(objM6051Q);
            }
            s15 s15Var = (s15) objM6051Q;
            int i3 = ((i2 >> 3) & 14) | 384 | ((i2 << 3) & 112);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            int i4 = ((i3 << 6) & 896) | 6;
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15Var);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            ml1.m7231s((i4 >> 6) & 14, m83Var, k93Var, true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(ob5Var, m83Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m767e(t07 t07Var, j07 j07Var, boolean z, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        t07 t07Var2 = t07Var;
        j07 j07Var2 = j07Var;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(-58177998);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(t07Var2) : k93Var.m6074h(t07Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(j07Var2) : k93Var.m6074h(j07Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = ov6.m8183k(dj2.class, qx7VarM1626a, null, null, k93Var);
            }
            Object obj2 = (dj2) objM6051Q;
            Object objM4851u = i15.m4851u(Boolean.valueOf(z), k93Var);
            ef5 ef5VarM4851u = i15.m4851u(w73Var2, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var, k93Var);
            boolean zM6074h = k93Var.m6074h(obj2) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && k93Var.m6074h(t07Var2))) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && k93Var.m6074h(j07Var2))) | k93Var.m6070f(objM4851u) | k93Var.m6070f(ef5VarM4851u) | k93Var.m6070f(ef5VarM4851u2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new C0183ev(obj2, t07Var2, j07Var2, objM4851u, ef5VarM4851u, ef5VarM4851u2, (nn1) null, (byte) 1);
                t07Var2 = t07Var2;
                j07Var2 = j07Var2;
                k93Var.m6083l0(objM6051Q2);
            }
            byte b = j07.f15466m;
            ni0.m7560m(obj2, t07Var2, j07Var2, (m83) objM6051Q2, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new co0(t07Var2, j07Var2, z, w73Var, w73Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:133:0x0310  */
    /* JADX WARN: Code duplicated, block: B:135:0x0314  */
    /* JADX WARN: Code duplicated, block: B:137:0x0318  */
    /* JADX WARN: Code duplicated, block: B:139:0x031e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0331 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0333  */
    /* JADX WARN: Code duplicated, block: B:149:0x034e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0352  */
    /* JADX WARN: Code duplicated, block: B:154:0x0385  */
    /* JADX WARN: Code duplicated, block: B:155:0x0389  */
    /* JADX WARN: Code duplicated, block: B:158:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:159:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:162:0x0406  */
    /* JADX WARN: Code duplicated, block: B:163:0x040a  */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX INFO: renamed from: f */
    public static final void m768f(se7 se7Var, y73 y73Var, ob5 ob5Var, eh6 eh6Var, bh1 bh1Var, k93 k93Var, int i) {
        bh1 bh1Var2;
        Object objM6454a;
        lb5 lb5Var;
        int i2;
        boolean z;
        boolean zM6070f;
        Object objM6051Q;
        Object obj;
        w73 w73Var;
        lb5 lb5Var2;
        Object obj2;
        qh1 qh1Var;
        qh1 qh1Var2;
        w73 w73Var2;
        boolean z2;
        boolean zM6070f2;
        Object objM6051Q2;
        boolean zM6074h;
        Object objM6051Q3;
        ?? r6;
        se7 se7Var2 = se7Var;
        eh6 eh6Var2 = eh6Var;
        mg8 mg8Var = se7Var2.f32186i;
        y73Var.getClass();
        k93Var.m6067d0(-321908520);
        int i3 = i | (k93Var.m6070f(se7Var2) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128) | (k93Var.m6074h(eh6Var2) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            int i4 = i3 & 14;
            boolean z3 = i4 == 4;
            Object objM6051Q4 = k93Var.m6051Q();
            Object obj3 = ti1.f33974a;
            if (z3 || objM6051Q4 == obj3) {
                z90 z90Var = new z90(se7Var2, (byte) 3);
                qh1 qh1Var3 = new qh1((byte) 22);
                sw7 sw7Var = iz1.f15395h;
                o99.m7877w(2, qh1Var3);
                objM6051Q4 = iz1.m5374x(z90Var, sw7Var, qh1Var3);
                k93Var.m6083l0(objM6051Q4);
            }
            ef5 ef5VarM3830s = fy5.m3830s((ex2) objM6051Q4, mg8Var.getValue(), k93Var, sa6.f32006v << 3);
            boolean z4 = i4 == 4;
            Object objM6051Q5 = k93Var.m6051Q();
            if (z4 || objM6051Q5 == obj3) {
                objM6051Q5 = iz1.m5373w(new z90(se7Var2, (byte) 4));
                k93Var.m6083l0(objM6051Q5);
            }
            ex2 ex2Var = (ex2) objM6051Q5;
            j39 j39VarM9709c = ((sa6) mg8Var.getValue()).m9709c();
            String str = j39VarM9709c != null ? j39VarM9709c.f15651a : null;
            j39 j39VarM9709c2 = ((sa6) mg8Var.getValue()).m9709c();
            ef5 ef5VarM3830s2 = fy5.m3830s(ex2Var, new d99(str, j39VarM9709c2 != null ? j39VarM9709c2.f15652b : null, Integer.valueOf(((sa6) mg8Var.getValue()).f32008b)), k93Var, 0);
            Object objM4851u = i15.m4851u(y73Var, k93Var);
            int i5 = (i3 & 7168) ^ 3072;
            boolean zM6070f3 = ((i5 > 2048 && k93Var.m6074h(eh6Var2)) || (i3 & 3072) == 2048) | k93Var.m6070f(ef5VarM3830s);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q6 == obj3) {
                objM6051Q6 = new y63(eh6Var2, ef5VarM3830s, (byte) 0);
                k93Var.m6083l0(objM6051Q6);
            }
            w73 w73Var3 = (w73) objM6051Q6;
            boolean zM6070f4 = ((i5 > 2048 && k93Var.m6074h(eh6Var2)) || (i3 & 3072) == 2048) | k93Var.m6070f(ef5VarM3830s);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q7 == obj3) {
                objM6051Q7 = new y63(eh6Var2, ef5VarM3830s, (byte) 1);
                k93Var.m6083l0(objM6051Q7);
            }
            w73 w73Var4 = (w73) objM6051Q7;
            boolean zM6070f5 = (i4 == 4) | k93Var.m6070f((d99) ef5VarM3830s2.getValue());
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q8 == obj3) {
                sa6 sa6Var = (sa6) mg8Var.getValue();
                long jM2899c = eh6Var2.m2899c(sa6Var);
                objM6454a = l14.m6454a(jM2899c > 0 ? nv4.m7751j(eh6Var2.m2901e(sa6Var) / jM2899c, 0.0f, 1.0f) : 0.0f);
                k93Var.m6083l0(objM6454a);
            } else {
                objM6454a = objM6051Q8;
                ef5VarM3830s = ef5VarM3830s;
            }
            C0585pr c0585pr = (C0585pr) objM6454a;
            boolean zM6070f6 = k93Var.m6070f(ef5VarM3830s) | ((i5 > 2048 && k93Var.m6074h(eh6Var2)) || (i3 & 3072) == 2048) | k93Var.m6074h(c0585pr);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q9 == obj3) {
                objM6051Q9 = new C0314ie(ef5VarM3830s, eh6Var2, c0585pr, (nn1) null);
                k93Var.m6083l0(objM6051Q9);
            }
            ni0.m7560m(ef5VarM3830s, eh6Var2, c0585pr, (m83) objM6051Q9, k93Var);
            ob5 ob5VarM12789C = z14.m12789C(ob8.m7962f(ob5Var, 1.0f), 0.0f, 0.0f, 0.0f, 0.0f, null, 1048575);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM12789C);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z5 = k93Var.f17469S;
            w73 w73Var5 = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var4 = fv7.f10075F;
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            qh1 qh1Var5 = fv7.f10074E;
            tt4.m10372G(qh1Var5, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var6 = fv7.f10076G;
            tt4.m10372G(qh1Var6, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var7 = fv7.f10073D;
            tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P);
            lb5 lb5Var3 = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 24.0f);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7964h);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var5, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var6, k93Var);
            tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P2);
            ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(lb5Var3, 1.0f), 24.0f);
            boolean zM6070f7 = k93Var.m6070f(w73Var4) | k93Var.m6070f(w73Var3) | (i4 == 4);
            if (i5 <= 2048 || !k93Var.m6074h(eh6Var)) {
                lb5Var = lb5Var3;
                i2 = i3;
                if ((i2 & 3072) != 2048) {
                    z = false;
                }
                zM6070f = zM6070f7 | z | k93Var.m6070f(objM4851u);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f) {
                    obj = obj3;
                } else {
                    obj = obj3;
                    if (objM6051Q != obj) {
                        qh1Var2 = qh1Var6;
                        w73Var2 = w73Var4;
                        lb5Var2 = lb5Var;
                        obj2 = obj;
                        eh6Var2 = eh6Var;
                        se7Var2 = se7Var;
                        qh1Var = qh1Var4;
                        w73Var = w73Var3;
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarM7964h2, false, (y73) objM6051Q);
                    Object[] objArr = {se7Var2, (d99) ef5VarM3830s2.getValue(), eh6Var2};
                    if (i4 != 4) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    zM6070f2 = z2 | ((i5 <= 2048 && k93Var.m6074h(eh6Var2)) || (i2 & 3072) == 2048) | k93Var.m6070f(objM4851u);
                    objM6051Q2 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q2 == obj2) {
                        objM6051Q2 = new d73(se7Var2, eh6Var2, objM4851u, (byte) 0);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM1245c = bp8.m1245c(ob5VarM2744b, objArr, (PointerInputEventHandler) objM6051Q2);
                    zM6074h = k93Var.m6074h(c0585pr);
                    objM6051Q3 = k93Var.m6051Q();
                    if (!zM6074h || objM6051Q3 == obj2) {
                        r6 = 0;
                        objM6051Q3 = new z63(c0585pr, (byte) 0);
                        k93Var.m6083l0(objM6051Q3);
                    } else {
                        r6 = 0;
                    }
                    z14.m12803a(ob5VarM1245c, (y73) objM6051Q3, k93Var, r6);
                    k93Var.m6090p(true);
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
                    s15 s15VarM9036c2 = qz0.m9036c(mx0Var, r6);
                    int iHashCode3 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l3 = k93Var.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(w73Var5);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
                    tt4.m10372G(qh1Var5, k93Var, n16VarM6082l3);
                    qh1 qh1Var8 = qh1Var2;
                    ml1.m7232t(iHashCode3, k93Var, qh1Var8, k93Var);
                    tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P3);
                    ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var2, 1.0f);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 0);
                    int iHashCode4 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l4 = k93Var.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM7962f2);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(w73Var5);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                    tt4.m10372G(qh1Var5, k93Var, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var, qh1Var8, k93Var);
                    m770h(0, w73Var, k93Var, tc5.m10164g(k93Var, ob5VarM11941P4, qh1Var7, 1.0f, true));
                    m770h(48, w73Var2, k93Var, lb5Var2);
                    k93Var.m6090p(true);
                    ob5 ob5VarMo10593a = uz0.f36301a.mo10593a(lb5Var2);
                    s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode5 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l5 = k93Var.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarMo10593a);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(w73Var5);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var, s15VarM9036c3);
                    tt4.m10372G(qh1Var5, k93Var, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var, qh1Var8, k93Var);
                    tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P5);
                    bh1Var2 = bh1Var;
                    bh1Var2.mo5o(k93Var, 6);
                    k93Var.m6090p(true);
                    k93Var.m6090p(true);
                    k93Var.m6090p(true);
                }
                w73Var = w73Var3;
                lb5Var2 = lb5Var;
                obj2 = obj;
                eh6Var2 = eh6Var;
                qh1Var = qh1Var4;
                qh1Var2 = qh1Var6;
                objM6051Q = new C0125d9(w73Var4, w73Var, se7Var, eh6Var2, objM4851u, (byte) 4);
                w73Var2 = w73Var4;
                se7Var2 = se7Var;
                k93Var.m6083l0(objM6051Q);
                ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM7964h2, false, (y73) objM6051Q);
                Object[] objArr2 = {se7Var2, (d99) ef5VarM3830s2.getValue(), eh6Var2};
                if (i4 != 4) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                zM6070f2 = z2 | ((i5 <= 2048 && k93Var.m6074h(eh6Var2)) || (i2 & 3072) == 2048) | k93Var.m6070f(objM4851u);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2) {
                    objM6051Q2 = new d73(se7Var2, eh6Var2, objM4851u, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new d73(se7Var2, eh6Var2, objM4851u, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM1245c2 = bp8.m1245c(ob5VarM2744b2, objArr2, (PointerInputEventHandler) objM6051Q2);
                zM6074h = k93Var.m6074h(c0585pr);
                objM6051Q3 = k93Var.m6051Q();
                if (zM6074h) {
                    r6 = 0;
                    objM6051Q3 = new z63(c0585pr, (byte) 0);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    r6 = 0;
                    objM6051Q3 = new z63(c0585pr, (byte) 0);
                    k93Var.m6083l0(objM6051Q3);
                }
                z14.m12803a(ob5VarM1245c2, (y73) objM6051Q3, k93Var, r6);
                k93Var.m6090p(true);
                ob5 ob5VarM7962f3 = ob8.m7962f(lb5Var2, 1.0f);
                s15 s15VarM9036c4 = qz0.m9036c(mx0Var, r6);
                int iHashCode6 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l6 = k93Var.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM7962f3);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var5);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c4);
                tt4.m10372G(qh1Var5, k93Var, n16VarM6082l6);
                qh1 qh1Var9 = qh1Var2;
                ml1.m7232t(iHashCode6, k93Var, qh1Var9, k93Var);
                tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P6);
                ob5 ob5VarM7962f4 = ob8.m7962f(lb5Var2, 1.0f);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 0);
                int iHashCode7 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l7 = k93Var.m6082l();
                ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var, ob5VarM7962f4);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var5);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
                tt4.m10372G(qh1Var5, k93Var, n16VarM6082l7);
                ml1.m7232t(iHashCode7, k93Var, qh1Var9, k93Var);
                m770h(0, w73Var, k93Var, tc5.m10164g(k93Var, ob5VarM11941P7, qh1Var7, 1.0f, true));
                m770h(48, w73Var2, k93Var, lb5Var2);
                k93Var.m6090p(true);
                ob5 ob5VarMo10593a2 = uz0.f36301a.mo10593a(lb5Var2);
                s15 s15VarM9036c5 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode8 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l8 = k93Var.m6082l();
                ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var, ob5VarMo10593a2);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var5);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c5);
                tt4.m10372G(qh1Var5, k93Var, n16VarM6082l8);
                ml1.m7232t(iHashCode8, k93Var, qh1Var9, k93Var);
                tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P8);
                bh1Var2 = bh1Var;
                bh1Var2.mo5o(k93Var, 6);
                k93Var.m6090p(true);
                k93Var.m6090p(true);
                k93Var.m6090p(true);
            } else {
                lb5Var = lb5Var3;
                i2 = i3;
            }
            z = true;
            zM6070f = zM6070f7 | z | k93Var.m6070f(objM4851u);
            objM6051Q = k93Var.m6051Q();
            if (zM6070f) {
                obj = obj3;
                if (objM6051Q != obj) {
                    qh1Var2 = qh1Var6;
                    w73Var2 = w73Var4;
                    lb5Var2 = lb5Var;
                    obj2 = obj;
                    eh6Var2 = eh6Var;
                    se7Var2 = se7Var;
                    qh1Var = qh1Var4;
                    w73Var = w73Var3;
                }
                ob5 ob5VarM2744b3 = e38.m2744b(ob5VarM7964h2, false, (y73) objM6051Q);
                Object[] objArr3 = {se7Var2, (d99) ef5VarM3830s2.getValue(), eh6Var2};
                if (i4 != 4) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                zM6070f2 = z2 | ((i5 <= 2048 && k93Var.m6074h(eh6Var2)) || (i2 & 3072) == 2048) | k93Var.m6070f(objM4851u);
                objM6051Q2 = k93Var.m6051Q();
                if (zM6070f2) {
                    objM6051Q2 = new d73(se7Var2, eh6Var2, objM4851u, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new d73(se7Var2, eh6Var2, objM4851u, (byte) 0);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM1245c3 = bp8.m1245c(ob5VarM2744b3, objArr3, (PointerInputEventHandler) objM6051Q2);
                zM6074h = k93Var.m6074h(c0585pr);
                objM6051Q3 = k93Var.m6051Q();
                if (zM6074h) {
                    r6 = 0;
                    objM6051Q3 = new z63(c0585pr, (byte) 0);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    r6 = 0;
                    objM6051Q3 = new z63(c0585pr, (byte) 0);
                    k93Var.m6083l0(objM6051Q3);
                }
                z14.m12803a(ob5VarM1245c3, (y73) objM6051Q3, k93Var, r6);
                k93Var.m6090p(true);
                ob5 ob5VarM7962f5 = ob8.m7962f(lb5Var2, 1.0f);
                s15 s15VarM9036c6 = qz0.m9036c(mx0Var, r6);
                int iHashCode9 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l9 = k93Var.m6082l();
                ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var, ob5VarM7962f5);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var5);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c6);
                tt4.m10372G(qh1Var5, k93Var, n16VarM6082l9);
                qh1 qh1Var10 = qh1Var2;
                ml1.m7232t(iHashCode9, k93Var, qh1Var10, k93Var);
                tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P9);
                ob5 ob5VarM7962f6 = ob8.m7962f(lb5Var2, 1.0f);
                cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 0);
                int iHashCode10 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l10 = k93Var.m6082l();
                ob5 ob5VarM11941P10 = C0863x8.m11941P(k93Var, ob5VarM7962f6);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var5);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a3);
                tt4.m10372G(qh1Var5, k93Var, n16VarM6082l10);
                ml1.m7232t(iHashCode10, k93Var, qh1Var10, k93Var);
                m770h(0, w73Var, k93Var, tc5.m10164g(k93Var, ob5VarM11941P10, qh1Var7, 1.0f, true));
                m770h(48, w73Var2, k93Var, lb5Var2);
                k93Var.m6090p(true);
                ob5 ob5VarMo10593a3 = uz0.f36301a.mo10593a(lb5Var2);
                s15 s15VarM9036c7 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode11 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l11 = k93Var.m6082l();
                ob5 ob5VarM11941P11 = C0863x8.m11941P(k93Var, ob5VarMo10593a3);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(w73Var5);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, s15VarM9036c7);
                tt4.m10372G(qh1Var5, k93Var, n16VarM6082l11);
                ml1.m7232t(iHashCode11, k93Var, qh1Var10, k93Var);
                tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P11);
                bh1Var2 = bh1Var;
                bh1Var2.mo5o(k93Var, 6);
                k93Var.m6090p(true);
                k93Var.m6090p(true);
                k93Var.m6090p(true);
            } else {
                obj = obj3;
            }
            w73Var = w73Var3;
            lb5Var2 = lb5Var;
            obj2 = obj;
            eh6Var2 = eh6Var;
            qh1Var = qh1Var4;
            qh1Var2 = qh1Var6;
            objM6051Q = new C0125d9(w73Var4, w73Var, se7Var, eh6Var2, objM4851u, (byte) 4);
            w73Var2 = w73Var4;
            se7Var2 = se7Var;
            k93Var.m6083l0(objM6051Q);
            ob5 ob5VarM2744b4 = e38.m2744b(ob5VarM7964h2, false, (y73) objM6051Q);
            Object[] objArr4 = {se7Var2, (d99) ef5VarM3830s2.getValue(), eh6Var2};
            if (i4 != 4) {
                z2 = false;
            } else {
                z2 = true;
            }
            zM6070f2 = z2 | ((i5 <= 2048 && k93Var.m6074h(eh6Var2)) || (i2 & 3072) == 2048) | k93Var.m6070f(objM4851u);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2) {
                objM6051Q2 = new d73(se7Var2, eh6Var2, objM4851u, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new d73(se7Var2, eh6Var2, objM4851u, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM1245c4 = bp8.m1245c(ob5VarM2744b4, objArr4, (PointerInputEventHandler) objM6051Q2);
            zM6074h = k93Var.m6074h(c0585pr);
            objM6051Q3 = k93Var.m6051Q();
            if (zM6074h) {
                r6 = 0;
                objM6051Q3 = new z63(c0585pr, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            } else {
                r6 = 0;
                objM6051Q3 = new z63(c0585pr, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            }
            z14.m12803a(ob5VarM1245c4, (y73) objM6051Q3, k93Var, r6);
            k93Var.m6090p(true);
            ob5 ob5VarM7962f7 = ob8.m7962f(lb5Var2, 1.0f);
            s15 s15VarM9036c8 = qz0.m9036c(mx0Var, r6);
            int iHashCode12 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l12 = k93Var.m6082l();
            ob5 ob5VarM11941P12 = C0863x8.m11941P(k93Var, ob5VarM7962f7);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c8);
            tt4.m10372G(qh1Var5, k93Var, n16VarM6082l12);
            qh1 qh1Var11 = qh1Var2;
            ml1.m7232t(iHashCode12, k93Var, qh1Var11, k93Var);
            tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P12);
            ob5 ob5VarM7962f8 = ob8.m7962f(lb5Var2, 1.0f);
            cu7 cu7VarM628a4 = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 0);
            int iHashCode13 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l13 = k93Var.m6082l();
            ob5 ob5VarM11941P13 = C0863x8.m11941P(k93Var, ob5VarM7962f8);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a4);
            tt4.m10372G(qh1Var5, k93Var, n16VarM6082l13);
            ml1.m7232t(iHashCode13, k93Var, qh1Var11, k93Var);
            m770h(0, w73Var, k93Var, tc5.m10164g(k93Var, ob5VarM11941P13, qh1Var7, 1.0f, true));
            m770h(48, w73Var2, k93Var, lb5Var2);
            k93Var.m6090p(true);
            ob5 ob5VarMo10593a4 = uz0.f36301a.mo10593a(lb5Var2);
            s15 s15VarM9036c9 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode14 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l14 = k93Var.m6082l();
            ob5 ob5VarM11941P14 = C0863x8.m11941P(k93Var, ob5VarMo10593a4);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(w73Var5);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c9);
            tt4.m10372G(qh1Var5, k93Var, n16VarM6082l14);
            ml1.m7232t(iHashCode14, k93Var, qh1Var11, k93Var);
            tt4.m10372G(qh1Var7, k93Var, ob5VarM11941P14);
            bh1Var2 = bh1Var;
            bh1Var2.mo5o(k93Var, 6);
            k93Var.m6090p(true);
            k93Var.m6090p(true);
            k93Var.m6090p(true);
        } else {
            bh1Var2 = bh1Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ek2(se7Var2, y73Var, ob5Var, eh6Var2, bh1Var2, i);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m769g(pv3 pv3Var, w73 w73Var, y73 y73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        pv3Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-13132009);
        int i2 = i | (k93Var.m6070f(pv3Var) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024) | (k93Var.m6074h(w73Var3) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            C0668rz c0668rz = pv3Var.f27941w;
            boolean zM6070f = ((i2 & 14) == 4) | k93Var.m6070f(bz0VarM5341K) | ((i2 & 112) == 32);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                Object c0872xh = new C0872xh(pv3Var, bz0VarM5341K, w73Var, null, (byte) 16);
                k93Var.m6083l0(c0872xh);
                objM6051Q = c0872xh;
            }
            ni0.m7556k((m83) objM6051Q, k93Var, c0668rz);
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), iv3.f15262a, 0L, 0L, null, new tu3((byte) 1), null, e72.m2831y(2034571651, new C0150dz(pv3Var, bz0VarM5341K, w73Var, w73Var2, y73Var, w73Var3, (byte) 2), k93Var), k93Var, (i2 >> 3) & 14, 196992, 20088);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ek2(pv3Var, w73Var, y73Var, w73Var2, w73Var3, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m770h(int i, w73 w73Var, k93 k93Var, ob5 ob5Var) {
        k93Var.m6067d0(1689214921);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = ae8.m271b(new C0346jb(w73Var, (byte) 12));
                k93Var.m6083l0(objM6051Q);
            }
            jg8 jg8Var = (jg8) objM6051Q;
            pw8.m8565b((((Number) jg8Var.getValue()).longValue() / 60) + ":" + nl8.m7659u0(2, String.valueOf(((Number) jg8Var.getValue()).longValue() % 60)), ob5Var, bc1.m1005c(0.48f, bc1.f2451e), qu4.m8959o(10), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 112) | 24960, 0, 261992);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(w73Var, ob5Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: i */
    public static ob5 m771i(ob5 ob5Var, float f) {
        return ob5Var.mo6714D(new n70(f));
    }

    /* JADX INFO: renamed from: j */
    public static final void m772j(gk9 gk9Var, ep3 ep3Var, qn4 qn4Var) {
        ep3Var.getClass();
        qn4Var.getClass();
        fw7 fw7Var = (fw7) gk9Var.m4135r("androidx.lifecycle.savedstate.vm.tag");
        if (fw7Var == null || fw7Var.f10164k) {
            return;
        }
        fw7Var.m3705p(ep3Var, qn4Var);
        en4 en4Var = qn4Var.f29073h;
        if (en4Var == en4.f8024j || en4Var.compareTo(en4.f8026l) >= 0) {
            ep3Var.m3111Y();
        } else {
            qn4Var.m8800a(new g12(qn4Var, ep3Var, (byte) 1));
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m773k(qo1 qo1Var, CancellationException cancellationException) {
        p34 p34Var = (p34) qo1Var.mo89O(ko3.f18367w);
        if (p34Var != null) {
            p34Var.mo895i(cancellationException);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final uj7 m774l(uj7 uj7Var, Float f) {
        if (uj7Var.m10736j()) {
            return uj7.f35798e;
        }
        long jM785w = f != null ? m785w((((long) Float.floatToRawIntBits(f.floatValue())) << 32) | 1065353216, uj7Var.m10733g()) : uj7Var.m10733g();
        return s85.m9657d(nq5.m7694f(uj7Var.m10732f(), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM785w >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM785w & 4294967295L)) / 2.0f)) & 4294967295L)), jM785w);
    }

    /* JADX INFO: renamed from: m */
    public static final void m775m(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                kf2.m6228h(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static final long m776n(long j, long j2, uj7 uj7Var, float f, long j3) {
        uj7 uj7VarM778p = m778p(j, j2, f, 0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float f2 = uj7Var.f35801c - uj7VarM778p.f35801c;
        float fM7751j = nv4.m7751j(fIntBitsToFloat, f2, Math.max(f2, uj7Var.f35799a - uj7VarM778p.f35799a));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f3 = uj7Var.f35802d - uj7VarM778p.f35802d;
        float fM7751j2 = nv4.m7751j(fIntBitsToFloat2, f3, Math.max(f3, uj7Var.f35800b - uj7VarM778p.f35800b));
        return (((long) Float.floatToRawIntBits(fM7751j)) << 32) | (((long) Float.floatToRawIntBits(fM7751j2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m777o(y52[] y52VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (y52 y52Var : y52VarArr) {
            length += ((((y52Var.f41341g << 1) + 7) & (-8)) / 8) + m786x(bArr, y52Var.f41335a, y52Var.f41336b).getBytes(StandardCharsets.UTF_8).length + 16 + (y52Var.f41339e << 1) + y52Var.f41340f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, C0863x8.f39935n)) {
            int length2 = y52VarArr.length;
            while (i < length2) {
                y52 y52Var2 = y52VarArr[i];
                m759W(byteArrayOutputStream, y52Var2, m786x(bArr, y52Var2.f41335a, y52Var2.f41336b));
                m758V(byteArrayOutputStream, y52Var2);
                i++;
            }
        } else {
            for (y52 y52Var3 : y52VarArr) {
                m759W(byteArrayOutputStream, y52Var3, m786x(bArr, y52Var3.f41335a, y52Var3.f41336b));
            }
            int length3 = y52VarArr.length;
            while (i < length3) {
                m758V(byteArrayOutputStream, y52VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: p */
    public static final uj7 m778p(long j, long j2, float f, long j3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        long jM7695g = nq5.m7695g((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), j3);
        long jM4957f = ib8.m4957f(f, j2);
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM4957f >> 32)) / 2.0f;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM4957f & 4294967295L)) / 2.0f;
        return s85.m9657d(nq5.m7694f(jM7695g, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L)), jM4957f);
    }

    /* JADX INFO: renamed from: q */
    public static final float m779q(long j, uj7 uj7Var) {
        return Math.max(1.0f, Math.max((uj7Var.f35801c - uj7Var.f35799a) / Float.intBitsToFloat((int) (j >> 32)), (uj7Var.f35802d - uj7Var.f35800b) / Float.intBitsToFloat((int) (j & 4294967295L))));
    }

    /* JADX INFO: renamed from: r */
    public static final tp4 m780r(s06 s06Var, long j) {
        Long lValueOf;
        Long lValueOf2;
        Long l = s06Var.f31389f;
        if (l != null) {
            long jLongValue = j - l.longValue();
            if (jLongValue < 0) {
                jLongValue = 0;
            }
            lValueOf = Long.valueOf(7200000 - jLongValue);
        } else {
            lValueOf = null;
        }
        Long lValueOf3 = s06Var.f31390g;
        if (lValueOf3 == null) {
            lValueOf3 = Long.valueOf(s06Var.f31386c);
            if (l != null) {
                lValueOf3 = null;
            }
        }
        if (lValueOf3 != null) {
            long jLongValue2 = j - lValueOf3.longValue();
            lValueOf2 = Long.valueOf(35000 - (jLongValue2 >= 0 ? jLongValue2 : 0L));
        } else {
            lValueOf2 = null;
        }
        if (lValueOf != null && (lValueOf2 == null || lValueOf.longValue() <= lValueOf2.longValue())) {
            return new tp4(lValueOf.longValue(), "ACTIVITY_LISTEN_TOKEN_EXPIRED");
        }
        if (lValueOf2 != null) {
            return new tp4(lValueOf2.longValue(), "ACTIVITY_LISTEN_RECEIPT_WINDOW_EXPIRED");
        }
        fr2.m3618q("Required value was null.");
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static final void m781s(md2 md2Var, dd3 dd3Var) {
        dd3Var.m2336c(md2Var.mo194y0().m7923v(), (dd3) md2Var.mo194y0().f25077k);
    }

    /* JADX INFO: renamed from: t */
    public static final void m782t(qo1 qo1Var) {
        p34 p34Var = (p34) qo1Var.mo89O(ko3.f18367w);
        if (p34Var != null && !p34Var.mo892g()) {
            throw p34Var.mo907w();
        }
    }

    /* JADX INFO: renamed from: u */
    public static final int m783u(View view, int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i3 = i2;
            }
            i2++;
            Object objM5864l = jt4.m5864l(view);
            view = objM5864l instanceof View ? (View) objM5864l : null;
        }
        return i3;
    }

    /* JADX INFO: renamed from: v */
    public static final View m784v(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(m783u(view, R.id.view_tree_lifecycle_owner), m783u(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i = 0;
        View view3 = view2;
        while (view != null) {
            if (i == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (m788z(view) == null) {
                i++;
                Object objM5864l = jt4.m5864l(view);
                View view4 = view2;
                view2 = view;
                view = objM5864l instanceof View ? (View) objM5864l : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    /* JADX INFO: renamed from: w */
    public static final long m785w(long j, long j2) {
        if (ib8.m4956e(j) || ib8.m4956e(j2)) {
            return 0L;
        }
        return ib8.m4957f(Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (4294967295L & j))), j);
    }

    /* JADX INFO: renamed from: x */
    public static String m786x(byte[] bArr, String str, String str2) {
        byte[] bArr2 = C0863x8.f39936o;
        byte[] bArr3 = C0863x8.f39937p;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return ov6.m8187o(new StringBuilder(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: y */
    public static final pr3 m787y() {
        pr3 pr3Var = f1927y;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("AutoMirrored.Outlined.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(20.0f, 11.0f);
        vk1Var.m11047A(7.83f);
        vk1Var.m11050D(5.59f, -5.59f);
        vk1Var.m11049C(12.0f, 4.0f);
        vk1Var.m11050D(-8.0f, 8.0f);
        vk1Var.m11050D(8.0f, 8.0f);
        vk1Var.m11050D(1.41f, -1.41f);
        vk1Var.m11049C(7.83f, 13.0f);
        vk1Var.m11047A(20.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f1927y = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: z */
    public static final ri1 m788z(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (ri1) weakReference.get();
        }
        return null;
    }
}
