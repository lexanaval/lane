package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ui5 extends ri5 {

    /* JADX INFO: renamed from: g */
    public final uj5 f35708g;

    /* JADX INFO: renamed from: h */
    public final Object f35709h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f35710i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui5(uj5 uj5Var, Object obj, p91 p91Var, Map map) {
        super(uj5Var.m10724b(tt4.m10397w(wi5.class)), p91Var, map);
        uj5Var.getClass();
        obj.getClass();
        map.getClass();
        this.f35710i = new ArrayList();
        this.f35708g = uj5Var;
        this.f35709h = obj;
    }

    /* JADX INFO: renamed from: c */
    public final ti5 m10720c() {
        int iHashCode;
        ti5 ti5Var = (ti5) super.mo307a();
        C0617qm c0617qm = ti5Var.f33996n;
        c0617qm.getClass();
        ArrayList arrayList = this.f35710i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qi5 qi5Var = (qi5) obj;
            if (qi5Var != null) {
                jf8 jf8Var = (jf8) c0617qm.f28971c;
                ti5 ti5Var2 = (ti5) c0617qm.f28970b;
                C0628qx c0628qx = ti5Var2.f28868j;
                C0628qx c0628qx2 = qi5Var.f28868j;
                int i2 = c0628qx2.f29492a;
                String str = (String) c0628qx2.f29496e;
                if (i2 == 0 && str == null) {
                    fr2.m3618q("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
                    return null;
                }
                String str2 = (String) c0628qx.f29496e;
                if (str2 != null && z14.m12812k(str, str2)) {
                    b85.m948r("Destination ", qi5Var, " cannot have the same route as graph ", ti5Var2);
                    return null;
                }
                if (i2 == c0628qx.f29492a) {
                    b85.m948r("Destination ", qi5Var, " cannot have the same id as graph ", ti5Var2);
                    return null;
                }
                qi5 qi5Var2 = (qi5) j15.m5455k(jf8Var, i2);
                if (qi5Var2 == qi5Var) {
                    continue;
                } else {
                    if (qi5Var.f28869k != null) {
                        fr2.m3619r("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
                        return null;
                    }
                    if (qi5Var2 != null) {
                        qi5Var2.f28869k = null;
                    }
                    qi5Var.f28869k = ti5Var2;
                    jf8Var.m5693d(c0628qx2.f29492a, qi5Var);
                }
            }
        }
        Object obj2 = this.f35709h;
        if (obj2 == null) {
            if (this.f30575c != null) {
                fr2.m3619r("You must set a start destination route");
                return null;
            }
            fr2.m3619r("You must set a start destination id");
            return null;
        }
        a74 a74VarM11164A = vz4.m11164A(fk7.m3566a(obj2.getClass()));
        int iM6143q = ka5.m6143q(a74VarM11164A);
        qi5 qi5VarM8750a = c0617qm.m8750a(iM6143q);
        if (qi5VarM8750a == null) {
            fr2.m3612k(a74VarM11164A.mo24e().mo3220a(), " from NavGraph. Ensure the starting NavDestination was added with route from KClass.", "Cannot find startDestination ");
            return null;
        }
        Map mapM8724c = qi5VarM8750a.m8724c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(s05.m9521t(mapM8724c.size()));
        for (Map.Entry entry : mapM8724c.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((ai5) entry.getValue()).f856a);
        }
        String strM6144r = ka5.m6144r(obj2, linkedHashMap);
        ti5 ti5Var3 = (ti5) c0617qm.f28970b;
        if (strM6144r != null) {
            if (strM6144r.equals((String) ti5Var3.f28868j.f29496e)) {
                b85.m948r("Start destination ", strM6144r, " cannot use the same route as the graph ", ti5Var3);
            } else if (nl8.m7654p0(strM6144r)) {
                fr2.m3618q("Cannot have an empty start destination route");
            } else {
                int i3 = qi5.f28866m;
                iHashCode = "android-app://androidx.navigation/".concat(strM6144r).hashCode();
            }
            c0617qm.f28969a = iM6143q;
            return ti5Var;
        }
        iHashCode = 0;
        c0617qm.f28969a = iHashCode;
        c0617qm.f28973e = strM6144r;
        c0617qm.f28969a = iM6143q;
        return ti5Var;
    }
}
