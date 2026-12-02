package p000;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.os.Build;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iz1 {

    /* JADX INFO: renamed from: a */
    public static final bh1 f15388a = new bh1(1090322618, false, new C0044b3((byte) 19));

    /* JADX INFO: renamed from: b */
    public static final bh1 f15389b = new bh1(1412071109, false, new C0044b3((byte) 20));

    /* JADX INFO: renamed from: c */
    public static final bh1 f15390c = new bh1(-1902223623, false, new kh1((byte) 12));

    /* JADX INFO: renamed from: d */
    public static final bh1 f15391d = new bh1(1558551373, false, new lh1((byte) 14));

    /* JADX INFO: renamed from: e */
    public static final bh1 f15392e = new bh1(-614199149, false, new ph1((byte) 15));

    /* JADX INFO: renamed from: f */
    public static final bh1 f15393f = new bh1(931688946, false, new ph1((byte) 16));

    /* JADX INFO: renamed from: g */
    public static final bh1 f15394g = new bh1(684258252, false, new ph1((byte) 17));

    /* JADX INFO: renamed from: h */
    public static final sw7 f15395h = new sw7((byte) 18);

    /* JADX INFO: renamed from: i */
    public static final qh1 f15396i = new qh1((byte) 21);

    /* JADX INFO: renamed from: j */
    public static final g48[] f15397j = new g48[0];

    /* JADX INFO: renamed from: k */
    public static final jl9 f15398k = new jl9("NO_VALUE", (byte) 23);

    /* JADX INFO: renamed from: l */
    public static final Object f15399l = new Object();

    /* JADX INFO: renamed from: m */
    public static pr3 f15400m;

    /* JADX INFO: renamed from: A */
    public static final pr3 m5333A() {
        pr3 pr3Var = f15400m;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(16.0f, 9.0f);
        vk1Var.m11061O(10.0f);
        vk1Var.m11047A(8.0f);
        vk1Var.m11060N(9.0f);
        vk1Var.m11048B(8.0f);
        vk1Var.m11053G(-1.5f, -6.0f);
        vk1Var.m11048B(-5.0f);
        vk1Var.m11050D(-1.0f, 1.0f);
        vk1Var.m11047A(5.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(14.0f);
        vk1Var.m11060N(4.0f);
        vk1Var.m11048B(-3.5f);
        vk1Var.m11050D(-1.0f, -1.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(18.0f, 7.0f);
        vk1Var.m11047A(6.0f);
        vk1Var.m11061O(12.0f);
        vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        vk1Var.m11048B(8.0f);
        vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        vk1Var.m11060N(7.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f15400m = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: B */
    public static final String m5334B(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: C */
    public static nn1 m5335C(nn1 nn1Var) {
        nn1Var.getClass();
        pn1 pn1Var = nn1Var instanceof pn1 ? (pn1) nn1Var : null;
        if (pn1Var == null || (nn1Var = pn1Var.f27541k) != null) {
            return nn1Var;
        }
        so1 so1Var = (so1) pn1Var.mo914q().mo89O(fv7.f10078I);
        nn1 j92Var = so1Var != null ? new j92(so1Var, pn1Var) : pn1Var;
        pn1Var.f27541k = j92Var;
        return j92Var;
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m5336D(zo1 zo1Var) {
        p34 p34Var = (p34) zo1Var.mo672f().mo89O(ko3.f18367w);
        if (p34Var != null) {
            return p34Var.mo892g();
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public static final p91 m5337E(b74 b74Var) {
        b74Var.getClass();
        r64 r64VarMo928c = b74Var.mo928c();
        if (r64VarMo928c instanceof p91) {
            return (p91) r64VarMo928c;
        }
        if (!(r64VarMo928c instanceof p99)) {
            bf2.m1140k(r64VarMo928c, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + r64VarMo928c + " from generic non-reified function. Such functionality cannot be supported because " + r64VarMo928c + " is erased, either specify serializer explicitly or make calling function inline with reified " + r64VarMo928c + '.');
    }

    /* JADX INFO: renamed from: F */
    public static final ob5 m5338F(xg4 xg4Var, rg2 rg2Var, bv5 bv5Var) {
        return new tg4(xg4Var, rg2Var, bv5Var);
    }

    /* JADX INFO: renamed from: G */
    public static rn3 m5339G(String str) {
        str.getClass();
        rn3 rn3Var = rn3.f30808b;
        if (str.equals(rn3Var.f30818a)) {
            return rn3Var;
        }
        rn3 rn3Var2 = rn3.f30809c;
        if (str.equals(rn3Var2.f30818a)) {
            return rn3Var2;
        }
        rn3 rn3Var3 = rn3.f30810d;
        if (str.equals(rn3Var3.f30818a)) {
            return rn3Var3;
        }
        rn3 rn3Var4 = rn3.f30811e;
        if (str.equals(rn3Var4.f30818a)) {
            return rn3Var4;
        }
        rn3 rn3Var5 = rn3.f30815i;
        if (str.equals(rn3Var5.f30818a)) {
            return rn3Var5;
        }
        rn3 rn3Var6 = rn3.f30812f;
        if (str.equals(rn3Var6.f30818a)) {
            return rn3Var6;
        }
        rn3 rn3Var7 = rn3.f30813g;
        if (str.equals(rn3Var7.f30818a)) {
            return rn3Var7;
        }
        rn3 rn3Var8 = rn3.f30816j;
        if (str.equals(rn3Var8.f30818a)) {
            return rn3Var8;
        }
        rn3 rn3Var9 = rn3.f30814h;
        return str.equals(rn3Var9.f30818a) ? rn3Var9 : new rn3(str);
    }

    /* JADX INFO: renamed from: J */
    public static final Object m5340J(Object obj) {
        return obj instanceof of1 ? yy4.m12758l(((of1) obj).f25289a) : obj;
    }

    /* JADX INFO: renamed from: K */
    public static final bz0 m5341K(c98 c98Var, k93 k93Var, int i) {
        c98Var.getClass();
        int i2 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i2 > 4 && k93Var.m6070f(c98Var)) || (i & 6) == 4;
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (z2 || objM6051Q == obj) {
            objM6051Q = new bz0();
            k93Var.m6083l0(objM6051Q);
        }
        bz0 bz0Var = (bz0) objM6051Q;
        Object obj2 = (az0) bz0Var.f3458a.getValue();
        boolean zM6070f = k93Var.m6070f(obj2);
        if ((i2 <= 4 || !k93Var.m6070f(c98Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean zM6070f2 = zM6070f | z | k93Var.m6070f(bz0Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f2 || objM6051Q2 == obj) {
            Object c0314ie = new C0314ie(obj2, bz0Var, c98Var, (nn1) null, (byte) 20);
            k93Var.m6083l0(c0314ie);
            objM6051Q2 = c0314ie;
        }
        ni0.m7558l(bz0Var, obj2, (m83) objM6051Q2, k93Var);
        if (((Boolean) bz0Var.f3459b.getValue()).booleanValue()) {
            k93Var.m6065c0(1977220323);
            k93Var.m6090p(false);
            return bz0Var;
        }
        k93Var.m6065c0(1977048304);
        boolean zM6070f3 = k93Var.m6070f(obj2);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6070f3 || objM6051Q3 == obj) {
            objM6051Q3 = new C0935z6(obj2, null, (byte) 12);
            k93Var.m6083l0(objM6051Q3);
        }
        ni0.m7556k((m83) objM6051Q3, k93Var, bz0Var);
        k93Var.m6090p(false);
        return bz0Var;
    }

    /* JADX INFO: renamed from: L */
    public static final void m5342L(p91 p91Var) {
        p91Var.getClass();
        String strM8338d = p91Var.m8338d();
        if (strM8338d == null) {
            strM8338d = "<local class name not available>";
        }
        throw new m48(ml1.m7224l("Serializer for class '", strM8338d, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    /* JADX INFO: renamed from: M */
    public static final void m5343M(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:96:0x0104
 case -1811142715: goto B:92:0x00f9
 case -1811142714: goto B:88:0x00ee
 case -1811142713: goto B:84:0x00e3
 case -1811142712: goto B:80:0x00d8
 case -1811142711: goto B:76:0x00cd
 case -1811142710: goto B:72:0x00c2
 case -1811142709: goto B:68:0x00b7
 case -1811142708: goto B:64:0x00ac
 case -1811142707: goto B:60:0x00a1
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:56:0x0096
 case -1811142684: goto B:52:0x008b
 case -1811142683: goto B:48:0x0080
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:44:0x0075
 case 80123372: goto B:40:0x006a
 case 80123373: goto B:36:0x005f
 case 80123374: goto B:32:0x0054
 case 80123375: goto B:28:0x0049
 case 80123376: goto B:24:0x003e
 case 80123377: goto B:20:0x0033
 case 80123378: goto B:16:0x0028
 case 80123379: goto B:12:0x001d
 case 80123380: goto B:8:0x0012
 default: goto B:313:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: N */
    public static String m5344N(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "Companion";
            case "java.lang.Integer":
                return "Int";
            case "java.lang.Cloneable":
                return "Cloneable";
            case "java.lang.annotation.Annotation":
                return "Annotation";
            case "java.lang.Comparable":
                return "Comparable";
            case "java.util.Map":
                return "Map";
            case "java.util.Set":
                return "Set";
            case "double":
                return "Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "Companion";
            case "java.lang.CharSequence":
                return "CharSequence";
            case "java.util.Collection":
                return "Collection";
            case "java.lang.Float":
                return "Float";
            case "java.lang.Short":
                return "Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "Companion";
            case "java.util.Map$Entry":
                return "Entry";
            case "int":
                return "Int";
            case "byte":
                return "Byte";
            case "char":
                return "Char";
            case "long":
                return "Long";
            case "boolean":
                return "Boolean";
            case "java.util.List":
                return "List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "Companion";
            case "float":
                return "Float";
            case "short":
                return "Short";
            case "java.lang.Character":
                return "Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "Companion";
            case "java.lang.Boolean":
                return "Boolean";
            case "java.lang.Byte":
                return "Byte";
            case "java.lang.Enum":
                return "Enum";
            case "java.lang.Long":
                return "Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "Companion";
            case "java.util.Iterator":
                return "Iterator";
            case "java.util.ListIterator":
                return "ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "Companion";
            case "java.lang.Double":
                return "Double";
            case "java.lang.Number":
                return "Number";
            case "java.lang.Object":
                return "Any";
            case "java.lang.String":
                return "String";
            case "java.lang.Iterable":
                return "Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "Companion";
            case "java.lang.Throwable":
                return "Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: O */
    public static final long m5345O(long j) {
        long j2 = 63 & j;
        int i = (int) j2;
        if (i <= 15) {
            return j;
        }
        if (i == sc1.f32097u.f28594c) {
            return jo7.m5793P(j);
        }
        if ((i == sc1.f32098v.f28594c || i == sc1.f32099w.f28594c) && Build.VERSION.SDK_INT < 34) {
            return jo7.m5793P(j);
        }
        return (i != sc1.f32100x.f28594c || Build.VERSION.SDK_INT >= 36) ? (j & (-64)) | (j2 - 1) : jo7.m5793P(j);
    }

    /* JADX INFO: renamed from: P */
    public static final String m5346P(nn1 nn1Var) {
        Object oq7Var;
        if (nn1Var instanceof j92) {
            return ((j92) nn1Var).toString();
        }
        try {
            oq7Var = nn1Var + '@' + m5334B(nn1Var);
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        if (rq7.m9410a(oq7Var) != null) {
            oq7Var = nn1Var.getClass().getName() + '@' + m5334B(nn1Var);
        }
        return (String) oq7Var;
    }

    /* JADX INFO: renamed from: Q */
    public static final long m5347Q(long j) {
        int i = (int) (63 & j);
        return (i == sc1.f32100x.f28594c || i == sc1.f32095s.f28594c || i == sc1.f32096t.f28594c) ? m5345O(bc1.m1004b(j, sc1.f32081e)) : m5345O(j);
    }

    /* JADX INFO: renamed from: R */
    public static final vm1 m5348R(tp2 tp2Var, ks2 ks2Var) {
        return new vm1(tp2Var, ks2Var, 0.0f, new rb8(true, C0032as.f1579k));
    }

    /* JADX INFO: renamed from: S */
    public static final Throwable m5349S(Throwable th) {
        th.getClass();
        Throwable cause = th;
        while (cause instanceof CancellationException) {
            CancellationException cancellationException = (CancellationException) cause;
            if (!cause.equals(cancellationException.getCause())) {
                cause = cancellationException.getCause();
            }
        }
        return cause == null ? th : cause;
    }

    /* JADX INFO: renamed from: T */
    public static final fh2 m5350T(fh2 fh2Var) {
        sh2 sh2Var = fh2Var.f9421a;
        List<if2> list = sh2Var.f32280j;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (if2 if2Var : list) {
            ng2 ng2VarM5351U = m5351U(if2Var.f14473c);
            String str = if2Var.f14471a;
            String str2 = if2Var.f14472b;
            Long l = if2Var.f14474d;
            Long l2 = if2Var.f14475e;
            str.getClass();
            str2.getClass();
            arrayList.add(new if2(str, str2, ng2VarM5351U, l, l2));
        }
        List<ff2> list2 = sh2Var.f32281k;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
        for (ff2 ff2Var : list2) {
            ng2 ng2VarM5351U2 = m5351U(ff2Var.f9303d);
            String str3 = ff2Var.f9300a;
            String str4 = ff2Var.f9301b;
            List list3 = ff2Var.f9302c;
            Long l3 = ff2Var.f9304e;
            Long l4 = ff2Var.f9305f;
            str3.getClass();
            str4.getClass();
            list3.getClass();
            arrayList2.add(new ff2(str3, str4, list3, ng2VarM5351U2, l3, l4));
        }
        List<vk2> list4 = sh2Var.f32282l;
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(list4, 10));
        for (vk2 vk2Var : list4) {
            ng2 ng2VarM5351U3 = m5351U(vk2Var.f37213d);
            String str5 = vk2Var.f37210a;
            String str6 = vk2Var.f37211b;
            List list5 = vk2Var.f37212c;
            String str7 = vk2Var.f37214e;
            Long l5 = vk2Var.f37215f;
            str5.getClass();
            str6.getClass();
            list5.getClass();
            arrayList3.add(new vk2(str5, str6, list5, ng2VarM5351U3, str7, l5));
        }
        int i = sh2Var.f32271a;
        String str8 = sh2Var.f32272b;
        String str9 = sh2Var.f32273c;
        int i2 = sh2Var.f32274d;
        String str10 = sh2Var.f32275e;
        tf2 tf2Var = sh2Var.f32276f;
        Long l6 = sh2Var.f32277g;
        Long l7 = sh2Var.f32278h;
        Long l8 = sh2Var.f32279i;
        List list6 = sh2Var.f32283m;
        List list7 = sh2Var.f32284n;
        List list8 = sh2Var.f32285o;
        boolean z = sh2Var.f32286p;
        ug2 ug2Var = sh2Var.f32287q;
        Set set = sh2Var.f32288r;
        str8.getClass();
        str9.getClass();
        str10.getClass();
        tf2Var.getClass();
        list6.getClass();
        list7.getClass();
        list8.getClass();
        set.getClass();
        sh2 sh2Var2 = new sh2(i, str8, str9, i2, str10, tf2Var, l6, l7, l8, arrayList, arrayList2, arrayList3, list6, list7, list8, z, ug2Var, set);
        ak2 ak2Var = fh2Var.f9422b;
        ih2 ih2Var = fh2Var.f9423c;
        ak2Var.getClass();
        return new fh2(sh2Var2, ak2Var, ih2Var);
    }

    /* JADX INFO: renamed from: U */
    public static final ng2 m5351U(ng2 ng2Var) {
        if (ng2Var == null) {
            return null;
        }
        k41 k41Var = k41.f17258l;
        return new ng2(C0769up.m10779s(ng2Var.f23780a).mo1485c("SHA-256").mo1487e());
    }

    /* JADX INFO: renamed from: V */
    public static Object m5352V(m83 m83Var, Object obj, nn1 nn1Var) {
        m83Var.getClass();
        qo1 qo1VarMo914q = nn1Var.mo914q();
        Object d24Var = qo1VarMo914q == tn2.f34412i ? new d24(nn1Var) : new e24(nn1Var, qo1VarMo914q);
        o99.m7877w(2, m83Var);
        return m83Var.mo5o(obj, d24Var);
    }

    /* JADX INFO: renamed from: W */
    public static Object m5353W(l41 l41Var, C0437lr c0437lr, sf5 sf5Var) {
        t01 t01VarMo3913d = l41Var.mo3913d();
        t01VarMo3913d.mo285b();
        w18 w18VarM9982w = t01VarMo3913d.m9982w(1);
        byte[] bArr = w18VarM9982w.f37964a;
        int i = w18VarM9982w.f37966c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, bArr.length - i);
        byteBufferWrap.getClass();
        c0437lr.mo37c(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        if (iPosition == 1) {
            w18VarM9982w.f37966c += iPosition;
            t01VarMo3913d.f33168k += (long) iPosition;
        } else {
            if (iPosition < 0 || iPosition > w18VarM9982w.m11234a()) {
                StringBuilder sbM10175r = tc5.m10175r(iPosition, "Invalid number of bytes written: ", ". Should be in 0..");
                sbM10175r.append(w18VarM9982w.m11234a());
                throw new IllegalStateException(sbM10175r.toString().toString());
            }
            if (iPosition != 0) {
                w18VarM9982w.f37966c += iPosition;
                t01VarMo3913d.f33168k += (long) iPosition;
            } else if (w18VarM9982w.m11235b() == 0) {
                t01VarMo3913d.m9978l();
            }
        }
        Object objMo3912c = l41Var.mo3912c(sf5Var);
        return objMo3912c == ap1.f1423i ? objMo3912c : dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0072  */
    /* JADX WARN: Code duplicated, block: B:49:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0081  */
    /* JADX WARN: Code duplicated, block: B:55:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m5354a(b89 b89Var, ob5 ob5Var, y73 y73Var, mx0 mx0Var, y73 y73Var2, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        y73 y73Var3;
        bh1 bh1Var2;
        boolean z;
        mx0 mx0Var2;
        hj7 hj7VarM6095u;
        mx0 mx0Var3;
        C0769up c0769up;
        y73 y73Var4;
        Object objM6051Q;
        Object objM6051Q2;
        int i4;
        k93Var.m6067d0(511725103);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(b89Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(mx0Var) ? 2048 : 1024;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                y73Var3 = y73Var2;
                i3 |= k93Var.m6074h(y73Var3) ? 16384 : 8192;
            }
            if ((i & 196608) == 0) {
                bh1Var2 = bh1Var;
                if (k93Var.m6074h(bh1Var2)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            } else {
                bh1Var2 = bh1Var;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                if (i5 != 0) {
                    mx0Var3 = fv7.f10105j;
                } else {
                    mx0Var3 = mx0Var;
                }
                c0769up = ti1.f33974a;
                if (i6 != 0) {
                    objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = C0660rr.f31029l;
                        k93Var.m6083l0(objM6051Q2);
                    }
                    y73Var4 = (y73) objM6051Q2;
                } else {
                    y73Var4 = y73Var3;
                }
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = C0660rr.f31030m;
                    k93Var.m6083l0(objM6051Q);
                }
                m5356c(b89Var, ob5Var, y73Var, mx0Var3, y73Var4, (y73) objM6051Q, bh1Var2, k93Var, (i3 & 14) | 196608 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016));
                y73Var3 = y73Var4;
                mx0Var2 = mx0Var3;
            } else {
                k93Var.m6056W();
                mx0Var2 = mx0Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0734tr(b89Var, ob5Var, y73Var, mx0Var2, y73Var3, bh1Var, i, i2);
            }
        }
        i3 |= 24576;
        y73Var3 = y73Var2;
        if ((i & 196608) == 0) {
            bh1Var2 = bh1Var;
            if (k93Var.m6074h(bh1Var2)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i3 |= i4;
        } else {
            bh1Var2 = bh1Var;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i3 & 1, z)) {
            if (i5 != 0) {
                mx0Var3 = fv7.f10105j;
            } else {
                mx0Var3 = mx0Var;
            }
            c0769up = ti1.f33974a;
            if (i6 != 0) {
                objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = C0660rr.f31029l;
                    k93Var.m6083l0(objM6051Q2);
                }
                y73Var4 = (y73) objM6051Q2;
            } else {
                y73Var4 = y73Var3;
            }
            objM6051Q = k93Var.m6051Q();
            if (objM6051Q == c0769up) {
                objM6051Q = C0660rr.f31030m;
                k93Var.m6083l0(objM6051Q);
            }
            m5356c(b89Var, ob5Var, y73Var, mx0Var3, y73Var4, (y73) objM6051Q, bh1Var2, k93Var, (i3 & 14) | 196608 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016));
            y73Var3 = y73Var4;
            mx0Var2 = mx0Var3;
        } else {
            k93Var.m6056W();
            mx0Var2 = mx0Var;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0734tr(b89Var, ob5Var, y73Var, mx0Var2, y73Var3, bh1Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x010a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m5355b(Object obj, ob5 ob5Var, y73 y73Var, mx0 mx0Var, String str, y73 y73Var2, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        int i4;
        int i5;
        int i6;
        y73 y73Var3;
        int i7;
        bh1 bh1Var2;
        boolean z;
        ob5 ob5Var3;
        mx0 mx0Var2;
        y73 y73Var4;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        int i8;
        mx0 mx0Var3;
        Object objM6051Q;
        int i9;
        int i10;
        int i11;
        k93Var.m6067d0(1501828832);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(obj) : k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                ob5Var2 = ob5Var;
                i3 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (k93Var.m6074h(y73Var)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i3 |= i11;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (k93Var.m6070f(mx0Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (k93Var.m6070f(str)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i3 |= i10;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    y73Var3 = y73Var2;
                    if (k93Var.m6074h(y73Var3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    bh1Var2 = bh1Var;
                    if (k93Var.m6074h(bh1Var2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                } else {
                    bh1Var2 = bh1Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i3 & 1, z)) {
                    if (i12 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i4 != 0) {
                        mx0Var3 = fv7.f10105j;
                        i8 = i6;
                    } else {
                        i8 = i6;
                        mx0Var3 = mx0Var;
                    }
                    if (i8 != 0) {
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = C0660rr.f31028k;
                            k93Var.m6083l0(objM6051Q);
                        }
                        y73Var3 = (y73) objM6051Q;
                    }
                    b89 b89VarM6453H = l14.m6453H(obj, str, k93Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i13 = i3 & 8176;
                    int i14 = i3 >> 3;
                    m5354a(b89VarM6453H, ob5Var4, y73Var, mx0Var3, y73Var3, bh1Var2, k93Var, i13 | (57344 & i14) | (i14 & 458752), 0);
                    ob5Var3 = ob5Var4;
                    mx0Var2 = mx0Var3;
                } else {
                    k93Var.m6056W();
                    ob5Var3 = ob5Var2;
                    mx0Var2 = mx0Var;
                }
                y73Var4 = y73Var3;
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0697sr(obj, ob5Var3, y73Var, mx0Var2, str, y73Var4, bh1Var, i, i2);
                }
            }
            i3 |= 196608;
            y73Var3 = y73Var2;
            if ((1572864 & i) == 0) {
                bh1Var2 = bh1Var;
                if (k93Var.m6074h(bh1Var2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            } else {
                bh1Var2 = bh1Var;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                if (i12 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i4 != 0) {
                    mx0Var3 = fv7.f10105j;
                    i8 = i6;
                } else {
                    i8 = i6;
                    mx0Var3 = mx0Var;
                }
                if (i8 != 0) {
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = C0660rr.f31028k;
                        k93Var.m6083l0(objM6051Q);
                    }
                    y73Var3 = (y73) objM6051Q;
                }
                b89 b89VarM6453H2 = l14.m6453H(obj, str, k93Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                int i15 = i3 & 8176;
                int i16 = i3 >> 3;
                m5354a(b89VarM6453H2, ob5Var4, y73Var, mx0Var3, y73Var3, bh1Var2, k93Var, i15 | (57344 & i16) | (i16 & 458752), 0);
                ob5Var3 = ob5Var4;
                mx0Var2 = mx0Var3;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                mx0Var2 = mx0Var;
            }
            y73Var4 = y73Var3;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0697sr(obj, ob5Var3, y73Var, mx0Var2, str, y73Var4, bh1Var, i, i2);
            }
        }
        i3 |= 48;
        ob5Var2 = ob5Var;
        if ((i & 384) == 0) {
            if (k93Var.m6074h(y73Var)) {
                i11 = 256;
            } else {
                i11 = 128;
            }
            i3 |= i11;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (k93Var.m6070f(mx0Var)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i & 24576) == 0) {
            if (k93Var.m6070f(str)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i3 |= i10;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                y73Var3 = y73Var2;
                if (k93Var.m6074h(y73Var3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((1572864 & i) == 0) {
                bh1Var2 = bh1Var;
                if (k93Var.m6074h(bh1Var2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            } else {
                bh1Var2 = bh1Var;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                if (i12 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i4 != 0) {
                    mx0Var3 = fv7.f10105j;
                    i8 = i6;
                } else {
                    i8 = i6;
                    mx0Var3 = mx0Var;
                }
                if (i8 != 0) {
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = C0660rr.f31028k;
                        k93Var.m6083l0(objM6051Q);
                    }
                    y73Var3 = (y73) objM6051Q;
                }
                b89 b89VarM6453H3 = l14.m6453H(obj, str, k93Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                int i17 = i3 & 8176;
                int i18 = i3 >> 3;
                m5354a(b89VarM6453H3, ob5Var4, y73Var, mx0Var3, y73Var3, bh1Var2, k93Var, i17 | (57344 & i18) | (i18 & 458752), 0);
                ob5Var3 = ob5Var4;
                mx0Var2 = mx0Var3;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                mx0Var2 = mx0Var;
            }
            y73Var4 = y73Var3;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new C0697sr(obj, ob5Var3, y73Var, mx0Var2, str, y73Var4, bh1Var, i, i2);
            }
        }
        i3 |= 196608;
        y73Var3 = y73Var2;
        if ((1572864 & i) == 0) {
            bh1Var2 = bh1Var;
            if (k93Var.m6074h(bh1Var2)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i3 |= i9;
        } else {
            bh1Var2 = bh1Var;
        }
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i3 & 1, z)) {
            if (i12 != 0) {
                ob5Var4 = lb5.f19503i;
            } else {
                ob5Var4 = ob5Var2;
            }
            if (i4 != 0) {
                mx0Var3 = fv7.f10105j;
                i8 = i6;
            } else {
                i8 = i6;
                mx0Var3 = mx0Var;
            }
            if (i8 != 0) {
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = C0660rr.f31028k;
                    k93Var.m6083l0(objM6051Q);
                }
                y73Var3 = (y73) objM6051Q;
            }
            b89 b89VarM6453H4 = l14.m6453H(obj, str, k93Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
            int i19 = i3 & 8176;
            int i110 = i3 >> 3;
            m5354a(b89VarM6453H4, ob5Var4, y73Var, mx0Var3, y73Var3, bh1Var2, k93Var, i19 | (57344 & i110) | (i110 & 458752), 0);
            ob5Var3 = ob5Var4;
            mx0Var2 = mx0Var3;
        } else {
            k93Var.m6056W();
            ob5Var3 = ob5Var2;
            mx0Var2 = mx0Var;
        }
        y73Var4 = y73Var3;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0697sr(obj, ob5Var3, y73Var, mx0Var2, str, y73Var4, bh1Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5356c(b89 b89Var, ob5 ob5Var, y73 y73Var, mx0 mx0Var, y73 y73Var2, y73 y73Var3, bh1 bh1Var, k93 k93Var, int i) {
        k93 k93Var2;
        ky5 ky5Var;
        u79 u79Var;
        Object obj;
        xe5 xe5Var;
        u79 u79Var2;
        de8 de8Var;
        de8 de8Var2;
        u79 u79VarM6467o;
        k93 k93Var3;
        boolean z;
        int i2;
        int i3;
        k93Var.m6067d0(1935038908);
        int i4 = (i & 6) == 0 ? (k93Var.m6070f(b89Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= k93Var.m6070f(mx0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= k93Var.m6074h(y73Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= k93Var.m6074h(y73Var3) ? 131072 : 65536;
        }
        bh1 bh1Var2 = bh1Var;
        if ((1572864 & i) == 0) {
            i4 |= k93Var.m6074h(bh1Var2) ? 1048576 : 524288;
        }
        if (k93Var.m6053T(i4 & 1, (599187 & i4) != 599186)) {
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new C0401ks(b89Var, mx0Var);
                k93Var.m6083l0(objM6051Q);
            }
            C0401ks c0401ks = (C0401ks) objM6051Q;
            boolean z3 = i5 == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            Object obj2 = objM6051Q2;
            if (z3 || objM6051Q2 == c0769up) {
                Object[] objArr = {b89Var.f2274a.mo5295h1()};
                de8 de8Var3 = new de8();
                de8Var3.addAll(r00.m9104o0(objArr));
                k93Var.m6083l0(de8Var3);
                obj2 = de8Var3;
            }
            de8 de8Var4 = (de8) obj2;
            ky5 ky5Var2 = b89Var.f2278e;
            ky5 ky5Var3 = b89Var.f2277d;
            int i6 = i4;
            iv0 iv0Var = b89Var.f2274a;
            boolean zM6070f = (i5 == 4) | k93Var.m6070f(ky5Var2.getValue());
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == c0769up) {
                long[] jArr = gx7.f11914a;
                objM6051Q3 = new xe5();
                k93Var.m6083l0(objM6051Q3);
            }
            xe5 xe5Var2 = (xe5) objM6051Q3;
            if (!de8Var4.contains(iv0Var.mo5295h1())) {
                de8Var4.clear();
                de8Var4.add(iv0Var.mo5295h1());
            }
            if (z14.m12812k(iv0Var.mo5295h1(), ky5Var3.getValue()) && ky5Var2.getValue() == null) {
                if (de8Var4.size() != 1 || !z14.m12812k(de8Var4.get(0), iv0Var.mo5295h1())) {
                    de8Var4.clear();
                    de8Var4.add(iv0Var.mo5295h1());
                }
                if (xe5Var2.f40204e != 1 || xe5Var2.m12112c(iv0Var.mo5295h1())) {
                    xe5Var2.m12110a();
                }
                c0401ks.f18523b = mx0Var;
            }
            Object value = ky5Var2.getValue();
            if (value == null || value.equals(iv0Var.mo5295h1())) {
                ky5Var = ky5Var3;
            } else {
                ListIterator listIterator = de8Var4.listIterator();
                int i7 = 0;
                while (true) {
                    ag3 ag3Var = (ag3) listIterator;
                    if (!ag3Var.hasNext()) {
                        ky5Var = ky5Var3;
                        i3 = -1;
                        break;
                    }
                    ky5Var = ky5Var3;
                    if (z14.m12812k(y73Var2.mo37c(ag3Var.next()), y73Var2.mo37c(value))) {
                        i3 = i7;
                        break;
                    } else {
                        i7++;
                        ky5Var3 = ky5Var;
                    }
                }
                if (i3 == -1) {
                    de8Var4.add(value);
                } else if (!z14.m12812k(de8Var4.get(i3), value)) {
                    de8Var4.set(i3, value);
                }
            }
            if (!z14.m12812k(iv0Var.mo5295h1(), ky5Var.getValue())) {
                ListIterator listIterator2 = de8Var4.listIterator();
                int i8 = 0;
                while (true) {
                    ag3 ag3Var2 = (ag3) listIterator2;
                    if (!ag3Var2.hasNext()) {
                        i2 = -1;
                        break;
                    } else {
                        if (z14.m12812k(y73Var2.mo37c(ag3Var2.next()), y73Var2.mo37c(ky5Var.getValue()))) {
                            i2 = i8;
                            break;
                        }
                        i8++;
                    }
                }
                if (i2 == -1) {
                    de8Var4.add(ky5Var.getValue());
                } else if (!z14.m12812k(de8Var4.get(i2), ky5Var.getValue()) || i2 != de8Var4.size() - 1) {
                    z14.m12812k(ky5Var.getValue(), de8Var4.get(i2));
                    de8Var4.remove(i2);
                    de8Var4.add(ky5Var.getValue());
                }
            }
            Object value2 = ky5Var2.getValue();
            boolean zM6070f2 = k93Var.m6070f(value2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == c0769up) {
                objM6051Q4 = value2 != null ? new u06(c0401ks, ky5Var.getValue(), value2) : null;
                k93Var.m6083l0(objM6051Q4);
            }
            u06 u06Var = (u06) objM6051Q4;
            boolean zM6070f3 = k93Var.m6070f(u06Var) | ((i6 & 458752) == 131072);
            Object objM6051Q5 = k93Var.m6051Q();
            if (!zM6070f3 && objM6051Q5 != c0769up) {
                obj = objM6051Q5;
                u79Var = null;
            } else if (u06Var != null && y73Var3.mo37c(u06Var) != null) {
                px7.m8567c();
                return;
            } else {
                u79Var = null;
                k93Var.m6083l0(null);
                obj = null;
            }
            if (obj != null) {
                px7.m8567c();
                return;
            }
            if (xe5Var2.m12111b(ky5Var.getValue()) && xe5Var2.m12111b(iv0Var.mo5295h1()) && (value2 == null || xe5Var2.m12111b(value2))) {
                k93Var.m6065c0(-297322234);
                k93Var.m6090p(false);
                xe5Var = xe5Var2;
                u79Var2 = u79Var;
                de8Var = de8Var4;
            } else {
                k93Var.m6065c0(-302069574);
                xe5Var2.m12110a();
                int size = de8Var4.size();
                int i9 = 0;
                while (i9 < size) {
                    int i10 = size;
                    Object obj3 = de8Var4.get(i9);
                    xe5 xe5Var3 = xe5Var2;
                    xe5Var3.m12122m(obj3, e72.m2831y(427839334, new C0956zr(obj3, b89Var, u06Var, y73Var, c0401ks, de8Var4, bh1Var2), k93Var));
                    i9++;
                    de8Var4 = de8Var4;
                    xe5Var2 = xe5Var3;
                    size = i10;
                    u79Var = u79Var;
                    bh1Var2 = bh1Var;
                }
                xe5Var = xe5Var2;
                u79Var2 = u79Var;
                de8Var = de8Var4;
                k93Var.m6090p(false);
            }
            boolean zM6070f4 = k93Var.m6070f(c0401ks) | k93Var.m6070f(b89Var.m961f()) | k93Var.m6070f(ky5Var2.getValue());
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q6 == c0769up) {
                objM6051Q6 = (vm1) y73Var.mo37c(c0401ks);
                k93Var.m6083l0(objM6051Q6);
            }
            vm1 vm1Var = (vm1) objM6051Q6;
            b89 b89Var2 = c0401ks.f18522a;
            boolean zM6070f5 = k93Var.m6070f(c0401ks);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q7 == c0769up) {
                objM6051Q7 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q7);
            }
            ef5 ef5Var = (ef5) objM6051Q7;
            ef5 ef5VarM4851u = i15.m4851u(vm1Var.f37266d, k93Var);
            if (z14.m12812k(b89Var2.f2274a.mo5295h1(), b89Var2.f2277d.getValue())) {
                ef5Var.setValue(Boolean.FALSE);
            } else if (ef5VarM4851u.getValue() != null) {
                ef5Var.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) ef5Var.getValue()).booleanValue();
            ob5 ob5VarM2815i = lb5.f19503i;
            if (zBooleanValue) {
                k93Var.m6065c0(1353077497);
                de8Var2 = de8Var;
                k93 k93Var4 = k93Var;
                u79VarM6467o = l14.m6467o(c0401ks.f18522a, kg3.f17828I, null, k93Var4, 0, 2);
                boolean zM6070f6 = k93Var4.m6070f(u79VarM6467o);
                Object objM6051Q8 = k93Var4.m6051Q();
                if (zM6070f6 || objM6051Q8 == c0769up) {
                    rb8 rb8Var = (rb8) ef5VarM4851u.getValue();
                    if (rb8Var == null || rb8Var.f30271a) {
                        ob5VarM2815i = e72.m2815i(ob5VarM2815i);
                    }
                    ob5 ob5Var2 = ob5VarM2815i;
                    k93Var4.m6083l0(ob5Var2);
                    objM6051Q8 = ob5Var2;
                }
                ob5VarM2815i = (ob5) objM6051Q8;
                k93Var4.m6090p(false);
                k93Var3 = k93Var4;
            } else {
                k93 k93Var5 = k93Var;
                de8Var2 = de8Var;
                k93Var5.m6065c0(1353343539);
                k93Var5.m6090p(false);
                u79VarM6467o = u79Var2;
                k93Var3 = k93Var5;
            }
            ob5 ob5VarMo6714D = ob5Var.mo6714D(ob5VarM2815i.mo6714D(new C0254gs(u79VarM6467o, ef5VarM4851u, c0401ks)));
            Object objM6051Q9 = k93Var3.m6051Q();
            if (objM6051Q9 == c0769up) {
                objM6051Q9 = new C0107cs(c0401ks);
                k93Var3.m6083l0(objM6051Q9);
            }
            C0107cs c0107cs = (C0107cs) objM6051Q9;
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarMo6714D);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(te4.f33812a0);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var3, c0107cs);
            tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
            tt4.m10366A(k93Var3, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var3);
            tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
            k93Var3.m6065c0(758586195);
            int size2 = de8Var2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj4 = de8Var2.get(i11);
                k93Var3.m6061a0(1420119555, y73Var2.mo37c(obj4));
                m83 m83Var = (m83) xe5Var.m12116g(obj4);
                if (m83Var == null) {
                    k93Var3.m6065c0(1074069702);
                    z = false;
                } else {
                    z = false;
                    k93Var3.m6065c0(1420120731);
                    m83Var.mo5o(k93Var3, 0);
                }
                k93Var3.m6090p(z);
                k93Var3.m6090p(z);
            }
            k93Var3.m6090p(false);
            k93Var3.m6090p(true);
            k93Var2 = k93Var3;
        } else {
            y73Var = y73Var;
            k93 k93Var6 = k93Var;
            k93Var6.m6056W();
            k93Var2 = k93Var6;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0771ur(b89Var, ob5Var, y73Var, mx0Var, y73Var2, y73Var3, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5357d(w73 w73Var, float f, cb0 cb0Var, w73 w73Var2, k93 k93Var, int i) {
        Object obj;
        cb0 cb0Var2;
        int i2;
        Object obj2;
        String strM2880a;
        String str;
        Object obj3;
        w73Var.getClass();
        k93Var.m6067d0(1936108515);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128 | (k93Var.m6074h(w73Var2) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    cb0Var2 = (cb0) x11.m11772I(fk7.m3566a(cb0.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i2 = i3 & (-897);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                cb0Var2 = cb0Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(cb0Var2.f4001e, k93Var, 0);
            ef5 ef5VarM3832u2 = fy5.m3832u(cb0Var2.f4005i, k93Var, 0);
            ef5 ef5VarM3832u3 = fy5.m3832u(cb0Var2.f4007k, k93Var, 0);
            ef5 ef5VarM4851u = i15.m4851u(w73Var2, k93Var);
            qn4 qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
            boolean zM6074h = k93Var.m6074h(qn4VarMo1185g) | k93Var.m6074h(cb0Var2) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up) {
                Object obj4 = cb0Var2;
                objM6051Q = new C0594q(qn4VarMo1185g, obj4, ef5VarM4851u, null, (byte) 12);
                obj2 = obj4;
                k93Var.m6083l0(objM6051Q);
            } else {
                obj2 = cb0Var2;
            }
            ni0.m7558l(obj2, qn4VarMo1185g, (m83) objM6051Q, k93Var);
            boolean zM6074h2 = k93Var.m6074h(obj2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new m41(obj2, (byte) 22);
                k93Var.m6083l0(objM6051Q2);
            }
            fy5.m3817f(obj2, r18, (y73) objM6051Q2, k93Var, 8);
            s90 s90Var = ((xa0) ef5VarM3832u.getValue()).f39998a;
            boolean zM6074h3 = k93Var.m6074h(obj2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q3 == c0769up) {
                C0308i8 c0308i8 = new C0308i8(2, obj2, cb0.class, "setQuality", "setQuality(Lcom/skiy/lane/data/model/AudioQualityTarget;Lcom/skiy/lane/data/model/AudioQuality;)V", 0, (byte) 9);
                k93Var.m6083l0(c0308i8);
                objM6051Q3 = c0308i8;
            }
            m83 m83Var = (m83) ((x83) objM6051Q3);
            boolean zM6074h4 = k93Var.m6074h(obj2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q4 == c0769up) {
                C0557p c0557p = new C0557p(1, obj2, cb0.class, "setMotion", "setMotion(Lcom/skiy/lane/data/model/MotionQuality;)V", 0, (byte) 13);
                k93Var.m6083l0(c0557p);
                objM6051Q4 = c0557p;
            }
            y73 y73Var = (y73) ((x83) objM6051Q4);
            boolean z = !((xa0) ef5VarM3832u.getValue()).f39999b;
            boolean z2 = ((xa0) ef5VarM3832u.getValue()).f40000c || ((Boolean) ef5VarM3832u3.getValue()).booleanValue();
            if (((uk5) ef5VarM3832u2.getValue()) != null) {
                k93Var.m6065c0(879484268);
                String strM2880a2 = ec4.m2880a((dl8) tj8.f34171y.getValue(), new Object[0], k93Var);
                k93Var.m6090p(false);
                str = strM2880a2;
            } else {
                k93Var.m6065c0(1494293722);
                u90 u90Var = ((xa0) ef5VarM3832u.getValue()).f40001d;
                int i4 = u90Var == null ? -1 : ka0.f17524a[u90Var.ordinal()];
                if (i4 == -1) {
                    k93Var.m6065c0(1494561530);
                    k93Var.m6090p(false);
                    strM2880a = null;
                } else if (i4 == 1) {
                    k93Var.m6065c0(879489125);
                    strM2880a = ec4.m2880a((dl8) oj8.f25620M0.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                } else {
                    if (i4 != 2) {
                        throw tc5.m10163f(879487016, k93Var, false);
                    }
                    k93Var.m6065c0(879492964);
                    strM2880a = ec4.m2880a((dl8) tj8.f34167w.getValue(), new Object[0], k93Var);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(false);
                str = strM2880a;
            }
            boolean zM6074h5 = k93Var.m6074h(obj2);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q5 == c0769up) {
                obj3 = obj2;
                e60 e60Var = new e60(0, obj3, cb0.class, "retry", "retry()V", 0, (byte) 1);
                k93Var.m6083l0(e60Var);
                objM6051Q5 = e60Var;
            } else {
                obj3 = obj2;
            }
            wa0.m11432a(s90Var, m83Var, y73Var, w73Var, f, null, z, z2, str, (w73) ((x83) objM6051Q5), null, k93Var, (i2 << 9) & 64512);
            obj = obj3;
        } else {
            k93Var.m6056W();
            obj = cb0Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ia0(w73Var, f, obj, w73Var2, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final q41 m5358e(qo1 qo1Var) {
        if (qo1Var.mo89O(ko3.f18367w) == null) {
            qo1Var = qo1Var.mo88J(new r34(null));
        }
        return new q41(qo1Var);
    }

    /* JADX INFO: renamed from: f */
    public static final void m5359f(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        k93Var.m6067d0(-160715257);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            C0255gt c0255gtM2006M = cp4.m2006M(0, k93Var, z && !f95.m3357y(k93Var));
            boolean zM6070f = k93Var.m6070f(c0255gtM2006M);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new s11(c0255gtM2006M, (byte) 24);
                k93Var.m6083l0(objM6051Q);
            }
            qz0.m9034a(ld0.m6765r(ob5Var, (y73) objM6051Q), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0504nk(ob5Var, z, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m5360g(ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(-1011437265);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35447F.getValue(), k93Var, 0), null, ob5Var, null, tm1.f34372b, 0.0f, null, k93Var, 24632 | ((i2 << 6) & 896), 104);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0175  */
    /* JADX WARN: Code duplicated, block: B:104:0x019d  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:114:0x021c  */
    /* JADX WARN: Code duplicated, block: B:117:0x022b  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107  */
    /* JADX WARN: Code duplicated, block: B:79:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x012a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0134  */
    /* JADX WARN: Code duplicated, block: B:89:0x013a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x014b  */
    /* JADX WARN: Code duplicated, block: B:99:0x016f  */
    /* JADX INFO: renamed from: h */
    public static final void m5361h(final String str, final long j, ob5 ob5Var, int i, long j2, long j3, k93 k93Var, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        long j4;
        int i7;
        int i8;
        int i9;
        boolean z;
        final ob5 ob5Var2;
        final long j5;
        final int i10;
        final long j6;
        hj7 hj7VarM6095u;
        long jM8959o;
        lb5 lb5Var;
        int i11;
        long j7;
        long jM8959o2;
        int i12;
        boolean z2;
        Object objM6051Q;
        C0769up c0769up;
        boolean z3;
        Object objM6051Q2;
        boolean z4;
        boolean z5;
        Object objM6051Q3;
        Iterator itM8190r;
        boolean z6;
        Object objM6051Q4;
        str.getClass();
        k93Var.m6067d0(2075547541);
        int i13 = (k93Var.m6070f(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i13 |= k93Var.m6068e(j) ? 32 : 16;
        }
        int i14 = i13 | 384;
        if ((i3 & 8) == 0) {
            i4 = i;
            int i15 = k93Var.m6066d(i4) ? 2048 : 1024;
            i5 = i14 | i15;
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((i2 & 24576) == 0) {
                    j4 = j2;
                    if (k93Var.m6068e(j4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i5 |= i7;
                }
                i8 = i3 & 32;
                if (i8 != 0) {
                    i5 |= 196608;
                } else if ((196608 & i2) == 0) {
                    if (k93Var.m6068e(j3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i5 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i5 & 1, z)) {
                    k93Var.m6058Y();
                    if ((i2 & 1) != 0 || k93Var.m6036B()) {
                        if ((i3 & 8) != 0) {
                            i5 &= -7169;
                            i4 = 5;
                        }
                        if (i6 != 0) {
                            jM8959o = qu4.m8959o(26);
                        } else {
                            jM8959o = j4;
                        }
                        lb5Var = lb5.f19503i;
                        if (i8 != 0) {
                            i11 = i5;
                            ob5Var2 = lb5Var;
                            j7 = jM8959o;
                            jM8959o2 = qu4.m8959o(34);
                        } else {
                            i11 = i5;
                            ob5Var2 = lb5Var;
                            j7 = jM8959o;
                            jM8959o2 = j3;
                        }
                    } else {
                        k93Var.m6056W();
                        if ((i3 & 8) != 0) {
                            i5 &= -7169;
                        }
                        j7 = j4;
                        jM8959o2 = j3;
                        i11 = i5;
                        ob5Var2 = ob5Var;
                    }
                    k93Var.m6091q();
                    i12 = i11 & 14;
                    if (i12 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objM6051Q = k93Var.m6051Q();
                    c0769up = ti1.f33974a;
                    if (z2 || objM6051Q == c0769up) {
                        objM6051Q = nl8.m7664z0(str, new char[]{'\n'});
                        k93Var.m6083l0(objM6051Q);
                    }
                    List list = (List) objM6051Q;
                    ob5 ob5VarM7962f = ob8.m7962f(ob5Var2, 1.0f);
                    if (i12 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objM6051Q2 = k93Var.m6051Q();
                    if (z3 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0712t5(str, (byte) 28);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM2743a = e38.m2743a(ob5VarM7962f, (y73) objM6051Q2);
                    if ((458752 & i11) == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | ((((i11 & 7168) ^ 3072) <= 2048 && k93Var.m6066d(i4)) || (i11 & 3072) == 2048);
                    objM6051Q3 = k93Var.m6051Q();
                    if (z5 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new st3(jM8959o2, i4);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    s15 s15Var = (s15) objM6051Q3;
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
                    ni1.f23866d.getClass();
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
                    for (itM8190r = ov6.m8190r(k93Var, ob5VarM11941P, fv7.f10073D, -225997098, list); itM8190r.hasNext(); itM8190r = itM8190r) {
                        String str2 = (String) itM8190r.next();
                        int i16 = i4;
                        lx8 lx8Var = new lx8(0L, j7, null, null, cp4.m1996C(k93Var), 0L, null, null, i16, 0, 0L, null, 16744413);
                        if ((i11 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objM6051Q4 = k93Var.m6051Q();
                        if (z6 || objM6051Q4 == c0769up) {
                            objM6051Q4 = new tt3(j);
                            k93Var.m6083l0(objM6051Q4);
                        }
                        AbstractC0021ak.m333b(str2, null, lx8Var, null, 0, false, 0, 0, (lc1) objM6051Q4, null, k93Var, 0, 762);
                        ob5Var2 = ob5Var2;
                        jM8959o2 = jM8959o2;
                        i11 = i11;
                        c0769up = c0769up;
                        i4 = i16;
                    }
                    int i17 = i4;
                    k93Var.m6090p(false);
                    k93Var.m6090p(true);
                    j5 = jM8959o2;
                    j6 = j7;
                    i10 = i17;
                } else {
                    k93Var.m6056W();
                    ob5Var2 = ob5Var;
                    j5 = j3;
                    i10 = i4;
                    j6 = j4;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: qt3
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            iz1.m5361h(str, j, ob5Var2, i10, j6, j5, (k93) obj, i15.m4828F(i2 | 1), i3);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i5 |= 24576;
            j4 = j2;
            i8 = i3 & 32;
            if (i8 != 0) {
                i5 |= 196608;
            } else if ((196608 & i2) == 0) {
                if (k93Var.m6068e(j3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i5 & 1, z)) {
                k93Var.m6058Y();
                if ((i2 & 1) != 0) {
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                        i4 = 5;
                    }
                    if (i6 != 0) {
                        jM8959o = qu4.m8959o(26);
                    } else {
                        jM8959o = j4;
                    }
                    lb5Var = lb5.f19503i;
                    if (i8 != 0) {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = qu4.m8959o(34);
                    } else {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = j3;
                    }
                } else {
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                        i4 = 5;
                    }
                    if (i6 != 0) {
                        jM8959o = qu4.m8959o(26);
                    } else {
                        jM8959o = j4;
                    }
                    lb5Var = lb5.f19503i;
                    if (i8 != 0) {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = qu4.m8959o(34);
                    } else {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = j3;
                    }
                }
                k93Var.m6091q();
                i12 = i11 & 14;
                if (i12 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objM6051Q = k93Var.m6051Q();
                c0769up = ti1.f33974a;
                if (z2) {
                    objM6051Q = nl8.m7664z0(str, new char[]{'\n'});
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = nl8.m7664z0(str, new char[]{'\n'});
                    k93Var.m6083l0(objM6051Q);
                }
                List list2 = (List) objM6051Q;
                ob5 ob5VarM7962f2 = ob8.m7962f(ob5Var2, 1.0f);
                if (i12 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objM6051Q2 = k93Var.m6051Q();
                if (z3) {
                    objM6051Q2 = new C0712t5(str, (byte) 28);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new C0712t5(str, (byte) 28);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM2743a2 = e38.m2743a(ob5VarM7962f2, (y73) objM6051Q2);
                if ((458752 & i11) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | ((((i11 & 7168) ^ 3072) <= 2048 && k93Var.m6066d(i4)) || (i11 & 3072) == 2048);
                objM6051Q3 = k93Var.m6051Q();
                if (z5) {
                    objM6051Q3 = new st3(jM8959o2, i4);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new st3(jM8959o2, i4);
                    k93Var.m6083l0(objM6051Q3);
                }
                s15 s15Var2 = (s15) objM6051Q3;
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM2743a2);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15Var2);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
                tt4.m10369D(k93Var);
                while (itM8190r.hasNext()) {
                    String str3 = (String) itM8190r.next();
                    int i18 = i4;
                    lx8 lx8Var2 = new lx8(0L, j7, null, null, cp4.m1996C(k93Var), 0L, null, null, i18, 0, 0L, null, 16744413);
                    if ((i11 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objM6051Q4 = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q4 = new tt3(j);
                        k93Var.m6083l0(objM6051Q4);
                    } else {
                        objM6051Q4 = new tt3(j);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    AbstractC0021ak.m333b(str3, null, lx8Var2, null, 0, false, 0, 0, (lc1) objM6051Q4, null, k93Var, 0, 762);
                    ob5Var2 = ob5Var2;
                    jM8959o2 = jM8959o2;
                    i11 = i11;
                    c0769up = c0769up;
                    i4 = i18;
                }
                int i19 = i4;
                k93Var.m6090p(false);
                k93Var.m6090p(true);
                j5 = jM8959o2;
                j6 = j7;
                i10 = i19;
            } else {
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                j5 = j3;
                i10 = i4;
                j6 = j4;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: qt3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        iz1.m5361h(str, j, ob5Var2, i10, j6, j5, (k93) obj, i15.m4828F(i2 | 1), i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i4 = i;
        i5 = i14 | i15;
        i6 = i3 & 16;
        if (i6 != 0) {
            if ((i2 & 24576) == 0) {
                j4 = j2;
                if (k93Var.m6068e(j4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i5 |= i7;
            }
            i8 = i3 & 32;
            if (i8 != 0) {
                i5 |= 196608;
            } else if ((196608 & i2) == 0) {
                if (k93Var.m6068e(j3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i5 & 1, z)) {
                k93Var.m6058Y();
                if ((i2 & 1) != 0) {
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                        i4 = 5;
                    }
                    if (i6 != 0) {
                        jM8959o = qu4.m8959o(26);
                    } else {
                        jM8959o = j4;
                    }
                    lb5Var = lb5.f19503i;
                    if (i8 != 0) {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = qu4.m8959o(34);
                    } else {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = j3;
                    }
                } else {
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                        i4 = 5;
                    }
                    if (i6 != 0) {
                        jM8959o = qu4.m8959o(26);
                    } else {
                        jM8959o = j4;
                    }
                    lb5Var = lb5.f19503i;
                    if (i8 != 0) {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = qu4.m8959o(34);
                    } else {
                        i11 = i5;
                        ob5Var2 = lb5Var;
                        j7 = jM8959o;
                        jM8959o2 = j3;
                    }
                }
                k93Var.m6091q();
                i12 = i11 & 14;
                if (i12 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objM6051Q = k93Var.m6051Q();
                c0769up = ti1.f33974a;
                if (z2) {
                    objM6051Q = nl8.m7664z0(str, new char[]{'\n'});
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = nl8.m7664z0(str, new char[]{'\n'});
                    k93Var.m6083l0(objM6051Q);
                }
                List list3 = (List) objM6051Q;
                ob5 ob5VarM7962f3 = ob8.m7962f(ob5Var2, 1.0f);
                if (i12 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objM6051Q2 = k93Var.m6051Q();
                if (z3) {
                    objM6051Q2 = new C0712t5(str, (byte) 28);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new C0712t5(str, (byte) 28);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM2743a3 = e38.m2743a(ob5VarM7962f3, (y73) objM6051Q2);
                if ((458752 & i11) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | ((((i11 & 7168) ^ 3072) <= 2048 && k93Var.m6066d(i4)) || (i11 & 3072) == 2048);
                objM6051Q3 = k93Var.m6051Q();
                if (z5) {
                    objM6051Q3 = new st3(jM8959o2, i4);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new st3(jM8959o2, i4);
                    k93Var.m6083l0(objM6051Q3);
                }
                s15 s15Var3 = (s15) objM6051Q3;
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM2743a3);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15Var3);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var);
                while (itM8190r.hasNext()) {
                    String str4 = (String) itM8190r.next();
                    int i110 = i4;
                    lx8 lx8Var3 = new lx8(0L, j7, null, null, cp4.m1996C(k93Var), 0L, null, null, i110, 0, 0L, null, 16744413);
                    if ((i11 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objM6051Q4 = k93Var.m6051Q();
                    if (z6) {
                        objM6051Q4 = new tt3(j);
                        k93Var.m6083l0(objM6051Q4);
                    } else {
                        objM6051Q4 = new tt3(j);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    AbstractC0021ak.m333b(str4, null, lx8Var3, null, 0, false, 0, 0, (lc1) objM6051Q4, null, k93Var, 0, 762);
                    ob5Var2 = ob5Var2;
                    jM8959o2 = jM8959o2;
                    i11 = i11;
                    c0769up = c0769up;
                    i4 = i110;
                }
                int i111 = i4;
                k93Var.m6090p(false);
                k93Var.m6090p(true);
                j5 = jM8959o2;
                j6 = j7;
                i10 = i111;
            } else {
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                j5 = j3;
                i10 = i4;
                j6 = j4;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: qt3
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        iz1.m5361h(str, j, ob5Var2, i10, j6, j5, (k93) obj, i15.m4828F(i2 | 1), i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i5 |= 24576;
        j4 = j2;
        i8 = i3 & 32;
        if (i8 != 0) {
            i5 |= 196608;
        } else if ((196608 & i2) == 0) {
            if (k93Var.m6068e(j3)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i5 |= i9;
        }
        if ((i5 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i5 & 1, z)) {
            k93Var.m6058Y();
            if ((i2 & 1) != 0) {
                if ((i3 & 8) != 0) {
                    i5 &= -7169;
                    i4 = 5;
                }
                if (i6 != 0) {
                    jM8959o = qu4.m8959o(26);
                } else {
                    jM8959o = j4;
                }
                lb5Var = lb5.f19503i;
                if (i8 != 0) {
                    i11 = i5;
                    ob5Var2 = lb5Var;
                    j7 = jM8959o;
                    jM8959o2 = qu4.m8959o(34);
                } else {
                    i11 = i5;
                    ob5Var2 = lb5Var;
                    j7 = jM8959o;
                    jM8959o2 = j3;
                }
            } else {
                if ((i3 & 8) != 0) {
                    i5 &= -7169;
                    i4 = 5;
                }
                if (i6 != 0) {
                    jM8959o = qu4.m8959o(26);
                } else {
                    jM8959o = j4;
                }
                lb5Var = lb5.f19503i;
                if (i8 != 0) {
                    i11 = i5;
                    ob5Var2 = lb5Var;
                    j7 = jM8959o;
                    jM8959o2 = qu4.m8959o(34);
                } else {
                    i11 = i5;
                    ob5Var2 = lb5Var;
                    j7 = jM8959o;
                    jM8959o2 = j3;
                }
            }
            k93Var.m6091q();
            i12 = i11 & 14;
            if (i12 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objM6051Q = k93Var.m6051Q();
            c0769up = ti1.f33974a;
            if (z2) {
                objM6051Q = nl8.m7664z0(str, new char[]{'\n'});
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = nl8.m7664z0(str, new char[]{'\n'});
                k93Var.m6083l0(objM6051Q);
            }
            List list4 = (List) objM6051Q;
            ob5 ob5VarM7962f4 = ob8.m7962f(ob5Var2, 1.0f);
            if (i12 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objM6051Q2 = k93Var.m6051Q();
            if (z3) {
                objM6051Q2 = new C0712t5(str, (byte) 28);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new C0712t5(str, (byte) 28);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2743a4 = e38.m2743a(ob5VarM7962f4, (y73) objM6051Q2);
            if ((458752 & i11) == 131072) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | ((((i11 & 7168) ^ 3072) <= 2048 && k93Var.m6066d(i4)) || (i11 & 3072) == 2048);
            objM6051Q3 = k93Var.m6051Q();
            if (z5) {
                objM6051Q3 = new st3(jM8959o2, i4);
                k93Var.m6083l0(objM6051Q3);
            } else {
                objM6051Q3 = new st3(jM8959o2, i4);
                k93Var.m6083l0(objM6051Q3);
            }
            s15 s15Var4 = (s15) objM6051Q3;
            int iHashCode4 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l4 = k93Var.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM2743a4);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15Var4);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var);
            while (itM8190r.hasNext()) {
                String str5 = (String) itM8190r.next();
                int i112 = i4;
                lx8 lx8Var4 = new lx8(0L, j7, null, null, cp4.m1996C(k93Var), 0L, null, null, i112, 0, 0L, null, 16744413);
                if ((i11 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objM6051Q4 = k93Var.m6051Q();
                if (z6) {
                    objM6051Q4 = new tt3(j);
                    k93Var.m6083l0(objM6051Q4);
                } else {
                    objM6051Q4 = new tt3(j);
                    k93Var.m6083l0(objM6051Q4);
                }
                AbstractC0021ak.m333b(str5, null, lx8Var4, null, 0, false, 0, 0, (lc1) objM6051Q4, null, k93Var, 0, 762);
                ob5Var2 = ob5Var2;
                jM8959o2 = jM8959o2;
                i11 = i11;
                c0769up = c0769up;
                i4 = i112;
            }
            int i113 = i4;
            k93Var.m6090p(false);
            k93Var.m6090p(true);
            j5 = jM8959o2;
            j6 = j7;
            i10 = i113;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            j5 = j3;
            i10 = i4;
            j6 = j4;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: qt3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    iz1.m5361h(str, j, ob5Var2, i10, j6, j5, (k93) obj, i15.m4828F(i2 | 1), i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0130  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x0146  */
    /* JADX WARN: Code duplicated, block: B:117:0x014c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0151  */
    /* JADX WARN: Code duplicated, block: B:120:0x0157  */
    /* JADX WARN: Code duplicated, block: B:122:0x015f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0162  */
    /* JADX WARN: Code duplicated, block: B:132:0x017c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:135:0x018b  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:167:0x0203  */
    /* JADX WARN: Code duplicated, block: B:169:0x0210  */
    /* JADX WARN: Code duplicated, block: B:170:0x0213  */
    /* JADX WARN: Code duplicated, block: B:172:0x0217  */
    /* JADX WARN: Code duplicated, block: B:174:0x021d  */
    /* JADX WARN: Code duplicated, block: B:178:0x022e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0233  */
    /* JADX WARN: Code duplicated, block: B:181:0x0236  */
    /* JADX WARN: Code duplicated, block: B:184:0x023c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0243  */
    /* JADX WARN: Code duplicated, block: B:188:0x0249  */
    /* JADX WARN: Code duplicated, block: B:191:0x025e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0261  */
    /* JADX WARN: Code duplicated, block: B:195:0x0269  */
    /* JADX WARN: Code duplicated, block: B:196:0x0273  */
    /* JADX WARN: Code duplicated, block: B:198:0x0277  */
    /* JADX WARN: Code duplicated, block: B:200:0x0291  */
    /* JADX WARN: Code duplicated, block: B:203:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:213:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:224:0x0312  */
    /* JADX WARN: Code duplicated, block: B:225:0x0315  */
    /* JADX WARN: Code duplicated, block: B:228:0x0320  */
    /* JADX WARN: Code duplicated, block: B:229:0x0323  */
    /* JADX WARN: Code duplicated, block: B:232:0x032d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0330  */
    /* JADX WARN: Code duplicated, block: B:237:0x033b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0347  */
    /* JADX WARN: Code duplicated, block: B:242:0x0353  */
    /* JADX WARN: Code duplicated, block: B:244:0x0363  */
    /* JADX WARN: Code duplicated, block: B:247:0x0372  */
    /* JADX WARN: Code duplicated, block: B:249:0x0376  */
    /* JADX WARN: Code duplicated, block: B:250:0x037e  */
    /* JADX WARN: Code duplicated, block: B:252:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:255:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:256:0x0416 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:257:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0110  */
    /* JADX WARN: Code duplicated, block: B:96:0x0115  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    /* JADX WARN: Code duplicated, block: B:99:0x011c  */
    /* JADX INFO: renamed from: i */
    public static final void m5362i(final w73 w73Var, final c98 c98Var, bz0 bz0Var, ob5 ob5Var, w73 w73Var2, float f, boolean z, final k78 k78Var, final long j, long j2, long j3, bh1 bh1Var, m83 m83Var, gb5 gb5Var, final bh1 bh1Var2, k93 k93Var, final int i, final int i2, final int i3) {
        int i4;
        bz0 bz0Var2;
        w73 w73Var3;
        float f2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        long jM1005c;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        final ob5 ob5Var2;
        final bh1 bh1Var3;
        final m83 m83Var2;
        final gb5 gb5Var2;
        final bz0 bz0Var3;
        final w73 w73Var4;
        final long j4;
        final float f3;
        final boolean z4;
        final long j5;
        hj7 hj7VarM6095u;
        m83 m83Var3;
        hj7 hj7Var;
        int i16;
        C0769up c0769up;
        ob5 ob5Var3;
        float f4;
        long jM8380a;
        int i17;
        bh1 bh1Var4;
        m83 m84Var;
        final gb5 gb5Var3;
        final w73 w73Var5;
        int i18;
        final bh1 bh1Var5;
        final m83 m83Var4;
        int i19;
        final ob5 ob5Var4;
        final float f5;
        final boolean z5;
        final long j6;
        Object objM6051Q;
        w73 w73Var6;
        bz0 bz0Var4;
        gb5 gb5Var4;
        boolean zM1382b;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objM6051Q2;
        boolean z11;
        ob5 ob5VarM1243a;
        gb5 gb5Var5;
        Object objM6051Q3;
        hj7 hj7VarM6095u2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        w73Var.getClass();
        c98Var.getClass();
        k93Var.m6067d0(429128383);
        if ((i & 6) == 0) {
            i4 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= k93Var.m6070f(c98Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0) {
                bz0Var2 = bz0Var;
                int i25 = k93Var.m6070f(bz0Var2) ? 256 : 128;
                i4 |= i25;
            } else {
                bz0Var2 = bz0Var;
            }
            i4 |= i25;
        } else {
            bz0Var2 = bz0Var;
        }
        int i26 = i3 & 8;
        int i27 = 1024;
        if (i26 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= k93Var.m6070f(ob5Var) ? 2048 : 1024;
        }
        int i28 = i3 & 16;
        if (i28 == 0) {
            if ((i & 24576) == 0) {
                w73Var3 = w73Var2;
                i4 |= k93Var.m6074h(w73Var3) ? 16384 : 8192;
            }
            if ((i & 196608) == 0) {
                f2 = f;
                if ((i3 & 32) == 0 || !k93Var.m6064c(f2)) {
                    i24 = 65536;
                } else {
                    i24 = 131072;
                }
                i4 |= i24;
            } else {
                f2 = f;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                i4 |= 1572864;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 1572864) == 0) {
                    if (k93Var.m6072g(z2)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
            }
            if ((i & 12582912) == 0) {
                if (k93Var.m6070f(k78Var)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i4 |= i23;
            }
            if ((i & 100663296) == 0) {
                if (k93Var.m6068e(j)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i4 |= i22;
            }
            if ((i & 805306368) == 0) {
                if ((i3 & 512) == 0) {
                    i21 = i4;
                    int i29 = k93Var.m6068e(j2) ? 536870912 : 268435456;
                    i7 = i21 | i29;
                } else {
                    i21 = i4;
                }
                i7 = i21 | i29;
            } else {
                i7 = i4;
            }
            if ((i3 & 1024) != 0) {
                i8 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (k93Var.m6064c(0.0f)) {
                    i9 = 4;
                } else {
                    i9 = 2;
                }
                i8 = i2 | i9;
            } else {
                i8 = i2;
            }
            if ((i2 & 48) == 0) {
                int i30 = i8;
                jM1005c = j3;
                if ((i3 & 2048) == 0 || !k93Var.m6068e(jM1005c)) {
                    i20 = 16;
                } else {
                    i20 = 32;
                }
                i8 = i30 | i20;
            } else {
                jM1005c = j3;
            }
            i10 = i3 & 4096;
            if (i10 != 0) {
                i11 = i8 | 384;
            } else {
                i11 = i8;
                if ((i2 & 384) == 0) {
                    if (k93Var.m6074h(bh1Var)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i11 |= i12;
                }
            }
            if ((i3 & 8192) == 0 && k93Var.m6074h(m83Var)) {
                i27 = 2048;
            }
            i13 = i11 | i27;
            i14 = i3 & 16384;
            if (i14 != 0) {
                i15 = i13 | 24576;
            } else {
                i15 = i13 | (k93Var.m6070f(gb5Var) ? 16384 : 8192);
            }
            if ((i7 & 306783379) == 306783378 || (i15 & 74899) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i7 & 1, z3)) {
                k93Var.m6058Y();
                i16 = i & 1;
                c0769up = ti1.f33974a;
                if (i16 != 0 || k93Var.m6036B()) {
                    if ((i3 & 4) != 0) {
                        bz0 bz0VarM5341K = m5341K(c98Var, k93Var, (i7 >> 3) & 14);
                        i7 &= -897;
                        bz0Var2 = bz0VarM5341K;
                    }
                    if (i26 != 0) {
                        ob5Var3 = lb5.f19503i;
                    } else {
                        ob5Var3 = ob5Var;
                    }
                    if (i28 != 0) {
                        objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == c0769up) {
                            objM6051Q = new u42((byte) 10);
                            k93Var.m6083l0(objM6051Q);
                        }
                        w73Var3 = (w73) objM6051Q;
                    }
                    if ((i3 & 32) != 0) {
                        f4 = zy0.f44073b;
                        i7 &= -458753;
                    } else {
                        f4 = f2;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 512) != 0) {
                        jM8380a = pc1.m8380a(j, k93Var);
                        i7 &= -1879048193;
                    } else {
                        jM8380a = j2;
                    }
                    if ((i3 & 2048) != 0) {
                        zy0 zy0Var = zy0.f44072a;
                        jM1005c = bc1.m1005c(0.32f, pc1.m8382c(AbstractC0021ak.f915D, k93Var));
                        i15 &= -113;
                    }
                    i17 = i15;
                    if (i10 != 0) {
                        bh1Var4 = e65.f7199l;
                    } else {
                        bh1Var4 = bh1Var;
                    }
                    ob5 ob5Var5 = ob5Var3;
                    if ((i3 & 8192) != 0) {
                        m84Var = new m84((byte) 20);
                        i17 &= -7169;
                    } else {
                        m84Var = m83Var;
                    }
                    if (i14 != 0) {
                        gb5Var3 = new gb5();
                    } else {
                        gb5Var3 = gb5Var;
                    }
                    w73Var5 = w73Var3;
                    i18 = i7;
                    bh1Var5 = bh1Var4;
                    m83Var4 = m84Var;
                    i19 = i17;
                    float f6 = f4;
                    ob5Var4 = ob5Var5;
                    long j7 = jM1005c;
                    f5 = f6;
                    z5 = z2;
                    j6 = j7;
                } else {
                    k93Var.m6056W();
                    if ((i3 & 4) != 0) {
                        i7 &= -897;
                    }
                    if ((i3 & 32) != 0) {
                        i7 &= -458753;
                    }
                    if ((i3 & 512) != 0) {
                        i7 &= -1879048193;
                    }
                    if ((i3 & 2048) != 0) {
                        i15 &= -113;
                    }
                    i19 = i15;
                    if ((i3 & 8192) != 0) {
                        i19 &= -7169;
                    }
                    ob5Var4 = ob5Var;
                    jM8380a = j2;
                    m83Var4 = m83Var;
                    gb5Var3 = gb5Var;
                    w73Var5 = w73Var3;
                    i18 = i7;
                    bh1Var5 = bh1Var;
                    long j8 = jM1005c;
                    f5 = f2;
                    z5 = z2;
                    j6 = j8;
                }
                k93Var.m6091q();
                if (((Boolean) bz0Var2.f3459b.getValue()).booleanValue()) {
                    w73Var6 = w73Var5;
                    float f7 = f5;
                    boolean z12 = z5;
                    bz0Var4 = bz0Var2;
                    gb5Var4 = gb5Var3;
                    long j9 = jM8380a;
                    zM1382b = bz0Var4.m1382b();
                    if (zM1382b && ((Boolean) w73Var6.mo240b()).booleanValue()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int i31 = i19;
                    boolean z13 = (((i18 & 896) ^ 384) <= 256 && k93Var.m6070f(bz0Var4)) || (i18 & 384) == 256;
                    if ((57344 & i18) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z14 = z13 | z7;
                    if ((i18 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z15 = z14 | z8;
                    if ((i18 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z15 | z9;
                    objM6051Q2 = k93Var.m6051Q();
                    if (z10 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new oc4(bz0Var4, w73Var6, c98Var, w73Var);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    w73 w73Var7 = (w73) objM6051Q2;
                    if (zM1382b) {
                        k93Var.m6065c0(-1952643998);
                        objM6051Q3 = k93Var.m6051Q();
                        if (objM6051Q3 == c0769up) {
                            objM6051Q3 = vs1.f37506f;
                            k93Var.m6083l0(objM6051Q3);
                        }
                        ob5VarM1243a = bp8.m1243a(ob5Var4, bz0Var4, (PointerInputEventHandler) objM6051Q3);
                        z11 = false;
                        k93Var.m6090p(false);
                    } else {
                        z11 = false;
                        k93Var.m6065c0(75567975);
                        k93Var.m6090p(false);
                        ob5VarM1243a = ob5Var4;
                    }
                    boolean z16 = (z12 || !z6) ? z11 : true;
                    if (z6) {
                        gb5Var5 = gb5Var4;
                    } else {
                        gb5Var5 = new gb5(z11, z11);
                    }
                    int i32 = (i18 << 3) & 896;
                    int i33 = i18 >> 6;
                    int i34 = i32 | (i33 & 7168) | (458752 & i33) | (3670016 & i33) | (i33 & 29360128);
                    int i35 = i31 << 24;
                    bh1 bh1Var6 = bh1Var5;
                    m83 m83Var5 = m83Var4;
                    long j10 = j6;
                    gp4.m4232a(w73Var7, ob5VarM1243a, c98Var, f7, z16, k78Var, j, j9, j10, bh1Var6, m83Var5, gb5Var5, bh1Var2, k93Var, i34 | (234881024 & i35) | (i35 & 1879048192), (i31 >> 6) & 7294);
                    bh1Var3 = bh1Var6;
                    m83Var2 = m83Var5;
                    j5 = j10;
                    j4 = j9;
                    f3 = f7;
                    gb5Var2 = gb5Var4;
                    z4 = z12;
                    bz0Var3 = bz0Var4;
                    w73Var4 = w73Var6;
                    ob5Var2 = ob5Var4;
                } else {
                    hj7VarM6095u2 = k93Var.m6095u();
                    if (hj7VarM6095u2 != null) {
                        return;
                    }
                    final byte b = 0;
                    final bz0 bz0Var5 = bz0Var2;
                    final long j11 = jM8380a;
                    m83Var3 = new m83() { // from class: nc4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b2 = b;
                            dc9 dc9Var = dc9.f5870a;
                            int i36 = i2;
                            int i37 = i;
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iM4828F = i15.m4828F(i37 | 1);
                                    int iM4828F2 = i15.m4828F(i36);
                                    iz1.m5362i(w73Var, c98Var, bz0Var5, ob5Var4, w73Var5, f5, z5, k78Var, j, j11, j6, bh1Var5, m83Var4, gb5Var3, bh1Var2, (k93) obj, iM4828F, iM4828F2, i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iM4828F3 = i15.m4828F(i37 | 1);
                                    int iM4828F4 = i15.m4828F(i36);
                                    iz1.m5362i(w73Var, c98Var, bz0Var5, ob5Var4, w73Var5, f5, z5, k78Var, j, j11, j6, bh1Var5, m83Var4, gb5Var3, bh1Var2, (k93) obj, iM4828F3, iM4828F4, i3);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    hj7Var = hj7VarM6095u2;
                }
                hj7Var.f12920d = m83Var3;
            }
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            bh1Var3 = bh1Var;
            m83Var2 = m83Var;
            gb5Var2 = gb5Var;
            bz0Var3 = bz0Var2;
            w73Var4 = w73Var3;
            j4 = j2;
            long j12 = jM1005c;
            f3 = f2;
            z4 = z2;
            j5 = j12;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                final byte b2 = 1;
                m83Var3 = new m83() { // from class: nc4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b3 = b2;
                        dc9 dc9Var = dc9.f5870a;
                        int i36 = i2;
                        int i37 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(i37 | 1);
                                int iM4828F2 = i15.m4828F(i36);
                                iz1.m5362i(w73Var, c98Var, bz0Var3, ob5Var2, w73Var4, f3, z4, k78Var, j, j4, j5, bh1Var3, m83Var2, gb5Var2, bh1Var2, (k93) obj, iM4828F, iM4828F2, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iM4828F3 = i15.m4828F(i37 | 1);
                                int iM4828F4 = i15.m4828F(i36);
                                iz1.m5362i(w73Var, c98Var, bz0Var3, ob5Var2, w73Var4, f3, z4, k78Var, j, j4, j5, bh1Var3, m83Var2, gb5Var2, bh1Var2, (k93) obj, iM4828F3, iM4828F4, i3);
                                break;
                        }
                        return dc9Var;
                    }
                };
                hj7Var = hj7VarM6095u;
                hj7Var.f12920d = m83Var3;
            }
        }
        i4 |= 24576;
        w73Var3 = w73Var2;
        if ((i & 196608) == 0) {
            f2 = f;
            if ((i3 & 32) == 0) {
                i24 = 65536;
            } else {
                i24 = 65536;
            }
            i4 |= i24;
        } else {
            f2 = f;
        }
        i5 = i3 & 64;
        if (i5 != 0) {
            i4 |= 1572864;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 1572864) == 0) {
                if (k93Var.m6072g(z2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
        }
        if ((i & 12582912) == 0) {
            if (k93Var.m6070f(k78Var)) {
                i23 = 8388608;
            } else {
                i23 = 4194304;
            }
            i4 |= i23;
        }
        if ((i & 100663296) == 0) {
            if (k93Var.m6068e(j)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i4 |= i22;
        }
        if ((i & 805306368) == 0) {
            if ((i3 & 512) == 0) {
                i21 = i4;
                if (k93Var.m6068e(j2)) {
                }
                i7 = i21 | i29;
            } else {
                i21 = i4;
            }
            i7 = i21 | i29;
        } else {
            i7 = i4;
        }
        if ((i3 & 1024) != 0) {
            i8 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (k93Var.m6064c(0.0f)) {
                i9 = 4;
            } else {
                i9 = 2;
            }
            i8 = i2 | i9;
        } else {
            i8 = i2;
        }
        if ((i2 & 48) == 0) {
            int i36 = i8;
            jM1005c = j3;
            if ((i3 & 2048) == 0) {
                i20 = 16;
            } else {
                i20 = 16;
            }
            i8 = i36 | i20;
        } else {
            jM1005c = j3;
        }
        i10 = i3 & 4096;
        if (i10 != 0) {
            i11 = i8 | 384;
        } else {
            i11 = i8;
            if ((i2 & 384) == 0) {
                if (k93Var.m6074h(bh1Var)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i11 |= i12;
            }
        }
        if ((i3 & 8192) == 0) {
            i27 = 2048;
        }
        i13 = i11 | i27;
        i14 = i3 & 16384;
        if (i14 != 0) {
            i15 = i13 | 24576;
        } else {
            i15 = i13 | (k93Var.m6070f(gb5Var) ? 16384 : 8192);
        }
        if ((i7 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (k93Var.m6053T(i7 & 1, z3)) {
            k93Var.m6058Y();
            i16 = i & 1;
            c0769up = ti1.f33974a;
            if (i16 != 0) {
                if ((i3 & 4) != 0) {
                    bz0 bz0VarM5341K2 = m5341K(c98Var, k93Var, (i7 >> 3) & 14);
                    i7 &= -897;
                    bz0Var2 = bz0VarM5341K2;
                }
                if (i26 != 0) {
                    ob5Var3 = lb5.f19503i;
                } else {
                    ob5Var3 = ob5Var;
                }
                if (i28 != 0) {
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new u42((byte) 10);
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73Var3 = (w73) objM6051Q;
                }
                if ((i3 & 32) != 0) {
                    f4 = zy0.f44073b;
                    i7 &= -458753;
                } else {
                    f4 = f2;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                if ((i3 & 512) != 0) {
                    jM8380a = pc1.m8380a(j, k93Var);
                    i7 &= -1879048193;
                } else {
                    jM8380a = j2;
                }
                if ((i3 & 2048) != 0) {
                    zy0 zy0Var2 = zy0.f44072a;
                    jM1005c = bc1.m1005c(0.32f, pc1.m8382c(AbstractC0021ak.f915D, k93Var));
                    i15 &= -113;
                }
                i17 = i15;
                if (i10 != 0) {
                    bh1Var4 = e65.f7199l;
                } else {
                    bh1Var4 = bh1Var;
                }
                ob5 ob5Var6 = ob5Var3;
                if ((i3 & 8192) != 0) {
                    m84Var = new m84((byte) 20);
                    i17 &= -7169;
                } else {
                    m84Var = m83Var;
                }
                if (i14 != 0) {
                    gb5Var3 = new gb5();
                } else {
                    gb5Var3 = gb5Var;
                }
                w73Var5 = w73Var3;
                i18 = i7;
                bh1Var5 = bh1Var4;
                m83Var4 = m84Var;
                i19 = i17;
                float f8 = f4;
                ob5Var4 = ob5Var6;
                long j13 = jM1005c;
                f5 = f8;
                z5 = z2;
                j6 = j13;
            } else {
                if ((i3 & 4) != 0) {
                    bz0 bz0VarM5341K3 = m5341K(c98Var, k93Var, (i7 >> 3) & 14);
                    i7 &= -897;
                    bz0Var2 = bz0VarM5341K3;
                }
                if (i26 != 0) {
                    ob5Var3 = lb5.f19503i;
                } else {
                    ob5Var3 = ob5Var;
                }
                if (i28 != 0) {
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new u42((byte) 10);
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73Var3 = (w73) objM6051Q;
                }
                if ((i3 & 32) != 0) {
                    f4 = zy0.f44073b;
                    i7 &= -458753;
                } else {
                    f4 = f2;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                if ((i3 & 512) != 0) {
                    jM8380a = pc1.m8380a(j, k93Var);
                    i7 &= -1879048193;
                } else {
                    jM8380a = j2;
                }
                if ((i3 & 2048) != 0) {
                    zy0 zy0Var3 = zy0.f44072a;
                    jM1005c = bc1.m1005c(0.32f, pc1.m8382c(AbstractC0021ak.f915D, k93Var));
                    i15 &= -113;
                }
                i17 = i15;
                if (i10 != 0) {
                    bh1Var4 = e65.f7199l;
                } else {
                    bh1Var4 = bh1Var;
                }
                ob5 ob5Var7 = ob5Var3;
                if ((i3 & 8192) != 0) {
                    m84Var = new m84((byte) 20);
                    i17 &= -7169;
                } else {
                    m84Var = m83Var;
                }
                if (i14 != 0) {
                    gb5Var3 = new gb5();
                } else {
                    gb5Var3 = gb5Var;
                }
                w73Var5 = w73Var3;
                i18 = i7;
                bh1Var5 = bh1Var4;
                m83Var4 = m84Var;
                i19 = i17;
                float f9 = f4;
                ob5Var4 = ob5Var7;
                long j14 = jM1005c;
                f5 = f9;
                z5 = z2;
                j6 = j14;
            }
            k93Var.m6091q();
            if (((Boolean) bz0Var2.f3459b.getValue()).booleanValue()) {
                hj7VarM6095u2 = k93Var.m6095u();
                if (hj7VarM6095u2 != null) {
                    return;
                }
                final byte b3 = 0;
                final bz0 bz0Var6 = bz0Var2;
                final long j15 = jM8380a;
                m83Var3 = new m83() { // from class: nc4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b4 = b3;
                        dc9 dc9Var = dc9.f5870a;
                        int i37 = i2;
                        int i38 = i;
                        switch (b4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(i38 | 1);
                                int iM4828F2 = i15.m4828F(i37);
                                iz1.m5362i(w73Var, c98Var, bz0Var6, ob5Var4, w73Var5, f5, z5, k78Var, j, j15, j6, bh1Var5, m83Var4, gb5Var3, bh1Var2, (k93) obj, iM4828F, iM4828F2, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iM4828F3 = i15.m4828F(i38 | 1);
                                int iM4828F4 = i15.m4828F(i37);
                                iz1.m5362i(w73Var, c98Var, bz0Var6, ob5Var4, w73Var5, f5, z5, k78Var, j, j15, j6, bh1Var5, m83Var4, gb5Var3, bh1Var2, (k93) obj, iM4828F3, iM4828F4, i3);
                                break;
                        }
                        return dc9Var;
                    }
                };
                hj7Var = hj7VarM6095u2;
            } else {
                w73Var6 = w73Var5;
                float f10 = f5;
                boolean z17 = z5;
                bz0Var4 = bz0Var2;
                gb5Var4 = gb5Var3;
                long j16 = jM8380a;
                zM1382b = bz0Var4.m1382b();
                if (zM1382b) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                int i37 = i19;
                boolean z18 = (((i18 & 896) ^ 384) <= 256 && k93Var.m6070f(bz0Var4)) || (i18 & 384) == 256;
                if ((57344 & i18) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z19 = z18 | z7;
                if ((i18 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z110 = z19 | z8;
                if ((i18 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z110 | z9;
                objM6051Q2 = k93Var.m6051Q();
                if (z10) {
                    objM6051Q2 = new oc4(bz0Var4, w73Var6, c98Var, w73Var);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new oc4(bz0Var4, w73Var6, c98Var, w73Var);
                    k93Var.m6083l0(objM6051Q2);
                }
                w73 w73Var8 = (w73) objM6051Q2;
                if (zM1382b) {
                    k93Var.m6065c0(-1952643998);
                    objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = vs1.f37506f;
                        k93Var.m6083l0(objM6051Q3);
                    }
                    ob5VarM1243a = bp8.m1243a(ob5Var4, bz0Var4, (PointerInputEventHandler) objM6051Q3);
                    z11 = false;
                    k93Var.m6090p(false);
                } else {
                    z11 = false;
                    k93Var.m6065c0(75567975);
                    k93Var.m6090p(false);
                    ob5VarM1243a = ob5Var4;
                }
                if (z17) {
                }
                if (z6) {
                    gb5Var5 = new gb5(z11, z11);
                } else {
                    gb5Var5 = gb5Var4;
                }
                int i38 = (i18 << 3) & 896;
                int i39 = i18 >> 6;
                int i310 = i38 | (i39 & 7168) | (458752 & i39) | (3670016 & i39) | (i39 & 29360128);
                int i311 = i37 << 24;
                bh1 bh1Var7 = bh1Var5;
                m83 m83Var6 = m83Var4;
                long j17 = j6;
                gp4.m4232a(w73Var8, ob5VarM1243a, c98Var, f10, z16, k78Var, j, j16, j17, bh1Var7, m83Var6, gb5Var5, bh1Var2, k93Var, i310 | (234881024 & i311) | (i311 & 1879048192), (i37 >> 6) & 7294);
                bh1Var3 = bh1Var7;
                m83Var2 = m83Var6;
                j5 = j17;
                j4 = j16;
                f3 = f10;
                gb5Var2 = gb5Var4;
                z4 = z17;
                bz0Var3 = bz0Var4;
                w73Var4 = w73Var6;
                ob5Var2 = ob5Var4;
            }
            hj7Var.f12920d = m83Var3;
        }
        k93Var.m6056W();
        ob5Var2 = ob5Var;
        bh1Var3 = bh1Var;
        m83Var2 = m83Var;
        gb5Var2 = gb5Var;
        bz0Var3 = bz0Var2;
        w73Var4 = w73Var3;
        j4 = j2;
        long j18 = jM1005c;
        f3 = f2;
        z4 = z2;
        j5 = j18;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final byte b4 = 1;
            m83Var3 = new m83() { // from class: nc4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    byte b5 = b4;
                    dc9 dc9Var = dc9.f5870a;
                    int i312 = i2;
                    int i313 = i;
                    switch (b5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i313 | 1);
                            int iM4828F2 = i15.m4828F(i312);
                            iz1.m5362i(w73Var, c98Var, bz0Var3, ob5Var2, w73Var4, f3, z4, k78Var, j, j4, j5, bh1Var3, m83Var2, gb5Var2, bh1Var2, (k93) obj, iM4828F, iM4828F2, i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iM4828F3 = i15.m4828F(i313 | 1);
                            int iM4828F4 = i15.m4828F(i312);
                            iz1.m5362i(w73Var, c98Var, bz0Var3, ob5Var2, w73Var4, f3, z4, k78Var, j, j4, j5, bh1Var3, m83Var2, gb5Var2, bh1Var2, (k93) obj, iM4828F3, iM4828F4, i3);
                            break;
                    }
                    return dc9Var;
                }
            };
            hj7Var = hj7VarM6095u;
            hj7Var.f12920d = m83Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x0131  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:116:0x014f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0158  */
    /* JADX WARN: Code duplicated, block: B:125:0x0177  */
    /* JADX WARN: Code duplicated, block: B:127:0x017b  */
    /* JADX WARN: Code duplicated, block: B:129:0x017f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0183  */
    /* JADX WARN: Code duplicated, block: B:132:0x0186  */
    /* JADX WARN: Code duplicated, block: B:134:0x018a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0191  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x0223  */
    /* JADX WARN: Code duplicated, block: B:153:0x0229  */
    /* JADX WARN: Code duplicated, block: B:159:0x023a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0240  */
    /* JADX WARN: Code duplicated, block: B:167:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x0250  */
    /* JADX WARN: Code duplicated, block: B:171:0x0260  */
    /* JADX WARN: Code duplicated, block: B:174:0x0280  */
    /* JADX WARN: Code duplicated, block: B:177:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:179:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:187:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:209:0x0315  */
    /* JADX WARN: Code duplicated, block: B:211:0x031b  */
    /* JADX WARN: Code duplicated, block: B:217:0x032b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0331  */
    /* JADX WARN: Code duplicated, block: B:225:0x0341  */
    /* JADX WARN: Code duplicated, block: B:227:0x0347  */
    /* JADX WARN: Code duplicated, block: B:233:0x0357  */
    /* JADX WARN: Code duplicated, block: B:235:0x035d  */
    /* JADX WARN: Code duplicated, block: B:241:0x0375 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:243:0x0383  */
    /* JADX WARN: Code duplicated, block: B:246:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:247:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:249:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:251:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:260:0x03d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:261:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:264:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:266:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:267:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:270:0x0403 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0405  */
    /* JADX WARN: Code duplicated, block: B:273:0x0453  */
    /* JADX WARN: Code duplicated, block: B:276:0x0461  */
    /* JADX WARN: Code duplicated, block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0117  */
    /* JADX WARN: Code duplicated, block: B:98:0x011a  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x0158, please report this as an issue */
    /* JADX INFO: renamed from: j */
    public static final void m5363j(final ob5 ob5Var, yi4 yi4Var, final iw5 iw5Var, final boolean z, final n02 n02Var, final boolean z2, final C0098cl c0098cl, kx0 kx0Var, b00 b00Var, lx0 lx0Var, InterfaceC0927yz interfaceC0927yz, final y73 y73Var, k93 k93Var, final int i, final int i2, final int i3) {
        int i4;
        kx0 kx0Var2;
        final b00 b00Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        yi4 yi4Var2;
        final lx0 lx0Var2;
        hj7 hj7VarM6095u;
        int i9;
        lx0 lx0Var3;
        lx0 lx0Var4;
        b00 b00Var3;
        kx0 kx0Var3;
        int i10;
        ef5 ef5VarM4851u;
        boolean z4;
        Object objM6051Q;
        C0769up c0769up;
        y64 y64Var;
        boolean z5;
        Object objM6051Q2;
        Object objM6051Q3;
        zo1 zo1Var;
        ad3 ad3Var;
        de7 de7Var;
        int i11;
        boolean zM6066d;
        Object objM6051Q4;
        yi4 yi4Var3;
        int i12;
        y64 y64Var2;
        bv5 bv5Var;
        Object obj;
        boolean z6;
        ob5 ob5VarM5338F;
        boolean z7;
        Object objM6051Q5;
        boolean zM6066d2;
        Object objM6051Q6;
        k93Var.m6067d0(924924659);
        if ((i & 6) == 0) {
            i4 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= k93Var.m6070f(yi4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= k93Var.m6070f(iw5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= k93Var.m6072g(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= k93Var.m6072g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= k93Var.m6070f(n02Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= k93Var.m6072g(z2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= k93Var.m6070f(c0098cl) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= 33554432;
        }
        int i13 = i3 & 512;
        if (i13 != 0) {
            i4 |= 805306368;
            kx0Var2 = kx0Var;
        } else {
            kx0Var2 = kx0Var;
            if ((i & 805306368) == 0) {
                i4 |= k93Var.m6070f(kx0Var2) ? 536870912 : 268435456;
            }
        }
        int i14 = i3 & 1024;
        if (i14 != 0) {
            i5 = i2 | 6;
            b00Var2 = b00Var;
        } else {
            b00Var2 = b00Var;
            if ((i2 & 6) == 0) {
                i5 = i2 | (k93Var.m6070f(b00Var2) ? 4 : 2);
            } else {
                i5 = i2;
            }
        }
        int i15 = i4;
        int i16 = i3 & 2048;
        if (i16 == 0) {
            if ((i2 & 48) == 0) {
                i5 |= k93Var.m6070f(lx0Var) ? 32 : 16;
            }
            i6 = i5;
            i7 = i3 & 4096;
            if (i7 != 0) {
                i6 |= 384;
            } else if ((i2 & 384) == 0) {
                if (k93Var.m6070f(interfaceC0927yz)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            if ((i2 & 3072) == 0) {
                i6 |= k93Var.m6074h(y73Var) ? 2048 : 1024;
            }
            if ((i15 & 306783379) == 306783378 || (i6 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i15 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0 || k93Var.m6036B()) {
                    i9 = i15 & (-234881025);
                    if (i13 != 0) {
                        kx0Var2 = null;
                    }
                    if (i14 != 0) {
                        b00Var2 = null;
                    }
                    if (i16 != 0) {
                        lx0Var3 = null;
                    } else {
                        lx0Var3 = lx0Var;
                    }
                    if (i7 != 0) {
                        lx0Var4 = lx0Var3;
                        b00Var3 = b00Var2;
                        kx0Var3 = kx0Var2;
                        interfaceC0927yz = null;
                    } else {
                        lx0Var4 = lx0Var3;
                    }
                    k93Var.m6091q();
                    i10 = i9 >> 3;
                    int i17 = i10 & 14;
                    int i18 = ((i6 >> 6) & 112) | i17;
                    ef5VarM4851u = i15.m4851u(y73Var, k93Var);
                    int i19 = i9;
                    int i20 = i6;
                    z4 = (((i18 & 14) ^ 6) <= 4 && k93Var.m6070f(yi4Var)) || (i18 & 6) == 4;
                    objM6051Q = k93Var.m6051Q();
                    c0769up = ti1.f33974a;
                    if (z4 || objM6051Q == c0769up) {
                        pg4 pg4Var = new pg4();
                        pg4Var.f27248a = new hy5(Integer.MAX_VALUE);
                        pg4Var.f27249b = new hy5(Integer.MAX_VALUE);
                        fv7 fv7Var = fv7.f10092W;
                        lh4 lh4Var = new lh4(ef5VarM4851u, (byte) 1);
                        j05 j05Var = ae8.f651a;
                        objM6051Q = new uf4(new q42(new C0053bc(new q42(lh4Var, fv7Var), yi4Var, pg4Var, (byte) 26), fv7Var), jg8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2);
                        k93Var.m6083l0(objM6051Q);
                    }
                    y64Var = (y64) objM6051Q;
                    int i21 = i19 >> 9;
                    int i22 = i17 | (i21 & 112);
                    z5 = ((((i22 & 14) ^ 6) <= 4 && k93Var.m6070f(yi4Var)) || (i22 & 6) == 4) | ((((i22 & 112) ^ 48) <= 32 && k93Var.m6072g(z)) || (i22 & 48) == 32);
                    objM6051Q2 = k93Var.m6051Q();
                    if (z5 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new di4(yi4Var, z);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    bi4 bi4Var = (bi4) objM6051Q2;
                    objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = ni0.m7578z(k93Var);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    zo1Var = (zo1) objM6051Q3;
                    ad3Var = (ad3) k93Var.m6078j(oj1.f25524g);
                    de7Var = ((Boolean) k93Var.m6078j(oj1.f25541x)).booleanValue() ? null : gh8.f11124a;
                    i11 = i19 & 112;
                    int i23 = i20 << 18;
                    int i24 = (i19 & 65520) | (i21 & 3670016) | (i23 & 29360128) | (i23 & 234881024) | ((i20 << 27) & 1879048192);
                    zM6066d = ((((i24 & 112) ^ 48) <= 32 && k93Var.m6070f(yi4Var)) || (i24 & 48) == 32) | ((((i24 & 896) ^ 384) <= 256 && k93Var.m6070f(iw5Var)) || (i24 & 384) == 256) | ((((i24 & 7168) ^ 3072) <= 2048 && k93Var.m6072g(false)) || (i24 & 3072) == 2048) | ((((57344 & i24) ^ 24576) <= 16384 && k93Var.m6072g(z)) || (i24 & 24576) == 16384) | k93Var.m6066d(0) | ((((i24 & 3670016) ^ 1572864) <= 1048576 && k93Var.m6070f(kx0Var3)) || (i24 & 1572864) == 1048576) | ((((i24 & 29360128) ^ 12582912) <= 8388608 && k93Var.m6070f(lx0Var4)) || (i24 & 12582912) == 8388608) | ((((i24 & 234881024) ^ 100663296) <= 67108864 && k93Var.m6070f(interfaceC0927yz)) || (i24 & 100663296) == 67108864) | ((((i24 & 1879048192) ^ 805306368) <= 536870912 && k93Var.m6070f(b00Var3)) || (i24 & 805306368) == 536870912) | k93Var.m6070f(ad3Var) | k93Var.m6070f(de7Var);
                    objM6051Q4 = k93Var.m6051Q();
                    if (!zM6066d || objM6051Q4 == c0769up) {
                        yi4Var3 = yi4Var;
                        i12 = 4;
                        objM6051Q4 = new qi4(yi4Var3, z, iw5Var, y64Var, b00Var3, interfaceC0927yz, zo1Var, ad3Var, de7Var, kx0Var3, lx0Var4);
                        y64Var2 = y64Var;
                        k93Var.m6083l0(objM6051Q4);
                    } else {
                        yi4Var3 = yi4Var;
                        i12 = 4;
                        y64Var2 = y64Var;
                    }
                    mh4 mh4Var = (mh4) objM6051Q4;
                    if (
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1156
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p000.iz1.m5363j(ob5, yi4, iw5, boolean, n02, boolean, cl, kx0, b00, lx0, yz, y73, k93, int, int, int):void");
                }

                /* JADX INFO: renamed from: k */
                public static e88 m5364k(int i, int i2, v01 v01Var) {
                    int i3 = (i2 & 1) != 0 ? 0 : 1;
                    if ((i2 & 2) != 0) {
                        i = 0;
                    }
                    int i4 = i2 & 4;
                    v01 v01Var2 = v01.f36342i;
                    if (i4 != 0) {
                        v01Var = v01Var2;
                    }
                    if (i < 0) {
                        fr2.m3611j(ov6.m8185m(i, "extraBufferCapacity cannot be negative, but was "));
                        return null;
                    }
                    if (i3 <= 0 && i <= 0 && v01Var != v01Var2) {
                        px7.m8573j(v01Var, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
                        return null;
                    }
                    int i5 = i + i3;
                    if (i5 < 0) {
                        i5 = Integer.MAX_VALUE;
                    }
                    return new e88(i3, i5, v01Var);
                }

                /* JADX INFO: renamed from: l */
                public static final Set m5365l(g48 g48Var) {
                    g48Var.getClass();
                    if (g48Var instanceof i51) {
                        return ((i51) g48Var).mo4380b();
                    }
                    HashSet hashSet = new HashSet(g48Var.mo3927f());
                    int iMo3927f = g48Var.mo3927f();
                    for (int i = 0; i < iMo3927f; i++) {
                        hashSet.add(g48Var.mo3928g(i));
                    }
                    return hashSet;
                }

                /* JADX INFO: renamed from: m */
                public static final void m5366m(zo1 zo1Var, CancellationException cancellationException) {
                    p34 p34Var = (p34) zo1Var.mo672f().mo89O(ko3.f18367w);
                    if (p34Var != null) {
                        p34Var.mo895i(cancellationException);
                    } else {
                        fr2.m3613l(zo1Var, "Scope cannot be cancelled because it does not have a job: ");
                    }
                }

                /* JADX WARN: Failed to clean up code after switch over string restore
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:96:0x0104
 case -1811142715: goto B:92:0x00f9
 case -1811142714: goto B:88:0x00ee
 case -1811142713: goto B:84:0x00e3
 case -1811142712: goto B:80:0x00d8
 case -1811142711: goto B:76:0x00cd
 case -1811142710: goto B:72:0x00c2
 case -1811142709: goto B:68:0x00b7
 case -1811142708: goto B:64:0x00ac
 case -1811142707: goto B:60:0x00a1
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:56:0x0096
 case -1811142684: goto B:52:0x008b
 case -1811142683: goto B:48:0x0080
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:44:0x0075
 case 80123372: goto B:40:0x006a
 case 80123373: goto B:36:0x005f
 case 80123374: goto B:32:0x0054
 case 80123375: goto B:28:0x0049
 case 80123376: goto B:24:0x003e
 case 80123377: goto B:20:0x0033
 case 80123378: goto B:16:0x0028
 case 80123379: goto B:12:0x001d
 case 80123380: goto B:8:0x0012
 default: goto B:331:? A[RegionRef:SW:6] (LINE:14)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
                	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
                 */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX INFO: renamed from: q */
                public static String m5367q(String str) {
                    switch (str) {
                        case "kotlin.jvm.internal.DoubleCompanionObject":
                            return "kotlin.Double.Companion";
                        case "java.lang.Integer":
                            return "kotlin.Int";
                        case "java.lang.Cloneable":
                            return "kotlin.Cloneable";
                        case "java.lang.annotation.Annotation":
                            return "kotlin.Annotation";
                        case "java.lang.Comparable":
                            return "kotlin.Comparable";
                        case "java.util.Map":
                            return "kotlin.collections.Map";
                        case "java.util.Set":
                            return "kotlin.collections.Set";
                        case "double":
                            return "kotlin.Double";
                        case "kotlin.jvm.internal.ByteCompanionObject":
                            return "kotlin.Byte.Companion";
                        case "java.lang.CharSequence":
                            return "kotlin.CharSequence";
                        case "java.util.Collection":
                            return "kotlin.collections.Collection";
                        case "java.lang.Float":
                            return "kotlin.Float";
                        case "java.lang.Short":
                            return "kotlin.Short";
                        case "kotlin.jvm.internal.CharCompanionObject":
                            return "kotlin.Char.Companion";
                        case "kotlin.jvm.internal.LongCompanionObject":
                            return "kotlin.Long.Companion";
                        case "java.util.Map$Entry":
                            return "kotlin.collections.Map.Entry";
                        case "int":
                            return "kotlin.Int";
                        case "byte":
                            return "kotlin.Byte";
                        case "char":
                            return "kotlin.Char";
                        case "long":
                            return "kotlin.Long";
                        case "boolean":
                            return "kotlin.Boolean";
                        case "java.util.List":
                            return "kotlin.collections.List";
                        case "kotlin.jvm.internal.ShortCompanionObject":
                            return "kotlin.Short.Companion";
                        case "float":
                            return "kotlin.Float";
                        case "short":
                            return "kotlin.Short";
                        case "java.lang.Character":
                            return "kotlin.Char";
                        case "kotlin.jvm.internal.EnumCompanionObject":
                            return "kotlin.Enum.Companion";
                        case "java.lang.Boolean":
                            return "kotlin.Boolean";
                        case "java.lang.Byte":
                            return "kotlin.Byte";
                        case "java.lang.Enum":
                            return "kotlin.Enum";
                        case "java.lang.Long":
                            return "kotlin.Long";
                        case "kotlin.jvm.internal.FloatCompanionObject":
                            return "kotlin.Float.Companion";
                        case "java.util.Iterator":
                            return "kotlin.collections.Iterator";
                        case "java.util.ListIterator":
                            return "kotlin.collections.ListIterator";
                        case "kotlin.jvm.internal.StringCompanionObject":
                            return "kotlin.String.Companion";
                        case "java.lang.Double":
                            return "kotlin.Double";
                        case "java.lang.Number":
                            return "kotlin.Number";
                        case "java.lang.Object":
                            return "kotlin.Any";
                        case "java.lang.String":
                            return "kotlin.String";
                        case "java.lang.Iterable":
                            return "kotlin.collections.Iterable";
                        case "kotlin.jvm.internal.BooleanCompanionObject":
                            return "kotlin.Boolean.Companion";
                        case "java.lang.Throwable":
                            return "kotlin.Throwable";
                        case "kotlin.jvm.internal.IntCompanionObject":
                            return "kotlin.Int.Companion";
                        default:
                            switch (str) {
                                case -1811142716:
                                    if (str.equals("kotlin.jvm.functions.Function10")) {
                                        return "kotlin.Function10";
                                    }
                                    return null;
                                case -1811142715:
                                    if (str.equals("kotlin.jvm.functions.Function11")) {
                                        return "kotlin.Function11";
                                    }
                                    return null;
                                case -1811142714:
                                    if (str.equals("kotlin.jvm.functions.Function12")) {
                                        return "kotlin.Function12";
                                    }
                                    return null;
                                case -1811142713:
                                    if (str.equals("kotlin.jvm.functions.Function13")) {
                                        return "kotlin.Function13";
                                    }
                                    return null;
                                case -1811142712:
                                    if (str.equals("kotlin.jvm.functions.Function14")) {
                                        return "kotlin.Function14";
                                    }
                                    return null;
                                case -1811142711:
                                    if (str.equals("kotlin.jvm.functions.Function15")) {
                                        return "kotlin.Function15";
                                    }
                                    return null;
                                case -1811142710:
                                    if (str.equals("kotlin.jvm.functions.Function16")) {
                                        return "kotlin.Function16";
                                    }
                                    return null;
                                case -1811142709:
                                    if (str.equals("kotlin.jvm.functions.Function17")) {
                                        return "kotlin.Function17";
                                    }
                                    return null;
                                case -1811142708:
                                    if (str.equals("kotlin.jvm.functions.Function18")) {
                                        return "kotlin.Function18";
                                    }
                                    return null;
                                case -1811142707:
                                    if (str.equals("kotlin.jvm.functions.Function19")) {
                                        return "kotlin.Function19";
                                    }
                                    return null;
                                default:
                                    switch (str) {
                                        case -1811142685:
                                            if (str.equals("kotlin.jvm.functions.Function20")) {
                                                return "kotlin.Function20";
                                            }
                                            return null;
                                        case -1811142684:
                                            if (str.equals("kotlin.jvm.functions.Function21")) {
                                                return "kotlin.Function21";
                                            }
                                            return null;
                                        case -1811142683:
                                            if (str.equals("kotlin.jvm.functions.Function22")) {
                                                return "kotlin.Function22";
                                            }
                                            return null;
                                        default:
                                            switch (str) {
                                                case 80123371:
                                                    if (str.equals("kotlin.jvm.functions.Function0")) {
                                                        return "kotlin.Function0";
                                                    }
                                                    return null;
                                                case 80123372:
                                                    if (str.equals("kotlin.jvm.functions.Function1")) {
                                                        return "kotlin.Function1";
                                                    }
                                                    return null;
                                                case 80123373:
                                                    if (str.equals("kotlin.jvm.functions.Function2")) {
                                                        return "kotlin.Function2";
                                                    }
                                                    return null;
                                                case 80123374:
                                                    if (str.equals("kotlin.jvm.functions.Function3")) {
                                                        return "kotlin.Function3";
                                                    }
                                                    return null;
                                                case 80123375:
                                                    if (str.equals("kotlin.jvm.functions.Function4")) {
                                                        return "kotlin.Function4";
                                                    }
                                                    return null;
                                                case 80123376:
                                                    if (str.equals("kotlin.jvm.functions.Function5")) {
                                                        return "kotlin.Function5";
                                                    }
                                                    return null;
                                                case 80123377:
                                                    if (str.equals("kotlin.jvm.functions.Function6")) {
                                                        return "kotlin.Function6";
                                                    }
                                                    return null;
                                                case 80123378:
                                                    if (str.equals("kotlin.jvm.functions.Function7")) {
                                                        return "kotlin.Function7";
                                                    }
                                                    return null;
                                                case 80123379:
                                                    if (str.equals("kotlin.jvm.functions.Function8")) {
                                                        return "kotlin.Function8";
                                                    }
                                                    return null;
                                                case 80123380:
                                                    if (str.equals("kotlin.jvm.functions.Function9")) {
                                                        return "kotlin.Function9";
                                                    }
                                                    return null;
                                                default:
                                                    return null;
                                            }
                                    }
                            }
                    }
                }

                /* JADX INFO: renamed from: r */
                public static final g48[] m5368r(List list) {
                    g48[] g48VarArr;
                    if (list == null || list.isEmpty()) {
                        list = null;
                    }
                    return (list == null || (g48VarArr = (g48[]) list.toArray(new g48[0])) == null) ? f15397j : g48VarArr;
                }

                /* JADX INFO: renamed from: s */
                public static void m5369s(C0617qm c0617qm, int i, BlurMaskFilter blurMaskFilter, int i2) {
                    long j = bc1.f2448b;
                    if ((i2 & 2) != 0) {
                        i = 3;
                    }
                    if ((i2 & 4) != 0) {
                        blurMaskFilter = null;
                    }
                    int i3 = (i2 & 8) != 0 ? 0 : 1;
                    c0617qm.m8759j(j);
                    c0617qm.m8758i(i);
                    c0617qm.m8767r(i3);
                    ((Paint) c0617qm.f28970b).setMaskFilter(blurMaskFilter);
                }

                /* JADX INFO: renamed from: t */
                public static final Object m5370t(m83 m83Var, nn1 nn1Var) {
                    rx7 rx7Var = new rx7(nn1Var, nn1Var.mo914q());
                    return rq4.m9404v(rx7Var, true, rx7Var, m83Var);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: u */
                public static nn1 m5371u(nn1 nn1Var, nn1 nn1Var2, m83 m83Var) {
                    m83Var.getClass();
                    if (m83Var instanceof ev0) {
                        return ((ev0) m83Var).mo6u(nn1Var2, nn1Var);
                    }
                    qo1 qo1VarMo914q = nn1Var2.mo914q();
                    return qo1VarMo914q == tn2.f34412i ? new b24(nn1Var2, nn1Var, m83Var) : new c24(nn1Var2, qo1VarMo914q, m83Var, nn1Var);
                }

                /* JADX INFO: renamed from: v */
                public static final n03 m5372v(Context context) {
                    return new n03(new C0356jl(context, (byte) 0), new C0394kl(Build.VERSION.SDK_INT >= 31 ? q13.f28216a.m8597a(context) : 0));
                }

                /* JADX INFO: renamed from: w */
                public static final ex2 m5373w(ex2 ex2Var) {
                    return ex2Var instanceof kg8 ? ex2Var : m5374x(ex2Var, f15395h, f15396i);
                }

                /* JADX INFO: renamed from: x */
                public static final da2 m5374x(ex2 ex2Var, y73 y73Var, m83 m83Var) {
                    if (ex2Var instanceof da2) {
                        da2 da2Var = (da2) ex2Var;
                        if (da2Var.f5762j == y73Var && da2Var.f5763k == m83Var) {
                            return da2Var;
                        }
                    }
                    return new da2(ex2Var, y73Var, m83Var);
                }

                /* JADX INFO: renamed from: y */
                public static final iw1 m5375y(se7 se7Var) {
                    C0938z9 c0938z9 = new C0938z9((byte) 14);
                    o99.m7877w(2, c0938z9);
                    return new iw1(new mx2(new C0099cm((byte) 13), m5374x(se7Var, f15395h, c0938z9), null), (byte) 3);
                }

                /* JADX INFO: renamed from: z */
                public static final ex2 m5376z(b88 b88Var, qo1 qo1Var, int i, v01 v01Var) {
                    return ((i == 0 || i == -3) && v01Var == v01.f36342i) ? b88Var : new z71(b88Var, qo1Var, i, v01Var);
                }

                /* JADX INFO: renamed from: H */
                public void mo5377H(C0671s1 c0671s1, C0671s1 c0671s2) {
                    c0671s1.f31408b = c0671s2;
                }

                /* JADX INFO: renamed from: I */
                public void mo5378I(C0671s1 c0671s1, Thread thread) {
                    c0671s1.f31407a = thread;
                }

                /* JADX INFO: renamed from: n */
                public boolean mo5379n(AbstractC0708t1 abstractC0708t1, C0522o1 c0522o1, C0522o1 c0522o2) {
                    synchronized (abstractC0708t1) {
                        if (abstractC0708t1.f33207j != c0522o1) {
                            return false;
                        }
                        abstractC0708t1.f33207j = c0522o2;
                        return true;
                    }
                }

                /* JADX INFO: renamed from: o */
                public boolean mo5380o(AbstractC0708t1 abstractC0708t1, Object obj, Object obj2) {
                    synchronized (abstractC0708t1) {
                        if (abstractC0708t1.f33206i != obj) {
                            return false;
                        }
                        abstractC0708t1.f33206i = obj2;
                        return true;
                    }
                }

                /* JADX INFO: renamed from: p */
                public boolean mo5381p(AbstractC0708t1 abstractC0708t1, C0671s1 c0671s1, C0671s1 c0671s2) {
                    synchronized (abstractC0708t1) {
                        if (abstractC0708t1.f33208k != c0671s1) {
                            return false;
                        }
                        abstractC0708t1.f33208k = c0671s2;
                        return true;
                    }
                }
            }
