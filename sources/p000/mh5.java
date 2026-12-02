package p000;

import com.skiy.lane.internal.C0103N;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mh5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22239i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ wh5 f22240j;

    public /* synthetic */ mh5(wh5 wh5Var, byte b) {
        this.f22239i = b;
        this.f22240j = wh5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f22239i;
        wh5 wh5Var = this.f22240j;
        switch (b) {
            case 0:
                C0103N.f4874a.b18(wh5Var.m11518c());
                return dc9.f5870a;
            case 1:
                mg8 mg8Var = wh5Var.f38759r;
                Boolean bool = Boolean.FALSE;
                mg8Var.getClass();
                mg8Var.m7181m(null, bool);
                if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue()) {
                    wh5Var.m11516a();
                }
                return dc9.f5870a;
            case 2:
                C0103N.f4874a.b18(wh5Var.m11518c());
                return dc9.f5870a;
            default:
                C0103N.f4874a.b16(wh5Var.m11518c());
                C0543om c0543om = wh5Var.f38766y;
                synchronized (c0543om.f25863g) {
                    if (c0543om.f25859c || c0543om.f25865i) {
                        C0506nm c0506nm = c0543om.f25864h;
                        if (c0506nm != null) {
                            c0543om.f25864h = null;
                            c0543om.f25861e.abandonAudioFocusRequest(c0506nm.f24043a);
                        }
                        c0543om.m8090e(false);
                    }
                    break;
                }
                if (wh5Var.f38746e) {
                    mg8 mg8Var2 = wh5Var.f38763v;
                    rh5 rh5Var = rh5.f30495i;
                    mg8Var2.getClass();
                    mg8Var2.m7181m(null, rh5Var);
                }
                return dc9.f5870a;
        }
    }
}
