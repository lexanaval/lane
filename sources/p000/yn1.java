package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yn1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42090i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ sj4 f42091j;

    public /* synthetic */ yn1(sj4 sj4Var, byte b) {
        this.f42090i = b;
        this.f42091j = sj4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f42090i;
        dc9 dc9Var = dc9.f5870a;
        sj4 sj4Var = this.f42091j;
        switch (b) {
            case 0:
                be4 be4Var = (be4) obj;
                tw8 tw8VarM9871d = sj4Var.m9871d();
                if (tw8VarM9871d != null) {
                    tw8VarM9871d.f34801c = be4Var;
                }
                return dc9Var;
            case 1:
                ky5 ky5Var = sj4Var.f32466t;
                bw8 bw8Var = (bw8) obj;
                String str = bw8Var.f3361a.f32825j;
                C0699st c0699st = sj4Var.f32456j;
                if (!z14.m12812k(str, c0699st != null ? c0699st.f32825j : null)) {
                    sj4Var.f32457k.setValue(ee3.f7584i);
                    if (((Boolean) ky5Var.getValue()).booleanValue()) {
                        ky5Var.setValue(Boolean.FALSE);
                    } else {
                        sj4Var.f32465s.setValue(Boolean.FALSE);
                    }
                }
                long j = dx8.f6868b;
                sj4Var.m9873f(j);
                sj4Var.m9872e(j);
                sj4Var.f32467u.mo37c(bw8Var);
                hj7 hj7Var = sj4Var.f32448b;
                hj1 hj1Var = hj7Var.f12917a;
                if (hj1Var != null) {
                    hj1Var.m4559s(hj7Var, null);
                }
                return dc9Var;
            case 2:
                sj4Var.f32464r.m8667b(((tr3) obj).f34570a);
                return dc9Var;
            case 3:
                return Boolean.valueOf(sj4Var.f32464r.m8667b(((tr3) obj).f34570a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                sj4Var.f32463q.setValue(bool);
                return dc9Var;
        }
    }
}
