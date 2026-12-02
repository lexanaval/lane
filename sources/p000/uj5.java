package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uj5 {

    /* JADX INFO: renamed from: b */
    public static final LinkedHashMap f35777b = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f35778a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m10723a(tj5 tj5Var) {
        tj5Var.getClass();
        String strM10397w = tt4.m10397w(tj5Var.getClass());
        if (strM10397w.length() <= 0) {
            fr2.m3618q("navigator name cannot be an empty string");
            return;
        }
        LinkedHashMap linkedHashMap = this.f35778a;
        tj5 tj5Var2 = (tj5) linkedHashMap.get(strM10397w);
        if (z14.m12812k(tj5Var2, tj5Var)) {
            return;
        }
        if (tj5Var2 != null && tj5Var2.f34063b) {
            b85.m939h("Navigator ", tj5Var, " is replacing an already attached ", tj5Var2);
        } else if (tj5Var.f34063b) {
            fr2.m3612k(tj5Var, " is already attached to another NavController", "Navigator ");
        }
    }

    /* JADX INFO: renamed from: b */
    public final tj5 m10724b(String str) {
        str.getClass();
        if (str.length() <= 0) {
            fr2.m3618q("navigator name cannot be an empty string");
            return null;
        }
        tj5 tj5Var = (tj5) this.f35778a.get(str);
        if (tj5Var != null) {
            return tj5Var;
        }
        fr2.m3619r(ml1.m7224l("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type."));
        return null;
    }
}
