package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mv7 implements lv7 {

    /* JADX INFO: renamed from: i */
    public final y73 f22837i;

    /* JADX INFO: renamed from: j */
    public final xe5 f22838j;

    /* JADX INFO: renamed from: k */
    public xe5 f22839k;

    public mv7(Map map, y73 y73Var) {
        xe5 xe5Var;
        this.f22837i = y73Var;
        if (map == null || map.isEmpty()) {
            xe5Var = null;
        } else {
            xe5Var = new xe5(map.size());
            for (Map.Entry entry : map.entrySet()) {
                xe5Var.m12122m(entry.getKey(), entry.getValue());
            }
        }
        this.f22838j = xe5Var;
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: a */
    public final kv7 mo205a(w73 w73Var, String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!vv6.m11133s(str.charAt(i))) {
                xe5 xe5Var = this.f22839k;
                if (xe5Var == null) {
                    long[] jArr = gx7.f11914a;
                    xe5Var = new xe5();
                    this.f22839k = xe5Var;
                }
                Object objM12116g = xe5Var.m12116g(str);
                if (objM12116g == null) {
                    objM12116g = new ArrayList();
                    xe5Var.m12122m(str, objM12116g);
                }
                ((List) objM12116g).add(w73Var);
                return new j05((Object) xe5Var, (Object) str, (Object) w73Var, (byte) 13);
            }
        }
        fr2.m3618q("Registered key is empty or blank");
        return null;
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: c */
    public final boolean mo206c(Object obj) {
        return ((Boolean) this.f22837i.mo37c(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // p000.lv7
    /* JADX INFO: renamed from: d */
    public final Map mo207d() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        xe5 xe5Var = this.f22838j;
        if (xe5Var == null && this.f22839k == null) {
            return xn2.f40641i;
        }
        int i3 = 0;
        int i4 = xe5Var != null ? xe5Var.f40204e : 0;
        xe5 xe5Var2 = this.f22839k;
        HashMap map = new HashMap(i4 + (xe5Var2 != null ? xe5Var2.f40204e : 0));
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i5 = 8;
        if (xe5Var != null) {
            Object[] objArr = xe5Var.f40201b;
            Object[] objArr2 = xe5Var.f40202c;
            long[] jArr3 = xe5Var.f40200a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j5 = jArr3[i6];
                    j3 = 255;
                    if ((((~j5) << c2) & j5 & j4) != j4) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            }
                            j5 >>= 8;
                            i8++;
                            c2 = c2;
                            j4 = j4;
                        }
                        c = c2;
                        j = j4;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c2;
                        j = j4;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c2 = c;
                    j4 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        xe5 xe5Var3 = this.f22839k;
        if (xe5Var3 != null) {
            Object[] objArr3 = xe5Var3.f40201b;
            Object[] objArr4 = xe5Var3.f40202c;
            long[] jArr4 = xe5Var3.f40200a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j6 = jArr4[i10];
                    if ((((~j6) << c) & j6 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j6 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objMo240b = ((w73) list.get(i3)).mo240b();
                                    if (objMo240b != null) {
                                        if (!mo206c(objMo240b)) {
                                            b85.m935d(cp4.m1994A(objMo240b));
                                            return null;
                                        }
                                        map.put(str, zl5.m13031j(objMo240b));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objMo240b2 = ((w73) list.get(i3)).mo240b();
                                        if (objMo240b2 != null && !mo206c(objMo240b2)) {
                                            b85.m935d(cp4.m1994A(objMo240b2));
                                            return null;
                                        }
                                        arrayList.add(objMo240b2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j6 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: e */
    public final Object mo208e(String str) {
        xe5 xe5Var = this.f22838j;
        List list = xe5Var != null ? (List) xe5Var.m12120k(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && xe5Var != null) {
            List listSubList = list.subList(1, list.size());
            int iM12115f = xe5Var.m12115f(str);
            if (iM12115f < 0) {
                iM12115f = ~iM12115f;
            }
            Object[] objArr = xe5Var.f40202c;
            Object obj = objArr[iM12115f];
            xe5Var.f40201b[iM12115f] = str;
            objArr[iM12115f] = listSubList;
        }
        return list.get(0);
    }
}
