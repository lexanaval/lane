package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: x8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0863x8 {

    /* JADX INFO: renamed from: u */
    public static al9 f39942u;

    /* JADX INFO: renamed from: v */
    public static pr3 f39943v;

    /* JADX INFO: renamed from: w */
    public static pr3 f39944w;

    /* JADX INFO: renamed from: x */
    public static pr3 f39945x;

    /* JADX INFO: renamed from: y */
    public static pr3 f39946y;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f39947a;

    /* JADX INFO: renamed from: b */
    public static final bh1 f39923b = new bh1(-402785143, false, new hm0((byte) 23));

    /* JADX INFO: renamed from: c */
    public static final bh1 f39924c = new bh1(970178880, false, new hm0((byte) 24));

    /* JADX INFO: renamed from: d */
    public static final bh1 f39925d = new bh1(-1404118862, false, new hm0((byte) 25));

    /* JADX INFO: renamed from: e */
    public static final bh1 f39926e = new bh1(-540652631, false, new hm0((byte) 26));

    /* JADX INFO: renamed from: f */
    public static final bh1 f39927f = new bh1(-2091666574, false, new dh1((byte) 3));

    /* JADX INFO: renamed from: g */
    public static final bh1 f39928g = new bh1(-1380990105, false, new lh1((byte) 4));

    /* JADX INFO: renamed from: h */
    public static final bh1 f39929h = new bh1(-146080328, false, new nh1((byte) 4));

    /* JADX INFO: renamed from: i */
    public static final bh1 f39930i = new bh1(-1759434350, false, new qh1((byte) 5));

    /* JADX INFO: renamed from: j */
    public static final C0878xn f39931j = new C0878xn((byte) 3);

    /* JADX INFO: renamed from: k */
    public static final Object f39932k = new Object();

    /* JADX INFO: renamed from: l */
    public static final byte[] f39933l = {48, 49, 53, 0};

    /* JADX INFO: renamed from: m */
    public static final byte[] f39934m = {48, 49, 48, 0};

    /* JADX INFO: renamed from: n */
    public static final byte[] f39935n = {48, 48, 57, 0};

    /* JADX INFO: renamed from: o */
    public static final byte[] f39936o = {48, 48, 53, 0};

    /* JADX INFO: renamed from: p */
    public static final byte[] f39937p = {48, 48, 49, 0};

    /* JADX INFO: renamed from: q */
    public static final byte[] f39938q = {48, 48, 49, 0};

    /* JADX INFO: renamed from: r */
    public static final byte[] f39939r = {48, 48, 50, 0};

    /* JADX INFO: renamed from: s */
    public static final Object f39940s = new Object();

    /* JADX INFO: renamed from: t */
    public static final Object f39941t = new Object();

    public /* synthetic */ C0863x8(byte b) {
        this.f39947a = b;
    }

    /* JADX INFO: renamed from: A */
    public static void m11926A(String str, String str2) {
        synchronized (f39932k) {
            Log.e(str, m11964k(str2, null));
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m11927B(String str, String str2, Throwable th) {
        synchronized (f39932k) {
            Log.e(str, m11964k(str2, th));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r0.equals("IMPORT_TARGET_CAPACITY_EXCEEDED") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r0.equals("RATE_LIMITED") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009d, code lost:
    
        if (r0.equals("IMPORT_CAPACITY_EXCEEDED") != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a7, code lost:
    
        return p000.jd4.m5641b(p000.mc4.f21696gd, new java.lang.Object[0]);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String m11928C(p000.kt3 r3) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0863x8.m11928C(kt3):java.lang.String");
    }

    /* JADX INFO: renamed from: D */
    public static final int m11929D(int i, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iM12820t = z14.m12820t(((n24) arrayList.get(i3)).f23142b, i);
            if (iM12820t < 0) {
                i2 = i3 + 1;
            } else {
                if (iM12820t <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX INFO: renamed from: E */
    public static final be4 m11930E(be4 be4Var) {
        be4 be4Var2;
        be4 be4VarMo631B = be4Var.mo631B();
        while (true) {
            be4 be4Var3 = be4VarMo631B;
            be4Var2 = be4Var;
            be4Var = be4Var3;
            if (be4Var == null) {
                break;
            }
            be4VarMo631B = be4Var.mo631B();
        }
        im5 im5Var = be4Var2 instanceof im5 ? (im5) be4Var2 : null;
        if (im5Var == null) {
            return be4Var2;
        }
        im5 im5Var2 = im5Var;
        while (true) {
            im5Var2 = im5Var2.f14789E;
            if (im5Var2 == null) {
                return im5Var;
            }
            im5Var = im5Var2;
        }
    }

    /* JADX INFO: renamed from: F */
    public static final int m11931F(p13 p13Var, int i) {
        boolean z = p13Var.compareTo(p13.f26600l) >= 0;
        boolean z2 = i == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    /* JADX INFO: renamed from: G */
    public static final Object m11932G(br3 br3Var, C0826w8 c0826w8) {
        Object obj = br3Var.f3173q.f39193a.get(c0826w8);
        if (obj != null) {
            return obj;
        }
        Object obj2 = br3Var.f3175s.f43759e.f39193a.get(c0826w8);
        return obj2 == null ? c0826w8.f38345a : obj2;
    }

    /* JADX INFO: renamed from: H */
    public static final Object m11933H(yu5 yu5Var, C0826w8 c0826w8) {
        Object obj = yu5Var.f42376j.f39193a.get(c0826w8);
        return obj == null ? c0826w8.f38345a : obj;
    }

    /* JADX INFO: renamed from: I */
    public static final pr3 m11934I() {
        pr3 pr3Var = f39945x;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Group", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(9.0f, 13.75f);
        vk1VarM7216d.m11066y(-2.34f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
        vk1VarM7216d.m11049C(2.0f, 19.0f);
        vk1VarM7216d.m11048B(14.0f);
        vk1VarM7216d.m11061O(-1.75f);
        vk1VarM7216d.m11066y(0.0f, -2.33f, -4.66f, -3.5f, -7.0f, -3.5f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(4.34f, 17.0f);
        vk1VarM7216d.m11066y(0.84f, -0.58f, 2.87f, -1.25f, 4.66f, -1.25f);
        vk1VarM7216d.m11056J(3.82f, 0.67f, 4.66f, 1.25f);
        vk1VarM7216d.m11049C(4.34f, 17.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(9.0f, 12.0f);
        vk1VarM7216d.m11066y(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        vk1VarM7216d.m11055I(10.93f, 5.0f, 9.0f, 5.0f);
        vk1VarM7216d.m11055I(5.5f, 6.57f, 5.5f, 8.5f);
        vk1VarM7216d.m11055I(7.07f, 12.0f, 9.0f, 12.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(9.0f, 7.0f);
        vk1VarM7216d.m11066y(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        vk1VarM7216d.m11055I(9.83f, 10.0f, 9.0f, 10.0f);
        vk1VarM7216d.m11056J(-1.5f, -0.67f, -1.5f, -1.5f);
        vk1VarM7216d.m11055I(8.17f, 7.0f, 9.0f, 7.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(16.04f, 13.81f);
        vk1VarM7216d.m11066y(1.16f, 0.84f, 1.96f, 1.96f, 1.96f, 3.44f);
        vk1VarM7216d.m11049C(18.0f, 19.0f);
        vk1VarM7216d.m11048B(4.0f);
        vk1VarM7216d.m11061O(-1.75f);
        vk1VarM7216d.m11066y(0.0f, -2.02f, -3.5f, -3.17f, -5.96f, -3.44f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(15.0f, 12.0f);
        vk1VarM7216d.m11066y(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        vk1VarM7216d.m11055I(16.93f, 5.0f, 15.0f, 5.0f);
        vk1VarM7216d.m11066y(-0.54f, 0.0f, -1.04f, 0.13f, -1.5f, 0.35f);
        vk1VarM7216d.m11066y(0.63f, 0.89f, 1.0f, 1.98f, 1.0f, 3.15f);
        vk1VarM7216d.m11056J(-0.37f, 2.26f, -1.0f, 3.15f);
        vk1VarM7216d.m11066y(0.46f, 0.22f, 0.96f, 0.35f, 1.5f, 0.35f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f39945x = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: J */
    public static final Object m11935J(Object obj, Object obj2, Object obj3) {
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var == null) {
            return null;
        }
        Object obj4 = c44Var.f3701b;
        Object obj5 = c44Var.f3700a;
        if (z14.m12812k(obj5, obj2) && z14.m12812k(obj4, obj3)) {
            return obj;
        }
        Object objM11935J = m11935J(obj5, obj2, obj3);
        return objM11935J == null ? m11935J(obj4, obj2, obj3) : objM11935J;
    }

    /* JADX INFO: renamed from: K */
    public static final pr3 m11936K() {
        pr3 pr3Var = f39946y;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.LibraryAddCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(20.0f, 4.0f);
        vk1Var.m11061O(12.0f);
        vk1Var.m11047A(8.0f);
        vk1Var.m11060N(4.0f);
        vk1Var.m11047A(20.0f);
        vk1Var.m11052F(20.0f, 2.0f);
        vk1Var.m11047A(8.0f);
        vk1Var.m11065x(6.9f, 2.0f, 6.0f, 2.9f, 6.0f, 4.0f);
        vk1Var.m11061O(12.0f);
        vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        vk1Var.m11048B(12.0f);
        vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        vk1Var.m11060N(4.0f);
        vk1Var.m11065x(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        vk1Var.m11049C(20.0f, 2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(12.47f, 14.0f);
        vk1Var.m11049C(9.0f, 10.5f);
        vk1Var.m11050D(1.4f, -1.41f);
        vk1Var.m11050D(2.07f, 2.08f);
        vk1Var.m11049C(17.6f, 6.0f);
        vk1Var.m11049C(19.0f, 7.41f);
        vk1Var.m11049C(12.47f, 14.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(4.0f, 6.0f);
        vk1Var.m11047A(2.0f);
        vk1Var.m11061O(14.0f);
        vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        vk1Var.m11048B(14.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11047A(4.0f);
        vk1Var.m11060N(6.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f39946y = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: L */
    public static final pg8 m11937L(de8 de8Var) {
        pg8 pg8Var = de8Var.f6022i;
        pg8Var.getClass();
        return (pg8) sd8.m9772s(pg8Var, de8Var);
    }

    /* JADX INFO: renamed from: M */
    public static final int m11938M(de8 de8Var) {
        pg8 pg8Var = de8Var.f6022i;
        pg8Var.getClass();
        return ((pg8) sd8.m9759f(pg8Var)).f27266e;
    }

    /* JADX INFO: renamed from: N */
    public static void m11939N(String str, String str2) {
        synchronized (f39932k) {
            Log.i(str, m11964k(str2, null));
        }
    }

    /* JADX INFO: renamed from: O */
    public static final ob5 m11940O(k93 k93Var, ob5 ob5Var) {
        if (ob5Var.mo5016d(new md1((byte) 23))) {
            return ob5Var;
        }
        k93Var.m6057X(1219399079, 0, null, null);
        ob5 ob5Var2 = (ob5) ob5Var.mo5017g(new C0928z(k93Var, (byte) 13), lb5.f19503i);
        k93Var.m6090p(false);
        return ob5Var2;
    }

    /* JADX INFO: renamed from: P */
    public static final ob5 m11941P(k93 k93Var, ob5 ob5Var) {
        k93Var.m6065c0(439770924);
        ob5 ob5VarM11940O = m11940O(k93Var, ob5Var);
        k93Var.m6090p(false);
        return ob5VarM11940O;
    }

    /* JADX INFO: renamed from: Q */
    public static final boolean m11942Q(de8 de8Var, y73 y73Var) {
        int i;
        AbstractC0336j1 abstractC0336j1;
        Object objMo37c;
        nd8 nd8VarM9761h;
        boolean zM11967n;
        do {
            synchronized (f39940s) {
                pg8 pg8Var = de8Var.f6022i;
                pg8Var.getClass();
                pg8 pg8Var2 = (pg8) sd8.m9759f(pg8Var);
                i = pg8Var2.f27265d;
                abstractC0336j1 = pg8Var2.f27264c;
            }
            abstractC0336j1.getClass();
            z16 z16VarMo5424h = abstractC0336j1.mo5424h();
            objMo37c = y73Var.mo37c(z16VarMo5424h);
            AbstractC0336j1 abstractC0336j1M12836f = z16VarMo5424h.m12836f();
            if (z14.m12812k(abstractC0336j1M12836f, abstractC0336j1)) {
                break;
            }
            pg8 pg8Var3 = de8Var.f6022i;
            pg8Var3.getClass();
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM11967n = m11967n((pg8) sd8.m9776w(pg8Var3, de8Var, nd8VarM9761h), i, abstractC0336j1M12836f, true);
            }
            sd8.m9765l(nd8VarM9761h, de8Var);
        } while (!zM11967n);
        return ((Boolean) objMo37c).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    public static Object m11943S(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* JADX INFO: renamed from: T */
    public static final void m11944T(jc8 jc8Var, int i, Object obj) {
        int iM5589g = jc8Var.m5589g(i);
        Object[] objArr = jc8Var.f16032c;
        Object obj2 = objArr[iM5589g];
        objArr[iM5589g] = ti1.f33974a;
        if (obj == obj2) {
            return;
        }
        xi1.m12177a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ")");
    }

    /* JADX INFO: renamed from: U */
    public static final void m11945U(ArrayList arrayList, int i, int i2) {
        int iM11929D = m11929D(i, arrayList);
        if (iM11929D < 0) {
            iM11929D = -(iM11929D + 1);
        }
        while (iM11929D < arrayList.size() && ((n24) arrayList.get(iM11929D)).f23142b < i2) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x00aa. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0019. Please report as an issue. */
    /* JADX INFO: renamed from: V */
    public static final uj7 m11946V(uj7 uj7Var, xc2 xc2Var, long j, Float f, uj7 uj7Var2, float f2) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3;
        float f3;
        float fFloatValue;
        float fFloatValue2;
        float f4 = uj7Var.f35799a;
        float fIntBitsToFloat4 = uj7Var.f35800b;
        float f5 = uj7Var.f35801c;
        float f6 = uj7Var.f35802d;
        switch (xc2Var.ordinal()) {
            case 1:
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + f4;
                fIntBitsToFloat2 = f6;
                fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L)) + fIntBitsToFloat4;
                f4 = fIntBitsToFloat;
                fIntBitsToFloat3 = f5;
                break;
            case 2:
                fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) + f5;
                fIntBitsToFloat2 = f6;
                fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L)) + fIntBitsToFloat4;
                f4 = f4;
                break;
            case 3:
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + f4;
                fIntBitsToFloat4 = fIntBitsToFloat4;
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + f6;
                f4 = fIntBitsToFloat;
                fIntBitsToFloat3 = f5;
                break;
            case 4:
                fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) + f5;
                fIntBitsToFloat4 = fIntBitsToFloat4;
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + f6;
                f4 = f4;
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                f4 = f4;
                fIntBitsToFloat2 = f6;
                fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L)) + fIntBitsToFloat4;
                fIntBitsToFloat3 = f5;
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                f4 = f4;
                fIntBitsToFloat4 = fIntBitsToFloat4;
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + f6;
                fIntBitsToFloat3 = f5;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + f4;
                fIntBitsToFloat4 = fIntBitsToFloat4;
                fIntBitsToFloat2 = f6;
                f4 = fIntBitsToFloat;
                fIntBitsToFloat3 = f5;
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) + f5;
                fIntBitsToFloat2 = f6;
                break;
            default:
                fIntBitsToFloat3 = f5;
                fIntBitsToFloat2 = f6;
                break;
        }
        float fFloatValue3 = fIntBitsToFloat3 - f4;
        float fFloatValue4 = fIntBitsToFloat2 - fIntBitsToFloat4;
        if (f != null) {
            switch (xc2Var.ordinal()) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (Math.abs(fFloatValue3 - (f5 - f4)) <= f.floatValue() * Math.abs(fFloatValue4 - (f6 - fIntBitsToFloat4))) {
                        fFloatValue = f.floatValue();
                        fFloatValue3 = fFloatValue * fFloatValue4;
                    } else {
                        fFloatValue2 = f.floatValue();
                        fFloatValue4 = fFloatValue3 / fFloatValue2;
                    }
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    fFloatValue = f.floatValue();
                    fFloatValue3 = fFloatValue * fFloatValue4;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    fFloatValue2 = f.floatValue();
                    fFloatValue4 = fFloatValue3 / fFloatValue2;
                    break;
            }
        }
        if (fFloatValue3 < f2) {
            if (f != null) {
                fFloatValue4 = f2 / f.floatValue();
            }
            fFloatValue3 = f2;
        }
        if (fFloatValue4 < f2) {
            if (f != null) {
                fFloatValue3 = f.floatValue() * f2;
            }
            fFloatValue4 = f2;
        }
        float f7 = uj7Var2.f35801c;
        float f8 = uj7Var2.f35800b;
        float f9 = uj7Var2.f35802d;
        float f10 = uj7Var2.f35799a;
        float fMin = f7 - f10;
        float fMin2 = f9 - f8;
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (uj7Var.m10732f() >> 32));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (uj7Var.m10732f() & 4294967295L));
        switch (xc2Var.ordinal()) {
            case 1:
                fMin = f5 - f10;
                fMin2 = f6 - f8;
                break;
            case 2:
                fMin = f7 - f4;
                fMin2 = f6 - f8;
                break;
            case 3:
                fMin = f5 - f10;
                fMin2 = f9 - fIntBitsToFloat4;
                break;
            case 4:
                fMin = f7 - f4;
                fMin2 = f9 - fIntBitsToFloat4;
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                fMin = Math.min(fIntBitsToFloat5 - f10, f7 - fIntBitsToFloat5) * 2.0f;
                fMin2 = xc2Var != xc2.f40094n ? f9 - fIntBitsToFloat4 : f6 - f8;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                fMin = xc2Var == xc2.f40096p ? f5 - f10 : f7 - f4;
                fMin2 = Math.min(fIntBitsToFloat6 - f8, f9 - fIntBitsToFloat6) * 2.0f;
                break;
        }
        if (fFloatValue3 > fMin) {
            if (f != null) {
                fFloatValue4 = fMin / f.floatValue();
            }
            fFloatValue3 = fMin;
        }
        if (fFloatValue4 <= fMin2) {
            fMin2 = fFloatValue4;
        } else if (f != null) {
            fFloatValue3 = f.floatValue() * fMin2;
        }
        switch (xc2Var.ordinal()) {
            case 1:
                f3 = f5 - fFloatValue3;
                fIntBitsToFloat4 = f6 - fMin2;
                break;
            case 2:
                f5 = f4 + fFloatValue3;
                fIntBitsToFloat4 = f6 - fMin2;
                f3 = f4;
                break;
            case 3:
                f3 = f5 - fFloatValue3;
                f6 = fIntBitsToFloat4 + fMin2;
                break;
            case 4:
                f5 = f4 + fFloatValue3;
                f6 = fIntBitsToFloat4 + fMin2;
                f3 = f4;
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                fIntBitsToFloat4 = f6 - fMin2;
                float f11 = fFloatValue3 / 2.0f;
                f3 = fIntBitsToFloat5 - f11;
                f5 = fIntBitsToFloat5 + f11;
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                f6 = fIntBitsToFloat4 + fMin2;
                float f12 = fFloatValue3 / 2.0f;
                f3 = fIntBitsToFloat5 - f12;
                f5 = fIntBitsToFloat5 + f12;
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                float f13 = fMin2 / 2.0f;
                fIntBitsToFloat4 = fIntBitsToFloat6 - f13;
                f6 = fIntBitsToFloat6 + f13;
                f3 = f5 - fFloatValue3;
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                f5 = f4 + fFloatValue3;
                float f14 = fMin2 / 2.0f;
                fIntBitsToFloat4 = fIntBitsToFloat6 - f14;
                f6 = fIntBitsToFloat6 + f14;
                f3 = f4;
                break;
            default:
                f5 = fIntBitsToFloat3;
                f3 = f4;
                f6 = fIntBitsToFloat2;
                fIntBitsToFloat4 = fIntBitsToFloat4;
                break;
        }
        return new uj7(f3, fIntBitsToFloat4, f5, f6);
    }

    /* JADX INFO: renamed from: W */
    public static ComponentName m11947W(Context context, Intent intent) {
        synchronized (f39941t) {
            m11973t(context);
            boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
            intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
            ComponentName componentNameStartService = context.startService(intent);
            if (componentNameStartService == null) {
                return null;
            }
            if (!booleanExtra) {
                f39942u.m387a();
            }
            return componentNameStartService;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X */
    public static final Object m11948X(int i, Object obj, C0206fh c0206fh, p13 p13Var, int i2) {
        byte b;
        byte b2;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z = false;
        int i3 = 0;
        z = false;
        if ((i & 1) == 0 || z14.m12812k(c0206fh.f9411b, p13Var)) {
            b = false;
        } else {
            p13 p13Var2 = p13.f26600l;
            if (p13Var.compareTo(p13Var2) < 0 || z14.m12820t(c0206fh.f9411b.f26607i, p13Var2.f26607i) >= 0) {
                b = false;
            } else {
                b = true;
            }
        }
        if ((i & 2) != 0) {
            c0206fh.getClass();
            if (i2 != 0) {
                b2 = true;
            } else {
                b2 = false;
            }
        } else {
            b2 = false;
        }
        if (b2 != true && b != true) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int i4 = b != false ? p13Var.f26607i : c0206fh.f9411b.f26607i;
            if (b2 != true) {
                c0206fh.getClass();
            } else if (i2 == 1) {
                z = true;
            }
            return Typeface.create((Typeface) obj, i4, z);
        }
        byte b3 = b2 == true && i2 == 1;
        if (b3 == true && b == true) {
            i3 = 3;
        } else if (b == true) {
            i3 = 1;
        } else if (b3 != false) {
            i3 = 2;
        }
        return Typeface.create((Typeface) obj, i3);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX INFO: renamed from: Y */
    public static final C0765ul m11949Y(oq3 oq3Var) {
        Bitmap bitmapCreateBitmap;
        oq3Var.getClass();
        int iMo3994b = oq3Var.mo3994b();
        int iMo3993a = oq3Var.mo3993a();
        boolean z = oq3Var instanceof sx0;
        Bitmap.Config config = z ? ((sx0) oq3Var).f32993a.getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (z) {
            bitmapCreateBitmap = ((sx0) oq3Var).f32993a;
            if (bitmapCreateBitmap.getWidth() != iMo3994b || bitmapCreateBitmap.getHeight() != iMo3993a || bitmapCreateBitmap.getConfig() != config) {
                bitmapCreateBitmap = Bitmap.createBitmap(iMo3994b, iMo3993a, config);
                oq3Var.mo3996d(new Canvas(bitmapCreateBitmap));
            }
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(iMo3994b, iMo3993a, config);
            oq3Var.mo3996d(new Canvas(bitmapCreateBitmap));
        }
        return new C0765ul(bitmapCreateBitmap);
    }

    /* JADX INFO: renamed from: Z */
    public static final void m11950Z(int i, int i2) {
        if (i < 0 || i >= i2) {
            fr2.m3616o(tc5.m10169l("index (", i, ") is out of bound of [0, ", i2, ")"));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m11951a(ob5 ob5Var, cs1 cs1Var, boolean z, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        cs1 cs1Var2;
        ob5 ob5Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(998829226);
        int i2 = i | 6 | (k93Var2.m6066d(cs1Var.ordinal()) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6074h(w73Var) ? 2048 : 1024) | (k93Var2.m6074h(w73Var2) ? 16384 : 8192) | (k93Var2.m6074h(w73Var3) ? 131072 : 65536);
        if (k93Var2.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7964h(j15.m5470z(ob8.m7962f(lb5Var, 1.0f)), 80.0f), 24.0f, 0.0f, 24.0f, 16.0f, 2);
            C0431ll c0431ll = r00.f29645f;
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(c0431ll, lx0Var, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z2 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(24.0f, true, new fr2((byte) 3)), lx0Var, k93Var2, 54);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = m11941P(k93Var2, lb5Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            lx5 lx5VarM4698b = hr3.m4698b((ae2) ud2.f35450I.getValue(), k93Var2, 0);
            String strM2880a = ec4.m2880a((dl8) ok8.f25748O.getValue(), new Object[0], k93Var2);
            long jM1005c = bc1.f2451e;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 36.0f);
            boolean z3 = (57344 & i2) == 16384;
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z3 || objM6051Q == c0769up) {
                objM6051Q = new C0346jb(w73Var2, (byte) 6);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7529P = ni0.m7529P(qp4.m8834C(ob5VarM7970n, 0.0f, false, null, null, (w73) objM6051Q, 15), 4.0f);
            ob5Var2 = lb5Var;
            lq3.m6936b(lx5VarM4698b, strM2880a, ob5VarM7529P, jM1005c, k93Var2, 3080, 0);
            lx5 lx5VarM4698b2 = hr3.m4698b((ae2) ud2.f35449H.getValue(), k93Var2, 0);
            String strM2880a2 = ec4.m2880a((dl8) ok8.f25750P.getValue(), new Object[0], k93Var2);
            ob5 ob5VarM7970n2 = ob8.m7970n(ob5Var2, 36.0f);
            boolean z4 = (458752 & i2) == 131072;
            Object objM6051Q2 = k93Var2.m6051Q();
            if (z4 || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0346jb(w73Var3, (byte) 7);
                k93Var2.m6083l0(objM6051Q2);
            }
            lq3.m6936b(lx5VarM4698b2, strM2880a2, ni0.m7529P(qp4.m8834C(ob5VarM7970n2, 0.0f, false, null, null, (w73) objM6051Q2, 15), 4.0f), jM1005c, k93Var2, 3080, 0);
            k93Var2.m6090p(true);
            cs1Var2 = cs1Var;
            String str = cs1Var2.f5029i;
            if (z) {
                jM1005c = bc1.m1005c(0.65f, jM1005c);
            }
            long j = jM1005c;
            long jM8959o = qu4.m8959o(16);
            p13 p13Var = p13.f26603o;
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            boolean z5 = !z;
            boolean z6 = (i2 & 7168) == 2048;
            Object objM6051Q3 = k93Var2.m6051Q();
            if (z6 || objM6051Q3 == c0769up) {
                objM6051Q3 = new C0346jb(w73Var, (byte) 5);
                k93Var2.m6083l0(objM6051Q3);
            }
            pw8.m8565b(str, ni0.m7529P(ds7.m2498q(ob5Var2, z5, null, null, (w73) objM6051Q3, 14), 4.0f), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597440, 0, 261928);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            cs1Var2 = cs1Var;
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new is1(ob5Var2, cs1Var2, z, w73Var, w73Var2, w73Var3, i);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static void m11952a0(String str, String str2) {
        synchronized (f39932k) {
            Log.w(str, m11964k(str2, null));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11953b(ob5 ob5Var, InterfaceC0648rf interfaceC0648rf, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        k93Var.m6067d0(380139498);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(interfaceC0648rf) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 3072) == 0) {
            i5 |= k93Var.m6074h(bh1Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i5 & 1, (i5 & 1171) != 1170)) {
            if (i4 != 0) {
                interfaceC0648rf = fv7.f10105j;
            }
            s15 s15VarM9036c = qz0.m9036c(interfaceC0648rf, false);
            boolean zM6070f = ((i5 & 7168) == 2048) | k93Var.m6070f(s15VarM9036c);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0090cd(s15VarM9036c, bh1Var, (byte) 9);
                k93Var.m6083l0(objM6051Q);
            }
            zl5.m13029h(ob5Var, (m83) objM6051Q, k93Var, i5 & 14, 0);
        } else {
            k93Var.m6056W();
        }
        InterfaceC0648rf interfaceC0648rf2 = interfaceC0648rf;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new vz0(ob5Var, interfaceC0648rf2, bh1Var, i, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static void m11954b0(String str, String str2, Throwable th) {
        synchronized (f39932k) {
            Log.w(str, m11964k(str2, th));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m11955c(final b45 b45Var, final es1 es1Var, final fs1 fs1Var, final float f, final float f2, k93 k93Var, final int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(10558768);
        int i2 = (k93Var2.m6074h(b45Var) ? 4 : 2) | i | (k93Var2.m6074h(es1Var) ? 32 : 16) | (k93Var2.m6070f(fs1Var) ? 256 : 128) | (k93Var2.m6064c(f) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6064c(f2) ? 16384 : 8192;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            ob5 ob5VarM7960d = ob8.m7960d(lb5.f19503i, 1.0f);
            boolean z = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objM6051Q = k93Var2.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new ks1(f, fs1Var, (byte) 0);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5VarM7960d, (y73) objM6051Q);
            C0765ul c0765ul = es1Var.f8328b;
            C0769up c0769up = tm1.f34372b;
            if (c0765ul != null) {
                k93Var2.m6065c0(1024086012);
                float f3 = 24.0f * f2;
                vv6.m11119e(c0765ul, e72.m2813g(ob5VarM12788B, f3, f3, e65.f7205r), c0769up, k93Var2, 24624, 232);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(1024224458);
                l14.m6457d(b45Var.f2059a, null, ob5VarM12788B, null, null, null, c0769up, 0.0f, null, 0, false, null, k93Var, 12582960, 0, 8056);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ls1
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    C0863x8.m11955c(b45Var, es1Var, fs1Var, f, f2, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static void m11956c0(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m11957d(final uj7 uj7Var, final boolean z, k93 k93Var, final int i) {
        k93 k93Var2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        k93Var.m6067d0(-779350183);
        int i2 = (k93Var.m6070f(uj7Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16);
        final byte b = 0;
        final byte b2 = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            if (uj7Var.m10736j()) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                } else {
                    m83Var = new m83(uj7Var, z, i, b) { // from class: js1

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f16729i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ uj7 f16730j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ boolean f16731k;

                        {
                            this.f16729i = b;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b3 = this.f16729i;
                            dc9 dc9Var = dc9.f5870a;
                            boolean z2 = this.f16731k;
                            uj7 uj7Var2 = this.f16730j;
                            k93 k93Var3 = (k93) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    C0863x8.m11957d(uj7Var2, z2, k93Var3, i15.m4828F(1));
                                    break;
                                default:
                                    C0863x8.m11957d(uj7Var2, z2, k93Var3, i15.m4828F(1));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                }
            } else {
                k93Var2 = k93Var;
                jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z ? 1.0f : 0.0f, null, null, k93Var2, 0, 30);
                jg8 jg8VarM8873b2 = AbstractC0622qr.m8873b(z ? 0.3f : 0.7f, null, null, k93Var2, 0, 30);
                ob5 ob5VarM7960d = ob8.m7960d(lb5.f19503i, 1.0f);
                int i3 = (k93Var2.m6070f(jg8VarM8873b2) ? 1 : 0) | ((i2 & 14) == 4 ? (byte) 1 : (byte) 0) | (k93Var2.m6070f(jg8VarM8873b) ? 1 : 0);
                Object objM6051Q = k93Var2.m6051Q();
                if (i3 != 0 || objM6051Q == ti1.f33974a) {
                    objM6051Q = new C0643ra(uj7Var, jg8VarM8873b2, jg8VarM8873b, (byte) 14);
                    k93Var2.m6083l0(objM6051Q);
                }
                z14.m12803a(ob5VarM7960d, (y73) objM6051Q, k93Var2, 6);
            }
            hj7VarM6095u.f12920d = m83Var;
        }
        k93Var2 = k93Var;
        k93Var2.m6056W();
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            m83Var = new m83(uj7Var, z, i, b2) { // from class: js1

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f16729i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ uj7 f16730j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f16731k;

                {
                    this.f16729i = b2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f16729i;
                    dc9 dc9Var = dc9.f5870a;
                    boolean z2 = this.f16731k;
                    uj7 uj7Var2 = this.f16730j;
                    k93 k93Var3 = (k93) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            C0863x8.m11957d(uj7Var2, z2, k93Var3, i15.m4828F(1));
                            break;
                        default:
                            C0863x8.m11957d(uj7Var2, z2, k93Var3, i15.m4828F(1));
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7VarM6095u.f12920d = m83Var;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11958e(final b45 b45Var, final es1 es1Var, final float f, final cs1 cs1Var, final boolean z, fs1 fs1Var, final y73 y73Var, k93 k93Var, int i) {
        k93Var.m6067d0(-465996382);
        int i2 = i | (k93Var.m6074h(b45Var) ? 4 : 2) | (k93Var.m6074h(es1Var) ? 32 : 16) | (k93Var.m6064c(f) ? 256 : 128) | (k93Var.m6066d(cs1Var.ordinal()) ? 2048 : 1024) | (k93Var.m6072g(z) ? 16384 : 8192) | (k93Var.m6070f(fs1Var) ? 131072 : 65536);
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(fs1Var);
                k93Var.m6083l0(objM6051Q);
            }
            final ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            final ef5 ef5Var2 = (ef5) objM6051Q2;
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q3);
            }
            final zo1 zo1Var = (zo1) objM6051Q3;
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == c0769up) {
                objM6051Q4 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q4);
            }
            final ef5 ef5Var3 = (ef5) objM6051Q4;
            final e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            m11953b(e72.m2815i(ob8.m7960d(lb5.f19503i, 1.0f)), null, e72.m2831y(450964344, new n83() { // from class: ms1
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    Object ps1Var;
                    C0769up c0769up2;
                    long j;
                    k93 k93Var2;
                    uj7 uj7Var;
                    es1 es1Var2;
                    float f2;
                    cs1 cs1Var2;
                    ef5 ef5Var4;
                    boolean z2;
                    es1 es1Var3 = es1Var;
                    long j2 = es1Var3.f8327a;
                    wz0 wz0Var = (wz0) obj;
                    k93 k93Var3 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    wz0Var.getClass();
                    long j3 = wz0Var.f39464b;
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                    }
                    boolean zM6053T = k93Var3.m6053T(iIntValue & 1, (iIntValue & 19) != 18);
                    dc9 dc9Var = dc9.f5870a;
                    if (!zM6053T) {
                        k93Var3.m6056W();
                        return dc9Var;
                    }
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(nl1.m7603h(j3))) << 32) | (((long) Float.floatToRawIntBits(nl1.m7602g(j3))) & 4294967295L);
                    uj7 uj7VarM778p = b04.m778p(jFloatToRawIntBits, ib8.m4957f(0.9f, jFloatToRawIntBits), 1.0f, 0L);
                    ib8 ib8Var = new ib8(jFloatToRawIntBits);
                    float f3 = f;
                    Float fValueOf = Float.valueOf(f3);
                    boolean z3 = z;
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    cs1 cs1Var3 = cs1Var;
                    Object[] objArr = {ib8Var, fValueOf, cs1Var3, boolValueOf};
                    boolean zM6068e = k93Var3.m6068e(jFloatToRawIntBits) | k93Var3.m6072g(z3) | k93Var3.m6074h(es1Var3) | k93Var3.m6064c(f3) | k93Var3.m6066d(cs1Var3.ordinal()) | k93Var3.m6070f(uj7VarM778p);
                    y73 y73Var2 = y73Var;
                    boolean zM6070f = zM6068e | k93Var3.m6070f(y73Var2);
                    Object objM6051Q5 = k93Var3.m6051Q();
                    ef5 ef5Var5 = ef5Var3;
                    ef5 ef5Var6 = ef5Var2;
                    ef5 ef5Var7 = ef5Var;
                    C0769up c0769up3 = ti1.f33974a;
                    if (zM6070f || objM6051Q5 == c0769up3) {
                        c0769up2 = c0769up3;
                        j = j2;
                        k93Var2 = k93Var3;
                        uj7Var = uj7VarM778p;
                        ps1Var = new ps1(jFloatToRawIntBits, z3, es1Var3, f3, cs1Var3, uj7Var, ef5Var5, ef5Var6, ef5Var7, y73Var2, null);
                        es1Var2 = es1Var3;
                        f2 = f3;
                        cs1Var2 = cs1Var3;
                        jFloatToRawIntBits = jFloatToRawIntBits;
                        k93Var2.m6083l0(ps1Var);
                    } else {
                        k93Var2 = k93Var3;
                        j = j2;
                        es1Var2 = es1Var3;
                        ps1Var = objM6051Q5;
                        c0769up2 = c0769up3;
                        uj7Var = uj7VarM778p;
                        f2 = f3;
                        cs1Var2 = cs1Var3;
                    }
                    ni0.m7562n(objArr, (m83) ps1Var, k93Var2);
                    fs1 fs1Var2 = (fs1) ef5Var7.getValue();
                    if (fs1Var2 == null) {
                        return dc9Var;
                    }
                    uj7 uj7Var2 = fs1Var2.f9909b;
                    long j4 = fs1Var2.f9908a;
                    float f4 = fs1Var2.f9910c;
                    long j5 = j;
                    es1 es1Var4 = es1Var2;
                    float f5 = f2;
                    long jM785w = b04.m785w(b04.m756T(f4, j5), j4);
                    long jM785w2 = b04.m785w(j5, j4);
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (jM785w >> 32)) * fs1Var2.f9912e) / Float.intBitsToFloat((int) (f4 % 180.0f == 0.0f ? jM785w2 >> 32 : jM785w2 & 4294967295L));
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    Object[] objArr2 = {new ib8(jFloatToRawIntBits), Float.valueOf(f5), cs1Var2, Boolean.valueOf(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x015d: FILLED_NEW_ARRAY (r10v12 'objArr2' java.lang.Object[]) = 
                          (wrap ib8:0x0152: CONSTRUCTOR (r6v3 'jFloatToRawIntBits' long) A[MD:(long):void (m), WRAPPED] (LINE:339) call: ib8.<init>(long):void type: CONSTRUCTOR)
                          (wrap java.lang.Float:0x0155: INVOKE (r20v4 'f5' float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED] (LINE:342))
                          (r5v7 'cs1Var2' cs1)
                          (wrap java.lang.Boolean:0x0159: INVOKE (r4v9 boolean) STATIC call: java.lang.Boolean.valueOf(boolean):java.lang.Boolean A[MD:(boolean):java.lang.Boolean (c), WRAPPED] (LINE:346))
                         A[DECLARE_VAR] (LINE:350) elemType: java.lang.Object in method: ms1.g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v9 boolean
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 730
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p000.ms1.mo25g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }, k93Var), k93Var, 3078, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ns1(b45Var, es1Var, f, cs1Var, z, fs1Var, y73Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final void m11959f(zs1 zs1Var, k93 k93Var, final int i) {
        final byte b;
        final zs1 zs1Var2;
        final zs1 zs1Var3;
        b45 b45Var;
        long j;
        zs1 zs1Var4;
        es1 es1Var;
        nk3 nk3Var;
        C0769up c0769up;
        mx0 mx0Var;
        boolean z;
        zs1 zs1Var5;
        boolean z2;
        boolean z3;
        k93 k93Var2;
        k93 k93Var3 = k93Var;
        k93Var3.m6067d0(-98702043);
        int i2 = i | 2;
        final byte b2 = 0;
        if (k93Var3.m6053T(i2 & 1, (i2 & 3) != 2)) {
            k93Var3.m6058Y();
            if ((i & 1) == 0 || k93Var3.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var3);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                zs1Var3 = (zs1) x11.m11772I(fk7.m3566a(zs1.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var3), null);
            } else {
                k93Var3.m6056W();
                zs1Var3 = zs1Var;
            }
            k93Var3.m6091q();
            b45 b45Var2 = (b45) s05.m9512k(zs1Var3.f43845e, k93Var3).getValue();
            if (b45Var2 == null) {
                hj7 hj7VarM6095u = k93Var3.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83(zs1Var3, i, b2) { // from class: hs1

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ byte f13270i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ zs1 f13271j;

                        {
                            this.f13270i = b2;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b3 = this.f13270i;
                            dc9 dc9Var = dc9.f5870a;
                            zs1 zs1Var6 = this.f13271j;
                            k93 k93Var4 = (k93) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    C0863x8.m11959f(zs1Var6, k93Var4, i15.m4828F(1));
                                    break;
                                default:
                                    C0863x8.m11959f(zs1Var6, k93Var4, i15.m4828F(1));
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    return;
                }
                return;
            }
            ef5 ef5VarM9512k = s05.m9512k(zs1Var3.f43847g, k93Var3);
            ef5 ef5VarM9512k2 = s05.m9512k(zs1Var3.f43849i, k93Var3);
            ef5 ef5VarM9512k3 = s05.m9512k(zs1Var3.f43851k, k93Var3);
            ef5 ef5VarM9512k4 = s05.m9512k(zs1Var3.f43853m, k93Var3);
            k93Var3.m6061a0(-363367229, b45Var2);
            Object objM6051Q = k93Var3.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (objM6051Q == c0769up2) {
                objM6051Q = i15.m4847q(null);
                k93Var3.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var3.m6051Q();
            if (objM6051Q2 == c0769up2) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var3.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            boolean zM6074h = k93Var3.m6074h(zs1Var3) | k93Var3.m6074h(b45Var2);
            Object objM6051Q3 = k93Var3.m6051Q();
            if (zM6074h || objM6051Q3 == c0769up2) {
                C0280hh c0280hh = new C0280hh(zs1Var3, b45Var2, ef5Var, ef5Var2, null, (byte) 8);
                b45Var = b45Var2;
                k93Var3.m6083l0(c0280hh);
                objM6051Q3 = c0280hh;
            } else {
                b45Var = b45Var2;
            }
            dc9 dc9Var = dc9.f5870a;
            ni0.m7556k((m83) objM6051Q3, k93Var3, dc9Var);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            long j2 = bc1.f2448b;
            nk3 nk3Var2 = e65.f7205r;
            ob5 ob5VarM11969p = m11969p(ob5VarM7960d, j2, nk3Var2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = m11941P(k93Var3, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z4 = k93Var3.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z4) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
            uz0 uz0Var = uz0.f36301a;
            ob5 ob5VarMo10593a = uz0Var.mo10593a(lb5Var);
            Object objM6051Q4 = k93Var3.m6051Q();
            if (objM6051Q4 == c0769up2) {
                objM6051Q4 = vs1.f37502b;
                k93Var3.m6083l0(objM6051Q4);
            }
            qz0.m9034a(bp8.m1243a(ob5VarMo10593a, dc9Var, (PointerInputEventHandler) objM6051Q4), k93Var3, 0);
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = m11941P(k93Var3, ob5VarM7960d2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
            Object objM6051Q5 = k93Var3.m6051Q();
            if (objM6051Q5 == c0769up2) {
                objM6051Q5 = i15.m4847q(null);
                k93Var3.m6083l0(objM6051Q5);
            }
            ef5 ef5Var3 = (ef5) objM6051Q5;
            boolean zM6074h2 = k93Var3.m6074h(zs1Var3);
            Object objM6051Q6 = k93Var3.m6051Q();
            if (zM6074h2 || objM6051Q6 == c0769up2) {
                j = j2;
                zs1 zs1Var6 = zs1Var3;
                e60 e60Var = new e60(0, zs1Var6, zs1.class, "closeWithoutSaving", "closeWithoutSaving()V", 0, (byte) 11);
                zs1Var4 = zs1Var6;
                k93Var3.m6083l0(e60Var);
                objM6051Q6 = e60Var;
            } else {
                j = j2;
                zs1Var4 = zs1Var3;
            }
            w73 w73Var = (w73) ((x83) objM6051Q6);
            boolean zM6074h3 = k93Var3.m6074h(zs1Var4) | k93Var3.m6074h(b45Var);
            Object objM6051Q7 = k93Var3.m6051Q();
            if (zM6074h3 || objM6051Q7 == c0769up2) {
                objM6051Q7 = new C0053bc(ef5Var3, zs1Var4, b45Var, (byte) 21);
                k93Var3.m6083l0(objM6051Q7);
            }
            w73 w73Var2 = (w73) objM6051Q7;
            fs1 fs1Var = (fs1) ef5Var3.getValue();
            long j3 = j;
            b45 b45Var3 = b45Var;
            m11963j(null, w73Var, w73Var2, fs1Var != null && fs1Var.f9910c == ((Number) ef5VarM9512k.getValue()).floatValue() && fs1Var.f9911d == ((cs1) ef5VarM9512k2.getValue()), ((Boolean) ef5VarM9512k3.getValue()).booleanValue(), k93Var3, 0);
            ob5 ob5VarM7962f = ob8.m7962f(new if4(1.0f, true), 1.0f);
            mx0 mx0Var2 = fv7.f10109n;
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var2, false);
            int iHashCode3 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l3 = k93Var3.m6082l();
            ob5 ob5VarM11941P3 = m11941P(k93Var3, ob5VarM7962f);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
            es1 es1Var2 = (es1) ef5Var.getValue();
            if (es1Var2 != null) {
                k93Var3.m6065c0(-1662372129);
                float fFloatValue = ((Number) ef5VarM9512k.getValue()).floatValue();
                cs1 cs1Var = (cs1) ef5VarM9512k2.getValue();
                boolean zBooleanValue = ((Boolean) ef5VarM9512k3.getValue()).booleanValue();
                fs1 fs1Var2 = (fs1) ef5Var3.getValue();
                Object objM6051Q8 = k93Var3.m6051Q();
                if (objM6051Q8 == c0769up2) {
                    objM6051Q8 = new C0864x9(ef5Var3, (byte) 27);
                    k93Var3.m6083l0(objM6051Q8);
                }
                z = true;
                nk3Var = nk3Var2;
                m11958e(b45Var3, es1Var2, fFloatValue, cs1Var, zBooleanValue, fs1Var2, (y73) objM6051Q8, k93Var, 1572936);
                es1Var = es1Var2;
                k93Var3 = k93Var;
                k93Var3.m6090p(false);
                c0769up = c0769up2;
                mx0Var = mx0Var2;
            } else {
                es1Var = es1Var2;
                boolean z5 = true;
                nk3Var = nk3Var2;
                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                    c0769up = c0769up2;
                    mx0Var = mx0Var2;
                    k93Var3.m6065c0(-1662117588);
                    k93Var3.m6090p(false);
                    z = z5;
                } else {
                    k93Var3.m6065c0(-1662207922);
                    c0769up = c0769up2;
                    mx0Var = mx0Var2;
                    la7.m6675a(null, bc1.f2451e, 0.0f, 0L, 0, 0.0f, k93Var, 48, 61);
                    k93Var3 = k93Var;
                    k93Var3.m6090p(false);
                    z = z5;
                }
            }
            if (((Boolean) ef5VarM9512k4.getValue()).booleanValue() || (((Boolean) ef5Var2.getValue()).booleanValue() && es1Var == null)) {
                k93Var3.m6065c0(-1662006267);
                zs1Var5 = zs1Var4;
                pw8.m8565b(ec4.m2880a(((Boolean) ef5VarM9512k4.getValue()).booleanValue() ? (dl8) tj8.f34085F.getValue() : (dl8) tj8.f34087G.getValue(), new Object[0], k93Var3), ni0.m7529P(m11969p(uz0Var.m10834b(lb5Var, es1Var == null ? mx0Var : fv7.f10112q), bc1.m1005c(0.85f, j3), nk3Var), 12.0f), bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 384, 0, 262008);
                k93 k93Var4 = k93Var;
                z2 = false;
                k93Var4.m6090p(false);
                z3 = true;
                k93Var2 = k93Var4;
            } else {
                k93Var3.m6065c0(-1661516436);
                k93Var3.m6090p(false);
                k93Var2 = k93Var3;
                z2 = false;
                zs1Var5 = zs1Var4;
                z3 = z;
            }
            k93Var2.m6090p(z3);
            cs1 cs1Var2 = (cs1) ef5VarM9512k2.getValue();
            zs1 zs1Var7 = zs1Var5;
            boolean z6 = zs1Var7.f43842b.f11706d != null ? z3 ? 1 : 0 : z2;
            boolean zM6074h4 = k93Var2.m6074h(zs1Var7);
            Object objM6051Q9 = k93Var2.m6051Q();
            C0769up c0769up3 = c0769up;
            if (zM6074h4 || objM6051Q9 == c0769up3) {
                e60 e60Var2 = new e60(0, zs1Var7, zs1.class, "toggleAspectRatio", "toggleAspectRatio()V", 0, (byte) 12);
                k93Var2.m6083l0(e60Var2);
                objM6051Q9 = e60Var2;
            }
            w73 w73Var3 = (w73) ((x83) objM6051Q9);
            boolean zM6074h5 = k93Var2.m6074h(zs1Var7);
            Object objM6051Q10 = k93Var2.m6051Q();
            if (zM6074h5 || objM6051Q10 == c0769up3) {
                e60 e60Var3 = new e60(0, zs1Var7, zs1.class, "rotateLeft", "rotateLeft()V", 0, (byte) 13);
                k93Var2.m6083l0(e60Var3);
                objM6051Q10 = e60Var3;
            }
            w73 w73Var4 = (w73) ((x83) objM6051Q10);
            boolean zM6074h6 = k93Var2.m6074h(zs1Var7);
            Object objM6051Q11 = k93Var2.m6051Q();
            if (zM6074h6 || objM6051Q11 == c0769up3) {
                e60 e60Var4 = new e60(0, zs1Var7, zs1.class, "rotateRight", "rotateRight()V", 0, (byte) 14);
                k93Var2.m6083l0(e60Var4);
                objM6051Q11 = e60Var4;
            }
            m11951a(null, cs1Var2, z6, w73Var3, w73Var4, (w73) ((x83) objM6051Q11), k93Var, 0);
            k93Var3 = k93Var;
            ov6.m8196x(k93Var3, z3, z3, z2);
            zs1Var2 = zs1Var7;
            b = z3;
        } else {
            b = 1;
            k93Var3.m6056W();
            zs1Var2 = zs1Var;
        }
        hj7 hj7VarM6095u2 = k93Var3.m6095u();
        if (hj7VarM6095u2 != null) {
            hj7VarM6095u2.f12920d = new m83(zs1Var2, i, b) { // from class: hs1

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ byte f13270i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ zs1 f13271j;

                {
                    this.f13270i = b;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b3 = this.f13270i;
                    dc9 dc9Var2 = dc9.f5870a;
                    zs1 zs1Var8 = this.f13271j;
                    k93 k93Var5 = (k93) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            C0863x8.m11959f(zs1Var8, k93Var5, i15.m4828F(1));
                            break;
                        default:
                            C0863x8.m11959f(zs1Var8, k93Var5, i15.m4828F(1));
                            break;
                    }
                    return dc9Var2;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m11960g(int i, w73 w73Var, C0765ul c0765ul, ob5 ob5Var, k93 k93Var, int i2) {
        ob5 ob5Var2;
        C0765ul c0765ulM4697a;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        k93Var2.m6067d0(-350800173);
        int i3 = i2 | (k93Var2.m6066d(i) ? 4 : 2) | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6070f(c0765ul) ? 256 : 128) | 3072;
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            if (c0765ul == null) {
                k93Var2.m6065c0(-490149220);
                c0765ulM4697a = hr3.m4697a((ae2) ud2.f35465g.getValue(), k93Var2, 0);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-490149499);
                k93Var2.m6090p(false);
                c0765ulM4697a = c0765ul;
            }
            m11961h(i, c0765ulM4697a, 148.0f, null, k93Var2, (i3 & 14) | 384, 8);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 24.0f));
            String strM2880a = ec4.m2880a((dl8) xj8.f40473n.getValue(), new Object[0], k93Var2);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 6);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(lb5Var, false, (y73) objM6051Q);
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            p13 p13Var = p13.f26604p;
            long jM8959o = qu4.m8959o(20);
            long jM8959o2 = qu4.m8959o(26);
            long j = bc1.f2451e;
            pw8.m8565b(strM2880a, ob5VarM2744b, j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, new ir8(3), jM8959o2, 0, false, 0, 0, null, null, k93Var, 1597824, 48, 258856);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 16.0f));
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7966j(ds7.m2498q(kg3.m6292o(m11969p(e72.m2814h(lb5Var, mt7Var), bc1.m1005c(0.055f, j), e65.f7205r), 1.0f, bc1.m1005c(0.1f, j), mt7Var), false, null, new tr7(0), w73Var, 11), 50.0f, 0.0f, 2), 15.0f, 10.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = m11941P(k93Var, ob5VarM7530Q);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            pw8.m8565b(ec4.m2880a((dl8) xj8.f40477p.getValue(), new Object[0], k93Var), null, j, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(21), 0, false, 0, 0, null, null, k93Var, 1597824, 48, 259882);
            lq3.m6935a(j15.m5460p(), null, ob8.m7970n(lb5Var, 21.0f), j, k93Var, 3504, 0);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new jg2(i, w73Var, c0765ul, ob5Var2, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:61:0x0164  */
    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public static final void m11961h(final int i, final C0765ul c0765ul, final float f, ob5 ob5Var, k93 k93Var, final int i2, final int i3) {
        int i4;
        final ob5 ob5Var2;
        boolean z;
        hj7 hj7VarM6095u;
        lb5 lb5Var;
        ob5 ob5Var3;
        Object objM6051Q;
        k93Var.m6067d0(368617701);
        if ((i2 & 6) == 0) {
            i4 = (k93Var.m6066d(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? k93Var.m6070f(c0765ul) : k93Var.m6074h(c0765ul) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6064c(f) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                ob5Var2 = ob5Var;
                i4 |= k93Var.m6070f(ob5Var2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i4 & 1, z)) {
                lb5Var = lb5.f19503i;
                if (i5 != 0) {
                    ob5Var3 = lb5Var;
                } else {
                    ob5Var3 = ob5Var2;
                }
                ob5 ob5VarM11969p = m11969p(e72.m2814h(ob8.m7970n(ob5Var3, f), ot7.f26218a), jo7.m5801h(4292451112L), e65.f7205r);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = m11941P(k93Var, ob5VarM11969p);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                if (c0765ul != null) {
                    k93Var.m6065c0(-1769857747);
                    vv6.m11119e(c0765ul, uz0.f36301a.mo10593a(lb5Var), null, k93Var, ((i4 >> 3) & 14) | 48, 248);
                } else {
                    k93Var.m6065c0(969028899);
                }
                k93Var.m6090p(false);
                String strValueOf = String.valueOf(i);
                ob5 ob5VarM7980x = ob8.m7980x(lb5Var, fv7.f10118w, true);
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new yf2((byte) 7);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5Var2 = ob5Var3;
                pw8.m8565b(strValueOf, z14.m12788B(ob5VarM7980x, (y73) objM6051Q), bc1.f2451e, ((e42) k93Var.m6078j(oj1.f25525h)).mo860v(0.25675675f * f), null, p13.f26605q, lk2.m6869g(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1573296, 3072, 253736);
                k93Var.m6090p(true);
            } else {
                k93Var.m6056W();
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: bk2
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        C0863x8.m11961h(i, c0765ul, f, ob5Var2, (k93) obj, i15.m4828F(i2 | 1), i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i4 |= 3072;
        ob5Var2 = ob5Var;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i4 & 1, z)) {
            lb5Var = lb5.f19503i;
            if (i5 != 0) {
                ob5Var3 = lb5Var;
            } else {
                ob5Var3 = ob5Var2;
            }
            ob5 ob5VarM11969p2 = m11969p(e72.m2814h(ob8.m7970n(ob5Var3, f), ot7.f26218a), jo7.m5801h(4292451112L), e65.f7205r);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = m11941P(k93Var, ob5VarM11969p2);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
            if (c0765ul != null) {
                k93Var.m6065c0(-1769857747);
                vv6.m11119e(c0765ul, uz0.f36301a.mo10593a(lb5Var), null, k93Var, ((i4 >> 3) & 14) | 48, 248);
            } else {
                k93Var.m6065c0(969028899);
            }
            k93Var.m6090p(false);
            String strValueOf2 = String.valueOf(i);
            ob5 ob5VarM7980x2 = ob8.m7980x(lb5Var, fv7.f10118w, true);
            objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 7);
                k93Var.m6083l0(objM6051Q);
            }
            ob5Var2 = ob5Var3;
            pw8.m8565b(strValueOf2, z14.m12788B(ob5VarM7980x2, (y73) objM6051Q), bc1.f2451e, ((e42) k93Var.m6078j(oj1.f25525h)).mo860v(0.25675675f * f), null, p13.f26605q, lk2.m6869g(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1573296, 3072, 253736);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: bk2
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    C0863x8.m11961h(i, c0765ul, f, ob5Var2, (k93) obj, i15.m4828F(i2 | 1), i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m11962i(int i, m83 m83Var, k93 k93Var, boolean z) {
        k93Var.m6067d0(-1437916225);
        int i2 = (k93Var.m6072g(z) ? 4 : 2) | i | (k93Var.m6074h(m83Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            nv4.m7742a(i2 & 126, m83Var, k93Var, z);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ci0(z, m83Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m11963j(ob5 ob5Var, w73 w73Var, w73 w73Var2, boolean z, boolean z2, k93 k93Var, int i) {
        ob5 ob5Var2;
        lb5 lb5Var;
        boolean z3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-390802234);
        int i2 = i | 6 | (k93Var2.m6074h(w73Var) ? 32 : 16) | (k93Var2.m6074h(w73Var2) ? 256 : 128) | (k93Var2.m6072g(z) ? 2048 : 1024) | (k93Var2.m6072g(z2) ? 16384 : 8192);
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7530Q = ni0.m7530Q(j15.m5440H(ob8.m7962f(lb5Var2, 1.0f)), 16.0f, 24.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29645f, fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z4 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z4) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            int i3 = i2 >> 3;
            z14.m12806d(w73Var, null, !z2, null, null, o99.f25044f, k93Var2, (i3 & 14) | 1572864, 58);
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35480v.getValue(), k93Var2, 0), null, ob8.m7974r(ob8.m7964h(lb5Var2, 70.0f), 70.0f), null, null, 0.0f, null, k93Var, 440, 120);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 48.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = m11941P(k93Var, ob5VarM7970n);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            if (z2) {
                k93Var.m6065c0(-845895232);
                la7.m6675a(ob8.m7970n(lb5Var2, 28.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                k93Var.m6090p(false);
                lb5Var = lb5Var2;
                k93Var2 = k93Var;
                z3 = true;
            } else {
                k93Var.m6065c0(-845678201);
                lb5Var = lb5Var2;
                k93Var2 = k93Var;
                z3 = true;
                z14.m12806d(w73Var2, null, z, null, null, e72.m2831y(525123954, new fm0((byte) 2, z), k93Var), k93Var2, (i3 & 896) | ((i2 >> 6) & 14) | 1572864, 58);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(z3);
            k93Var2.m6090p(z3);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new os1(ob5Var2, w73Var, w73Var2, z, z2, i);
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m11964k(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            synchronized (f39932k) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    if (cause instanceof UnknownHostException) {
                        strReplace = "UnknownHostException (no network)";
                        break;
                    }
                    cause = cause.getCause();
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        return str + "\n  " + strReplace.replace("\n", "\n  ") + '\n';
    }

    /* JADX INFO: renamed from: l */
    public static final s44 m11965l(rz1 rz1Var) {
        rz1Var.getClass();
        s44 s44Var = rz1Var instanceof s44 ? (s44) rz1Var : null;
        if (s44Var != null) {
            return s44Var;
        }
        bf2.m1145p(fk7.m3566a(rz1Var.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final h54 m11966m(eo2 eo2Var) {
        eo2Var.getClass();
        h54 h54Var = eo2Var instanceof h54 ? (h54) eo2Var : null;
        if (h54Var != null) {
            return h54Var;
        }
        bf2.m1145p(fk7.m3566a(eo2Var.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m11967n(pg8 pg8Var, int i, AbstractC0336j1 abstractC0336j1, boolean z) {
        boolean z2;
        synchronized (f39940s) {
            int i2 = pg8Var.f27265d;
            if (i2 == i) {
                pg8Var.f27264c = abstractC0336j1;
                z2 = true;
                if (z) {
                    pg8Var.f27266e++;
                }
                pg8Var.f27265d = i2 + 1;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: o */
    public static ob5 m11968o(ob5 ob5Var, o01 o01Var, mt7 mt7Var, int i) {
        k78 k78Var = mt7Var;
        if ((i & 2) != 0) {
            k78Var = e65.f7205r;
        }
        return ob5Var.mo6714D(new mi0(0L, o01Var, k78Var, 1));
    }

    /* JADX INFO: renamed from: p */
    public static final ob5 m11969p(ob5 ob5Var, long j, k78 k78Var) {
        return ob5Var.mo6714D(new mi0(j, null, k78Var, 2));
    }

    /* JADX INFO: renamed from: q */
    public static ob5 m11970q(long j, ob5 ob5Var) {
        return m11969p(ob5Var, j, e65.f7205r);
    }

    /* JADX INFO: renamed from: r */
    public static final uj7 m11971r(be4 be4Var) {
        be4 be4VarMo631B = be4Var.mo631B();
        return be4VarMo631B != null ? be4VarMo631B.mo635N(be4Var, true) : new uj7(0.0f, 0.0f, (int) (be4Var.mo642k() >> 32), (int) (be4Var.mo642k() & 4294967295L));
    }

    /* JADX INFO: renamed from: s */
    public static final uj7 m11972s(be4 be4Var, boolean z) {
        be4 be4VarM11930E = m11930E(be4Var);
        float fMo642k = (int) (be4VarM11930E.mo642k() >> 32);
        float fMo642k2 = (int) (be4VarM11930E.mo642k() & 4294967295L);
        uj7 uj7VarMo635N = be4VarM11930E.mo635N(be4Var, z);
        float f = uj7VarMo635N.f35799a;
        if (z) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f > fMo642k) {
                f = fMo642k;
            }
        }
        float f2 = uj7VarMo635N.f35800b;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fMo642k2) {
                f2 = fMo642k2;
            }
        }
        float f3 = uj7VarMo635N.f35801c;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 <= fMo642k) {
                fMo642k = f3;
            }
            f3 = fMo642k;
        }
        float f4 = uj7VarMo635N.f35802d;
        if (z) {
            float f5 = f4 >= 0.0f ? f4 : 0.0f;
            if (f5 <= fMo642k2) {
                fMo642k2 = f5;
            }
            f4 = fMo642k2;
        }
        if (f == f3 || f2 == f4) {
            return uj7.f35798e;
        }
        long jMo638d = be4VarM11930E.mo638d((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jMo638d2 = be4VarM11930E.mo638d((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        long jMo638d3 = be4VarM11930E.mo638d((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        long jMo638d4 = be4VarM11930E.mo638d((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo638d >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo638d2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jMo638d4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jMo638d3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jMo638d & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jMo638d2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jMo638d4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jMo638d3 & 4294967295L));
        return new uj7(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    /* JADX INFO: renamed from: t */
    public static void m11973t(Context context) {
        if (f39942u == null) {
            al9 al9Var = new al9(context);
            f39942u = al9Var;
            synchronized (al9Var.f1037a) {
                al9Var.f1043g = true;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m11974u(fc8 fc8Var, ArrayList arrayList, int i) {
        boolean zM3397l = fc8Var.m3397l(i);
        int[] iArr = fc8Var.f9200b;
        if (zM3397l) {
            arrayList.add(fc8Var.m3399n(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            m11974u(fc8Var, arrayList, i3);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m11975v(Intent intent) {
        synchronized (f39941t) {
            if (f39942u != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                f39942u.m389c();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static ob5 m11976w(ob5 ob5Var, n83 n83Var) {
        return ob5Var.mo6714D(new si1(n83Var));
    }

    /* JADX INFO: renamed from: x */
    public static final br3 m11977x(Context context, String str) {
        context.getClass();
        str.getClass();
        yq3 yq3Var = new yq3(context);
        yq3Var.f42225c = str;
        C0826w8 c0826w8 = er3.f8258a;
        yq3Var.m12709b().m11103a(er3.f8263f, Boolean.FALSE);
        return yq3Var.m12708a();
    }

    /* JADX INFO: renamed from: y */
    public static void m11978y(String str, String str2) {
        synchronized (f39932k) {
            Log.d(str, m11964k(str2, null));
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m11979z(nn1 nn1Var, Throwable th) {
        if (th instanceof i92) {
            th = ((i92) th).f14090i;
        }
        nn1Var.mo913k(yy4.m12758l(th));
        throw th;
    }

    /* JADX INFO: renamed from: R */
    public final Object m11980R(Intent intent, int i) {
        boolean z = false;
        switch (this.f39947a) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i2 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i2 == 0));
                        }
                        ArrayList arrayListM9055G = r00.m9055G(stringArrayExtra);
                        Iterator it = arrayListM9055G.iterator();
                        Iterator it2 = arrayList.iterator();
                        ArrayList arrayList2 = new ArrayList(Math.min(yb1.m12566V(arrayListM9055G, 10), yb1.m12566V(arrayList, 10)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList2.add(new ox5(it.next(), it2.next()));
                        }
                        return s05.m9496K(arrayList2);
                    }
                }
                return xn2.f40641i;
            case 2:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra2 != null) {
                    for (int i3 : intArrayExtra2) {
                        if (i3 == 0) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                return new C0752u8(intent, i);
            default:
                return new C0752u8(intent, i);
        }
    }
}
