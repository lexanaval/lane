package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wa5 extends nb5 implements jj1, ke4 {

    /* JADX INFO: renamed from: w */
    public LinkedHashMap f38447w;

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        int iMax;
        float f = ((gb2) z14.m12822v(this, e14.f7017c)).f10801i;
        if (f < 0.0f) {
            f = 0.0f;
        }
        l36 l36VarMo30s = o15Var.mo30s(j);
        boolean z = this.f23514v && !Float.isNaN(f) && gb2.m3990b(f, 0.0f) > 0;
        int iMo849H0 = !Float.isNaN(f) ? u15Var.mo849H0(f) : 0;
        int iMax2 = l36VarMo30s.f19043i;
        if (z) {
            iMax2 = Math.max(iMax2, iMo849H0);
            iMax = Math.max(l36VarMo30s.f19044j, iMo849H0);
        } else {
            iMax = l36VarMo30s.f19044j;
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.f38447w;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.f38447w = linkedHashMap;
            }
            kj9 kj9Var = e14.f7016b;
            int iRound = Math.round((iMo849H0 - l36VarMo30s.f19043i) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(kj9Var, Integer.valueOf(iRound));
            ik3 ik3Var = e14.f7015a;
            int iRound2 = Math.round((iMo849H0 - l36VarMo30s.f19044j) / 2.0f);
            linkedHashMap.put(ik3Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.f38447w;
        if (map == null) {
            map = xn2.f40641i;
        }
        return u15Var.mo7507T(iMax2, iMax, map, new tz3(iMax2, l36VarMo30s, iMax));
    }
}
