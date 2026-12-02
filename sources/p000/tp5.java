package p000;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tp5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34487i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ hq5 f34488j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jq5 f34489k;

    public /* synthetic */ tp5(hq5 hq5Var, jq5 jq5Var) {
        this.f34487i = (byte) 1;
        this.f34488j = hq5Var;
        this.f34489k = jq5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Map map;
        byte b = this.f34487i;
        hq5 hq5Var = this.f34488j;
        jq5 jq5Var = this.f34489k;
        switch (b) {
            case 0:
                ((x92) obj).getClass();
                return new f90(jq5Var, hq5Var, (byte) 12);
            case 1:
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                hq5Var.m4663f(true);
                return new om0(sn4Var, jq5Var, hq5Var, (byte) 3);
            default:
                es6 es6Var = (es6) obj;
                es6Var.getClass();
                xf8 xf8Var = jq5Var.f16687a;
                if (xf8Var != null) {
                    xf8Var.mo895i(null);
                }
                mg8 mg8Var = hq5Var.f13211f;
                if (!hq5Var.f13215j) {
                    iq5 iq5Var = (iq5) mg8Var.getValue();
                    if ((iq5Var.f15031f == lp5.Tracks ? es6.f8342q : zl5.m13005E(es6.f8336k, es6.f8337l, es6.f8338m)).contains(es6Var)) {
                        Map map2 = iq5Var.f15032g;
                        lp5 lp5Var = iq5Var.f15031f;
                        map2.getClass();
                        if (map2.isEmpty()) {
                            Map mapSingletonMap = Collections.singletonMap(lp5Var, es6Var);
                            mapSingletonMap.getClass();
                            map = mapSingletonMap;
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                            linkedHashMap.put(lp5Var, es6Var);
                            map = linkedHashMap;
                        }
                        mg8Var.m7181m(null, iq5.m5237a(iq5Var, null, null, false, null, null, null, map, 63));
                    }
                }
                return dc9.f5870a;
        }
    }

    public /* synthetic */ tp5(jq5 jq5Var, hq5 hq5Var, byte b) {
        this.f34487i = b;
        this.f34489k = jq5Var;
        this.f34488j = hq5Var;
    }
}
