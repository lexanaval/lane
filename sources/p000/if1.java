package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class if1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ float f14461i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ LinkedHashMap f14462j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f14463k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f14464l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ e42 f14465m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ k03 f14466n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f14467o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f14468p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zw8 f14469q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ int f14470r;

    public /* synthetic */ if1(float f, LinkedHashMap linkedHashMap, String str, String str2, e42 e42Var, k03 k03Var, float f2, float f3, zw8 zw8Var, int i) {
        this.f14461i = f;
        this.f14462j = linkedHashMap;
        this.f14463k = str;
        this.f14464l = str2;
        this.f14465m = e42Var;
        this.f14466n = k03Var;
        this.f14467o = f2;
        this.f14468p = f3;
        this.f14469q = zw8Var;
        this.f14470r = i;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        zj7 zj7Var = new zj7();
        float f = this.f14461i;
        zj7Var.f43474i = f;
        String str = this.f14464l;
        e42 e42Var = this.f14465m;
        k03 k03Var = this.f14466n;
        float f2 = this.f14467o;
        float f3 = this.f14468p;
        zw8 zw8Var = this.f14469q;
        int i = this.f14470r;
        sw8 sw8VarM6478z = l14.m6478z(str, e42Var, k03Var, f2, f3, zw8Var, i, zj7Var);
        while (sw8VarM6478z.m9952e()) {
            float f4 = zj7Var.f43474i;
            if (f4 <= 0.72f * f) {
                break;
            }
            zj7Var.f43474i = f4 - 1.0f;
            sw8VarM6478z = l14.m6478z(str, e42Var, k03Var, f2, f3, zw8Var, i, zj7Var);
        }
        this.f14462j.put(this.f14463k, sw8VarM6478z);
        return dc9.f5870a;
    }
}
