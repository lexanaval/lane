package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d40 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5484i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f5485j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f5486k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ m83 f5487l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ y73 f5488m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f5489n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f5490o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f5491p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f5492q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f5493r;

    public /* synthetic */ d40(w73 w73Var, w73 w73Var2, float f, ai8 ai8Var, m83 m83Var, bj6 bj6Var, wo6 wo6Var, y73 y73Var, C0866xb c0866xb, int i) {
        this.f5485j = w73Var;
        this.f5489n = w73Var2;
        this.f5486k = f;
        this.f5490o = ai8Var;
        this.f5487l = m83Var;
        this.f5491p = bj6Var;
        this.f5492q = wo6Var;
        this.f5488m = y73Var;
        this.f5493r = c0866xb;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws IOException {
        byte b = this.f5484i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f5493r;
        Object obj4 = this.f5492q;
        Object obj5 = this.f5491p;
        Object obj6 = this.f5490o;
        Object obj7 = this.f5489n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(2097153);
                t40.m10058a((String) obj7, (String) obj6, this.f5486k, this.f5485j, this.f5487l, this.f5488m, (y60) obj5, (f10) obj4, (l86) obj3, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                bv4.m1339g(this.f5485j, (w73) obj7, this.f5486k, (ai8) obj6, this.f5487l, (bj6) obj5, (wo6) obj4, this.f5488m, (C0866xb) obj3, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ d40(String str, String str2, float f, w73 w73Var, m83 m83Var, y73 y73Var, y60 y60Var, f10 f10Var, l86 l86Var, int i) {
        this.f5489n = str;
        this.f5490o = str2;
        this.f5486k = f;
        this.f5485j = w73Var;
        this.f5487l = m83Var;
        this.f5488m = y73Var;
        this.f5491p = y60Var;
        this.f5492q = f10Var;
        this.f5493r = l86Var;
    }
}
