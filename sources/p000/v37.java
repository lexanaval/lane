package p000;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v37 {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f36505a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public static final HashMap f36506b;

    static {
        HashMap map = new HashMap();
        f36506b = map;
        map.put(u37.f35054i, 0);
        map.put(u37.f35055j, 1);
        map.put(u37.f35056k, 2);
        for (u37 u37Var : map.keySet()) {
            f36505a.append(((Integer) f36506b.get(u37Var)).intValue(), u37Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m10943a(u37 u37Var) {
        Integer num = (Integer) f36506b.get(u37Var);
        if (num != null) {
            return num.intValue();
        }
        b85.m951u(u37Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static u37 m10944b(int i) {
        u37 u37Var = (u37) f36505a.get(i);
        if (u37Var != null) {
            return u37Var;
        }
        fr2.m3618q(ov6.m8185m(i, "Unknown Priority for value "));
        return null;
    }
}
