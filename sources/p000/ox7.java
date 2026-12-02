package p000;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ox7 {

    /* JADX INFO: renamed from: a */
    public static final Class f26469a;

    /* JADX INFO: renamed from: b */
    public static final hc9 f26470b;

    /* JADX INFO: renamed from: c */
    public static final hc9 f26471c;

    static {
        Class<?> cls;
        Class<?> cls2;
        xa7 xa7Var = xa7.f40023c;
        hc9 hc9Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f26469a = cls;
        try {
            xa7 xa7Var2 = xa7.f40023c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                hc9Var = (hc9) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f26470b = hc9Var;
        f26471c = new hc9();
    }

    /* JADX INFO: renamed from: a */
    public static int m8209a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8349i = 0;
        for (int i = 0; i < size; i++) {
            iM8349i += pb1.m8349i(((Integer) list.get(i)).intValue());
        }
        return iM8349i;
    }

    /* JADX INFO: renamed from: b */
    public static int m8210b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (pb1.m8347g(i) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m8211c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (pb1.m8347g(i) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m8212d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8349i = 0;
        for (int i = 0; i < size; i++) {
            iM8349i += pb1.m8349i(((Integer) list.get(i)).intValue());
        }
        return iM8349i;
    }

    /* JADX INFO: renamed from: e */
    public static int m8213e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8349i = 0;
        for (int i = 0; i < size; i++) {
            iM8349i += pb1.m8349i(((Long) list.get(i)).longValue());
        }
        return iM8349i;
    }

    /* JADX INFO: renamed from: f */
    public static int m8214f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8348h = 0;
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iM8348h += pb1.m8348h((iIntValue << 1) ^ (iIntValue >> 31));
        }
        return iM8348h;
    }

    /* JADX INFO: renamed from: g */
    public static int m8215g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8349i = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iM8349i += pb1.m8349i((jLongValue << 1) ^ (jLongValue >> 63));
        }
        return iM8349i;
    }

    /* JADX INFO: renamed from: h */
    public static int m8216h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8348h = 0;
        for (int i = 0; i < size; i++) {
            iM8348h += pb1.m8348h(((Integer) list.get(i)).intValue());
        }
        return iM8348h;
    }

    /* JADX INFO: renamed from: i */
    public static int m8217i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM8349i = 0;
        for (int i = 0; i < size; i++) {
            iM8349i += pb1.m8349i(((Long) list.get(i)).longValue());
        }
        return iM8349i;
    }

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
    /* JADX INFO: renamed from: k */
    public static void m8219k(hc9 hc9Var, Object obj, Object obj2) {
        hc9Var.getClass();
        t93 t93Var = (t93) obj;
        gc9 gc9Var = t93Var.unknownFields;
        gc9 gc9Var2 = ((t93) obj2).unknownFields;
        gc9 gc9Var3 = gc9.f10873f;
        if (!gc9Var3.equals(gc9Var2)) {
            if (gc9Var3.equals(gc9Var)) {
                int i = gc9Var.f10874a + gc9Var2.f10874a;
                int[] iArrCopyOf = Arrays.copyOf(gc9Var.f10875b, i);
                System.arraycopy(gc9Var2.f10875b, 0, iArrCopyOf, gc9Var.f10874a, gc9Var2.f10874a);
                Object[] objArrCopyOf = Arrays.copyOf(gc9Var.f10876c, i);
                System.arraycopy(gc9Var2.f10876c, 0, objArrCopyOf, gc9Var.f10874a, gc9Var2.f10874a);
                gc9Var = new gc9(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                gc9Var.getClass();
                if (!gc9Var2.equals(gc9Var3)) {
                    if (!gc9Var.f10878e) {
                        fr2.m3607c();
                        return;
                    }
                    int i2 = gc9Var.f10874a + gc9Var2.f10874a;
                    gc9Var.m4018a(i2);
                    System.arraycopy(gc9Var2.f10875b, 0, gc9Var.f10875b, gc9Var.f10874a, gc9Var2.f10874a);
                    System.arraycopy(gc9Var2.f10876c, 0, gc9Var.f10876c, gc9Var.f10874a, gc9Var2.f10874a);
                    gc9Var.f10874a = i2;
                }
            }
        }
        t93Var.unknownFields = gc9Var;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m8220l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static void m8221m(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8364n(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        pb1Var.m8352C(i3);
        while (i2 < list.size()) {
            pb1Var.m8362l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m8222n(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8369s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        pb1Var.m8352C(i3);
        while (i2 < list.size()) {
            pb1Var.m8370t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m8223o(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8371u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int iM8349i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM8349i += pb1.m8349i(((Integer) list.get(i3)).intValue());
        }
        pb1Var.m8352C(iM8349i);
        while (i2 < list.size()) {
            pb1Var.m8372v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m8224p(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8367q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        pb1Var.m8352C(i3);
        while (i2 < list.size()) {
            pb1Var.m8368r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m8225q(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8369s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        pb1Var.m8352C(i3);
        while (i2 < list.size()) {
            pb1Var.m8370t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m8226r(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8367q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        pb1Var.m8352C(i3);
        while (i2 < list.size()) {
            pb1Var.m8368r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m8227s(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8371u(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int iM8349i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM8349i += pb1.m8349i(((Integer) list.get(i3)).intValue());
        }
        pb1Var.m8352C(iM8349i);
        while (i2 < list.size()) {
            pb1Var.m8372v(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m8228t(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8353D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int iM8349i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM8349i += pb1.m8349i(((Long) list.get(i3)).longValue());
        }
        pb1Var.m8352C(iM8349i);
        while (i2 < list.size()) {
            pb1Var.m8354E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m8229u(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8367q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        pb1Var.m8352C(i3);
        while (i2 < list.size()) {
            pb1Var.m8368r(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m8230v(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8369s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        pb1Var.m8352C(i3);
        while (i2 < list.size()) {
            pb1Var.m8370t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m8231w(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                pb1Var.m8351B(i, (iIntValue << 1) ^ (iIntValue >> 31));
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int iM8348h = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iM8348h += pb1.m8348h((iIntValue2 << 1) ^ (iIntValue2 >> 31));
        }
        pb1Var.m8352C(iM8348h);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            pb1Var.m8352C((iIntValue3 << 1) ^ (iIntValue3 >> 31));
            i2++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m8232x(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                pb1Var.m8353D(i, (jLongValue << 1) ^ (jLongValue >> 63));
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int iM8349i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iM8349i += pb1.m8349i((jLongValue2 << 1) ^ (jLongValue2 >> 63));
        }
        pb1Var.m8352C(iM8349i);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            pb1Var.m8354E((jLongValue3 << 1) ^ (jLongValue3 >> 63));
            i2++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m8233y(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8351B(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int iM8348h = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM8348h += pb1.m8348h(((Integer) list.get(i3)).intValue());
        }
        pb1Var.m8352C(iM8348h);
        while (i2 < list.size()) {
            pb1Var.m8352C(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m8234z(int i, List list, rg2 rg2Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        pb1 pb1Var = (pb1) rg2Var.f30433j;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pb1Var.m8353D(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pb1Var.m8350A(i, 2);
        int iM8349i = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM8349i += pb1.m8349i(((Long) list.get(i3)).longValue());
        }
        pb1Var.m8352C(iM8349i);
        while (i2 < list.size()) {
            pb1Var.m8354E(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object m8218j(Object obj, int i, h14 h14Var, Object obj2, hc9 hc9Var) {
        return obj2;
    }
}
