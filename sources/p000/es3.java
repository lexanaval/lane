package p000;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class es3 extends os3 {
    /* JADX INFO: renamed from: g */
    public static es3 m3160g(HashMap map) {
        Set setEntrySet = map.entrySet();
        ds3 ds3Var = new ds3(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        ds3Var.m2456p(setEntrySet);
        return ds3Var.m2454n();
    }

    @Override // p000.os3
    /* JADX INFO: renamed from: f */
    public final gs3 values() {
        el7 el7Var = ((el7) this).f7956p;
        ps3 ps3Var = el7Var.f26172j;
        if (ps3Var != null) {
            return ps3Var;
        }
        il7 il7VarMo3002d = el7Var.mo3002d();
        el7Var.f26172j = il7VarMo3002d;
        return il7VarMo3002d;
    }

    @Override // p000.os3, java.util.Map
    public final Collection values() {
        el7 el7Var = ((el7) this).f7956p;
        ps3 ps3Var = el7Var.f26172j;
        if (ps3Var != null) {
            return ps3Var;
        }
        il7 il7VarMo3002d = el7Var.mo3002d();
        el7Var.f26172j = il7VarMo3002d;
        return il7VarMo3002d;
    }
}
