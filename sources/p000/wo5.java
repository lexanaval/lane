package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wo5 implements uy5 {

    /* JADX INFO: renamed from: a */
    public final List f39050a;

    /* JADX INFO: renamed from: b */
    public final int f39051b;

    /* JADX INFO: renamed from: c */
    public final boolean f39052c;

    public wo5(List list) {
        boolean z;
        int i;
        this.f39050a = list;
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer num = ((to5) it.next()).f34443a;
            if (num != null) {
                iIntValue = num.intValue();
            }
            i3 += iIntValue;
        }
        this.f39051b = i3;
        List list2 = this.f39050a;
        if (list2.isEmpty()) {
            z = false;
            break;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((to5) it2.next()).f34443a == null) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        this.f39052c = z;
        List list3 = this.f39050a;
        if (!list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                Integer num2 = ((to5) it3.next()).f34443a;
                if ((num2 != null ? num2.intValue() : Integer.MAX_VALUE) <= 0) {
                    fr2.m3618q("Failed requirement.");
                    throw null;
                }
            }
        }
        List list4 = this.f39050a;
        if (list4.isEmpty()) {
            i = 0;
        } else {
            Iterator it4 = list4.iterator();
            i = 0;
            while (it4.hasNext()) {
                if (((to5) it4.next()).f34443a == null && (i = i + 1) < 0) {
                    zl5.m13017Q();
                    throw null;
                }
            }
        }
        if (i <= 1) {
            return;
        }
        List list5 = this.f39050a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list5) {
            if (((to5) obj).f34443a == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((to5) obj2).f34444b);
        }
        b85.m950t(arrayList2, ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.", "At most one variable-length numeric field in a row is allowed, but got several: ");
        throw null;
    }

    @Override // p000.uy5
    /* JADX INFO: renamed from: a */
    public final Object mo212a(tn1 tn1Var, String str, int i) {
        int i2 = this.f39051b;
        if (i + i2 > str.length()) {
            return new py5(i, new zj5(this, (byte) 3));
        }
        ak7 ak7Var = new ak7();
        while (ak7Var.f987i + i < str.length() && yy4.m12765s(str.charAt(ak7Var.f987i + i))) {
            ak7Var.f987i++;
        }
        if (ak7Var.f987i < i2) {
            return new py5(i, new qh5((Object) ak7Var, (Object) this, (byte) 6));
        }
        List list = this.f39050a;
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            Integer num = ((to5) list.get(i3)).f34443a;
            int iIntValue = (num != null ? num.intValue() : (ak7Var.f987i - i2) + 1) + i;
            vo5 vo5VarMo6326a = ((to5) list.get(i3)).mo6326a(tn1Var, str, i, iIntValue);
            if (vo5VarMo6326a != null) {
                return new py5(i, new qm7(str.subSequence(i, iIntValue).toString(), this, i3, vo5VarMo6326a));
            }
            i3++;
            i = iIntValue;
        }
        return Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: b */
    public final String m11611b() {
        List<to5> list = this.f39050a;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (to5 to5Var : list) {
            Integer num = to5Var.f34443a;
            arrayList.add((num == null ? "at least one digit" : num + " digits") + " for " + to5Var.f34444b);
        }
        boolean z = this.f39052c;
        int i = this.f39051b;
        if (z) {
            return "a number with at least " + i + " digits: " + arrayList;
        }
        return "a number with exactly " + i + " digits: " + arrayList;
    }

    public final String toString() {
        return m11611b();
    }
}
