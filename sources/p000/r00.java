package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r00 {

    /* JADX INFO: renamed from: A */
    public static final float f29630A;

    /* JADX INFO: renamed from: B */
    public static final oc1 f29631B;

    /* JADX INFO: renamed from: C */
    public static final float f29632C;

    /* JADX INFO: renamed from: D */
    public static final float f29633D;

    /* JADX INFO: renamed from: E */
    public static final oc1 f29634E;

    /* JADX INFO: renamed from: F */
    public static final float f29635F;

    /* JADX INFO: renamed from: G */
    public static final float f29636G;

    /* JADX INFO: renamed from: H */
    public static final gm7 f29637H;

    /* JADX INFO: renamed from: I */
    public static pr3 f29638I;

    /* JADX INFO: renamed from: J */
    public static pr3 f29639J;

    /* JADX INFO: renamed from: p */
    public static final bh1 f29655p;

    /* JADX INFO: renamed from: q */
    public static final bh1 f29656q;

    /* JADX INFO: renamed from: r */
    public static final String[] f29657r;

    /* JADX INFO: renamed from: s */
    public static final int[] f29658s;

    /* JADX INFO: renamed from: t */
    public static final C0769up f29659t;

    /* JADX INFO: renamed from: u */
    public static final oc1 f29660u;

    /* JADX INFO: renamed from: v */
    public static final oc1 f29661v;

    /* JADX INFO: renamed from: w */
    public static final float f29662w;

    /* JADX INFO: renamed from: x */
    public static final oc1 f29663x;

    /* JADX INFO: renamed from: y */
    public static final float f29664y;

    /* JADX INFO: renamed from: z */
    public static final oc1 f29665z;

    /* JADX INFO: renamed from: a */
    public static final C0853wz f29640a = new C0853wz((byte) 3);

    /* JADX INFO: renamed from: b */
    public static final C0853wz f29641b = new C0853wz((byte) 2);

    /* JADX INFO: renamed from: c */
    public static final C0890xz f29642c = new C0890xz();

    /* JADX INFO: renamed from: d */
    public static final C0958zt f29643d = new C0958zt((byte) 1);

    /* JADX INFO: renamed from: e */
    public static final C0769up f29644e = new C0769up((byte) 2);

    /* JADX INFO: renamed from: f */
    public static final C0431ll f29645f = new C0431ll((byte) 2);

    /* JADX INFO: renamed from: g */
    public static final bh1 f29646g = new bh1(1290229055, false, new ch1((byte) 0));

    /* JADX INFO: renamed from: h */
    public static final bh1 f29647h = new bh1(-82238958, false, new C0044b3((byte) 25));

    /* JADX INFO: renamed from: i */
    public static final bh1 f29648i = new bh1(1547726897, false, new C0044b3((byte) 26));

    /* JADX INFO: renamed from: j */
    public static final bh1 f29649j = new bh1(-1624603494, false, new C0044b3((byte) 27));

    /* JADX INFO: renamed from: k */
    public static final bh1 f29650k = new bh1(-411570000, false, new C0044b3((byte) 28));

    /* JADX INFO: renamed from: l */
    public static final bh1 f29651l = new bh1(1766112721, false, new C0044b3((byte) 29));

    /* JADX INFO: renamed from: m */
    public static final bh1 f29652m = new bh1(-1830361584, false, new hm0((byte) 20));

    /* JADX INFO: renamed from: n */
    public static final bh1 f29653n = new bh1(827707321, false, new kh1((byte) 14));

    /* JADX INFO: renamed from: o */
    public static final bh1 f29654o = new bh1(-1404985140, false, new kh1((byte) 15));

    static {
        new bh1(1389722569, false, new gh1((byte) 1));
        f29655p = new bh1(1149578049, false, new nh1((byte) 3));
        f29656q = new bh1(-2084619147, false, new ph1((byte) 28));
        f29657r = new String[]{"resolution", "timing", "baseInk", "bodyInk", "keyInk", "counterInk", "optics"};
        f29658s = new int[]{2, 2, 3, 3, 3, 3, 4};
        f29659t = new C0769up((byte) 28);
        oc1 oc1Var = oc1.f25187r;
        f29660u = oc1Var;
        oc1 oc1Var2 = oc1.f25183n;
        f29661v = oc1Var2;
        f29662w = 0.38f;
        f29663x = oc1Var2;
        f29664y = 0.38f;
        f29665z = oc1Var2;
        f29630A = 0.12f;
        f29631B = oc1Var;
        f29632C = 44.0f;
        f29633D = 4.0f;
        f29634E = oc1.f25190u;
        f29635F = 16.0f;
        f29636G = 4.0f;
        f29637H = new gm7((byte) 5);
    }

    /* JADX INFO: renamed from: A */
    public static final void m9049A(int i, int i2) {
        if (i <= i2) {
            return;
        }
        fr2.m3616o(tc5.m10169l("toIndex (", i, ") is greater than size (", i2, ")."));
    }

    /* JADX INFO: renamed from: B */
    public static final Bitmap m9050B(long j, int i, byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        while (Math.max(Float.intBitsToFloat((int) ((j >> 32) & 2147483647L)), Float.intBitsToFloat((int) (2147483647L & j))) / i2 > i) {
            i2 <<= 1;
        }
        options.inSampleSize = i2;
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX INFO: renamed from: C */
    public static final b52 m9051C(C0259gx c0259gx, C0663ru c0663ru, String str) {
        ?? arrayList;
        String str2;
        boolean z = c0259gx.f11892c;
        EnumC0222fx enumC0222fx = c0259gx.f11894e;
        boolean z2 = !z && enumC0222fx == null;
        String strM5641b = null;
        if (z) {
            List list = c0259gx.f11891b;
            arrayList = new ArrayList(yb1.m12566V(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    zl5.m13018R();
                    throw null;
                }
                String str3 = (String) obj;
                arrayList.add(new s42(str3, (z14.m12812k(str3, "https://rubeta.laneapi.com") || z14.m12812k(str3, "https://ru.laneapi.com")) ? jd4.m5641b(mc4.f21289Fa, new Object[0]) : i == 0 ? jd4.m5641b(mc4.f21528V9, new Object[0]) : jd4.m5641b(mc4.f21664eb, Integer.valueOf(i2))));
                i = i2;
            }
        } else {
            arrayList = wn2.f38991i;
        }
        String str4 = c0259gx.f11890a;
        if (c0663ru != null && (str2 = c0663ru.f31136a) != null) {
            str = str2;
        }
        String strM7631D0 = str != null ? nl8.m7631D0(str, "://", str) : null;
        boolean z3 = c0259gx.f11893d;
        int i3 = enumC0222fx == null ? -1 : e52.f7131a[enumC0222fx.ordinal()];
        if (i3 != -1) {
            if (i3 == 1) {
                strM5641b = jd4.m5641b(mc4.f21446Q2, new Object[0]);
            } else if (i3 == 2) {
                strM5641b = jd4.m5641b(mc4.f21387M3, new Object[0]);
            } else {
                if (i3 != 3) {
                    fr2.m3615n();
                    return null;
                }
                strM5641b = jd4.m5641b(mc4.f21501Tc, new Object[0]);
            }
        }
        return new b52(z2, arrayList, str4, strM7631D0, z3, strM5641b);
    }

    /* JADX INFO: renamed from: D */
    public static void m9052D(int i, int i2, Object obj, Object[] objArr) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, obj);
    }

    /* JADX INFO: renamed from: E */
    public static void m9053E(long[] jArr, long j) {
        int length = jArr.length;
        jArr.getClass();
        Arrays.fill(jArr, 0, length, j);
    }

    /* JADX INFO: renamed from: G */
    public static ArrayList m9055G(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: H */
    public static final String m9056H(List list) {
        StringBuilder sb = new StringBuilder();
        xb1.m12065p0(list, sb, "&", new cn3((byte) 5), 60);
        return sb.toString();
    }

    /* JADX INFO: renamed from: I */
    public static String m9057I(int i) {
        return tc5.m10168k(i, "activity with result code: ", " indicating not RESULT_OK");
    }

    /* JADX INFO: renamed from: J */
    public static final pr3 m9058J() {
        pr3 pr3Var = f29638I;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(19.0f, 6.41f);
        vk1Var.m11049C(17.59f, 5.0f);
        vk1Var.m11049C(12.0f, 10.59f);
        vk1Var.m11049C(6.41f, 5.0f);
        vk1Var.m11049C(5.0f, 6.41f);
        vk1Var.m11049C(10.59f, 12.0f);
        vk1Var.m11049C(5.0f, 17.59f);
        vk1Var.m11049C(6.41f, 19.0f);
        vk1Var.m11049C(12.0f, 13.41f);
        vk1Var.m11049C(17.59f, 19.0f);
        vk1Var.m11049C(19.0f, 17.59f);
        vk1Var.m11049C(13.41f, 12.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f29638I = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042 A[Catch: all -> 0x00b1, TryCatch #0 {, blocks: (B:4:0x0010, B:6:0x001b, B:8:0x0021, B:10:0x0029, B:12:0x0035, B:18:0x0042, B:19:0x0044, B:16:0x003c, B:21:0x0046, B:22:0x0049), top: B:57:0x0010 }] */
    /* JADX INFO: renamed from: K */
    public static ColorStateList m9059K(Context context, int i) {
        ColorStateList colorStateListM10139a;
        ColorStateList colorStateList;
        vp7 vp7Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        wp7 wp7Var = new wp7(resources, theme);
        synchronized (xp7.f40751c) {
            SparseArray sparseArray = (SparseArray) xp7.f40750b.get(wp7Var);
            colorStateListM10139a = null;
            if (sparseArray == null || sparseArray.size() <= 0 || (vp7Var = (vp7) sparseArray.get(i)) == null) {
                colorStateList = null;
            } else {
                if (vp7Var.f37423b.equals(resources.getConfiguration())) {
                    int i2 = vp7Var.f37424c;
                    if (theme == null) {
                        if (i2 == 0) {
                            colorStateList = vp7Var.f37422a;
                        }
                    } else if (i2 == theme.hashCode()) {
                        colorStateList = vp7Var.f37422a;
                    }
                }
                sparseArray.remove(i);
                colorStateList = null;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = xp7.f40749a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListM10139a = tc1.m10139a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateListM10139a == null) {
            return resources.getColorStateList(i, theme);
        }
        synchronized (xp7.f40751c) {
            WeakHashMap weakHashMap = xp7.f40750b;
            SparseArray sparseArray2 = (SparseArray) weakHashMap.get(wp7Var);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                weakHashMap.put(wp7Var, sparseArray2);
            }
            sparseArray2.append(i, new vp7(colorStateListM10139a, wp7Var.f39118a.getConfiguration(), theme));
        }
        return colorStateListM10139a;
    }

    /* JADX INFO: renamed from: L */
    public static s04 m9060L(int[] iArr) {
        return new s04(0, iArr.length - 1, 1);
    }

    /* JADX INFO: renamed from: M */
    public static int m9061M(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }

    /* JADX INFO: renamed from: N */
    public static Executor m9062N(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? gn1.m4184h(context) : new wr2(new Handler(context.getMainLooper()), (byte) 0);
    }

    /* JADX INFO: renamed from: O */
    public static final Object m9063O(te5 te5Var, fv6 fv6Var, Serializable serializable) {
        te5Var.getClass();
        fv6Var.getClass();
        Object objM10259c = te5Var.m10259c(fv6Var);
        return objM10259c == null ? serializable : objM10259c;
    }

    /* JADX INFO: renamed from: P */
    public static Long m9064P(long[] jArr, int i) {
        if (i < 0 || i >= jArr.length) {
            return null;
        }
        return Long.valueOf(jArr[i]);
    }

    /* JADX INFO: renamed from: Q */
    public static Object m9065Q(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    /* JADX INFO: renamed from: R */
    public static final db1 m9066R(gk9 gk9Var) {
        db1 db1Var;
        gk9Var.getClass();
        synchronized (f29637H) {
            db1Var = (db1) gk9Var.m4135r("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (db1Var == null) {
                qo1 qo1Var = tn2.f34412i;
                try {
                    f22 f22Var = p92.f26968a;
                    qo1Var = sv4.f32931a.f10964n;
                } catch (IllegalStateException | ym5 unused) {
                }
                db1 db1Var2 = new db1(qo1Var.mo88J(ka5.m6133c()));
                gk9Var.m4133p("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", db1Var2);
                db1Var = db1Var2;
            }
        }
        return db1Var;
    }

    /* JADX INFO: renamed from: S */
    public static int m9067S(Object[] objArr, Object obj) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T */
    public static final Object m9068T(ArrayList arrayList, pn1 pn1Var) {
        mh0 mh0Var;
        Iterator it;
        if (pn1Var instanceof mh0) {
            mh0Var = (mh0) pn1Var;
            int i = mh0Var.f22230n;
            if ((i & Integer.MIN_VALUE) != 0) {
                mh0Var.f22230n = i - Integer.MIN_VALUE;
            } else {
                mh0Var = new mh0(pn1Var);
            }
        } else {
            mh0Var = new mh0(pn1Var);
        }
        Object obj = mh0Var.f22229m;
        int i2 = mh0Var.f22230n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            it = arrayList.iterator();
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = mh0Var.f22228l;
            yy4.m12769w(obj);
        }
        while (it.hasNext()) {
            p34 p34Var = (p34) it.next();
            mh0Var.f22228l = it;
            mh0Var.f22230n = 1;
            Object objMo906t = p34Var.mo906t(mh0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo906t == ap1Var) {
                return ap1Var;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: U */
    public static String m9069U(byte[] bArr, String str, y73 y73Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str2 = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        int i2 = (i & 8) != 0 ? -1 : 32;
        if ((i & 32) != 0) {
            y73Var = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i3 = 0;
        for (byte b : bArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) str);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (y73Var != null) {
                sb.append((CharSequence) y73Var.mo37c(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            sb.append((CharSequence) "...");
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: V */
    public static Float m9070V(float[] fArr) {
        fArr.getClass();
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    /* JADX INFO: renamed from: W */
    public static final ob5 m9071W(ob5 ob5Var, y64 y64Var, bi4 bi4Var, bv5 bv5Var, boolean z) {
        return ob5Var.mo6714D(new ei4(y64Var, bi4Var, bv5Var, z));
    }

    /* JADX INFO: renamed from: X */
    public static void m9072X(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: Y */
    public static void m9073Y(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = Math.round(f);
                f += i6;
                i2++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i7 = iArr[length2];
            iArr2[length2] = Math.round(f);
            f += i7;
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m9074Z(int[] iArr, int[] iArr2, boolean z) {
        int i = 0;
        if (!z) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = iArr[i];
                iArr2[i2] = i3;
                i3 += i4;
                i++;
                i2++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i5 = iArr[length2];
            iArr2[length2] = i;
            i += i5;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final j42 m9075a(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        g13 g13VarM4353a = h13.m4353a(f);
        if (g13VarM4353a == null) {
            g13VarM4353a = new no4(f);
        }
        return new j42(f2, f, g13VarM4353a);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m9076a0(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int i5 = i - i3;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i2 < length) {
                int i7 = iArr[i2];
                iArr2[i6] = i5;
                i5 += i7;
                i2++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = i5;
            i5 += i8;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9077b(final sh2 sh2Var, final w73 w73Var, final w73 w73Var2, ob5 ob5Var, final long j, final Long l, final Map map, final t07 t07Var, final j07 j07Var, final w73 w73Var3, final m83 m83Var, k93 k93Var, final int i) {
        int i2;
        final ob5 ob5Var2;
        k93 k93Var2;
        oi8 oi8Var;
        Object obj;
        jj2 jj2Var;
        final oi8 oi8Var2;
        hy5 hy5Var;
        Object obj2;
        dp2 dp2Var;
        ef5 ef5Var;
        final ef5 ef5Var2;
        int i3;
        boolean z;
        k93 k93Var3;
        int i4;
        ef5 ef5Var3;
        ef5 ef5Var4;
        boolean z2;
        final ef5 ef5Var5;
        byte b;
        ef5 ef5Var6;
        j07 j07Var2 = j07Var;
        sh2Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(891361064);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(sh2Var) : k93Var.m6074h(sh2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        }
        int i5 = i2 | 3072;
        if ((i & 24576) == 0) {
            i5 |= k93Var.m6068e(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= k93Var.m6070f(l) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i5 |= (i & 2097152) == 0 ? k93Var.m6070f(map) : k93Var.m6074h(map) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i5 |= (16777216 & i) == 0 ? k93Var.m6070f(t07Var) : k93Var.m6074h(t07Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i5 |= (i & 134217728) == 0 ? k93Var.m6070f(j07Var2) : k93Var.m6074h(j07Var2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i5 |= k93Var.m6074h(w73Var3) ? 536870912 : 268435456;
        }
        int i6 = i5;
        if (k93Var.m6053T(i6 & 1, ((i6 & 306783379) == 306783378 && ((k93Var.m6074h(m83Var) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            k93Var.m6061a0(1899521212, k93Var.m6042H(k93Var.m6042H(sh2Var.f32272b, Integer.valueOf(sh2Var.f32274d)), sh2Var.f32273c));
            boolean z3 = ((i6 & 14) == 4 || ((i6 & 8) != 0 && k93Var.m6070f(sh2Var))) | ((i6 & 458752) == 131072) | ((i6 & 3670016) == 1048576 || ((i6 & 2097152) != 0 && k93Var.m6070f(map)));
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z3 || objM6051Q == c0769up) {
                objM6051Q = new jj2(sh2Var, l, map);
                k93Var.m6083l0(objM6051Q);
            }
            jj2 jj2Var2 = (jj2) objM6051Q;
            qn4 qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
            boolean z4 = ((en4) vv6.m11127m(qn4VarMo1185g, k93Var).getValue()) == en4.f8027m;
            final boolean zM3357y = f95.m3357y(k93Var);
            boolean z5 = z4;
            if (j07Var2 == null || (oi8Var = j07Var2.f15473g) == null) {
                oi8Var = oi8.f25508f;
            }
            boolean zM6070f = k93Var.m6070f(jj2Var2) | k93Var.m6070f(oi8Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                objM6051Q2 = new qf2(jj2Var2, oi8Var.f25509a);
                k93Var.m6083l0(objM6051Q2);
            }
            final qf2 qf2Var = (qf2) objM6051Q2;
            boolean zM6070f2 = k93Var.m6070f(jj2Var2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new lf1(qf2Var);
                k93Var.m6083l0(objM6051Q3);
            }
            final lf1 lf1Var = (lf1) objM6051Q3;
            boolean zM6070f3 = k93Var.m6070f(lf1Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q4 == c0769up) {
                dp2 dp2Var2 = new dp2(jj2Var2.f16307p.size(), lf1Var);
                dp2Var2.f6484j = new b0a(jj2Var2.f16306o, jj2Var2.f16307p.size());
                dp2Var2.m2438d(j);
                k93Var.m6083l0(dp2Var2);
                obj = dp2Var2;
            } else {
                obj = objM6051Q4;
            }
            final dp2 dp2Var3 = (dp2) obj;
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == c0769up) {
                objM6051Q5 = new hy5(0);
                k93Var.m6083l0(objM6051Q5);
            }
            hy5 hy5Var2 = (hy5) objM6051Q5;
            boolean zM6070f4 = k93Var.m6070f(dp2Var3);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q6 == c0769up) {
                ArrayList arrayList = lf1Var.f19665c;
                int size = arrayList.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        px7.m8571h("Collection contains no element matching the predicate.");
                        return;
                    }
                    Object obj3 = arrayList.get(i7);
                    int i8 = i7 + 1;
                    uf2 uf2Var = (uf2) obj3;
                    ArrayList arrayList2 = arrayList;
                    if (uf2Var.f35594a == lf2.f19672m) {
                        float f = uf2Var.f35595b;
                        fv7 fv7Var = fv7.f10100e0;
                        pj2 pj2Var = new pj2(hy5Var2, dp2Var3, f);
                        j05 j05Var = ae8.f651a;
                        objM6051Q6 = new q42(pj2Var, fv7Var);
                        k93Var.m6083l0(objM6051Q6);
                        break;
                    }
                    j07Var2 = j07Var;
                    i7 = i8;
                    arrayList = arrayList2;
                }
            }
            final jg8 jg8Var = (jg8) objM6051Q6;
            boolean zM6070f5 = k93Var.m6070f(jg8Var);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q7 == c0769up) {
                objM6051Q7 = ae8.m271b(new h50(jg8Var, (byte) 6));
                k93Var.m6083l0(objM6051Q7);
            }
            final jg8 jg8Var2 = (jg8) objM6051Q7;
            boolean zM6070f6 = k93Var.m6070f(oi8Var) | k93Var.m6070f(jj2Var2) | k93Var.m6072g(zM3357y);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q8 == c0769up) {
                oi8 oi8Var3 = oi8Var;
                objM6051Q8 = new ij2(jj2Var2, qf2Var, lf1Var, oi8Var3, zM3357y);
                jj2Var = jj2Var2;
                oi8Var2 = oi8Var3;
                k93Var.m6083l0(objM6051Q8);
            } else {
                oi8Var2 = oi8Var;
                jj2Var = jj2Var2;
            }
            ij2 ij2Var = (ij2) objM6051Q8;
            boolean zM6070f7 = k93Var.m6070f(ij2Var);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q9 == c0769up) {
                objM6051Q9 = new C0053bc(hy5Var2, ij2Var, dp2Var3, (byte) 23);
                k93Var.m6083l0(objM6051Q9);
            }
            final w73 w73Var4 = (w73) objM6051Q9;
            boolean zM6070f8 = k93Var.m6070f(oi8Var2) | k93Var.m6070f(jj2Var);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6070f8 || objM6051Q10 == c0769up) {
                List list = jj2Var.f16299h;
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ff2 ff2Var = (ff2) it.next();
                    arrayList3.add((C0765ul) oi8Var2.f25509a.get("album:" + ff2Var.f9300a));
                    it = it;
                    hy5Var2 = hy5Var2;
                }
                hy5Var = hy5Var2;
                k93Var.m6083l0(arrayList3);
                obj2 = arrayList3;
            } else {
                hy5Var = hy5Var2;
                obj2 = objM6051Q10;
            }
            final List list2 = (List) obj2;
            boolean zM6070f9 = k93Var.m6070f(oi8Var2) | k93Var.m6070f(jj2Var);
            Object objM6051Q11 = k93Var.m6051Q();
            Object obj4 = objM6051Q11;
            if (zM6070f9 || objM6051Q11 == c0769up) {
                List list3 = jj2Var.f16307p;
                ArrayList arrayList4 = new ArrayList(yb1.m12566V(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add((C0765ul) oi8Var2.f25509a.get(((wj2) it2.next()).f38841f));
                }
                k93Var.m6083l0(arrayList4);
                obj4 = arrayList4;
            }
            final List list4 = (List) obj4;
            Object[] objArr = new Object[0];
            Object objM6051Q12 = k93Var.m6051Q();
            if (objM6051Q12 == c0769up) {
                objM6051Q12 = new td2((byte) 26);
                k93Var.m6083l0(objM6051Q12);
            }
            final ef5 ef5Var7 = (ef5) cp4.m2007N(objArr, (w73) objM6051Q12, k93Var, 48);
            Object[] objArr2 = new Object[0];
            Object objM6051Q13 = k93Var.m6051Q();
            if (objM6051Q13 == c0769up) {
                objM6051Q13 = new td2((byte) 27);
                k93Var.m6083l0(objM6051Q13);
            }
            final ef5 ef5Var8 = (ef5) cp4.m2007N(objArr2, (w73) objM6051Q13, k93Var, 48);
            Object objM6051Q14 = k93Var.m6051Q();
            if (objM6051Q14 == c0769up) {
                objM6051Q14 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q14);
            }
            final ef5 ef5Var9 = (ef5) objM6051Q14;
            Object objM6051Q15 = k93Var.m6051Q();
            if (objM6051Q15 == c0769up) {
                objM6051Q15 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q15);
            }
            final ef5 ef5Var10 = (ef5) objM6051Q15;
            Object objM6051Q16 = k93Var.m6051Q();
            if (objM6051Q16 == c0769up) {
                objM6051Q16 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q16);
            }
            final ef5 ef5Var11 = (ef5) objM6051Q16;
            float f2 = (lf1Var.m6794b() ? 8500.0f : 12200.0f) + ((uf2) xb1.m12067r0(lf1Var.f19665c)).f35595b;
            Object objM6051Q17 = k93Var.m6051Q();
            if (objM6051Q17 == c0769up) {
                objM6051Q17 = i15.m4847q(Boolean.valueOf(dp2Var3.f6478d >= f2));
                k93Var.m6083l0(objM6051Q17);
            }
            ef5 ef5Var12 = (ef5) objM6051Q17;
            Object objM6051Q18 = k93Var.m6051Q();
            if (objM6051Q18 == c0769up) {
                objM6051Q18 = i15.m4847q(Boolean.valueOf(dp2Var3.f6478d >= lf1Var.f19666d));
                k93Var.m6083l0(objM6051Q18);
            }
            final ef5 ef5Var13 = (ef5) objM6051Q18;
            if (t07Var == null || j07Var2 == null) {
                k93 k93Var4 = k93Var;
                dp2Var = dp2Var3;
                ef5Var = ef5Var7;
                ef5Var2 = ef5Var8;
                qn4VarMo1185g = qn4VarMo1185g;
                i3 = 6;
                z = z5;
                k93Var4.m6065c0(-1241774246);
                k93Var4.m6090p(false);
                k93Var3 = k93Var4;
            } else {
                k93Var.m6065c0(-1242135582);
                boolean zM6074h = k93Var.m6074h(dp2Var3) | ((i6 & 234881024) == 67108864 || ((i6 & 134217728) != 0 && k93Var.m6074h(j07Var2))) | k93Var.m6070f(ef5Var7) | k93Var.m6070f(ef5Var8);
                Object objM6051Q19 = k93Var.m6051Q();
                if (zM6074h || objM6051Q19 == c0769up) {
                    final hy5 hy5Var3 = hy5Var;
                    b = 3;
                    w73 w73Var5 = new w73() { // from class: qj2
                        @Override // p000.w73
                        /* JADX INFO: renamed from: b */
                        public final Object mo240b() {
                            if (!((Boolean) ef5Var13.getValue()).booleanValue() || ((Boolean) ef5Var10.getValue()).booleanValue()) {
                                hy5Var3.m4727h();
                            }
                            ci2 ci2Var = j07Var.f15470d;
                            boolean z6 = (!((Boolean) ef5Var11.getValue()).booleanValue() || r00.m9081d(ef5Var7) || ((Boolean) ef5Var9.getValue()).booleanValue()) ? false : true;
                            boolean zBooleanValue = ((Boolean) ef5Var8.getValue()).booleanValue();
                            dp2 dp2Var4 = dp2Var3;
                            dp2Var4.getClass();
                            ci2Var.getClass();
                            return new jf2(ci2Var.m1745a((dp2Var4.f6482h && z6) ? dp2Var4.f6479e + dp2Var4.f6481g : dp2Var4.f6478d), z6, dp2Var4.f6486l, zBooleanValue);
                        }
                    };
                    ef5Var6 = ef5Var7;
                    ef5Var2 = ef5Var8;
                    k93Var.m6083l0(w73Var5);
                    objM6051Q19 = w73Var5;
                } else {
                    ef5Var6 = ef5Var7;
                    ef5Var2 = ef5Var8;
                    b = 3;
                }
                int i9 = i6 >> 21;
                dp2Var = dp2Var3;
                ef5Var = ef5Var6;
                i3 = 6;
                b04.m767e(t07Var, j07Var, z5, w73Var3, (w73) objM6051Q19, k93Var, (i9 & 14) | (j07.f15466m << b) | (i9 & 112) | ((i6 >> 18) & 7168));
                z = z5;
                k93 k93Var5 = k93Var;
                k93Var5.m6090p(false);
                k93Var3 = k93Var5;
            }
            float f3 = ((Boolean) ef5Var12.getValue()).booleanValue() ? 1.0f : 0.0f;
            if (zM3357y) {
                i4 = 0;
            } else {
                i4 = lf1Var.m6794b() ? 800 : 700;
            }
            final jg8 jg8VarM8873b = AbstractC0622qr.m8873b(f3, x11.m11780Q(i4, 0, null, i3), "echoCompletion", k93Var3, 3072, 20);
            ef5 ef5VarM4851u = i15.m4851u(m83Var, k93Var);
            final ef5 ef5VarM4851u2 = i15.m4851u(w73Var, k93Var3);
            final ef5 ef5VarM4851u3 = i15.m4851u(w73Var2, k93Var3);
            boolean zM6074h2 = k93Var3.m6074h(dp2Var) | k93Var3.m6072g(zM3357y);
            Object objM6051Q20 = k93Var3.m6051Q();
            if (zM6074h2 || objM6051Q20 == c0769up) {
                objM6051Q20 = new aw0(dp2Var, zM3357y, (byte) 3);
                k93Var3.m6083l0(objM6051Q20);
            }
            ni0.m7568q((w73) objM6051Q20, k93Var3);
            boolean zM6070f10 = k93Var3.m6070f(ef5VarM4851u) | k93Var3.m6074h(dp2Var);
            Object objM6051Q21 = k93Var3.m6051Q();
            if (zM6070f10 || objM6051Q21 == c0769up) {
                ef5Var3 = ef5Var12;
                objM6051Q21 = new C0643ra(dp2Var, ef5VarM4851u, ef5Var3, (byte) 21);
                k93Var3.m6083l0(objM6051Q21);
            } else {
                ef5Var3 = ef5Var12;
            }
            ni0.m7542b(dp2Var, (y73) objM6051Q21, k93Var3);
            boolean z6 = z && ((Boolean) ef5Var11.getValue()).booleanValue() && !((Boolean) ef5Var9.getValue()).booleanValue() && (((Boolean) ef5Var10.getValue()).booleanValue() || !m9081d(ef5Var)) && (!((Boolean) ef5Var13.getValue()).booleanValue() || ((lf1Var.m6794b() && !zM3357y) || ((Boolean) ef5Var10.getValue()).booleanValue()));
            Boolean boolValueOf = Boolean.valueOf(z6);
            boolean zM6072g = k93Var3.m6072g(z6) | k93Var3.m6070f(ef5VarM4851u) | k93Var3.m6074h(dp2Var) | k93Var3.m6074h(qn4VarMo1185g);
            final dp2 dp2Var4 = dp2Var;
            final ef5 ef5Var14 = ef5Var;
            boolean zM6070f11 = zM6072g | k93Var3.m6070f(ef5Var14) | k93Var3.m6074h(lf1Var) | k93Var3.m6064c(f2);
            Object objM6051Q22 = k93Var3.m6051Q();
            if (zM6070f11 || objM6051Q22 == c0769up) {
                ef5Var4 = ef5Var3;
                z2 = z6;
                objM6051Q22 = new tj2(z2, qn4VarMo1185g, dp2Var4, ef5VarM4851u, ef5Var4, lf1Var, f2, hy5Var, ef5Var14, ef5Var10, ef5Var13, null);
                ef5Var5 = ef5VarM4851u;
                k93Var3.m6083l0(objM6051Q22);
            } else {
                ef5Var4 = ef5Var3;
                ef5Var5 = ef5VarM4851u;
                z2 = z6;
            }
            ni0.m7558l(boolValueOf, qn4VarMo1185g, (m83) objM6051Q22, k93Var3);
            final String strM8185m = ov6.m8185m(jj2Var.f16294c, "Lane Echo ");
            final String strM2880a = ec4.m2880a((dl8) tj8.f34114T0.getValue(), new Object[0], k93Var3);
            final String strM2880a2 = ec4.m2880a((dl8) tj8.f34118V0.getValue(), new Object[0], k93Var3);
            final String strM2880a3 = ec4.m2880a(m9081d(ef5Var14) ? (dl8) xj8.f40449b.getValue() : (dl8) tj8.f34116U0.getValue(), new Object[0], k93Var3);
            final String strM2880a4 = ec4.m2880a((dl8) xj8.f40447a.getValue(), new Object[0], k93Var3);
            final String strM2880a5 = ec4.m2880a((dl8) xj8.f40451c.getValue(), new Object[0], k93Var3);
            final String strM2880a6 = ec4.m2880a((dl8) tj8.f34110R0.getValue(), new Object[0], k93Var3);
            lb5 lb5Var = lb5.f19503i;
            final jj2 jj2Var3 = jj2Var;
            final ef5 ef5Var15 = ef5Var4;
            final hy5 hy5Var4 = hy5Var;
            C0863x8.m11953b(vv6.m11134t(j15.m5437E(C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), bc1.f2448b, e65.f7205r)), z2 && !((Boolean) ef5Var4.getValue()).booleanValue(), k93Var3), fv7.f10109n, e72.m2831y(-294642261, new n83() { // from class: kj2
                /* JADX WARN: Code duplicated, block: B:45:0x027b  */
                /* JADX WARN: Code duplicated, block: B:48:0x02b3  */
                /* JADX WARN: Code duplicated, block: B:50:0x02bd  */
                /* JADX WARN: Code duplicated, block: B:53:0x02e1  */
                /* JADX WARN: Code duplicated, block: B:55:0x02e5  */
                /* JADX WARN: Code duplicated, block: B:56:0x02ed  */
                /* JADX WARN: Code duplicated, block: B:57:0x0463  */
                /* JADX WARN: Code duplicated, block: B:60:0x0479  */
                /* JADX WARN: Code duplicated, block: B:62:0x0483  */
                /* JADX WARN: Code duplicated, block: B:76:0x056c  */
                /* JADX WARN: Code duplicated, block: B:77:0x0570  */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj5, Object obj6, Object obj7) {
                    Object obj8;
                    final ef5 ef5Var16;
                    ef5 ef5Var17;
                    ef5 ef5Var18;
                    String str;
                    ef5 ef5Var19;
                    ef5 ef5Var20;
                    C0769up c0769up2;
                    mx0 mx0Var;
                    nk3 nk3Var;
                    qh1 qh1Var;
                    qh1 qh1Var2;
                    qh1 qh1Var3;
                    qh1 qh1Var4;
                    dc4 dc4Var;
                    boolean z7;
                    nk3 nk3Var2;
                    mx0 mx0Var2;
                    qh1 qh1Var5;
                    C0769up c0769up3;
                    boolean z8;
                    ef5 ef5Var21;
                    lb5 lb5Var2;
                    qh1 qh1Var6;
                    qh1 qh1Var7;
                    qh1 qh1Var8;
                    dc4 dc4Var2;
                    qh1 qh1Var9;
                    C0769up c0769up4;
                    dp2 dp2Var5;
                    byte b2;
                    lb5 lb5Var3;
                    C0769up c0769up5;
                    int i10;
                    C0769up c0769up6;
                    C0769up c0769up7;
                    ef5 ef5Var22;
                    boolean zM6070f12;
                    Object objM6051Q23;
                    pr3 pr3VarM7761t;
                    dl8 dl8Var;
                    nk3 nk3Var3 = e65.f7205r;
                    wz0 wz0Var = (wz0) obj5;
                    k93 k93Var6 = (k93) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    mx0 mx0Var3 = fv7.f10109n;
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var6.m6070f(wz0Var) ? 4 : 2;
                    }
                    if (k93Var6.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fMin = Math.min(wz0Var.m11729d() / 400.0f, wz0Var.m11728c() / 805.9113f);
                        lb5 lb5Var4 = lb5.f19503i;
                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var4, 400.0f * fMin, 805.9113f * fMin), ot7.m8136b(38.0f * fMin));
                        final String str2 = strM8185m;
                        boolean zM6070f13 = k93Var6.m6070f(str2);
                        final String str3 = strM2880a;
                        boolean zM6070f14 = zM6070f13 | k93Var6.m6070f(str3);
                        final dp2 dp2Var6 = dp2Var4;
                        boolean zM6074h3 = zM6070f14 | k93Var6.m6074h(dp2Var6);
                        final ef5 ef5Var23 = ef5Var14;
                        boolean zM6070f15 = zM6074h3 | k93Var6.m6070f(ef5Var23);
                        final String str4 = strM2880a2;
                        boolean zM6070f16 = zM6070f15 | k93Var6.m6070f(str4);
                        final String str5 = strM2880a3;
                        boolean zM6070f17 = zM6070f16 | k93Var6.m6070f(str5);
                        final String str6 = strM2880a5;
                        boolean zM6070f18 = zM6070f17 | k93Var6.m6070f(str6);
                        ef5 ef5Var24 = ef5VarM4851u3;
                        boolean zM6070f19 = zM6070f18 | k93Var6.m6070f(ef5Var24);
                        final String str7 = strM2880a6;
                        boolean zM6070f20 = zM6070f19 | k93Var6.m6070f(str7);
                        final ef5 ef5Var25 = ef5VarM4851u2;
                        boolean zM6070f21 = zM6070f20 | k93Var6.m6070f(ef5Var25);
                        Object objM6051Q24 = k93Var6.m6051Q();
                        final hy5 hy5Var5 = hy5Var4;
                        final ef5 ef5Var26 = ef5Var10;
                        C0769up c0769up8 = ti1.f33974a;
                        if (zM6070f21 || objM6051Q24 == c0769up8) {
                            ef5Var16 = ef5Var24;
                            obj8 = new y73() { // from class: lj2
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj9) {
                                    o38 o38Var = (o38) obj9;
                                    o38Var.getClass();
                                    m38.m7089g(o38Var, str2);
                                    final byte b3 = 0;
                                    final dp2 dp2Var7 = dp2Var6;
                                    final hy5 hy5Var6 = hy5Var5;
                                    final ef5 ef5Var27 = ef5Var23;
                                    final ef5 ef5Var28 = ef5Var26;
                                    final byte b4 = 1;
                                    m38.m7091i(o38Var, zl5.m13005E(new iu1(new w73() { // from class: nj2
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b5 = b3;
                                            ef5 ef5Var29 = ef5Var28;
                                            ef5 ef5Var30 = ef5Var27;
                                            hy5 hy5Var7 = hy5Var6;
                                            dp2 dp2Var8 = dp2Var7;
                                            switch (b5) {
                                                case 0:
                                                    r00.m9083e(dp2Var8, hy5Var7, ef5Var30, ef5Var29, 1);
                                                    break;
                                                default:
                                                    r00.m9083e(dp2Var8, hy5Var7, ef5Var30, ef5Var29, -1);
                                                    break;
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, str3), new iu1(new w73() { // from class: nj2
                                        @Override // p000.w73
                                        /* JADX INFO: renamed from: b */
                                        public final Object mo240b() {
                                            byte b5 = b4;
                                            ef5 ef5Var29 = ef5Var28;
                                            ef5 ef5Var30 = ef5Var27;
                                            hy5 hy5Var7 = hy5Var6;
                                            dp2 dp2Var8 = dp2Var7;
                                            switch (b5) {
                                                case 0:
                                                    r00.m9083e(dp2Var8, hy5Var7, ef5Var30, ef5Var29, 1);
                                                    break;
                                                default:
                                                    r00.m9083e(dp2Var8, hy5Var7, ef5Var30, ef5Var29, -1);
                                                    break;
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, str4), new iu1(new zq0(ef5Var27, (byte) 12), str5), new iu1(new zq0(ef5Var16, (byte) 13), str6), new iu1(new zq0(ef5Var25, (byte) 14), str7)));
                                    return dc9.f5870a;
                                }
                            };
                            ef5Var17 = ef5Var23;
                            ef5Var18 = ef5Var26;
                            str = str7;
                            k93Var6.m6083l0(obj8);
                        } else {
                            obj8 = objM6051Q24;
                            ef5Var17 = ef5Var23;
                            ef5Var18 = ef5Var26;
                            ef5Var16 = ef5Var24;
                            str = str7;
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM2814h, false, (y73) obj8);
                        boolean zM6070f22 = k93Var6.m6070f(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0101: ARITH (r6v19 'zM6070f22' boolean) = (wrap boolean:0x00fc: ARITH (wrap boolean:0x00f4: INVOKE (r8v1 'k93Var6' k93), (r22v0 ef5) VIRTUAL call: k93.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:245)) | (wrap boolean:0x00f8: INVOKE (r8v1 'k93Var6' k93), (r17v0 java.lang.Object) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:249)) A[DONT_WRAP, WRAPPED] (LINE:253)) | (wrap boolean:0x00fd: INVOKE (r8v1 'k93Var6' k93), (r2v8 'ef5Var17' ef5) VIRTUAL call: k93.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:254)) A[DECLARE_VAR] (LINE:258) in method: kj2.g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r22v0 ef5
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 2167
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.kj2.mo25g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                }, k93Var3), k93Var3, 3120, 4);
                k93Var3.m6090p(false);
                ob5Var2 = lb5Var;
                k93Var2 = k93Var3;
            } else {
                k93 k93Var6 = k93Var;
                k93Var6.m6056W();
                ob5Var2 = ob5Var;
                k93Var2 = k93Var6;
            }
            hj7 hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: oj2
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        int iM4828F = i15.m4828F(i | 1);
                        r00.m9077b(sh2Var, w73Var, w73Var2, ob5Var2, j, l, map, t07Var, j07Var, w73Var3, m83Var, (k93) obj5, iM4828F);
                        return dc9.f5870a;
                    }
                };
            }
        }

        /* JADX INFO: renamed from: b0 */
        public static void m9078b0(int i, int[] iArr, int[] iArr2, boolean z) {
            if (iArr.length != 0) {
                int i2 = 0;
                int i3 = 0;
                for (int i4 : iArr) {
                    i3 += i4;
                }
                float fMax = (i - i3) / Math.max(iArr.length - 1, 1);
                float f = (z && iArr.length == 1) ? fMax : 0.0f;
                if (z) {
                    for (int length = iArr.length - 1; -1 < length; length--) {
                        int i5 = iArr[length];
                        iArr2[length] = Math.round(f);
                        f += i5 + fMax;
                    }
                    return;
                }
                int length2 = iArr.length;
                int i6 = 0;
                while (i2 < length2) {
                    int i7 = iArr[i2];
                    iArr2[i6] = Math.round(f);
                    f += i7 + fMax;
                    i2++;
                    i6++;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static final void m9079c(dp2 dp2Var, ef5 ef5Var, ef5 ef5Var2) {
            m83 m83Var = (m83) ef5Var.getValue();
            Long lValueOf = Long.valueOf((long) dp2Var.f6478d);
            Boolean bool = (Boolean) ef5Var2.getValue();
            bool.booleanValue();
            m83Var.mo5o(lValueOf, bool);
        }

        /* JADX INFO: renamed from: c0 */
        public static void m9080c0(int i, int[] iArr, int[] iArr2, boolean z) {
            int i2 = 0;
            int i3 = 0;
            for (int i4 : iArr) {
                i3 += i4;
            }
            float length = (i - i3) / (iArr.length + 1);
            if (z) {
                float f = length;
                for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                    int i5 = iArr[length2];
                    iArr2[length2] = Math.round(f);
                    f += i5 + length;
                }
                return;
            }
            int length3 = iArr.length;
            float f2 = length;
            int i6 = 0;
            while (i2 < length3) {
                int i7 = iArr[i2];
                iArr2[i6] = Math.round(f2);
                f2 += i7 + length;
                i2++;
                i6++;
            }
        }

        /* JADX INFO: renamed from: d */
        public static final boolean m9081d(ef5 ef5Var) {
            return ((Boolean) ef5Var.getValue()).booleanValue();
        }

        /* JADX INFO: renamed from: d0 */
        public static final es1 m9082d0(byte[] bArr, boolean z) {
            bArr.getClass();
            ds1 ds1VarM9084e0 = m9084e0(bArr, z);
            if (ds1VarM9084e0 != null) {
                float f = ds1VarM9084e0.f6611b;
                long j = ds1VarM9084e0.f6610a;
                if (z) {
                    return new es1(j, null);
                }
                Bitmap bitmapM9050B = m9050B(j, 1280, bArr);
                if (bitmapM9050B != null) {
                    int width = bitmapM9050B.getWidth();
                    int height = bitmapM9050B.getHeight();
                    Matrix matrix = new Matrix();
                    if (ds1VarM9084e0.f6612c) {
                        matrix.setScale(-1.0f, 1.0f);
                    }
                    matrix.postRotate(f);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapM9050B, 0, 0, width, height, matrix, true);
                    bitmapCreateBitmap.getClass();
                    if (bitmapCreateBitmap != bitmapM9050B) {
                        bitmapM9050B.recycle();
                    }
                    return new es1(b04.m756T(f, j), new C0765ul(bitmapCreateBitmap));
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public static final void m9083e(dp2 dp2Var, hy5 hy5Var, ef5 ef5Var, ef5 ef5Var2, int i) {
            float fM816y;
            int i2;
            int i3;
            boolean zBooleanValue = ((Boolean) ef5Var.getValue()).booleanValue();
            int i4 = dp2Var.f6475a;
            float f = dp2Var.f6482h ? dp2Var.f6480f : dp2Var.f6478d;
            boolean z = false;
            int i5 = 0;
            while (true) {
                if (i5 < 12) {
                    lf1 lf1Var = dp2Var.f6476b;
                    if (lf1Var == null) {
                        if (f < 6800.0f) {
                            i2 = 0;
                        } else if (f < 16800.0f) {
                            i2 = 1;
                        } else if (f < 19000.0f) {
                            i2 = 2;
                        } else if (f < 30000.0f || i4 == 0) {
                            i2 = 3;
                        } else if (f < 31700.0f) {
                            i2 = 4;
                        } else if (f < 37100.0f) {
                            i2 = 5;
                        } else {
                            i2 = f < 43500.0f ? 6 : 7;
                        }
                        switch (nv4.m7752k(i2 + i, 0, i4 != 0 ? 7 : 3)) {
                            case 0:
                                fM816y = 4800.0f;
                                break;
                            case 1:
                                fM816y = 14500.0f;
                                break;
                            case 2:
                                fM816y = 18250.0f;
                                break;
                            case 3:
                                fM816y = 27300.0f;
                                break;
                            case 4:
                                fM816y = 31250.0f;
                                break;
                            case pv6.STRING_FIELD_NUMBER /* 5 */:
                                fM816y = 35900.0f;
                                break;
                            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                                fM816y = 40700.0f;
                                break;
                            default:
                                fM816y = 48200.0f;
                                break;
                        }
                    } else {
                        bp4 bp4Var = lf1Var.f19667e;
                        ArrayList arrayList = lf1Var.f19665c;
                        if (f < ((uf2) xb1.m12067r0(arrayList)).f35595b || i <= 0) {
                            if (f < (lf1Var.m6794b() ? 8500.0f : 12200.0f) + ((uf2) xb1.m12067r0(arrayList)).f35595b || i >= 0) {
                                ListIterator listIterator = bp4Var.listIterator(bp4Var.mo526a());
                                while (true) {
                                    ag3 ag3Var = (ag3) listIterator;
                                    if (!ag3Var.hasPrevious()) {
                                        i3 = -1;
                                    } else if (f >= ((kf1) ag3Var.previous()).f17747a) {
                                        i3 = ag3Var.f729j;
                                    }
                                }
                                fM816y = ((kf1) bp4Var.get(nv4.m7752k(i3 + i, 0, bp4Var.size() - 1))).f17748b;
                            } else {
                                fM816y = lf1Var.m6795d((uf2) xb1.m12067r0(arrayList));
                            }
                        } else {
                            fM816y = lf1Var.f19666d;
                        }
                    }
                    List list = (List) dp2Var.f6484j.f1944i;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                d99 d99Var = (d99) it.next();
                                if (fM816y >= ((Number) d99Var.f5747j).floatValue() && fM816y < ((Number) d99Var.f5748k).floatValue()) {
                                    if (fM816y != f) {
                                        i5++;
                                        f = fM816y;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    fM816y = dp2Var.f6484j.m816y(f);
                }
            }
            if (dp2Var.f6482h) {
                dp2Var.f6480f = fM816y;
            } else {
                if (!zBooleanValue && !dp2Var.f6483i) {
                    z = true;
                }
                dp2Var.f6485k = z;
                if (Math.abs(fM816y - dp2Var.f6478d) >= 0.1f) {
                    dp2Var.f6479e = dp2Var.f6478d;
                    dp2Var.f6480f = fM816y;
                    dp2Var.f6481g = 0.0f;
                    dp2Var.f6482h = true;
                }
            }
            ef5Var2.setValue(Boolean.valueOf(dp2Var.f6482h));
            hy5Var.m4728i(hy5Var.m4727h() + 1);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0067  */
        /* JADX INFO: renamed from: e0 */
        public static final ds1 m9084e0(byte[] bArr, boolean z) {
            int i;
            int iM2095e;
            BitmapFactory.Options options = new BitmapFactory.Options();
            boolean z2 = true;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i2 = options.outWidth;
            gs2 gs2Var = null;
            if (i2 <= 0 || (i = options.outHeight) <= 0) {
                return null;
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i2)) << 32) | (((long) Float.floatToRawIntBits(i)) & 4294967295L);
            if (z) {
                return new ds1(0.0f, jFloatToRawIntBits, false);
            }
            try {
                gs2Var = new gs2(new ByteArrayInputStream(bArr));
            } catch (IOException unused) {
            }
            float fM4277k = gs2Var != null ? gs2Var.m4277k() : 0.0f;
            if (gs2Var == null) {
                z2 = false;
            } else {
                cs2 cs2VarM4269c = gs2Var.m4269c("Orientation");
                if (cs2VarM4269c != null) {
                    try {
                        iM2095e = cs2VarM4269c.m2095e(gs2Var.f11742g);
                    } catch (NumberFormatException unused2) {
                        iM2095e = 1;
                    }
                } else {
                    iM2095e = 1;
                }
                if (iM2095e != 2 && iM2095e != 7 && iM2095e != 4 && iM2095e != 5) {
                    z2 = false;
                }
            }
            return new ds1(fM4277k, jFloatToRawIntBits, z2);
        }

        /* JADX INFO: renamed from: f */
        public static final C0206fh m9085f(b13 b13Var, p13 p13Var, k93 k93Var) {
            b13Var.getClass();
            l13[] l13VarArr = new l13[0];
            rf8 rf8Var = new rf8(3);
            int i = p13Var.f26607i;
            if (1 > i || i >= 1001) {
                ty3.m10581a("'wght' value must be in [1, 1000]. Actual: " + i);
            }
            n13 n13Var = new n13(i);
            ArrayList arrayList = rf8Var.f30415a;
            arrayList.add(n13Var);
            arrayList.add(new m13(0.0f));
            rf8Var.m9268a(l13VarArr);
            o13 o13Var = new o13((l13[]) arrayList.toArray(new l13[arrayList.size()]));
            ((go7) k93Var.m6078j(io7.f14949b)).getClass();
            fo7 fo7VarM4219a = go7.m4219a(k93Var);
            boolean zM6070f = k93Var.m6070f(fo7VarM4219a) | k93Var.m6070f(b13Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = io7.m5232b(b13Var, fo7VarM4219a).f27603b;
                k93Var.m6083l0(objM6051Q);
            }
            AssetManager assets = ((Context) k93Var.m6078j(AbstractC0097ck.f4513b)).getAssets();
            assets.getClass();
            return new C0206fh(assets, (String) objM6051Q, p13Var, o13Var);
        }

        /* JADX INFO: renamed from: f0 */
        public static Intent m9086f0(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
            return Build.VERSION.SDK_INT >= 33 ? context.registerReceiver(broadcastReceiver, intentFilter, null, null, 2) : context.registerReceiver(broadcastReceiver, intentFilter, null, null, 0);
        }

        /* JADX INFO: renamed from: g */
        public static List m9087g(Object[] objArr) {
            objArr.getClass();
            List listAsList = Arrays.asList(objArr);
            listAsList.getClass();
            return listAsList;
        }

        /* JADX INFO: renamed from: g0 */
        public static final long m9088g0(float f, long j) {
            float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f);
            float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
            return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: h */
        public static final Object m9089h(ArrayList arrayList, zo8 zo8Var) {
            if (arrayList.isEmpty()) {
                return wn2.f38991i;
            }
            y22[] y22VarArr = (y22[]) arrayList.toArray(new y22[0]);
            jh0 jh0Var = new jh0(y22VarArr);
            t61 t61Var = new t61(1, iz1.m5335C(zo8Var));
            t61Var.m10088v();
            int length = y22VarArr.length;
            hh0[] hh0VarArr = new hh0[length];
            for (int i = 0; i < length; i++) {
                bo8 bo8Var = y22VarArr[i];
                bo8Var.start();
                hh0 hh0Var = new hh0(jh0Var, t61Var);
                hh0Var.f12797n = b04.m741E(bo8Var, true, hh0Var);
                hh0VarArr[i] = hh0Var;
            }
            ih0 ih0Var = new ih0(hh0VarArr);
            for (int i2 = 0; i2 < length; i2++) {
                hh0 hh0Var2 = hh0VarArr[i2];
                hh0Var2.getClass();
                t00.f33165a.putObjectVolatile(hh0Var2, hh0.f12795p, ih0Var);
            }
            if (t61Var.m10087u() instanceof xm5) {
                t61Var.m10091y(ih0Var);
            } else {
                ih0Var.m5102b();
            }
            return t61Var.m10086t();
        }

        /* JADX INFO: renamed from: h0 */
        public static char m9090h0(char[] cArr) {
            int length = cArr.length;
            if (length == 0) {
                px7.m8571h("Array is empty.");
                return (char) 0;
            }
            if (length == 1) {
                return cArr[0];
            }
            fr2.m3618q("Array has more than one element.");
            return (char) 0;
        }

        /* JADX INFO: renamed from: i */
        public static int m9091i(Context context, String str) {
            if (str == null) {
                fr2.m3614m("permission must be non-null");
                return 0;
            }
            if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                return context.checkPermission(str, Process.myPid(), Process.myUid());
            }
            return new hn5(context).f13073a.areNotificationsEnabled() ? 0 : -1;
        }

        /* JADX INFO: renamed from: i0 */
        public static boolean m9092i0(byte[] bArr, byte[] bArr2) {
            if (bArr2 != null && bArr.length >= bArr2.length) {
                for (int i = 0; i < bArr2.length; i++) {
                    if (bArr[i] == bArr2[i]) {
                    }
                }
                return true;
            }
            return false;
        }

        /* JADX INFO: renamed from: j */
        public static final byte[] m9093j(Bitmap bitmap) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray.length <= 5242880) {
                return byteArray;
            }
            int i = 85;
            byte[] bArr = null;
            int i2 = 30;
            while (i2 <= i) {
                int i3 = ((i - i2) / 2) + i2;
                byteArrayOutputStream.reset();
                bitmap.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                if (byteArray2.length <= 5242880) {
                    i2 = i3 + 1;
                    bArr = byteArray2;
                } else {
                    i = i3 - 1;
                }
            }
            if (bArr != null) {
                return bArr;
            }
            for (float f = 0.8f; f > 0.2f; f *= 0.8f) {
                int width = (int) (bitmap.getWidth() * f);
                int height = (int) (bitmap.getHeight() * f);
                if (width < 200 || height < 200) {
                    break;
                }
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                bitmapCreateScaledBitmap.getClass();
                byteArrayOutputStream.reset();
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream);
                byte[] byteArray3 = byteArrayOutputStream.toByteArray();
                bitmapCreateScaledBitmap.recycle();
                if (byteArray3.length <= 5242880) {
                    return byteArray3;
                }
            }
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }

        /* JADX INFO: renamed from: j0 */
        public static final Bitmap m9094j0(Image image) {
            Image.Plane[] planes = image.getPlanes();
            planes.getClass();
            Image.Plane plane = planes[0];
            int height = image.getHeight() * image.getWidth();
            int[] iArr = new int[height];
            plane.getBuffer().asIntBuffer().get(iArr);
            for (int i = 0; i < height; i++) {
                int i2 = iArr[i];
                iArr[i] = jo7.m5793P(jo7.m5800g(i2 & 255, (i2 >> 8) & 255, (i2 >> 16) & 255, (i2 >> 24) & 255));
            }
            return Bitmap.createBitmap(iArr, image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0011 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:9:0x000f A[RETURN] */
        /* JADX INFO: renamed from: k */
        public static boolean m9095k(int[] iArr, int i) {
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                if (i == iArr[i2]) {
                    if (i2 >= 0) {
                        return true;
                    }
                    return false;
                }
                i2++;
            }
            i2 = -1;
            if (i2 >= 0) {
                return true;
            }
            return false;
        }

        /* JADX INFO: renamed from: k0 */
        public static List m9096k0(double[] dArr) {
            int length = dArr.length;
            if (length == 0) {
                return wn2.f38991i;
            }
            if (length == 1) {
                return zl5.m13004D(Double.valueOf(dArr[0]));
            }
            ArrayList arrayList = new ArrayList(dArr.length);
            for (double d : dArr) {
                arrayList.add(Double.valueOf(d));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: l */
        public static boolean m9097l(Object[] objArr, Object obj) {
            objArr.getClass();
            return m9067S(objArr, obj) >= 0;
        }

        /* JADX INFO: renamed from: l0 */
        public static List m9098l0(float[] fArr) {
            int length = fArr.length;
            if (length == 0) {
                return wn2.f38991i;
            }
            if (length == 1) {
                return zl5.m13004D(Float.valueOf(fArr[0]));
            }
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f : fArr) {
                arrayList.add(Float.valueOf(f));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: m */
        public static Parcelable m9099m(Parcelable parcelable, Parcelable.Creator creator) {
            if (parcelable == null) {
                return null;
            }
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelable.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                return (Parcelable) creator.createFromParcel(parcelObtain);
            } finally {
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: m0 */
        public static List m9100m0(int[] iArr) {
            int length = iArr.length;
            if (length == 0) {
                return wn2.f38991i;
            }
            if (length == 1) {
                return zl5.m13004D(Integer.valueOf(iArr[0]));
            }
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i : iArr) {
                arrayList.add(Integer.valueOf(i));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: n */
        public static ArrayList m9101n(List list, Parcelable.Creator creator) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(m9099m((Parcelable) list.get(i), creator));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: n0 */
        public static List m9102n0(long[] jArr) {
            int length = jArr.length;
            if (length == 0) {
                return wn2.f38991i;
            }
            if (length == 1) {
                return zl5.m13004D(Long.valueOf(jArr[0]));
            }
            ArrayList arrayList = new ArrayList(jArr.length);
            for (long j : jArr) {
                arrayList.add(Long.valueOf(j));
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: o */
        public static long[] m9103o(Serializable serializable) {
            if (!(serializable instanceof int[])) {
                if (serializable instanceof long[]) {
                    return (long[]) serializable;
                }
                return null;
            }
            int[] iArr = (int[]) serializable;
            long[] jArr = new long[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                jArr[i] = iArr[i];
            }
            return jArr;
        }

        /* JADX INFO: renamed from: o0 */
        public static List m9104o0(Object[] objArr) {
            objArr.getClass();
            int length = objArr.length;
            if (length == 0) {
                return wn2.f38991i;
            }
            if (length == 1) {
                return zl5.m13004D(objArr[0]);
            }
            List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
            listAsList.getClass();
            return listAsList;
        }

        /* JADX INFO: renamed from: p */
        public static void m9105p(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
            bArr.getClass();
            bArr2.getClass();
            System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        }

        /* JADX INFO: renamed from: p0 */
        public static List m9106p0(boolean[] zArr) {
            int length = zArr.length;
            if (length == 0) {
                return wn2.f38991i;
            }
            if (length == 1) {
                return zl5.m13004D(Boolean.valueOf(zArr[0]));
            }
            ArrayList arrayList = new ArrayList(zArr.length);
            for (boolean z : zArr) {
                arrayList.add(Boolean.valueOf(z));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: q */
        public static void m9107q(int i, int i2, int i3, int[] iArr, int[] iArr2) {
            iArr.getClass();
            iArr2.getClass();
            System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
        }

        /* JADX INFO: renamed from: q0 */
        public static Set m9108q0(Object[] objArr) {
            int length = objArr.length;
            if (length == 0) {
                return co2.f4694i;
            }
            if (length == 1) {
                return i15.m4855y(objArr[0]);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(s05.m9521t(objArr.length));
            for (Object obj : objArr) {
                linkedHashSet.add(obj);
            }
            return linkedHashSet;
        }

        /* JADX INFO: renamed from: r */
        public static void m9109r(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
            objArr.getClass();
            objArr2.getClass();
            System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
        }

        /* JADX INFO: renamed from: r0 */
        public static void m9110r0(View view, float[] fArr, float[] fArr2, int[] iArr) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                m9110r0((View) parent, fArr, fArr2, iArr);
                AbstractC0021ak.m323A(fArr, -view.getScrollX(), -view.getScrollY(), fArr2);
                AbstractC0021ak.m323A(fArr, view.getLeft(), view.getTop(), fArr2);
            } else {
                view.getLocationInWindow(iArr);
                AbstractC0021ak.m323A(fArr, -view.getScrollX(), -view.getScrollY(), fArr2);
                AbstractC0021ak.m323A(fArr, iArr[0], iArr[1], fArr2);
            }
            Matrix matrix = view.getMatrix();
            if (matrix.isIdentity()) {
                return;
            }
            a25.m45A(matrix, fArr2);
            AbstractC0021ak.m357z(fArr, fArr2);
        }

        /* JADX INFO: renamed from: s */
        public static void m9111s(char[] cArr, char[] cArr2, int i, int i2, int i3) {
            cArr.getClass();
            cArr2.getClass();
            System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
        }

        /* JADX INFO: renamed from: s0 */
        public static final boolean m9112s0(Throwable th, w73 w73Var) {
            List listAsList;
            Object objInvoke;
            th.getClass();
            Integer num = h34.f12113a;
            i62 i62Var = null;
            if (num == null || num.intValue() >= 19) {
                Throwable[] suppressed = th.getSuppressed();
                suppressed.getClass();
                listAsList = Arrays.asList(suppressed);
                listAsList.getClass();
            } else {
                Method method = u36.f35053b;
                if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                    listAsList = wn2.f38991i;
                } else {
                    listAsList = Arrays.asList((Throwable[]) objInvoke);
                    listAsList.getClass();
                }
            }
            int size = listAsList.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                if (((Throwable) listAsList.get(i)) instanceof i62) {
                    return false;
                }
            }
            try {
                li1 li1Var = (li1) w73Var.mo240b();
                if (li1Var != null) {
                    List list = li1Var.f19786a;
                    if (li1Var.f19787b) {
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ((mi1) list.get(i2)).getClass();
                        }
                    } else if (!list.isEmpty()) {
                        z = true;
                    }
                }
                if (z) {
                    li1Var.getClass();
                    i62Var = new i62(li1Var);
                }
            } catch (Throwable th2) {
                i62Var = th2;
            }
            if (i62Var != null) {
                kf2.m6228h(th, i62Var);
            }
            return z;
        }

        /* JADX INFO: renamed from: t */
        public static void m9113t(float[] fArr, float[] fArr2, int i, int i2, int i3) {
            fArr.getClass();
            fArr2.getClass();
            System.arraycopy(fArr, i2, fArr2, i, i3 - i2);
        }

        /* JADX INFO: renamed from: t0 */
        public static final void m9114t0(x36 x36Var) {
            Integer num;
            x36Var.getClass();
            int i = x36Var.f39676e;
            String str = x36Var.f39674c;
            if (!m9108q0(new String[]{"spotify", "soundcloud", "yandex"}).contains(x36Var.f39673b)) {
                fr2.m3618q("Failed requirement.");
                return;
            }
            if (!m9108q0(new String[]{"QUEUED", "RUNNING", "COMPLETED", "FAILED"}).contains(str)) {
                fr2.m3618q("Failed requirement.");
                return;
            }
            if (x36Var.f39681j < 0 || i < 0 || i >= 101 || x36Var.f39677f < 0 || x36Var.f39679h < 0 || x36Var.f39680i < 0 || ((num = x36Var.f39678g) != null && num.intValue() < 0)) {
                fr2.m3618q("Failed requirement.");
            } else {
                if (z14.m12812k(str, "COMPLETED") || i < 100) {
                    return;
                }
                fr2.m3618q("Failed requirement.");
            }
        }

        /* JADX INFO: renamed from: u */
        public static void m9115u(long[] jArr, long[] jArr2, int i, int i2, int i3) {
            jArr.getClass();
            jArr2.getClass();
            System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
        }

        /* JADX WARN: Code duplicated, block: B:109:0x019f  */
        /* JADX WARN: Code duplicated, block: B:118:0x01c1 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #33 {all -> 0x01d5, blocks: (B:116:0x01b5, B:118:0x01c1, B:121:0x01cb), top: B:267:0x01b5, outer: #36 }] */
        /* JADX WARN: Code duplicated, block: B:121:0x01cb A[Catch: all -> 0x01d5, TRY_ENTER, TRY_LEAVE, TryCatch #33 {all -> 0x01d5, blocks: (B:116:0x01b5, B:118:0x01c1, B:121:0x01cb), top: B:267:0x01b5, outer: #36 }] */
        /* JADX WARN: Code duplicated, block: B:136:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:140:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:141:0x01f8  */
        /* JADX WARN: Code duplicated, block: B:150:0x0218 A[Catch: all -> 0x0241, TryCatch #24 {all -> 0x0241, blocks: (B:148:0x0212, B:150:0x0218, B:151:0x021c, B:153:0x0222), top: B:259:0x0212 }] */
        /* JADX WARN: Code duplicated, block: B:153:0x0222 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #24 {all -> 0x0241, blocks: (B:148:0x0212, B:150:0x0218, B:151:0x021c, B:153:0x0222), top: B:259:0x0212 }] */
        /* JADX WARN: Code duplicated, block: B:215:0x029f  */
        /* JADX WARN: Code duplicated, block: B:220:0x02aa  */
        /* JADX WARN: Code duplicated, block: B:227:0x02b9  */
        /* JADX WARN: Code duplicated, block: B:251:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:259:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:276:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:277:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:279:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:281:0x0227 A[EDGE_INSN: B:281:0x0227->B:155:0x0227 BREAK  A[LOOP:0: B:151:0x021c->B:282:?], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:52:0x0109 A[Catch: IllegalStateException -> 0x0124, IOException -> 0x0129, all -> 0x0139, TRY_LEAVE, TryCatch #34 {IOException -> 0x0129, IllegalStateException -> 0x0124, blocks: (B:50:0x00ff, B:52:0x0109, B:57:0x011c, B:58:0x0121), top: B:279:0x00ff, outer: #19 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x011c A[Catch: IllegalStateException -> 0x0124, IOException -> 0x0129, all -> 0x0139, TRY_ENTER, TryCatch #34 {IOException -> 0x0129, IllegalStateException -> 0x0124, blocks: (B:50:0x00ff, B:52:0x0109, B:57:0x011c, B:58:0x0121), top: B:279:0x00ff, outer: #19 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0162 A[Catch: all -> 0x0179, TRY_LEAVE, TryCatch #18 {all -> 0x0179, blocks: (B:83:0x0156, B:85:0x0162, B:88:0x0171, B:89:0x0176), top: B:251:0x0156 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x0171 A[Catch: all -> 0x0179, TRY_ENTER, TryCatch #18 {all -> 0x0179, blocks: (B:83:0x0156, B:85:0x0162, B:88:0x0171, B:89:0x0176), top: B:251:0x0156 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x0184 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:99:0x0186 A[Catch: IllegalStateException -> 0x018a, IOException -> 0x0191, FileNotFoundException -> 0x0196, TRY_LEAVE, TryCatch #33 {FileNotFoundException -> 0x0196, IOException -> 0x0191, IllegalStateException -> 0x018a, blocks: (B:81:0x014e, B:86:0x016c, B:99:0x0186, B:97:0x0183, B:96:0x0180), top: B:280:0x014e }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v18 */
        /* JADX WARN: Type inference failed for: r7v20 */
        /* JADX WARN: Type inference failed for: r7v21 */
        /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
        /* JADX WARN: Type inference failed for: r7v23 */
        /* JADX WARN: Type inference failed for: r7v24 */
        /* JADX WARN: Type inference failed for: r7v25 */
        /* JADX WARN: Type inference failed for: r7v26, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r7v27, types: [int] */
        /* JADX WARN: Type inference failed for: r7v28 */
        /* JADX WARN: Type inference failed for: r7v29 */
        /* JADX WARN: Type inference failed for: r7v34 */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v41 */
        /* JADX WARN: Type inference failed for: r7v42 */
        /* JADX WARN: Type inference failed for: r7v43 */
        /* JADX WARN: Type inference failed for: r7v44 */
        /* JADX WARN: Type inference failed for: r7v45 */
        /* JADX WARN: Type inference failed for: r7v46 */
        /* JADX WARN: Type inference failed for: r7v47 */
        /* JADX WARN: Type inference failed for: r7v48 */
        /* JADX WARN: Type inference failed for: r7v49 */
        /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r7v50 */
        /* JADX WARN: Type inference failed for: r7v51 */
        /* JADX WARN: Type inference failed for: r7v52 */
        /* JADX WARN: Type inference failed for: r7v53 */
        /* JADX WARN: Type inference failed for: r7v54 */
        /* JADX WARN: Type inference failed for: r7v55 */
        /* JADX WARN: Type inference failed for: r7v56 */
        /* JADX WARN: Type inference failed for: r7v57 */
        /* JADX WARN: Type inference failed for: r7v58 */
        /* JADX WARN: Type inference failed for: r7v59 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v8 */
        /* JADX WARN: Type inference failed for: r7v9 */
        /* JADX WARN: Type inference failed for: r9v13 */
        /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX INFO: renamed from: u0 */
        public static void m9116u0(Context context, Executor executor, l87 l87Var, boolean z) {
            boolean z2;
            ?? M4381a;
            y52[] y52VarArrM751O;
            y52[] y52VarArr;
            l87 l87Var2;
            y52[] y52VarArr2;
            byte[] bArr;
            ?? r7;
            byte[] bArr2;
            ?? r8;
            boolean z3;
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            FileOutputStream fileOutputStream;
            Throwable th2;
            FileChannel channel;
            FileLock fileLockTryLock;
            byte[] bArr3;
            int i;
            ?? r9;
            boolean z4;
            ?? byteArrayOutputStream;
            ?? r10;
            h52 h52Var;
            ?? r11;
            String str;
            FileInputStream fileInputStreamM4381a;
            ?? r12;
            ?? r13;
            boolean z5;
            Context applicationContext = context.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
            AssetManager assets = applicationContext.getAssets();
            String name = new File(applicationInfo.sourceDir).getName();
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
                File filesDir = context.getFilesDir();
                if (!z) {
                    File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                    if (file.exists()) {
                        try {
                            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                            try {
                                long j = dataInputStream.readLong();
                                dataInputStream.close();
                                z5 = j == packageInfo.lastUpdateTime;
                                if (z5) {
                                    l87Var.mo2115e(2, null);
                                }
                            } catch (Throwable th3) {
                                try {
                                    dataInputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (IOException unused) {
                            z5 = false;
                        }
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        y97.m12552c(context, false);
                        return;
                    }
                }
                Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
                byte[] bArr4 = b04.f1921s;
                File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
                h52 h52Var2 = new h52(assets, executor, l87Var, name, file2);
                byte[] bArr5 = h52Var2.f12185c;
                if (bArr5 != null) {
                    if (!file2.exists()) {
                        try {
                            if (file2.createNewFile()) {
                                h52Var2.f12188f = true;
                                M4381a = h52Var2.m4381a(assets, "dexopt/baseline.prof");
                                if (M4381a != 0) {
                                    if (Arrays.equals(bArr4, ni0.m7538Y(M4381a, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    y52VarArrM751O = b04.m751O(M4381a, ni0.m7538Y(M4381a, 4), h52Var2.f12187e);
                                    M4381a.close();
                                    h52Var2.f12189g = y52VarArrM751O;
                                }
                                y52VarArr = h52Var2.f12189g;
                                if (y52VarArr != null) {
                                    str = "dexopt/baseline.profm";
                                    fileInputStreamM4381a = h52Var2.m4381a(assets, "dexopt/baseline.profm");
                                    r11 = str;
                                    if (fileInputStreamM4381a == null) {
                                        if (fileInputStreamM4381a != null) {
                                            fileInputStreamM4381a.close();
                                            r11 = str;
                                        }
                                        h52Var = null;
                                        M4381a = r11;
                                    } else {
                                        if (Arrays.equals(b04.f1922t, ni0.m7538Y(fileInputStreamM4381a, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrM7538Y = ni0.m7538Y(fileInputStreamM4381a, 4);
                                        h52Var2.f12189g = b04.m748L(fileInputStreamM4381a, bArrM7538Y, bArr5, y52VarArr);
                                        fileInputStreamM4381a.close();
                                        h52Var = h52Var2;
                                        M4381a = bArrM7538Y;
                                    }
                                    if (h52Var != null) {
                                        h52Var2 = h52Var;
                                    }
                                }
                                l87Var2 = h52Var2.f12184b;
                                y52VarArr2 = h52Var2.f12189g;
                                bArr = h52Var2.f12185c;
                                r7 = M4381a;
                                r7 = M4381a;
                                if (y52VarArr2 != null) {
                                    byteArrayOutputStream = h52Var2.f12188f;
                                    if (byteArrayOutputStream != 0) {
                                        fr2.m3619r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        return;
                                    }
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    byteArrayOutputStream.write(bArr4);
                                    byteArrayOutputStream.write(bArr);
                                    if (b04.m757U(byteArrayOutputStream, bArr, y52VarArr2)) {
                                        h52Var2.f12190h = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r10 = byteArrayOutputStream;
                                        h52Var2.f12189g = null;
                                        r7 = r10;
                                    } else {
                                        l87Var2.mo2115e(5, null);
                                        h52Var2.f12189g = null;
                                        byteArrayOutputStream.close();
                                        r7 = byteArrayOutputStream;
                                    }
                                }
                                bArr2 = h52Var2.f12190h;
                                if (bArr2 != null) {
                                    if (h52Var2.f12188f) {
                                        fr2.m3619r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        return;
                                    }
                                    byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                    fileOutputStream = new FileOutputStream(h52Var2.f12186d);
                                    channel = fileOutputStream.getChannel();
                                    fileLockTryLock = channel.tryLock();
                                    if (fileLockTryLock != null) {
                                        if (fileLockTryLock.isValid()) {
                                            bArr3 = new byte[512];
                                            while (true) {
                                                i = byteArrayInputStream.read(bArr3);
                                                if (i > 0) {
                                                    break;
                                                    break;
                                                }
                                                fileOutputStream.write(bArr3, 0, i);
                                            }
                                            r9 = 1;
                                            h52Var2.m4382b(1, null);
                                            fileLockTryLock.close();
                                            channel.close();
                                            fileOutputStream.close();
                                            byteArrayInputStream.close();
                                            h52Var2.f12190h = null;
                                            h52Var2.f12189g = null;
                                            z3 = true;
                                        }
                                    }
                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                }
                                z3 = false;
                                r9 = 1;
                                if (z3) {
                                    m9072X(packageInfo, filesDir);
                                }
                                z4 = z3;
                                r12 = r9;
                            } else {
                                h52Var2.m4382b(4, null);
                            }
                        } catch (IOException unused2) {
                            z2 = true;
                            h52Var2.m4382b(4, null);
                        }
                    } else if (file2.canWrite()) {
                        h52Var2.f12188f = true;
                        try {
                            M4381a = h52Var2.m4381a(assets, "dexopt/baseline.prof");
                        } catch (FileNotFoundException e) {
                            l87Var.mo2115e(6, e);
                            M4381a = 0;
                        } catch (IOException e2) {
                            l87Var.mo2115e(7, e2);
                            M4381a = 0;
                        }
                        try {
                            if (M4381a != 0) {
                                try {
                                    if (Arrays.equals(bArr4, ni0.m7538Y(M4381a, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    y52VarArrM751O = b04.m751O(M4381a, ni0.m7538Y(M4381a, 4), h52Var2.f12187e);
                                    try {
                                        M4381a.close();
                                    } catch (IOException e3) {
                                        l87Var.mo2115e(7, e3);
                                    }
                                    h52Var2.f12189g = y52VarArrM751O;
                                } catch (IOException e4) {
                                    l87Var.mo2115e(7, e4);
                                    try {
                                        M4381a.close();
                                    } catch (IOException e5) {
                                        l87Var.mo2115e(7, e5);
                                    }
                                    y52VarArrM751O = null;
                                } catch (IllegalStateException e6) {
                                    l87Var.mo2115e(8, e6);
                                    M4381a.close();
                                    y52VarArrM751O = null;
                                }
                            }
                            y52VarArr = h52Var2.f12189g;
                            if (y52VarArr != null && (M4381a = Build.VERSION.SDK_INT) >= 31) {
                                try {
                                    str = "dexopt/baseline.profm";
                                    fileInputStreamM4381a = h52Var2.m4381a(assets, "dexopt/baseline.profm");
                                    r11 = str;
                                    if (fileInputStreamM4381a == null) {
                                        try {
                                            if (Arrays.equals(b04.f1922t, ni0.m7538Y(fileInputStreamM4381a, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            byte[] bArrM7538Y2 = ni0.m7538Y(fileInputStreamM4381a, 4);
                                            h52Var2.f12189g = b04.m748L(fileInputStreamM4381a, bArrM7538Y2, bArr5, y52VarArr);
                                            fileInputStreamM4381a.close();
                                            h52Var = h52Var2;
                                            M4381a = bArrM7538Y2;
                                        } catch (Throwable th5) {
                                            try {
                                                fileInputStreamM4381a.close();
                                                throw th5;
                                            } catch (Throwable th6) {
                                                th5.addSuppressed(th6);
                                                throw th5;
                                            }
                                        }
                                    } else {
                                        if (fileInputStreamM4381a != null) {
                                            fileInputStreamM4381a.close();
                                            r11 = str;
                                        }
                                        h52Var = null;
                                        M4381a = r11;
                                    }
                                } catch (FileNotFoundException e7) {
                                    l87Var.mo2115e(9, e7);
                                    r11 = M4381a;
                                } catch (IOException e8) {
                                    l87Var.mo2115e(7, e8);
                                    r11 = M4381a;
                                } catch (IllegalStateException e9) {
                                    h52Var2.f12189g = null;
                                    l87Var.mo2115e(8, e9);
                                    r11 = M4381a;
                                }
                                if (h52Var != null) {
                                    h52Var2 = h52Var;
                                }
                            }
                            l87Var2 = h52Var2.f12184b;
                            y52VarArr2 = h52Var2.f12189g;
                            bArr = h52Var2.f12185c;
                            r7 = M4381a;
                            r7 = M4381a;
                            if (y52VarArr2 != null && bArr != null) {
                                byteArrayOutputStream = h52Var2.f12188f;
                                if (byteArrayOutputStream != 0) {
                                    fr2.m3619r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byteArrayOutputStream.write(bArr4);
                                        byteArrayOutputStream.write(bArr);
                                        if (b04.m757U(byteArrayOutputStream, bArr, y52VarArr2)) {
                                            l87Var2.mo2115e(5, null);
                                            h52Var2.f12189g = null;
                                            byteArrayOutputStream.close();
                                            r7 = byteArrayOutputStream;
                                        } else {
                                            h52Var2.f12190h = byteArrayOutputStream.toByteArray();
                                            byteArrayOutputStream.close();
                                            r10 = byteArrayOutputStream;
                                            h52Var2.f12189g = null;
                                            r7 = r10;
                                        }
                                    } catch (Throwable th7) {
                                        try {
                                            byteArrayOutputStream.close();
                                            throw th7;
                                        } catch (Throwable th8) {
                                            th7.addSuppressed(th8);
                                            throw th7;
                                        }
                                    }
                                } catch (IOException e10) {
                                    l87Var2.mo2115e(7, e10);
                                    r10 = byteArrayOutputStream;
                                } catch (IllegalStateException e11) {
                                    l87Var2.mo2115e(8, e11);
                                    r10 = byteArrayOutputStream;
                                }
                            }
                            bArr2 = h52Var2.f12190h;
                            if (bArr2 != null) {
                                z3 = false;
                                r9 = 1;
                            } else {
                                try {
                                    if (h52Var2.f12188f) {
                                        fr2.m3619r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                        return;
                                    }
                                    try {
                                        try {
                                            byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                            try {
                                                try {
                                                    fileOutputStream = new FileOutputStream(h52Var2.f12186d);
                                                    try {
                                                        try {
                                                            channel = fileOutputStream.getChannel();
                                                            try {
                                                                fileLockTryLock = channel.tryLock();
                                                                try {
                                                                    try {
                                                                        if (fileLockTryLock != null) {
                                                                            try {
                                                                                if (fileLockTryLock.isValid()) {
                                                                                    bArr3 = new byte[512];
                                                                                    while (true) {
                                                                                        i = byteArrayInputStream.read(bArr3);
                                                                                        if (i > 0) {
                                                                                            break;
                                                                                        } else {
                                                                                            fileOutputStream.write(bArr3, 0, i);
                                                                                        }
                                                                                    }
                                                                                    r9 = 1;
                                                                                    h52Var2.m4382b(1, null);
                                                                                    fileLockTryLock.close();
                                                                                    channel.close();
                                                                                    fileOutputStream.close();
                                                                                    byteArrayInputStream.close();
                                                                                    h52Var2.f12190h = null;
                                                                                    h52Var2.f12189g = null;
                                                                                    z3 = true;
                                                                                }
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                                Throwable th10 = th;
                                                                                if (fileLockTryLock == null) {
                                                                                    throw th10;
                                                                                }
                                                                                try {
                                                                                    fileLockTryLock.close();
                                                                                    throw th10;
                                                                                } catch (Throwable th11) {
                                                                                    th10.addSuppressed(th11);
                                                                                    throw th10;
                                                                                }
                                                                            }
                                                                        }
                                                                        throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                    } catch (Throwable th12) {
                                                                        th = th12;
                                                                        Throwable th13 = th;
                                                                        if (channel == null) {
                                                                            throw th13;
                                                                        }
                                                                        try {
                                                                            channel.close();
                                                                            throw th13;
                                                                        } catch (Throwable th14) {
                                                                            th13.addSuppressed(th14);
                                                                            throw th13;
                                                                        }
                                                                    }
                                                                } catch (Throwable th15) {
                                                                    th = th15;
                                                                }
                                                            } catch (Throwable th16) {
                                                                th = th16;
                                                            }
                                                        } catch (Throwable th17) {
                                                            th = th17;
                                                            th2 = th;
                                                            try {
                                                                fileOutputStream.close();
                                                                throw th2;
                                                            } catch (Throwable th18) {
                                                                th2.addSuppressed(th18);
                                                                throw th2;
                                                            }
                                                        }
                                                    } catch (Throwable th19) {
                                                        th = th19;
                                                        th2 = th;
                                                        fileOutputStream.close();
                                                        throw th2;
                                                    }
                                                } catch (Throwable th20) {
                                                    th = th20;
                                                    th = th;
                                                    try {
                                                        byteArrayInputStream.close();
                                                        throw th;
                                                    } catch (Throwable th21) {
                                                        th.addSuppressed(th21);
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th22) {
                                                th = th22;
                                                th = th;
                                                byteArrayInputStream.close();
                                                throw th;
                                            }
                                        } catch (FileNotFoundException e12) {
                                            e = e12;
                                            r7 = 1;
                                            h52Var2.m4382b(6, e);
                                            r8 = r7;
                                            h52Var2.f12190h = null;
                                            h52Var2.f12189g = null;
                                            z3 = false;
                                            r9 = r8;
                                        } catch (IOException e13) {
                                            e = e13;
                                            r7 = 1;
                                            h52Var2.m4382b(7, e);
                                            r8 = r7;
                                            h52Var2.f12190h = null;
                                            h52Var2.f12189g = null;
                                            z3 = false;
                                            r9 = r8;
                                        }
                                    } catch (FileNotFoundException e14) {
                                        e = e14;
                                        h52Var2.m4382b(6, e);
                                        r8 = r7;
                                        h52Var2.f12190h = null;
                                        h52Var2.f12189g = null;
                                        z3 = false;
                                        r9 = r8;
                                    } catch (IOException e15) {
                                        e = e15;
                                        h52Var2.m4382b(7, e);
                                        r8 = r7;
                                        h52Var2.f12190h = null;
                                        h52Var2.f12189g = null;
                                        z3 = false;
                                        r9 = r8;
                                    }
                                } catch (Throwable th23) {
                                    h52Var2.f12190h = null;
                                    h52Var2.f12189g = null;
                                    throw th23;
                                }
                            }
                            if (z3) {
                                m9072X(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r12 = r9;
                        } catch (Throwable th24) {
                            try {
                                M4381a.close();
                                throw th24;
                            } catch (IOException e16) {
                                l87Var.mo2115e(7, e16);
                                throw th24;
                            }
                        }
                    } else {
                        h52Var2.m4382b(4, null);
                    }
                    if (z4 || !z) {
                        r13 = 0;
                    } else {
                        r13 = r12;
                    }
                    y97.m12552c(context, r13);
                }
                h52Var2.m4382b(3, Integer.valueOf(Build.VERSION.SDK_INT));
                z2 = true;
                z4 = false;
                r12 = z2;
                if (z4) {
                    r13 = 0;
                } else {
                    r13 = 0;
                }
                y97.m12552c(context, r13);
            } catch (PackageManager.NameNotFoundException e17) {
                l87Var.mo2115e(7, e17);
                y97.m12552c(context, false);
            }
        }

        /* JADX INFO: renamed from: v */
        public static /* synthetic */ void m9117v(int i, int i2, int i3, int[] iArr, int[] iArr2) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = iArr.length;
            }
            m9107q(i, 0, i2, iArr, iArr2);
        }

        /* JADX INFO: renamed from: w */
        public static /* synthetic */ void m9118w(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = objArr.length;
            }
            m9109r(0, i, i2, objArr, objArr2);
        }

        /* JADX INFO: renamed from: x */
        public static /* synthetic */ void m9119x(int i, int i2, float[] fArr, float[] fArr2) {
            int i3 = (i2 & 2) != 0 ? 0 : 4;
            if ((i2 & 8) != 0) {
                i = fArr.length;
            }
            m9113t(fArr, fArr2, i3, 0, i);
        }

        /* JADX INFO: renamed from: y */
        public static byte[] m9120y(byte[] bArr, int i, int i2) {
            bArr.getClass();
            m9049A(i2, bArr.length);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
            bArrCopyOfRange.getClass();
            return bArrCopyOfRange;
        }

        /* JADX INFO: renamed from: z */
        public static Object[] m9121z(Object[] objArr, int i, int i2) {
            objArr.getClass();
            m9049A(i2, objArr.length);
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
    }
