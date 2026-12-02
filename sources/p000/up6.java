package p000;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class up6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35978i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ e42 f35979j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f35980k;

    public /* synthetic */ up6(e42 e42Var, ef5 ef5Var, byte b) {
        this.f35978i = b;
        this.f35979j = e42Var;
        this.f35980k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f35978i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f35980k;
        e42 e42Var = this.f35979j;
        switch (b) {
            case 0:
                ef5Var.setValue(new gb2(e42Var.mo854b0((int) (((x04) obj).f39501a & 4294967295L))));
                return dc9Var;
            case 1:
                C0790v9 c0790v9 = new C0790v9((w73) obj, (byte) 21);
                up6 up6Var = new up6(e42Var, ef5Var, (byte) 2);
                if (mv4.m7335a()) {
                    return mv4.m7335a() ? new jv4(c0790v9, up6Var, Build.VERSION.SDK_INT == 28 ? m46.f20854a : o46.f24826a) : lb5.f19503i;
                }
                px7.m8575l("Magnifier is only supported on API level 28 and higher.");
                return null;
            default:
                jb2 jb2Var = (jb2) obj;
                ef5Var.setValue(new x04((((long) e42Var.mo849H0(jb2.m5558b(jb2Var.f15983a))) << 32) | (((long) e42Var.mo849H0(jb2.m5557a(jb2Var.f15983a))) & 4294967295L)));
                return dc9Var;
        }
    }
}
