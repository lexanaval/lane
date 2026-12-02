package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d48 extends fy4 {
    /* JADX INFO: renamed from: C0 */
    public static a48 m2222C0(Iterator it) {
        it.getClass();
        return new ll1(new c64(it, (byte) 1));
    }

    /* JADX INFO: renamed from: D0 */
    public static fa2 m2223D0(a48 a48Var) {
        return new fa2(a48Var, new sw7((byte) 18), (byte) 0);
    }

    /* JADX INFO: renamed from: E0 */
    public static a48 m2224E0(y73 y73Var, Object obj) {
        return obj == null ? bo2.f3004a : new c42(new w13(obj, (byte) 3), y73Var);
    }

    /* JADX INFO: renamed from: F0 */
    public static String m2225F0(a48 a48Var, String str) {
        a48Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : a48Var) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            s85.m9658e(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* JADX INFO: renamed from: G0 */
    public static zu2 m2226G0(a48 a48Var, y73 y73Var) {
        return new zu2(new r79(a48Var, y73Var), false, new sw7((byte) 19));
    }

    /* JADX INFO: renamed from: H0 */
    public static pw2 m2227H0(a48 a48Var, q00 q00Var) {
        return new pw2(new q00(new a48[]{a48Var, q00Var}, (byte) 0), new sw7((byte) 18), new sw7((byte) 17));
    }

    /* JADX INFO: renamed from: I0 */
    public static a48 m2228I0(a48 a48Var, int i) {
        if (i < 0) {
            fr2.m3611j(tc5.m10168k(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return bo2.f3004a;
        }
        return a48Var instanceof oe2 ? ((oe2) a48Var).mo1230a(i) : new eq8(a48Var, i);
    }

    /* JADX INFO: renamed from: J0 */
    public static List m2229J0(a48 a48Var) {
        a48Var.getClass();
        Iterator it = a48Var.iterator();
        if (!it.hasNext()) {
            return wn2.f38991i;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return zl5.m13004D(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K0 */
    public static Set m2230K0(a48 a48Var) {
        a48Var.getClass();
        Iterator it = a48Var.iterator();
        if (!it.hasNext()) {
            return co2.f4694i;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return i15.m4855y(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
