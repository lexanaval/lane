package p000;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bl5 {

    /* JADX INFO: renamed from: b */
    public static final bl5 f2915b = new bl5(s05.m9497L(new LinkedHashMap()));

    /* JADX INFO: renamed from: a */
    public final Map f2916a;

    public bl5(Map map) {
        this.f2916a = map;
    }

    /* JADX INFO: renamed from: a */
    public final String m1212a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List list = (List) this.f2916a.get(lowerCase);
        if (list != null) {
            return (String) xb1.m12068s0(list);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof bl5) && this.f2916a.equals(((bl5) obj).f2916a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f2916a.hashCode();
    }

    public final String toString() {
        return "NetworkHeaders(data=" + this.f2916a + ")";
    }
}
