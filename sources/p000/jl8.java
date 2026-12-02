package p000;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface jl8 {
    static {
        int i = il8.f14749a;
    }

    /* JADX INFO: renamed from: a */
    Set mo5729a();

    /* JADX INFO: renamed from: b */
    default void mo5730b(m83 m83Var) {
        for (Map.Entry entry : mo5729a()) {
            m83Var.mo5o((String) entry.getKey(), (List) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: c */
    boolean mo5731c();

    /* JADX INFO: renamed from: d */
    List mo5732d(String str);

    /* JADX INFO: renamed from: e */
    default String mo5733e(String str) {
        List listMo5732d = mo5732d(str);
        if (listMo5732d != null) {
            return (String) xb1.m12060k0(listMo5732d);
        }
        return null;
    }

    boolean isEmpty();

    Set names();
}
