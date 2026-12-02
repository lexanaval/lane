package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: st */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0699st implements CharSequence {

    /* JADX INFO: renamed from: i */
    public final List f32824i;

    /* JADX INFO: renamed from: j */
    public final String f32825j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f32826k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f32827l;

    static {
        d65 d65Var = vw7.f37717a;
    }

    public C0699st(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f32824i = list;
        this.f32825j = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                C0662rt c0662rt = (C0662rt) list.get(i);
                Object obj = c0662rt.f31100a;
                if (obj instanceof ff8) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(c0662rt);
                } else if (obj instanceof xx5) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(c0662rt);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f32826k = arrayList;
        this.f32827l = arrayList2;
        List listM12032L0 = arrayList2 != null ? xb1.m12032L0(arrayList2, new c03((byte) 7)) : null;
        if (listM12032L0 == null || listM12032L0.isEmpty()) {
            return;
        }
        int i2 = ((C0662rt) xb1.m12058i0(listM12032L0)).f31102c;
        be5 be5Var = m04.f20637a;
        be5 be5Var2 = new be5(1);
        be5Var2.m1122a(i2);
        int size2 = listM12032L0.size();
        for (int i3 = 1; i3 < size2; i3++) {
            C0662rt c0662rt2 = (C0662rt) listM12032L0.get(i3);
            while (be5Var2.f2555b != 0) {
                int iM1125d = be5Var2.m1125d();
                if (c0662rt2.f31101b < iM1125d) {
                    int i4 = c0662rt2.f31102c;
                    if (i4 <= iM1125d) {
                        break;
                    }
                    ty3.m10581a("Paragraph overlap not allowed, end " + i4 + " should be less than or equal to " + iM1125d);
                    break;
                }
                be5Var2.m1126e(be5Var2.f2555b - 1);
            }
            be5Var2.m1122a(c0662rt2.f31102c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final List m9920a(int i) {
        List list = this.f32824i;
        if (list == null) {
            return wn2.f38991i;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            C0662rt c0662rt = (C0662rt) obj;
            if ((c0662rt.f31100a instanceof uo4) && AbstractC0736tt.m10365b(0, i, c0662rt.f31101b, c0662rt.f31102c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9921b(int i) {
        List list = this.f32824i;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0662rt c0662rt = (C0662rt) list.get(i2);
                if ((c0662rt.f31100a instanceof uo4) && AbstractC0736tt.m10365b(0, i, c0662rt.f31101b, c0662rt.f31102c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final C0699st m9922c(y73 y73Var) {
        C0624qt c0624qt = new C0624qt(this);
        ArrayList arrayList = c0624qt.f29310k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0662rt c0662rt = (C0662rt) y73Var.mo37c(((C0587pt) arrayList.get(i)).m8495a(Integer.MIN_VALUE));
            arrayList.set(i, new C0587pt(c0662rt.f31101b, c0662rt.f31102c, c0662rt.f31100a, c0662rt.f31103d));
        }
        return c0624qt.m8933e();
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f32825j.charAt(i);
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: d */
    public final C0699st subSequence(int i, int i2) {
        if (!(i <= i2)) {
            ty3.m10581a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.f32825j;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        C0699st c0699st = AbstractC0736tt.f34630a;
        if (i > i2) {
            ty3.m10581a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        List list = this.f32824i;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C0662rt c0662rt = (C0662rt) list.get(i3);
                int i4 = c0662rt.f31101b;
                int i5 = c0662rt.f31102c;
                if (AbstractC0736tt.m10365b(i, i2, i4, i5)) {
                    arrayList2.add(new C0662rt(Math.max(i, c0662rt.f31101b) - i, Math.min(i2, i5) - i, c0662rt.f31100a, c0662rt.f31103d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new C0699st(arrayList, strSubstring);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0699st)) {
            return false;
        }
        C0699st c0699st = (C0699st) obj;
        return z14.m12812k(this.f32825j, c0699st.f32825j) && z14.m12812k(this.f32824i, c0699st.f32824i);
    }

    public final int hashCode() {
        int iHashCode = this.f32825j.hashCode() * 31;
        List list = this.f32824i;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f32825j.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f32825j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0699st(int i, String str, List list) {
        this(list.isEmpty() ? null : list, str);
        C0699st c0699st = AbstractC0736tt.f34630a;
    }

    public /* synthetic */ C0699st(String str) {
        this(str, wn2.f38991i);
    }

    public C0699st(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
