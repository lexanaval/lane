package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fv7 implements lz0, po1, qg1, cn1, vd4, ym8, zd8, ja1, iu8, wn9, ww2 {

    /* JADX INFO: renamed from: P */
    public static dc1 f10085P;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10122i;

    /* JADX INFO: renamed from: j */
    public static final mx0 f10105j = new mx0(-1.0f, -1.0f);

    /* JADX INFO: renamed from: k */
    public static final mx0 f10106k = new mx0(0.0f, -1.0f);

    /* JADX INFO: renamed from: l */
    public static final mx0 f10107l = new mx0(1.0f, -1.0f);

    /* JADX INFO: renamed from: m */
    public static final mx0 f10108m = new mx0(-1.0f, 0.0f);

    /* JADX INFO: renamed from: n */
    public static final mx0 f10109n = new mx0(0.0f, 0.0f);

    /* JADX INFO: renamed from: o */
    public static final mx0 f10110o = new mx0(1.0f, 0.0f);

    /* JADX INFO: renamed from: p */
    public static final mx0 f10111p = new mx0(-1.0f, 1.0f);

    /* JADX INFO: renamed from: q */
    public static final mx0 f10112q = new mx0(0.0f, 1.0f);

    /* JADX INFO: renamed from: r */
    public static final mx0 f10113r = new mx0(1.0f, 1.0f);

    /* JADX INFO: renamed from: s */
    public static final lx0 f10114s = new lx0(-1.0f);

    /* JADX INFO: renamed from: t */
    public static final lx0 f10115t = new lx0(0.0f);

    /* JADX INFO: renamed from: u */
    public static final lx0 f10116u = new lx0(1.0f);

    /* JADX INFO: renamed from: v */
    public static final kx0 f10117v = new kx0(-1.0f);

    /* JADX INFO: renamed from: w */
    public static final kx0 f10118w = new kx0(0.0f);

    /* JADX INFO: renamed from: x */
    public static final kx0 f10119x = new kx0(1.0f);

    /* JADX INFO: renamed from: y */
    public static final fv7 f10120y = new fv7((byte) 2);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ fv7 f10121z = new fv7((byte) 3);

    /* JADX INFO: renamed from: A */
    public static final x21 f10070A = new x21(null);

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ fv7 f10071B = new fv7((byte) 4);

    /* JADX INFO: renamed from: C */
    public static final gp0 f10072C = new gp0((byte) 26);

    /* JADX INFO: renamed from: D */
    public static final qh1 f10073D = new qh1((byte) 6);

    /* JADX INFO: renamed from: E */
    public static final qh1 f10074E = new qh1((byte) 7);

    /* JADX INFO: renamed from: F */
    public static final qh1 f10075F = new qh1((byte) 8);

    /* JADX INFO: renamed from: G */
    public static final qh1 f10076G = new qh1((byte) 9);

    /* JADX INFO: renamed from: H */
    public static final md1 f10077H = new md1((byte) 22);

    /* JADX INFO: renamed from: I */
    public static final /* synthetic */ fv7 f10078I = new fv7((byte) 5);

    /* JADX INFO: renamed from: J */
    public static final fv7 f10079J = new fv7((byte) 6);

    /* JADX INFO: renamed from: K */
    public static final fv7 f10080K = new fv7((byte) 7);

    /* JADX INFO: renamed from: L */
    public static final fv7 f10081L = new fv7((byte) 8);

    /* JADX INFO: renamed from: M */
    public static final fv7 f10082M = new fv7((byte) 9);

    /* JADX INFO: renamed from: N */
    public static final fv7 f10083N = new fv7((byte) 10);

    /* JADX INFO: renamed from: O */
    public static final fv7 f10084O = new fv7((byte) 11);

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ fv7 f10086Q = new fv7((byte) 12);

    /* JADX INFO: renamed from: R */
    public static final fv7 f10087R = new fv7((byte) 13);

    /* JADX INFO: renamed from: S */
    public static final fv7 f10088S = new fv7((byte) 14);

    /* JADX INFO: renamed from: T */
    public static final fv7 f10089T = new fv7((byte) 16);

    /* JADX INFO: renamed from: U */
    public static final fv7 f10090U = new fv7((byte) 17);

    /* JADX INFO: renamed from: V */
    public static final fv7 f10091V = new fv7((byte) 18);

    /* JADX INFO: renamed from: W */
    public static final fv7 f10092W = new fv7((byte) 20);

    /* JADX INFO: renamed from: X */
    public static final fv7 f10093X = new fv7((byte) 21);

    /* JADX INFO: renamed from: Y */
    public static final px7 f10094Y = new px7((byte) 4);

    /* JADX INFO: renamed from: Z */
    public static final px7 f10095Z = new px7((byte) 5);

    /* JADX INFO: renamed from: a0 */
    public static final px7 f10096a0 = new px7((byte) 6);

    /* JADX INFO: renamed from: b0 */
    public static final px7 f10097b0 = new px7((byte) 7);

    /* JADX INFO: renamed from: c0 */
    public static final px7 f10098c0 = new px7((byte) 8);

    /* JADX INFO: renamed from: d0 */
    public static final fv7 f10099d0 = new fv7((byte) 23);

    /* JADX INFO: renamed from: e0 */
    public static final fv7 f10100e0 = new fv7((byte) 24);

    /* JADX INFO: renamed from: f0 */
    public static final fv7 f10101f0 = new fv7((byte) 25);

    /* JADX INFO: renamed from: g0 */
    public static final fv7 f10102g0 = new fv7((byte) 26);

    /* JADX INFO: renamed from: h0 */
    public static final fv7 f10103h0 = new fv7((byte) 27);

    /* JADX INFO: renamed from: i0 */
    public static final fv7 f10104i0 = new fv7((byte) 28);

    public /* synthetic */ fv7(byte b) {
        this.f10122i = b;
    }

    /* JADX INFO: renamed from: o */
    public static String m3686o(long j) {
        if (j < 0) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        String strValueOf = String.valueOf(j);
        ArrayList arrayList = new ArrayList();
        int length = strValueOf.length();
        while (length > 0) {
            int iMax = Math.max(0, length - 3);
            arrayList.add(strValueOf.substring(iMax, length));
            length = iMax;
        }
        return xb1.m12066q0(new dr7(arrayList), " ", null, null, null, 62);
    }

    /* JADX INFO: renamed from: p */
    public static te5 m3687p(FileInputStream fileInputStream) throws fp1 {
        byte[] bArr;
        try {
            kv6 kv6VarM6405o = kv6.m6405o(fileInputStream);
            te5 te5Var = new te5(false);
            gv6[] gv6VarArr = (gv6[]) Arrays.copyOf(new gv6[0], 0);
            te5Var.m10258b();
            if (gv6VarArr.length > 0) {
                gv6 gv6Var = gv6VarArr[0];
                throw null;
            }
            Map mapM6407l = kv6VarM6405o.m6407l();
            mapM6407l.getClass();
            for (Map.Entry entry : mapM6407l.entrySet()) {
                String str = (String) entry.getKey();
                pv6 pv6Var = (pv6) entry.getValue();
                str.getClass();
                pv6Var.getClass();
                int iM8529u = pv6Var.m8529u();
                switch (iM8529u == 0 ? -1 : hv6.f13379a[ov6.m8171B(iM8529u)]) {
                    case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                        throw new fp1("Value case is null.", null);
                    case 0:
                    default:
                        fr2.m3615n();
                        return null;
                    case 1:
                        te5Var.m10262f(new fv6(str), Boolean.valueOf(pv6Var.m8521l()));
                        break;
                    case 2:
                        te5Var.m10262f(new fv6(str), Float.valueOf(pv6Var.m8524p()));
                        break;
                    case 3:
                        te5Var.m10262f(new fv6(str), Double.valueOf(pv6Var.m8523o()));
                        break;
                    case 4:
                        te5Var.m10262f(new fv6(str), Integer.valueOf(pv6Var.m8525q()));
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        te5Var.m10262f(new fv6(str), Long.valueOf(pv6Var.m8526r()));
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        te5Var.m10262f(new fv6(str), pv6Var.m8527s());
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        fv6 fv6Var = new fv6(str);
                        h14 h14VarM7339n = pv6Var.m8528t().m7339n();
                        h14VarM7339n.getClass();
                        te5Var.m10262f(fv6Var, xb1.m12046Y0(h14VarM7339n));
                        break;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        fv6 fv6Var2 = new fv6(str);
                        i41 i41VarM8522m = pv6Var.m8522m();
                        int size = i41VarM8522m.size();
                        if (size == 0) {
                            bArr = i14.f13606b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            i41VarM8522m.mo3922f(size, bArr2);
                            bArr = bArr2;
                        }
                        te5Var.m10262f(fv6Var2, bArr);
                        break;
                    case 9:
                        throw new fp1("Value not set.", null);
                }
            }
            return new te5(new LinkedHashMap(te5Var.m10257a()), true);
        } catch (k24 e) {
            throw new fp1("Unable to parse preferences proto.", e);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m3688q(Object obj, rb9 rb9Var) {
        t93 t93VarM9212a;
        Map mapM10257a = ((te5) obj).m10257a();
        iv6 iv6VarM6404n = kv6.m6404n();
        for (Map.Entry entry : mapM10257a.entrySet()) {
            fv6 fv6Var = (fv6) entry.getKey();
            Object value = entry.getValue();
            String str = fv6Var.f10069a;
            if (value instanceof Boolean) {
                nv6 nv6VarM8516v = pv6.m8516v();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                nv6VarM8516v.m9214c();
                ((pv6) nv6VarM8516v.f30169j).m8530w(zBooleanValue);
                t93VarM9212a = nv6VarM8516v.m9212a();
            } else if (value instanceof Float) {
                nv6 nv6VarM8516v2 = pv6.m8516v();
                float fFloatValue = ((Number) value).floatValue();
                nv6VarM8516v2.m9214c();
                ((pv6) nv6VarM8516v2.f30169j).m8533z(fFloatValue);
                t93VarM9212a = nv6VarM8516v2.m9212a();
            } else if (value instanceof Double) {
                nv6 nv6VarM8516v3 = pv6.m8516v();
                double dDoubleValue = ((Number) value).doubleValue();
                nv6VarM8516v3.m9214c();
                ((pv6) nv6VarM8516v3.f30169j).m8532y(dDoubleValue);
                t93VarM9212a = nv6VarM8516v3.m9212a();
            } else if (value instanceof Integer) {
                nv6 nv6VarM8516v4 = pv6.m8516v();
                int iIntValue = ((Number) value).intValue();
                nv6VarM8516v4.m9214c();
                ((pv6) nv6VarM8516v4.f30169j).m8517A(iIntValue);
                t93VarM9212a = nv6VarM8516v4.m9212a();
            } else if (value instanceof Long) {
                nv6 nv6VarM8516v5 = pv6.m8516v();
                long jLongValue = ((Number) value).longValue();
                nv6VarM8516v5.m9214c();
                ((pv6) nv6VarM8516v5.f30169j).m8518B(jLongValue);
                t93VarM9212a = nv6VarM8516v5.m9212a();
            } else if (value instanceof String) {
                nv6 nv6VarM8516v6 = pv6.m8516v();
                nv6VarM8516v6.m9214c();
                ((pv6) nv6VarM8516v6.f30169j).m8519C((String) value);
                t93VarM9212a = nv6VarM8516v6.m9212a();
            } else if (value instanceof Set) {
                nv6 nv6VarM8516v7 = pv6.m8516v();
                lv6 lv6VarM7337o = mv6.m7337o();
                lv6VarM7337o.m9214c();
                ((mv6) lv6VarM7337o.f30169j).m7338l((Set) value);
                nv6VarM8516v7.m9214c();
                ((pv6) nv6VarM8516v7.f30169j).m8520D((mv6) lv6VarM7337o.m9212a());
                t93VarM9212a = nv6VarM8516v7.m9212a();
            } else {
                if (!(value instanceof byte[])) {
                    fr2.m3619r("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                nv6 nv6VarM8516v8 = pv6.m8516v();
                byte[] bArr = (byte[]) value;
                i41 i41VarM4868c = i41.m4868c(bArr, 0, bArr.length);
                nv6VarM8516v8.m9214c();
                ((pv6) nv6VarM8516v8.f30169j).m8531x(i41VarM4868c);
                t93VarM9212a = nv6VarM8516v8.m9212a();
            }
            iv6VarM6404n.getClass();
            str.getClass();
            iv6VarM6404n.m9214c();
            ((kv6) iv6VarM6404n.f30169j).m6408m().put(str, (pv6) t93VarM9212a);
        }
        kv6 kv6Var = (kv6) iv6VarM6404n.m9212a();
        int iMo3231a = kv6Var.mo3231a(null);
        Logger logger = pb1.f27056f;
        if (iMo3231a > 4096) {
            iMo3231a = 4096;
        }
        pb1 pb1Var = new pb1(rb9Var, iMo3231a);
        kv6Var.mo3232b(pb1Var);
        if (pb1Var.f27061d > 0) {
            pb1Var.m8360j();
        }
    }

    @Override // p000.lz0
    /* JADX INFO: renamed from: a */
    public final Rect mo3689a(Activity activity) {
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!activity.isInMultiWindowMode()) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
                return rect;
            }
            int i2 = rect.right + dimensionPixelSize;
            if (i2 == point.x) {
                rect.right = i2;
            }
        }
        return rect;
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: b */
    public final float mo3690b() {
        return 0.0f;
    }

    @Override // p000.ym8
    /* JADX INFO: renamed from: c */
    public final void mo3114c(xm8 xm8Var) {
        xm8Var.clear();
    }

    @Override // p000.wn9
    /* JADX INFO: renamed from: d */
    public final sn9 mo3691d(Context context, f42 f42Var) {
        lz0 lz0Var;
        Context baseContext = context;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                baseContext = context;
                break;
            }
            if (!(baseContext instanceof Activity) && !(baseContext instanceof InputMethodService)) {
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                baseContext.getClass();
            } else {
                break;
            }
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            lz0.f20588b.getClass();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                lz0Var = mz0.f23023i;
            } else if (i >= 29) {
                lz0Var = ko3.f18356l;
            } else {
                lz0Var = i >= 28 ? hf3.f12686l : f10120y;
            }
            return new sn9(new jz0(lz0Var.mo3689a(activity)), f42Var.mo3302e(activity));
        }
        if (!(baseContext instanceof InputMethodService) && !(baseContext instanceof Application)) {
            fr2.m3618q("Must provide a UiContext or Application Context");
            return null;
        }
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new sn9(new Rect(0, 0, point.x, point.y), f42Var.mo3302e(context));
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: e */
    public final float mo3692e(float f, long j) {
        return 0.0f;
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        Object objMo2309f = dc1Var.mo2309f(new qd7(co4.class, Executor.class));
        objMo2309f.getClass();
        return kg3.m6300w((Executor) objMo2309f);
    }

    @Override // p000.ym8
    /* JADX INFO: renamed from: g */
    public final boolean mo3119g(Object obj, Object obj2) {
        return false;
    }

    @Override // p000.zd8
    /* JADX INFO: renamed from: h */
    public final boolean mo2373h(Object obj, Object obj2) {
        switch (this.f10122i) {
            case 20:
                return obj == obj2;
            default:
                return z14.m12812k(obj, obj2);
        }
    }

    @Override // p000.cn1
    /* JADX INFO: renamed from: i */
    public final boolean mo1820i(an1 an1Var) {
        an1Var.getClass();
        if (!an1Var.m420a1(wm1.f38959a)) {
            if (!((List) an1Var.f17150k).isEmpty()) {
                an1Var = new an1(an1Var.f1090l, an1Var.f1091m, wn2.f38991i);
            }
            String string = an1Var.toString();
            string.getClass();
            if (!nl8.m7629B0(string, "application/", true) || !ul8.m10754R(string, "+json", true)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.vd4
    /* JADX INFO: renamed from: j */
    public final Object mo3693j(dd3 dd3Var, nn1 nn1Var) {
        long j = dd3Var.f5909u;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (j >> 32), (int) (j & 4294967295L), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Canvas canvas2 = AbstractC0762ui.f35681a;
        C0725ti c0725ti = new C0725ti();
        c0725ti.f33971a = canvas;
        dd3Var.m2336c(c0725ti, null);
        return bitmapCreateBitmap;
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: k */
    public final long mo3694k(float f) {
        return 0L;
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: l */
    public final float mo3695l(float f, float f2) {
        return 0.0f;
    }

    @Override // p000.ww2
    /* JADX INFO: renamed from: m */
    public final float mo3696m(long j, float f, float f2) {
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ja1
    /* JADX INFO: renamed from: n */
    public final void mo3697n(km3 km3Var, zo8 zo8Var) {
        switch (this.f10122i) {
            case 23:
                km3Var.f18267l.m99g(bo3.f3008i, new yw1((n83) zo8Var, (nn1) null, (byte) 7));
                break;
            default:
                km3Var.f18267l.m99g(bo3.f3010k, new sf7((byte) 2, null, (p83) zo8Var));
                break;
        }
    }

    public final String toString() {
        switch (this.f10122i) {
            case 20:
                return "ReferentialEqualityPolicy";
            case 24:
                return "StructuralEqualityPolicy";
            case 25:
                return "TextFieldLineLimits.SingleLine";
            default:
                return super.toString();
        }
    }
}
