package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface s15 {
    /* JADX INFO: renamed from: a */
    default int mo1675a(t14 t14Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new a12((o15) list.get(i2), u14.f34967j, x14.f39580i, (byte) 0));
        }
        return mo590e(new g24(t14Var, t14Var.getLayoutDirection()), arrayList, ol1.m8072b(0, 0, 0, i, 7)).mo277b();
    }

    /* JADX INFO: renamed from: e */
    t15 mo590e(u15 u15Var, List list, long j);

    /* JADX INFO: renamed from: f */
    default int mo1676f(t14 t14Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new a12((o15) list.get(i2), u14.f34966i, x14.f39580i, (byte) 0));
        }
        return mo590e(new g24(t14Var, t14Var.getLayoutDirection()), arrayList, ol1.m8072b(0, 0, 0, i, 7)).mo277b();
    }

    /* JADX INFO: renamed from: g */
    default int mo1677g(t14 t14Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new a12((o15) list.get(i2), u14.f34967j, x14.f39581j, (byte) 0));
        }
        return mo590e(new g24(t14Var, t14Var.getLayoutDirection()), arrayList, ol1.m8072b(0, i, 0, 0, 13)).mo276a();
    }

    /* JADX INFO: renamed from: i */
    default int mo1678i(t14 t14Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new a12((o15) list.get(i2), u14.f34966i, x14.f39581j, (byte) 0));
        }
        return mo590e(new g24(t14Var, t14Var.getLayoutDirection()), arrayList, ol1.m8072b(0, i, 0, 0, 13)).mo276a();
    }
}
