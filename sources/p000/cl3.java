package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cl3 implements ze8 {

    /* JADX INFO: renamed from: i */
    public final mp3 f4606i;

    /* JADX INFO: renamed from: j */
    public final e23 f4607j;

    /* JADX INFO: renamed from: k */
    public boolean f4608k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ hl3 f4609l;

    public cl3(hl3 hl3Var, mp3 mp3Var) {
        mp3Var.getClass();
        this.f4609l = hl3Var;
        this.f4606i = mp3Var;
        this.f4607j = new e23(((ue7) hl3Var.f12968c.f25077k).f35566i.mo1812c());
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: L */
    public long mo1811L(long j, s01 s01Var) throws IOException {
        hl3 hl3Var = this.f4609l;
        s01Var.getClass();
        try {
            return ((ue7) hl3Var.f12968c.f25077k).mo1811L(j, s01Var);
        } catch (IOException e) {
            hl3Var.f12967b.mo1785e();
            m1813f(hl3.f12965f);
            throw e;
        }
    }

    @Override // p000.ze8
    /* JADX INFO: renamed from: c */
    public final mz8 mo1812c() {
        return this.f4607j;
    }

    /* JADX INFO: renamed from: f */
    public final void m1813f(af3 af3Var) {
        er5 er5Var;
        hf3 hf3Var;
        af3Var.getClass();
        hl3 hl3Var = this.f4609l;
        byte b = hl3Var.f12969d;
        if (b != 6) {
            if (b != 5) {
                b85.m933a(hl3Var.f12969d, "state: ");
                return;
            }
            e23 e23Var = this.f4607j;
            mz8 mz8Var = e23Var.f7051e;
            e23Var.f7051e = mz8.f23054d;
            mz8Var.mo2736a();
            mz8Var.mo2737b();
            hl3Var.f12969d = (byte) 6;
            if (af3Var.size() <= 0 || (er5Var = hl3Var.f12966a) == null || (hf3Var = er5Var.f8293j) == null) {
                return;
            }
            kn3.m6350b(hf3Var, this.f4606i, af3Var);
        }
    }
}
