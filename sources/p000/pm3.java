package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pm3 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f27495a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f27496b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f27497c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final va3 f27498d = new va3(28);

    /* JADX INFO: renamed from: e */
    public boolean f27499e = true;

    public pm3() {
        int i = m56.f20919a;
    }

    /* JADX INFO: renamed from: a */
    public final void m8451a(zm3 zm3Var, y73 y73Var) {
        zm3Var.getClass();
        i90 key = zm3Var.getKey();
        LinkedHashMap linkedHashMap = this.f27496b;
        linkedHashMap.put(zm3Var.getKey(), new om3((y73) linkedHashMap.get(key), y73Var, (byte) 0));
        i90 key2 = zm3Var.getKey();
        LinkedHashMap linkedHashMap2 = this.f27495a;
        if (linkedHashMap2.containsKey(key2)) {
            return;
        }
        linkedHashMap2.put(zm3Var.getKey(), new mi3((Object) zm3Var, (byte) 4));
    }
}
