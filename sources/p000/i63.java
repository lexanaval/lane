package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i63 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13827i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f13828j;

    public /* synthetic */ i63(List list, byte b) {
        this.f13827i = b;
        this.f13828j = list;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[LOOP:0: B:18:0x0052->B:29:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc A[LOOP:2: B:35:0x008d->B:46:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00be A[SYNTHETIC] */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Object next;
        String str;
        ox5 ox5Var;
        String str2;
        Object next2;
        String str3;
        String str4;
        byte b = this.f13827i;
        dc9 dc9Var = dc9.f5870a;
        List list = this.f13828j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                o99.m7862h(list, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 1:
                ((Integer) obj2).getClass();
                o99.m7862h(list, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 2:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        m83 m83Var = (m83) list.get(i);
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        ni1.f23866d.getClass();
                        gp0 gp0Var = fv7.f10072C;
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(gp0Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                        m83Var.mo5o(k93Var, 0);
                        k93Var.m6090p(true);
                    }
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 3:
                int iIntValue2 = ((Integer) obj).intValue();
                ((j39) obj2).getClass();
                return list.get(iIntValue2);
            default:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                charSequence.getClass();
                if (list.size() == 1) {
                    String str5 = (String) xb1.m12029I0(list);
                    int iM7652n0 = nl8.m7652n0(charSequence, str5, iIntValue3, false, 4);
                    if (iM7652n0 >= 0) {
                        ox5Var = new ox5(Integer.valueOf(iM7652n0), str5);
                    } else {
                        ox5Var = null;
                    }
                } else {
                    if (iIntValue3 < 0) {
                        iIntValue3 = 0;
                    }
                    s04 s04Var = new s04(iIntValue3, charSequence.length(), 1);
                    boolean z = charSequence instanceof String;
                    int i2 = s04Var.f28187k;
                    int i3 = s04Var.f28186j;
                    if (z) {
                        if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                            ox5Var = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        ox5Var = new ox5(Integer.valueOf(iIntValue3), str3);
                                    } else if (iIntValue3 != i3) {
                                        iIntValue3 += i2;
                                    } else {
                                        ox5Var = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence, iIntValue3, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    ox5Var = new ox5(Integer.valueOf(iIntValue3), str3);
                                } else if (iIntValue3 != i3) {
                                    iIntValue3 += i2;
                                } else {
                                    ox5Var = null;
                                }
                            }
                        }
                    } else if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                        ox5Var = null;
                    } else {
                        int i4 = iIntValue3;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    ox5Var = new ox5(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                } else {
                                    ox5Var = null;
                                }
                            } while (!nl8.m7660v0(str2, 0, charSequence, i4, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                ox5Var = new ox5(Integer.valueOf(i4), str);
                            } else if (i4 != i3) {
                                i4 += i2;
                            } else {
                                ox5Var = null;
                            }
                        }
                    }
                }
                if (ox5Var != null) {
                    return new ox5(ox5Var.f26456i, Integer.valueOf(((String) ox5Var.f26457j).length()));
                }
                return null;
        }
    }

    public /* synthetic */ i63(List list, int i, byte b) {
        this.f13827i = b;
        this.f13828j = list;
    }
}
