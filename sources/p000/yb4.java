package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.widget.EdgeEffect;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yb4 implements go2 {

    /* JADX INFO: renamed from: a */
    public static final bh1 f41625a = new bh1(1953452038, false, new dh1((byte) 4));

    /* JADX INFO: renamed from: b */
    public static final bh1 f41626b = new bh1(-384836451, false, new kh1((byte) 21));

    /* JADX INFO: renamed from: c */
    public static final bh1 f41627c = new bh1(1953375145, false, new kh1((byte) 22));

    /* JADX INFO: renamed from: d */
    public static final bh1 f41628d = new bh1(-826561449, false, new oh1());

    /* JADX INFO: renamed from: e */
    public static final bh1 f41629e = new bh1(-1145464511, false, new nh1((byte) 5));

    /* JADX INFO: renamed from: f */
    public static final bh1 f41630f = new bh1(-1508107580, false, new nh1((byte) 6));

    /* JADX INFO: renamed from: g */
    public static final bh1 f41631g = new bh1(-947908713, false, new nh1((byte) 7));

    /* JADX INFO: renamed from: h */
    public static final jl9 f41632h = new jl9("CLOSED", (byte) 23);

    /* JADX INFO: renamed from: i */
    public static final char[] f41633i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: j */
    public static final int[] f41634j = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: k */
    public static final o44 f41635k = new o44((byte) 2);

    /* JADX INFO: renamed from: l */
    public static final by8 f41636l = new by8(0, new long[0], new Object[0]);

    /* JADX INFO: renamed from: m */
    public static pr3 f41637m;

    /* JADX INFO: renamed from: n */
    public static pr3 f41638n;

    /* JADX INFO: renamed from: o */
    public static Method f41639o;

    /* JADX INFO: renamed from: p */
    public static Method f41640p;

    /* JADX INFO: renamed from: q */
    public static boolean f41641q;

    /* JADX INFO: renamed from: r */
    public static pr3 f41642r;

    /* JADX INFO: renamed from: A */
    public static final String m12567A(u54 u54Var, String str) {
        Object obj = u54Var.get(str);
        y54 y54Var = obj instanceof y54 ? (y54) obj : null;
        if (y54Var != null) {
            if (!y54Var.mo7800c()) {
                y54Var = null;
            }
            if (y54Var != null) {
                return y54Var.mo7799a();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static Icon m12568B(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        InputStream inputStreamOpenInputStream;
        int i = iconCompat.f1309a;
        String strM4186j = null;
        switch (i) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return (Icon) iconCompat.f1310b;
            case 0:
            default:
                fr2.m3618q("Unknown type");
                return null;
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f1310b);
                break;
            case 2:
                if (i == -1) {
                    Object obj = iconCompat.f1310b;
                    if (Build.VERSION.SDK_INT >= 28) {
                        strM4186j = gn1.m4186j(obj);
                    } else {
                        try {
                            strM4186j = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e) {
                            Log.e("IconCompat", "Unable to get icon package", e);
                        } catch (NoSuchMethodException e2) {
                            Log.e("IconCompat", "Unable to get icon package", e2);
                        } catch (InvocationTargetException e3) {
                            Log.e("IconCompat", "Unable to get icon package", e3);
                        }
                    }
                } else {
                    if (i != 2) {
                        b85.m951u(iconCompat, "called getResPackage() on ");
                        return null;
                    }
                    String str = iconCompat.f1318j;
                    strM4186j = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.f1310b).split(":", -1)[0] : iconCompat.f1318j;
                }
                iconCreateWithBitmap = Icon.createWithResource(strM4186j, iconCompat.f1313e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f1310b, iconCompat.f1313e, iconCompat.f1314f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f1310b);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.f1310b);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = AbstractC0783v2.m10927a(iconCompat.m480d());
                } else {
                    if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m480d());
                    }
                    Uri uriM480d = iconCompat.m480d();
                    String scheme = uriM480d.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriM480d);
                        } catch (Exception e4) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriM480d, e4);
                            inputStreamOpenInputStream = null;
                        }
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) iconCompat.f1310b));
                        } catch (FileNotFoundException e5) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriM480d, e5);
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        bf2.m1145p(iconCompat.m480d(), "Cannot load adaptive icon from uri: ");
                        return null;
                    }
                    iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.f1315g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.f1316h;
        if (mode != IconCompat.f1308k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public static final void m12569C(ke4 ke4Var, y73 y73Var) {
        im5 im5Var;
        if (!((nb5) ke4Var).f23501i.f23514v || (im5Var = C0823w5.m11352O(ke4Var, 2).f14788D) == null) {
            return;
        }
        im5Var.m5160J1(y73Var, true);
    }

    /* JADX INFO: renamed from: D */
    public static final ob5 m12570D(ob5 ob5Var, fm9 fm9Var) {
        return ob5Var.mo6714D(new sz3(fm9Var));
    }

    /* JADX INFO: renamed from: a */
    public static final void m12571a(final yp0 yp0Var, final String str, final String str2, w73 w73Var, w73 w73Var2, final boolean z, final String str3, final w73 w73Var3, final n83 n83Var, final boolean z2, final String str4, k93 k93Var, int i) {
        boolean z3;
        vp0 vp0Var = yp0Var.f42175a;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(806019326);
        int i2 = i | (k93Var.m6070f(yp0Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(str2) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6072g(z) ? 131072 : 65536) | (k93Var.m6070f(str3) ? 1048576 : 524288) | (k93Var.m6074h(w73Var3) ? 8388608 : 4194304) | (k93Var.m6074h(n83Var) ? 67108864 : 33554432) | (k93Var.m6072g(z2) ? 536870912 : 268435456);
        if (k93Var.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && ((k93Var.m6070f(str4) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            boolean zM6070f = k93Var.m6070f(vp0Var.f37393a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean zM6070f2 = k93Var.m6070f(vp0Var.f37393a);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var2, k93Var);
            boolean zM6070f3 = k93Var.m6070f(ef5Var2) | k93Var.m6070f(ef5Var) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == obj) {
                objM6051Q3 = new kk0(ef5Var2, ef5Var, ef5VarM4851u2, ef5VarM4851u, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            }
            w73 w73Var4 = (w73) objM6051Q3;
            boolean zM6070f4 = k93Var.m6070f(ef5Var2) | k93Var.m6070f(ef5Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q4 == obj) {
                z3 = true;
                objM6051Q4 = new p50(ef5Var2, ef5Var, (byte) 1);
                k93Var.m6083l0(objM6051Q4);
            } else {
                z3 = true;
            }
            final y73 y73Var = (y73) objM6051Q4;
            zu0.m13142c(vp0Var.f37393a, w73Var4, ((oh0) ef5Var.getValue()) != null ? z3 : false, null, e72.m2831y(-27810804, new q83() { // from class: lk0
                @Override // p000.q83
                /* JADX INFO: renamed from: s */
                public final Object mo1172s(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Serializable serializable) {
                    int i3;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    y73 y73Var2 = (y73) obj3;
                    jg8 jg8Var = (jg8) obj4;
                    ob5 ob5Var = (ob5) obj5;
                    k93 k93Var2 = (k93) obj6;
                    int iIntValue = ((Integer) serializable).intValue();
                    y73Var2.getClass();
                    jg8Var.getClass();
                    ob5Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        i3 = (k93Var2.m6072g(zBooleanValue) ? 4 : 2) | iIntValue;
                    } else {
                        i3 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i3 |= k93Var2.m6074h(y73Var2) ? 32 : 16;
                    }
                    if ((iIntValue & 384) == 0) {
                        i3 |= k93Var2.m6070f(jg8Var) ? 256 : 128;
                    }
                    if ((iIntValue & 3072) == 0) {
                        i3 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
                    }
                    if (k93Var2.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
                        y73 y73Var3 = y73Var;
                        boolean zM6070f5 = k93Var2.m6070f(y73Var3);
                        Object objM6051Q5 = k93Var2.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (zM6070f5 || objM6051Q5 == c0769up) {
                            objM6051Q5 = new C0313id(y73Var3, (byte) 3);
                            k93Var2.m6083l0(objM6051Q5);
                        }
                        w73 w73Var5 = (w73) objM6051Q5;
                        boolean zM6070f6 = k93Var2.m6070f(y73Var3);
                        Object objM6051Q6 = k93Var2.m6051Q();
                        if (zM6070f6 || objM6051Q6 == c0769up) {
                            objM6051Q6 = new C0313id(y73Var3, (byte) 4);
                            k93Var2.m6083l0(objM6051Q6);
                        }
                        int i4 = i3 << 3;
                        yj0.m12655b(yp0Var, str, str2, w73Var5, (w73) objM6051Q6, z, str3, w73Var3, n83Var, z2, ob5Var, zBooleanValue, y73Var2, false, jg8Var, str4, k93Var2, 0, ((i3 >> 9) & 14) | (i4 & 112) | (i4 & 896) | ((i3 << 6) & 57344));
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 24576, 8);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new mk0(yp0Var, str, str2, w73Var, w73Var2, z, str3, w73Var3, n83Var, z2, str4, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static final void m12572b(fb7 fb7Var, m83 m83Var, k93 k93Var, int i) {
        ai9 ai9Var;
        boolean z;
        hj7 hj7VarM6095u;
        k93Var.m6067d0(-149765515);
        y04 y04Var = k93Var.f17495x;
        n16 n16VarM6082l = k93Var.m6082l();
        k93Var.m6059Z(201, xi1.f40343b);
        Object objM6051Q = k93Var.m6051Q();
        if (z14.m12812k(objM6051Q, ti1.f33974a)) {
            ai9Var = null;
        } else {
            objM6051Q.getClass();
            ai9Var = (ai9) objM6051Q;
        }
        cb7 cb7Var = fb7Var.f9169a;
        ai9 ai9VarM1662d = cb7Var.m1662d(fb7Var, ai9Var);
        boolean zEquals = ai9VarM1662d.equals(ai9Var);
        if (!zEquals) {
            k93Var.m6083l0(ai9VarM1662d);
        }
        if (!k93Var.f17469S) {
            fc8 fc8Var = k93Var.f17457G;
            Object objM3387b = fc8Var.m3387b(fc8Var.f9200b, fc8Var.f9205g);
            objM3387b.getClass();
            n16 n16Var = (n16) objM3387b;
            if (!(k93Var.m6039E() && zEquals) && (fb7Var.f9175g || !n16VarM6082l.containsKey(cb7Var))) {
                n16VarM6082l = n16VarM6082l.m7402e(cb7Var, ai9VarM1662d);
            } else if ((zEquals && !k93Var.f17494w) || !k93Var.f17494w) {
                n16VarM6082l = n16Var;
            }
            if (k93Var.f17496y || n16Var != n16VarM6082l) {
                z = true;
            }
            if (z && !k93Var.f17469S) {
                k93Var.m6049O(n16VarM6082l);
            }
            y04Var.m12376e(k93Var.f17494w ? 1 : 0);
            k93Var.f17494w = z;
            k93Var.f17461K = n16VarM6082l;
            k93Var.m6057X(202, 0, xi1.f40344c, n16VarM6082l);
            m83Var.mo5o(k93Var, Integer.valueOf((i >> 3) & 14));
            k93Var.m6090p(false);
            k93Var.m6090p(false);
            k93Var.f17494w = y04Var.m12375d() != 0;
            k93Var.f17461K = null;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0773ut(fb7Var, m83Var, i, (byte) 7);
            }
        }
        if (fb7Var.f9175g || !n16VarM6082l.containsKey(cb7Var)) {
            n16VarM6082l = n16VarM6082l.m7402e(cb7Var, ai9VarM1662d);
        }
        k93Var.f17460J = true;
        z = false;
        if (z) {
            k93Var.m6049O(n16VarM6082l);
        }
        y04Var.m12376e(k93Var.f17494w ? 1 : 0);
        k93Var.f17494w = z;
        k93Var.f17461K = n16VarM6082l;
        k93Var.m6057X(202, 0, xi1.f40344c, n16VarM6082l);
        m83Var.mo5o(k93Var, Integer.valueOf((i >> 3) & 14));
        k93Var.m6090p(false);
        k93Var.m6090p(false);
        k93Var.f17494w = y04Var.m12375d() != 0;
        k93Var.f17461K = null;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(fb7Var, m83Var, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public static final void m12573c(fb7[] fb7VarArr, bh1 bh1Var, k93 k93Var, int i) {
        n16 n16VarMo7066a;
        boolean z;
        hj7 hj7VarM6095u;
        k93Var.m6067d0(415205898);
        y04 y04Var = k93Var.f17495x;
        n16 n16VarM6082l = k93Var.m6082l();
        k93Var.m6059Z(201, xi1.f40343b);
        boolean z2 = k93Var.f17469S;
        lt5 lt5Var = xi1.f40345d;
        if (z2) {
            n16 n16VarM5442J = j15.m5442J(fb7VarArr, n16VarM6082l, n16.f23114l);
            n16VarM6082l.getClass();
            m16 m16Var = new m16(n16VarM6082l);
            m16Var.f20674o = n16VarM6082l;
            m16Var.putAll(n16VarM5442J);
            n16VarMo7066a = m16Var.mo7066a();
            k93Var.m6059Z(204, lt5Var);
            k93Var.m6043I();
            k93Var.m6085m0(n16VarMo7066a);
            k93Var.m6043I();
            k93Var.m6085m0(n16VarM5442J);
            k93Var.m6090p(false);
            k93Var.f17460J = true;
        } else {
            fc8 fc8Var = k93Var.f17457G;
            Object objM3393h = fc8Var.m3393h(fc8Var.f9205g, 0);
            objM3393h.getClass();
            n16 n16Var = (n16) objM3393h;
            fc8 fc8Var2 = k93Var.f17457G;
            Object objM3393h2 = fc8Var2.m3393h(fc8Var2.f9205g, 1);
            objM3393h2.getClass();
            n16 n16Var2 = (n16) objM3393h2;
            n16 n16VarM5442J2 = j15.m5442J(fb7VarArr, n16VarM6082l, n16Var2);
            if (!k93Var.m6039E() || k93Var.f17496y || !n16Var2.equals(n16VarM5442J2)) {
                n16VarM6082l.getClass();
                m16 m16Var2 = new m16(n16VarM6082l);
                m16Var2.f20674o = n16VarM6082l;
                m16Var2.putAll(n16VarM5442J2);
                n16VarMo7066a = m16Var2.mo7066a();
                k93Var.m6059Z(204, lt5Var);
                k93Var.m6043I();
                k93Var.m6085m0(n16VarMo7066a);
                k93Var.m6043I();
                k93Var.m6085m0(n16VarM5442J2);
                k93Var.m6090p(false);
                if (k93Var.f17496y || !z14.m12812k(n16VarMo7066a, n16Var)) {
                    z = true;
                }
                if (z && !k93Var.f17469S) {
                    k93Var.m6049O(n16VarMo7066a);
                }
                y04Var.m12376e(k93Var.f17494w ? 1 : 0);
                k93Var.f17494w = z;
                k93Var.f17461K = n16VarMo7066a;
                k93Var.m6057X(202, 0, xi1.f40344c, n16VarMo7066a);
                bh1Var.mo5o(k93Var, Integer.valueOf((i >> 3) & 14));
                k93Var.m6090p(false);
                k93Var.m6090p(false);
                k93Var.f17494w = y04Var.m12375d() != 0;
                k93Var.f17461K = null;
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0773ut(fb7VarArr, bh1Var, i, (byte) 6);
                }
            }
            k93Var.f17483l = k93Var.f17457G.m3404s() + k93Var.f17483l;
            n16VarMo7066a = n16Var;
        }
        z = false;
        if (z) {
            k93Var.m6049O(n16VarMo7066a);
        }
        y04Var.m12376e(k93Var.f17494w ? 1 : 0);
        k93Var.f17494w = z;
        k93Var.f17461K = n16VarMo7066a;
        k93Var.m6057X(202, 0, xi1.f40344c, n16VarMo7066a);
        bh1Var.mo5o(k93Var, Integer.valueOf((i >> 3) & 14));
        k93Var.m6090p(false);
        k93Var.m6090p(false);
        k93Var.f17494w = y04Var.m12375d() != 0;
        k93Var.f17461K = null;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(fb7VarArr, bh1Var, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m12574d(b89 b89Var, ob5 ob5Var, ev2 ev2Var, y73 y73Var, bh1 bh1Var, k93 k93Var, int i) {
        y73 y73Var2;
        k93Var.m6067d0(-1877370462);
        int i2 = (i & 6) == 0 ? (k93Var.m6070f(b89Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(ev2Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = C0660rr.f31035r;
                k93Var.m6083l0(objM6051Q);
            }
            y73 y73Var3 = (y73) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            Object obj2 = objM6051Q2;
            if (objM6051Q2 == obj) {
                de8 de8Var = new de8();
                de8Var.add(b89Var.f2274a.mo5295h1());
                k93Var.m6083l0(de8Var);
                obj2 = de8Var;
            }
            de8 de8Var2 = (de8) obj2;
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                long[] jArr = gx7.f11914a;
                objM6051Q3 = new xe5();
                k93Var.m6083l0(objM6051Q3);
            }
            xe5 xe5Var = (xe5) objM6051Q3;
            iv0 iv0Var = b89Var.f2274a;
            ky5 ky5Var = b89Var.f2277d;
            if (z14.m12812k(iv0Var.mo5295h1(), ky5Var.getValue())) {
                k93Var.m6065c0(321145192);
                if (de8Var2.size() == 1 && z14.m12812k(de8Var2.get(0), ky5Var.getValue())) {
                    k93Var.m6065c0(321469824);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(321279546);
                    boolean z = (i3 & 14) == 4;
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (z || objM6051Q4 == obj) {
                        objM6051Q4 = new C0808vr(b89Var, (byte) 3);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    xb1.m12022B0(de8Var2, (y73) objM6051Q4);
                    xe5Var.m12110a();
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(321475776);
                k93Var.m6090p(false);
            }
            if (xe5Var.m12111b(ky5Var.getValue())) {
                k93Var.m6065c0(322279296);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(321536443);
                ListIterator listIterator = de8Var2.listIterator();
                int i4 = 0;
                while (true) {
                    ag3 ag3Var = (ag3) listIterator;
                    if (!ag3Var.hasNext()) {
                        i4 = -1;
                        break;
                    } else if (z14.m12812k(y73Var3.mo37c(ag3Var.next()), y73Var3.mo37c(ky5Var.getValue()))) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 == -1) {
                    de8Var2.add(ky5Var.getValue());
                } else {
                    de8Var2.set(i4, ky5Var.getValue());
                }
                xe5Var.m12110a();
                int size = de8Var2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Object obj3 = de8Var2.get(i5);
                    xe5Var.m12122m(obj3, e72.m2831y(-934471669, new gt1(b89Var, ev2Var, obj3, bh1Var), k93Var));
                }
                k93Var.m6090p(false);
            }
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10366A(k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            k93Var.m6065c0(-1312707512);
            int size2 = de8Var2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Object obj4 = de8Var2.get(i6);
                k93Var.m6061a0(1171574969, y73Var3.mo37c(obj4));
                m83 m83Var = (m83) xe5Var.m12116g(obj4);
                if (m83Var == null) {
                    k93Var.m6065c0(1959122128);
                } else {
                    k93Var.m6065c0(1171576145);
                    m83Var.mo5o(k93Var, 0);
                }
                k93Var.m6090p(false);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
            y73Var2 = y73Var3;
        } else {
            k93Var.m6056W();
            y73Var2 = y73Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ht1(b89Var, ob5Var, ev2Var, y73Var2, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m12575e(Object obj, ob5 ob5Var, ev2 ev2Var, String str, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        String str2;
        k93Var.m6067d0(-513216493);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(obj) : k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(ev2Var) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            ob5 ob5Var3 = ob5Var;
            String str3 = i5 != 0 ? "Crossfade" : str;
            m12574d(l14.m6453H(obj, str3, k93Var, (i3 & 14) | ((i3 >> 6) & 112), 0), ob5Var3, ev2Var, null, bh1Var, k93Var, i3 & 58352);
            str2 = str3;
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            str2 = str;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ft1(obj, ob5Var2, ev2Var, str2, bh1Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m12576f(n82 n82Var, k93 k93Var, int i) {
        de8 de8Var;
        k93Var.m6067d0(294589392);
        if ((((k93Var.m6074h(n82Var) ? 4 : 2) | i) & 3) == 2 && k93Var.m6039E()) {
            k93Var.m6056W();
        } else {
            jv7 jv7VarM2537H = du4.m2537H(k93Var);
            se7 se7Var = n82Var.m10322b().f11177e;
            ef5 ef5VarM9511j = s05.m9511j(se7Var, se7Var.getValue(), k93Var, 0, 0);
            List list = (List) ef5VarM9511j.getValue();
            boolean zBooleanValue = ((Boolean) k93Var.m6078j(xz3.f41080a)).booleanValue();
            boolean zM6070f = k93Var.m6070f(list);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            Object obj2 = objM6051Q;
            if (zM6070f || objM6051Q == obj) {
                de8 de8Var2 = new de8();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    bi5 bi5Var = (bi5) obj3;
                    if (zBooleanValue || bi5Var.f2697p.f7762j.f29073h.compareTo(en4.f8026l) >= 0) {
                        arrayList.add(obj3);
                    }
                }
                de8Var2.addAll(arrayList);
                k93Var.m6083l0(de8Var2);
                obj2 = de8Var2;
            }
            de8 de8Var3 = (de8) obj2;
            m12579i(de8Var3, (List) ef5VarM9511j.getValue(), k93Var, 0);
            se7 se7Var2 = n82Var.m10322b().f11178f;
            ef5 ef5VarM9511j2 = s05.m9511j(se7Var2, se7Var2.getValue(), k93Var, 0, 0);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new de8();
                k93Var.m6083l0(objM6051Q2);
            }
            de8 de8Var4 = (de8) objM6051Q2;
            k93Var.m6065c0(-367418626);
            ListIterator listIterator = de8Var3.listIterator();
            while (true) {
                ag3 ag3Var = (ag3) listIterator;
                if (!ag3Var.hasNext()) {
                    break;
                }
                bi5 bi5Var2 = (bi5) ag3Var.next();
                qi5 qi5Var = bi5Var2.f2691j;
                qi5Var.getClass();
                m82 m82Var = (m82) qi5Var;
                boolean zM6074h = k93Var.m6074h(n82Var) | k93Var.m6074h(bi5Var2);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6074h || objM6051Q3 == obj) {
                    objM6051Q3 = new ee1(n82Var, bi5Var2, (byte) 9);
                    k93Var.m6083l0(objM6051Q3);
                }
                b04.m765c((w73) objM6051Q3, m82Var.f21007n, e72.m2831y(1129586364, new k82(bi5Var2, n82Var, jv7VarM2537H, de8Var4, m82Var), k93Var), k93Var, 384);
            }
            k93Var.m6090p(false);
            Set set = (Set) ef5VarM9511j2.getValue();
            boolean zM6070f2 = k93Var.m6070f(ef5VarM9511j2) | k93Var.m6074h(n82Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == obj) {
                de8Var = de8Var4;
                Object c0872xh = new C0872xh(ef5VarM9511j2, n82Var, de8Var, null, (byte) 9);
                k93Var.m6083l0(c0872xh);
                objM6051Q4 = c0872xh;
            } else {
                de8Var = de8Var4;
            }
            ni0.m7558l(set, de8Var, (m83) objM6051Q4, k93Var);
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0928z(n82Var, i, (byte) 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x049a  */
    /* JADX WARN: Code duplicated, block: B:177:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:185:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:188:0x0512  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX INFO: renamed from: g */
    public static final void m12577g(final String str, final ob5 ob5Var, final k03 k03Var, final p13 p13Var, final float f, float f2, g32 g32Var, float f3, final long j, final long j2, boolean z, boolean z2, boolean z3, int i, String str2, f22 f22Var, k93 k93Var, final int i2, final int i3) {
        float f4;
        int i4;
        int i5;
        int i6;
        boolean z4;
        String str3;
        final g32 g32Var2;
        final float f5;
        final boolean z5;
        final boolean z6;
        final boolean z7;
        final int i7;
        final f22 f22Var2;
        final float f6;
        hj7 hj7VarM6095u;
        int i8;
        g32 g32Var3;
        float f7;
        float f8;
        boolean z8;
        boolean z9;
        int i9;
        f22 f22Var3;
        int i10;
        boolean z10;
        ef5 ef5Var;
        ef5 ef5Var2;
        g32 g32Var4;
        vd3 vd3Var;
        boolean z11;
        boolean z12;
        int i11;
        e42 e42Var;
        boolean z13;
        Object objM6051Q;
        boolean zM6074h;
        Object objM6051Q2;
        k93 k93Var2 = k93Var;
        str.getClass();
        k93Var2.m6067d0(-891173626);
        int i12 = i2 | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(ob5Var) ? 32 : 16) | (k93Var2.m6070f(k03Var) ? 256 : 128);
        int i13 = i3 & 32;
        if (i13 == 0) {
            if ((i2 & 196608) == 0) {
                f4 = f2;
                i12 |= k93Var2.m6064c(f4) ? 131072 : 65536;
            }
            int i14 = i12 | 13107200;
            if (k93Var2.m6068e(j2)) {
                i4 = 536870912;
            } else {
                i4 = 268435456;
            }
            i5 = i14 | i4;
            i6 = (k93Var2.m6070f(str2) ? (char) 0 : (char) 0) | 28086;
            if ((i5 & 306783379) == 306783378 || (599187 & i6) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (k93Var2.m6053T(i5 & 1, z4)) {
                k93Var2.m6058Y();
                if ((i2 & 1) != 0 || k93Var2.m6036B()) {
                    if (i13 != 0) {
                        f4 = 65.0f;
                    }
                    i8 = i6 & (-3670017);
                    g32Var3 = g32.f10424i;
                    f7 = 1.0f;
                    f8 = f4;
                    z8 = true;
                    z9 = true;
                    i9 = i5 & (-3670017);
                    f22Var3 = p92.f26968a;
                    i10 = 6000;
                    z10 = true;
                } else {
                    k93Var2.m6056W();
                    i8 = i6 & (-3670017);
                    g32Var3 = g32Var;
                    f7 = f3;
                    z8 = z;
                    z10 = z2;
                    z9 = z3;
                    i9 = i5 & (-3670017);
                    f8 = f4;
                    i10 = i;
                    f22Var3 = f22Var;
                }
                int i15 = i8;
                k93Var2.m6091q();
                if (Math.abs(f) <= Float.MAX_VALUE || f < 0.5f) {
                    fr2.m3618q("Failed requirement.");
                    return;
                }
                if (Math.abs(f8) > Float.MAX_VALUE || f8 < 0.0f) {
                    fr2.m3618q("Failed requirement.");
                    return;
                }
                if (0.0f > f7 || f7 > 2.0f || 1 > i10 || i10 >= 20001) {
                    fr2.m3618q("Failed requirement.");
                    return;
                }
                e42 e42Var2 = (e42) k93Var2.m6078j(oj1.f25525h);
                ce4 ce4Var = (ce4) k93Var2.m6078j(oj1.f25531n);
                j03 j03Var = (j03) k93Var2.m6078j(oj1.f25528k);
                zw8 zw8VarM4226E = gp4.m4226E(2, 6, 0, k93Var2);
                boolean z14 = f95.m3357y(k93Var2) || !z10;
                Object objM6051Q3 = k93Var2.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (objM6051Q3 == c0769up) {
                    objM6051Q3 = i15.m4847q(new x04(0L));
                    k93Var2 = k93Var;
                    k93Var2.m6083l0(objM6051Q3);
                }
                ef5 ef5Var3 = (ef5) objM6051Q3;
                Object objM6051Q4 = k93Var2.m6051Q();
                if (objM6051Q4 == c0769up) {
                    objM6051Q4 = i15.m4847q(Boolean.FALSE);
                    k93Var2.m6083l0(objM6051Q4);
                }
                ef5 ef5Var4 = (ef5) objM6051Q4;
                boolean z15 = ((en4) vv6.m11127m(((mn4) k93Var2.m6078j(os4.f26174a)).mo1185g(), k93Var2).getValue()).compareTo(en4.f8027m) >= 0 && z9 && ((Boolean) ef5Var4.getValue()).booleanValue();
                int i16 = i10;
                float fMo184b = ((int) (((x04) ef5Var3.getValue()).f39501a >> 32)) / e42Var2.mo184b();
                float fMo184b2 = ((int) (((x04) ef5Var3.getValue()).f39501a & 4294967295L)) / e42Var2.mo184b();
                int i17 = i9;
                Object value = ((n03) j03Var).m7394c(k03Var, p13Var, 0, 65535).getValue();
                Object objM6051Q5 = k93Var2.m6051Q();
                if (objM6051Q5 == c0769up) {
                    objM6051Q5 = i15.m4847q(null);
                    k93Var2.m6083l0(objM6051Q5);
                }
                ef5 ef5Var5 = (ef5) objM6051Q5;
                Object objM6051Q6 = k93Var2.m6051Q();
                if (objM6051Q6 == c0769up) {
                    objM6051Q6 = new hy5(0);
                    k93Var2.m6083l0(objM6051Q6);
                }
                hy5 hy5Var = (hy5) objM6051Q6;
                x04 x04Var = (x04) ef5Var3.getValue();
                long j3 = x04Var.f39501a;
                boolean z16 = z15;
                float f9 = fMo184b;
                g32 g32Var5 = g32Var3;
                Object[] objArr = {str, k03Var, p13Var, value, x04Var, e42Var2, new gb2(f), Integer.valueOf(i16), ce4Var, f22Var3};
                boolean zM6074h2 = ((i17 & 14) == 4) | k93Var2.m6074h(j03Var) | ((((i17 & 896) ^ 384) > 256 && k93Var2.m6070f(k03Var)) || (i17 & 384) == 256) | k93Var2.m6064c(f9) | k93Var2.m6064c(fMo184b2) | k93Var2.m6070f(zw8VarM4226E) | k93Var2.m6066d(ce4Var.ordinal()) | k93Var2.m6074h(f22Var3);
                Object objM6051Q7 = k93Var2.m6051Q();
                if (zM6074h2 || objM6051Q7 == c0769up) {
                    ef5Var = ef5Var3;
                    i7 = i16;
                    ef5Var2 = ef5Var5;
                    zd3 zd3Var = new zd3(str, j03Var, k03Var, f9, fMo184b2, p13Var, zw8VarM4226E, ce4Var, f22Var3, ef5Var2, ef5Var, f, i7, null);
                    f9 = f9;
                    k93Var2.m6083l0(zd3Var);
                    objM6051Q7 = zd3Var;
                } else {
                    ef5Var = ef5Var3;
                    ef5Var2 = ef5Var5;
                    i7 = i16;
                }
                ni0.m7562n(objArr, (m83) objM6051Q7, k93Var2);
                int i18 = 458752;
                boolean zM6070f = k93Var2.m6070f((ja2) ef5Var2.getValue()) | k93Var2.m6064c(f9) | ((
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x02dd: ARITH (r0v24 'zM6070f' boolean) = (wrap boolean:0x02d6: ARITH (wrap boolean:0x02ca: ARITH (wrap boolean:0x02c2: INVOKE 
                      (r1v5 'k93Var2' k93)
                      (wrap ja2:0x02c0: CHECK_CAST (ja2) (wrap java.lang.Object:0x02bc: INVOKE (r13v5 'ef5Var2' ef5) INTERFACE call: jg8.getValue():java.lang.Object A[MD:():java.lang.Object (m), WRAPPED] (LINE:701)))
                     VIRTUAL call: k93.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:707)) | (wrap boolean:0x02c6: INVOKE (r1v5 'k93Var2' k93), (r15v6 'f9' float) VIRTUAL call: k93.c(float):boolean A[MD:(float):boolean (m), WRAPPED] (LINE:711)) A[DONT_WRAP, WRAPPED] (LINE:715)) | (wrap boolean:?: TERNARY null = ((wrap int:0x02cd: ARITH (r0v16 int) & (458752 int) A[WRAPPED] (LINE:718)) == (131072 int)) ? true : false) A[DONT_WRAP, WRAPPED] (LINE:727)) | (wrap boolean:0x02d9: INVOKE (r1v5 'k93Var2' k93), (r44v0 'g32Var5' g32) VIRTUAL call: k93.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:730)) A[DECLARE_VAR] (LINE:734) in method: yb4.g(java.lang.String, ob5, k03, p13, float, float, g32, float, long, long, boolean, boolean, boolean, int, java.lang.String, f22, k93, int, int):void, file: classes.dex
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
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v16 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1331
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.yb4.m12577g(java.lang.String, ob5, k03, p13, float, float, g32, float, long, long, boolean, boolean, boolean, int, java.lang.String, f22, k93, int, int):void");
            }

            /* JADX INFO: renamed from: h */
            public static l54 m12578h(y73 y73Var) {
                d44 d44Var = e44.f7100d;
                d44Var.getClass();
                k44 k44Var = new k44();
                m44 m44Var = d44Var.f7101a;
                k44Var.f17271a = m44Var.f20832a;
                k44Var.f17272b = m44Var.f20836e;
                k44Var.f17273c = m44Var.f20833b;
                k44Var.f17274d = m44Var.f20834c;
                String str = m44Var.f20837f;
                String str2 = m44Var.f20838g;
                o91 o91Var = m44Var.f20841j;
                boolean z = m44Var.f20840i;
                k44Var.f17275e = m44Var.f20839h;
                k44Var.f17276f = m44Var.f20835d;
                de7 de7Var = d44Var.f7102b;
                boolean z2 = m44Var.f20842k;
                y73Var.mo37c(k44Var);
                if (!str.equals("    ")) {
                    fr2.m3618q("Indent should not be specified when default printing mode is used");
                    return null;
                }
                m44 m44Var2 = new m44(k44Var.f17271a, k44Var.f17273c, k44Var.f17274d, k44Var.f17276f, k44Var.f17272b, str, str2, k44Var.f17275e, z, o91Var, z2);
                de7Var.getClass();
                return new l54(m44Var2, de7Var);
            }

            /* JADX INFO: renamed from: i */
            public static final void m12579i(de8 de8Var, List list, k93 k93Var, int i) {
                k93Var.m6067d0(1537894851);
                if ((((k93Var.m6074h(de8Var) ? 4 : 2) | i | (k93Var.m6074h(list) ? 32 : 16)) & 19) == 18 && k93Var.m6039E()) {
                    k93Var.m6056W();
                } else {
                    boolean zBooleanValue = ((Boolean) k93Var.m6078j(xz3.f41080a)).booleanValue();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        bi5 bi5Var = (bi5) it.next();
                        qn4 qn4Var = bi5Var.f2697p.f7762j;
                        boolean zM6072g = k93Var.m6072g(zBooleanValue) | k93Var.m6074h(de8Var) | k93Var.m6074h(bi5Var);
                        Object objM6051Q = k93Var.m6051Q();
                        if (zM6072g || objM6051Q == ti1.f33974a) {
                            objM6051Q = new C0753u9(bi5Var, zBooleanValue, de8Var, (byte) 3);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ni0.m7542b(qn4Var, (y73) objM6051Q, k93Var);
                    }
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0090cd((Object) de8Var, list, i, (byte) 17);
                }
            }

            /* JADX INFO: renamed from: j */
            public static float m12580j(EdgeEffect edgeEffect, float f, float f2, e42 e42Var) {
                float f3 = hl2.f12962a;
                double dMo184b = e42Var.mo184b() * 386.0878f * 160.0f * 0.84f;
                double dAbs = Math.abs(f) * 0.35f;
                double d = ((double) hl2.f12962a) * dMo184b;
                float fExp = (float) (Math.exp((hl2.f12963b / hl2.f12964c) * Math.log(dAbs / d)) * d);
                int i = Build.VERSION.SDK_INT;
                if (fExp > (i >= 31 ? AbstractC0209fk.m3561d(edgeEffect) : 0.0f) * f2) {
                    return 0.0f;
                }
                int iM5435C = j15.m5435C(f);
                if (i >= 31) {
                    edgeEffect.onAbsorb(iM5435C);
                    return f;
                }
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb(iM5435C);
                }
                return f;
            }

            /* JADX INFO: renamed from: k */
            public static final boolean m12581k(String str) {
                String host;
                try {
                    URI uri = new URI(str);
                    return ul8.m10755S(uri.getScheme(), "https", true) && (host = uri.getHost()) != null && !nl8.m7654p0(host) && uri.getRawUserInfo() == null && zl5.m13005E(-1, 443).contains(Integer.valueOf(uri.getPort()));
                } catch (IllegalArgumentException | URISyntaxException unused) {
                    return false;
                }
            }

            /* JADX INFO: renamed from: l */
            public static ob5 m12582l(ob5 ob5Var, int i, pv0 pv0Var) {
                return ob5Var.mo6714D(new u05(i, pv0Var, 24.0f));
            }

            /* JADX INFO: renamed from: m */
            public static final String m12583m(int i, String str) {
                if (str.length() <= i && ul8.m10753Q(str).length <= i) {
                    return str;
                }
                int iMin = Math.min(str.length(), i);
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = ((i2 + iMin) + 1) / 2;
                    if (ul8.m10753Q(str.substring(0, i3)).length <= i) {
                        i2 = i3;
                    } else {
                        iMin = i3 - 1;
                    }
                }
                if (i2 > 0 && i2 < str.length() && Character.isHighSurrogate(str.charAt(i2 - 1))) {
                    i2--;
                }
                return str.substring(0, i2);
            }

            /* JADX INFO: renamed from: n */
            public static final Object m12584n(j32 j32Var, w73 w73Var, pn1 pn1Var) {
                Object obj;
                im5 im5VarM11354Q;
                Object objMo3541A0;
                C0288hp c0288hp;
                if (((nb5) j32Var).f23501i.f23514v) {
                    nb5 nb5Var = (nb5) j32Var;
                    if (!nb5Var.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5 nb5Var2 = nb5Var.f23501i.f23505m;
                    te4 te4VarM11355R = C0823w5.m11355R(j32Var);
                    loop0: while (true) {
                        obj = null;
                        if (te4VarM11355R == null) {
                            break;
                        }
                        if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 524288) != 0) {
                            while (nb5Var2 != null) {
                                if ((nb5Var2.f23503k & 524288) != 0) {
                                    nb5 nb5VarM11348K = nb5Var2;
                                    kf5 kf5Var = null;
                                    while (nb5VarM11348K != null) {
                                        if (nb5VarM11348K instanceof zz0) {
                                            obj = nb5VarM11348K;
                                            break loop0;
                                        }
                                        if ((nb5VarM11348K.f23503k & 524288) != 0 && (nb5VarM11348K instanceof k32)) {
                                            int i = 0;
                                            for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                                if ((nb5Var3.f23503k & 524288) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        nb5VarM11348K = nb5Var3;
                                                    } else {
                                                        if (kf5Var == null) {
                                                            kf5Var = new kf5(0, new nb5[16]);
                                                        }
                                                        if (nb5VarM11348K != null) {
                                                            kf5Var.m6248b(nb5VarM11348K);
                                                            nb5VarM11348K = null;
                                                        }
                                                        kf5Var.m6248b(nb5Var3);
                                                    }
                                                }
                                            }
                                            if (i != 1) {
                                            }
                                        }
                                        nb5VarM11348K = C0823w5.m11348K(kf5Var);
                                    }
                                }
                                nb5Var2 = nb5Var2.f23505m;
                            }
                        }
                        te4VarM11355R = te4VarM11355R.m10252u();
                        nb5Var2 = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
                    }
                    zz0 zz0Var = (zz0) obj;
                    if (zz0Var != null && (objMo3541A0 = zz0Var.mo3541A0((im5VarM11354Q = C0823w5.m11354Q(j32Var)), new C0058bh(w73Var, im5VarM11354Q, (byte) 26), pn1Var)) == ap1.f1423i) {
                        return objMo3541A0;
                    }
                }
                return dc9.f5870a;
            }

            /* JADX INFO: renamed from: o */
            public static final String m12585o(uk5 uk5Var, String str) {
                uk5Var.getClass();
                str.getClass();
                if (uk5Var.equals(qk5.f28926i)) {
                    return jd4.m5641b(mc4.f21302G8, new Object[0]);
                }
                if (uk5Var.equals(sk5.f32500i)) {
                    return jd4.m5641b(mc4.f21455Qb, new Object[0]);
                }
                if (uk5Var instanceof pk5) {
                    int i = ((pk5) uk5Var).f27406i;
                    if (i == 401) {
                        return jd4.m5641b(mc4.f21818ob, new Object[0]);
                    }
                    if (i == 409) {
                        return jd4.m5641b(mc4.f21819oc, new Object[0]);
                    }
                    if (i == 429) {
                        return jd4.m5641b(mc4.f21696gd, new Object[0]);
                    }
                    if (i == 403) {
                        return jd4.m5641b(mc4.f21682fe, new Object[0]);
                    }
                    if (i == 404) {
                        return jd4.m5641b(mc4.f21471Rc, new Object[0]);
                    }
                }
                return str;
            }

            /* JADX INFO: renamed from: p */
            public static final ob5 m12586p(ob5 ob5Var, e98 e98Var) {
                return ob5Var.mo6714D(new bc9(e98Var));
            }

            /* JADX INFO: renamed from: q */
            public static void m12587q(Canvas canvas, boolean z) {
                Method method;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    if (z) {
                        canvas.enableZ();
                        return;
                    } else {
                        canvas.disableZ();
                        return;
                    }
                }
                if (!f41641q) {
                    try {
                        if (i == 28) {
                            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                            f41639o = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                            f41640p = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                        } else {
                            f41639o = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                            f41640p = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                        }
                        Method method2 = f41639o;
                        if (method2 != null) {
                            method2.setAccessible(true);
                        }
                        Method method3 = f41640p;
                        if (method3 != null) {
                            method3.setAccessible(true);
                        }
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                    f41641q = true;
                }
                if (z) {
                    try {
                        Method method4 = f41639o;
                        if (method4 != null) {
                            method4.invoke(canvas, null);
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                        return;
                    }
                }
                if (z || (method = f41640p) == null) {
                    return;
                }
                method.invoke(canvas, null);
            }

            /* JADX INFO: renamed from: r */
            public static final Object m12588r(y18 y18Var, long j, m83 m83Var) {
                Unsafe unsafe;
                long j2;
                while (true) {
                    y18 y18Var2 = y18Var;
                    while (true) {
                        if (y18Var2.f41187l >= j && !y18Var2.mo11571d()) {
                            return y18Var2;
                        }
                        Object objectVolatile = t00.f33165a.getObjectVolatile(y18Var2, wj1.f38833i);
                        jl9 jl9Var = f41632h;
                        if (objectVolatile == jl9Var) {
                            return jl9Var;
                        }
                        y18Var = (y18) ((wj1) objectVolatile);
                        if (y18Var == null) {
                            y18 y18Var3 = (y18) m83Var.mo5o(Long.valueOf(y18Var2.f41187l + 1), y18Var2);
                            do {
                                unsafe = t00.f33165a;
                                j2 = wj1.f38833i;
                                if (unsafe.compareAndSwapObject(y18Var2, j2, (Object) null, y18Var3)) {
                                    if (y18Var2.mo11571d()) {
                                        y18Var2.m11572e();
                                    }
                                    y18Var2 = y18Var3;
                                    break;
                                }
                            } while (unsafe.getObjectVolatile(y18Var2, j2) == null);
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: s */
            public static final ArrayList m12589s(x13... x13VarArr) {
                zy5 xy5Var;
                ArrayList arrayList = new ArrayList();
                for (x13 x13Var : x13VarArr) {
                    x13Var.getClass();
                    Object obj = x13Var.f39578a;
                    ff3 ff3Var = x13Var.f39579b;
                    cf3 cf3Var = new cf3((byte) 0);
                    cf3Var.m5282S0("Content-Disposition", "form-data; name=".concat(ye3.m12608a("file") ? "file" : ye3.m12609b("file")));
                    cf3Var.m5283T0(ff3Var);
                    if (obj instanceof String) {
                        xy5Var = new yy5((String) obj, new xj2((byte) 13), cf3Var.m1697G1());
                    } else if (obj instanceof Number) {
                        xy5Var = new yy5(obj.toString(), new xj2((byte) 14), cf3Var.m1697G1());
                    } else if (obj instanceof Boolean) {
                        xy5Var = new yy5(String.valueOf(((Boolean) obj).booleanValue()), new xj2((byte) 15), cf3Var.m1697G1());
                    } else if (obj instanceof byte[]) {
                        cf3Var.m5282S0("Content-Length", String.valueOf(((byte[]) obj).length));
                        xy5Var = new xy5(new w13(obj, (byte) 0), new xj2((byte) 16), cf3Var.m1697G1());
                    } else {
                        if (!(obj instanceof af8)) {
                            fr2.m3619r(ov6.m8186n(obj, "Unknown form content type: "));
                            return null;
                        }
                        if (obj instanceof t01) {
                            cf3Var.m5282S0("Content-Length", String.valueOf(((af8) obj).mo285b().f33168k));
                        }
                        xy5Var = new xy5(new w13(obj, (byte) 1), new w13(obj, (byte) 2), cf3Var.m1697G1());
                    }
                    arrayList.add(xy5Var);
                }
                return arrayList;
            }

            /* JADX INFO: renamed from: t */
            public static final pr3 m12590t() {
                pr3 pr3Var = f41642r;
                if (pr3Var != null) {
                    return pr3Var;
                }
                or3 or3Var = new or3("Filled.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1Var = new vk1((byte) 14);
                vk1Var.m11052F(12.0f, 21.35f);
                vk1Var.m11050D(-1.45f, -1.32f);
                vk1Var.m11065x(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
                vk1Var.m11065x(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
                vk1Var.m11066y(1.74f, 0.0f, 3.41f, 0.81f, 4.5f, 2.09f);
                vk1Var.m11065x(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
                vk1Var.m11065x(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
                vk1Var.m11066y(0.0f, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
                vk1Var.m11049C(12.0f, 21.35f);
                vk1Var.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                pr3 pr3VarM8125e = or3Var.m8125e();
                f41642r = pr3VarM8125e;
                return pr3VarM8125e;
            }

            /* JADX INFO: renamed from: u */
            public static final boolean m12591u(jk4 jk4Var) {
                jk4Var.getClass();
                lk4 lk4Var = jk4Var.f16365o;
                return (lk4Var == lk4.f19989j || lk4Var == lk4.f19990k) && jk4Var.f16366p.f11325c;
            }

            /* JADX INFO: renamed from: v */
            public static final Map m12592v(u54 u54Var, String str) {
                String strMo7799a;
                Object obj = u54Var.get(str);
                u54 u54Var2 = obj instanceof u54 ? (u54) obj : null;
                if (u54Var2 == null) {
                    return xn2.f40641i;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int length = 16384;
                for (Map.Entry entry : u54Var2.f35127i.entrySet()) {
                    String str2 = (String) entry.getKey();
                    b54 b54Var = (b54) entry.getValue();
                    if (linkedHashMap.size() >= 32 || length <= 0) {
                        break;
                    }
                    Set setM9108q0 = r00.m9108q0(new String[]{"cookie", "cookie2", "set-cookie", "proxy-authorization"});
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (!setM9108q0.contains(lowerCase)) {
                        y54 y54Var = b54Var instanceof y54 ? (y54) b54Var : null;
                        if (y54Var != null) {
                            if (!y54Var.mo7800c()) {
                                y54Var = null;
                            }
                            if (y54Var != null && (strMo7799a = y54Var.mo7799a()) != null) {
                                String strM12583m = m12583m(Math.min(256, length), str2);
                                if (strM12583m.length() != 0) {
                                    int length2 = ul8.m10753Q(strM12583m).length;
                                    String strM12583m2 = m12583m(Math.min(4096, length - length2), strMo7799a);
                                    linkedHashMap.put(strM12583m, strM12583m2);
                                    length -= length2 + ul8.m10753Q(strM12583m2).length;
                                }
                            }
                        }
                    }
                }
                return linkedHashMap;
            }

            /* JADX INFO: renamed from: w */
            public static final void m12593w(ke4 ke4Var) {
                C0823w5.m11352O(ke4Var, 2).m5183r1();
            }

            /* JADX INFO: renamed from: x */
            public static final void m12594x(ke4 ke4Var) {
                C0823w5.m11355R(ke4Var).m10210H();
            }

            /* JADX INFO: renamed from: y */
            public static final re9 m12595y(jk4 jk4Var) {
                String str = jk4Var.f16357g;
                if (jk4Var.f16365o != lk4.f19989j || nl8.m7654p0(str)) {
                    return null;
                }
                List<String> list = jk4Var.f16364n;
                if (list == null || !list.isEmpty()) {
                    for (String str2 : list) {
                        if (!nl8.m7654p0(str2) && !str2.equals(str)) {
                            return null;
                        }
                    }
                }
                re9 re9Var = jk4Var.f16363m;
                if (re9Var == null || !z14.m12812k(re9Var.f30389g, str)) {
                    return null;
                }
                return re9Var;
            }

            /* JADX INFO: renamed from: z */
            public static final ob5 m12596z(ob5 ob5Var, y73 y73Var) {
                return ob5Var.mo6714D(new rl1(y73Var));
            }
        }
