package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ok9 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f25819a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m8070a() {
        LinkedHashMap linkedHashMap = this.f25819a;
        Map mapM9497L = s05.m9497L(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = mapM9497L.values().iterator();
        while (it.hasNext()) {
            ((gk9) it.next()).m4134q();
        }
    }

    public final String toString() {
        String strM8338d = fk7.m3566a(ok9.class).m8338d();
        if (strM8338d == null) {
            strM8338d = "ViewModelStore";
        }
        int iHashCode = hashCode();
        vv6.m11125k(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return strM8338d + '@' + string + "(keys=" + xb1.m12046Y0(this.f25819a.keySet()) + ')';
    }
}
