package p000;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jg3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f16187m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f16188n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f16189o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f16190p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f16191q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f16192r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ yi4 f16193s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f16194t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f16195u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ LinkedHashSet f16196v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ Context f16197w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ e42 f16198x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ ff7 f16199y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg3(boolean z, String str, String str2, ef5 ef5Var, yi4 yi4Var, ef5 ef5Var2, ef5 ef5Var3, LinkedHashSet linkedHashSet, Context context, e42 e42Var, ff7 ff7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f16189o = z;
        this.f16190p = str;
        this.f16191q = str2;
        this.f16192r = ef5Var;
        this.f16193s = yi4Var;
        this.f16194t = ef5Var2;
        this.f16195u = ef5Var3;
        this.f16196v = linkedHashSet;
        this.f16197w = context;
        this.f16198x = e42Var;
        this.f16199y = ff7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((jg3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        jg3 jg3Var = new jg3(this.f16189o, this.f16190p, this.f16191q, this.f16192r, this.f16193s, this.f16194t, this.f16195u, this.f16196v, this.f16197w, this.f16198x, this.f16199y, nn1Var);
        jg3Var.f16188n = obj;
        return jg3Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        String str;
        String str2;
        zo1 zo1Var = (zo1) this.f16188n;
        boolean z = this.f16187m;
        dc9 dc9Var = dc9.f5870a;
        byte b = 1;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (this.f16189o && ((en4) this.f16192r.getValue()) == en4.f8027m && (str = this.f16190p) != null && !nl8.m7654p0(str) && (str2 = this.f16191q) != null && !nl8.m7654p0(str2)) {
            int i = u38.f35058a;
            t38 t38Var = new t38(2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            iw1 iw1VarM9492G = s05.m9492G(new en0(this.f16193s, this.f16194t, this.f16195u, b));
            ig3 ig3Var = new ig3(linkedHashMap, this.f16196v, zo1Var, t38Var, this.f16197w, this.f16198x, this.f16199y, (byte) 0);
            this.f16188n = null;
            this.f16187m = true;
            Object objMo418a = iw1VarM9492G.mo418a(ig3Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo418a == ap1Var) {
                return ap1Var;
            }
        }
        return dc9Var;
    }
}
