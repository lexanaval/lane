package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xa7 {

    /* JADX INFO: renamed from: c */
    public static final xa7 f40023c = new xa7();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f40025b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final jl9 f40024a = new jl9((byte) 1);

    /* JADX INFO: renamed from: a */
    public final lx7 m12010a(Class cls) {
        qs2 qs2Var;
        lx7 lx7VarM11404w;
        Class cls2;
        i14.m4821a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f40025b;
        lx7 lx7Var = (lx7) concurrentHashMap.get(cls);
        if (lx7Var != null) {
            return lx7Var;
        }
        Class cls3 = ox7.f26469a;
        if (!t93.class.isAssignableFrom(cls) && (cls2 = ox7.f26469a) != null && !cls2.isAssignableFrom(cls)) {
            fr2.m3618q("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        he7 he7VarMo1415a = ((c05) this.f40024a.f16407j).mo1415a(cls);
        if ((he7VarMo1415a.f12630d & 2) == 2) {
            if (t93.class.isAssignableFrom(cls)) {
                lx7VarM11404w = new x95(ox7.f26471c, rs2.f31087a, he7VarMo1415a.f12627a);
            } else {
                hc9 hc9Var = ox7.f26470b;
                qs2 qs2Var2 = rs2.f31088b;
                if (qs2Var2 == null) {
                    fr2.m3619r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                lx7VarM11404w = new x95(hc9Var, qs2Var2, he7VarMo1415a.f12627a);
            }
        } else if (t93.class.isAssignableFrom(cls)) {
            lx7VarM11404w = w95.m11404w(he7VarMo1415a, il5.f14741b, fp4.f9765b, ox7.f26471c, ov6.m8171B(he7VarMo1415a.m4491a()) != 1 ? rs2.f31087a : null, p05.f26554b);
        } else {
            hl5 hl5Var = il5.f14740a;
            ep4 ep4Var = fp4.f9764a;
            hc9 hc9Var2 = ox7.f26470b;
            if (ov6.m8171B(he7VarMo1415a.m4491a()) != 1) {
                qs2 qs2Var3 = rs2.f31088b;
                if (qs2Var3 == null) {
                    fr2.m3619r("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                qs2Var = qs2Var3;
            } else {
                qs2Var = null;
            }
            lx7VarM11404w = w95.m11404w(he7VarMo1415a, hl5Var, ep4Var, hc9Var2, qs2Var, p05.f26553a);
        }
        lx7 lx7Var2 = (lx7) concurrentHashMap.putIfAbsent(cls, lx7VarM11404w);
        return lx7Var2 != null ? lx7Var2 : lx7VarM11404w;
    }
}
