package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p38 {

    /* JADX INFO: renamed from: a */
    public static final Comparator[] f26757a;

    /* JADX INFO: renamed from: b */
    public static final ww7 f26758b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new j70(new j70(i == 0 ? c03.f3509m : c03.f3507k, (byte) 21), (byte) 22);
            i++;
        }
        f26757a = comparatorArr;
        f26758b = new ww7((byte) 24);
    }

    /* JADX INFO: renamed from: a */
    public static final void m8308a(h38 h38Var, ArrayList arrayList, m41 m41Var, m41 m41Var2, ce5 ce5Var) {
        c38 c38Var = h38Var.f12124d;
        Object objM12116g = c38Var.f3627i.m12116g(l38.f19084n);
        if (objM12116g == null) {
            objM12116g = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objM12116g).booleanValue();
        if ((zBooleanValue || ((Boolean) m41Var2.mo37c(h38Var)).booleanValue()) && ((Boolean) m41Var.mo37c(h38Var)).booleanValue()) {
            arrayList.add(h38Var);
        }
        if (zBooleanValue) {
            ce5Var.m1685i(h38Var.f12126f, m8309b(h38Var, m41Var, m41Var2, h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0)));
            return;
        }
        List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
        int size = listM4371i.size();
        for (int i = 0; i < size; i++) {
            m8308a((h38) listM4371i.get(i), arrayList, m41Var, m41Var2, ce5Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX INFO: renamed from: b */
    public static final ArrayList m8309b(h38 h38Var, m41 m41Var, m41 m41Var2, List list) {
        int i;
        ce5 ce5Var = o04.f24623a;
        ce5 ce5Var2 = new ce5();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            m8308a((h38) list.get(i2), arrayList, m41Var, m41Var2, ce5Var2);
        }
        int i3 = 1;
        char c = h38Var.f12123c.f33822H == ce4.f4131j ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i4 = 0;
            while (true) {
                h38 h38Var2 = (h38) arrayList.get(i4);
                if (i4 == 0) {
                    i = i3;
                    arrayList2.add(new ox5(h38Var2.m4370h(), zl5.m13010J(h38Var2)));
                    break;
                }
                float f = h38Var2.m4370h().f35800b;
                float f2 = h38Var2.m4370h().f35802d;
                int i5 = f >= f2 ? i3 : 0;
                int size3 = arrayList2.size() - i3;
                if (size3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        uj7 uj7Var = (uj7) ((ox5) arrayList2.get(i6)).f26456i;
                        float f3 = uj7Var.f35800b;
                        i = i3;
                        float f4 = uj7Var.f35802d;
                        int i7 = f3 >= f4 ? i : 0;
                        if (i5 == 0 && i7 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i6, new ox5(new uj7(Math.max(uj7Var.f35799a, 0.0f), Math.max(uj7Var.f35800b, f), Math.min(uj7Var.f35801c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((ox5) arrayList2.get(i6)).f26457j));
                            ((List) ((ox5) arrayList2.get(i6)).f26457j).add(h38Var2);
                            break;
                        }
                        if (i6 != size3) {
                            i6++;
                            i3 = i;
                        }
                    }
                } else {
                    i = i3;
                }
                arrayList2.add(new ox5(h38Var2.m4370h(), zl5.m13010J(h38Var2)));
                break;
                if (i4 == size2) {
                    break;
                }
                i4++;
                i3 = i;
            }
        }
        ac1.m224X(arrayList2, c03.f3510n);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = f26757a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i8 = 0; i8 < size4; i8++) {
            ox5 ox5Var = (ox5) arrayList2.get(i8);
            ac1.m224X((List) ox5Var.f26457j, comparator);
            arrayList3.addAll((Collection) ox5Var.f26457j);
        }
        ac1.m224X(arrayList3, new C0878xn((byte) 7));
        int size5 = 0;
        while (size5 <= arrayList3.size() - 1) {
            List list2 = (List) ce5Var2.m7396b(((h38) arrayList3.get(size5)).f12126f);
            if (list2 != null) {
                if (((Boolean) m41Var2.mo37c(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
