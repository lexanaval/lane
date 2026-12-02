package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s91 {

    /* JADX INFO: renamed from: a */
    public final HashMap f31810a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f31811b;

    public s91(HashMap map) {
        this.f31811b = map;
        for (Map.Entry entry : map.entrySet()) {
            dn4 dn4Var = (dn4) entry.getValue();
            List arrayList = (List) this.f31810a.get(dn4Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f31810a.put(dn4Var, arrayList);
            }
            arrayList.add((t91) entry.getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m9705a(List list, mn4 mn4Var, dn4 dn4Var, ln4 ln4Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                t91 t91Var = (t91) list.get(size);
                Method method = t91Var.f33571b;
                try {
                    byte b = t91Var.f33570a;
                    if (b == 0) {
                        method.invoke(ln4Var, null);
                    } else if (b == 1) {
                        method.invoke(ln4Var, mn4Var);
                    } else if (b == 2) {
                        method.invoke(ln4Var, mn4Var, dn4Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    b85.m943m("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
