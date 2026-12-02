package p000;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gt2 implements fb8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11783i = 0;

    /* JADX INFO: renamed from: j */
    public boolean f11784j;

    /* JADX INFO: renamed from: k */
    public final Object f11785k;

    /* JADX INFO: renamed from: l */
    public final Object f11786l;

    public gt2(hl3 hl3Var) {
        this.f11786l = hl3Var;
        this.f11785k = new e23(((te7) hl3Var.f12968c.f25078l).f33865i.mo2419c());
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) throws EOFException {
        byte b = this.f11783i;
        Object obj = this.f11786l;
        switch (b) {
            case 0:
                if (this.f11784j) {
                    s01Var.m9461K(j);
                } else {
                    try {
                        ((fb8) this.f11785k).mo2418R(j, s01Var);
                    } catch (IOException e) {
                        this.f11784j = true;
                        ((s11) obj).mo37c(e);
                        return;
                    }
                }
                break;
            default:
                if (!this.f11784j) {
                    ux9.m10818a(s01Var.f31374j, 0L, j);
                    ((te7) ((hl3) obj).f12968c.f25078l).mo2418R(j, s01Var);
                } else {
                    fr2.m3619r("closed");
                }
                break;
        }
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        byte b = this.f11783i;
        Object obj = this.f11785k;
        switch (b) {
            case 0:
                return ((fb8) obj).mo2419c();
            default:
                return (e23) obj;
        }
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.f11783i;
        Object obj = this.f11785k;
        Object obj2 = this.f11786l;
        switch (b) {
            case 0:
                try {
                    ((fb8) obj).close();
                } catch (IOException e) {
                    this.f11784j = true;
                    ((s11) obj2).mo37c(e);
                    return;
                }
                break;
            default:
                hl3 hl3Var = (hl3) obj2;
                if (!this.f11784j) {
                    this.f11784j = true;
                    e23 e23Var = (e23) obj;
                    mz8 mz8Var = e23Var.f7051e;
                    e23Var.f7051e = mz8.f23054d;
                    mz8Var.mo2736a();
                    mz8Var.mo2737b();
                    hl3Var.f12969d = (byte) 3;
                }
                break;
        }
    }

    @Override // p000.fb8, java.io.Flushable
    public final void flush() {
        byte b = this.f11783i;
        Object obj = this.f11786l;
        switch (b) {
            case 0:
                try {
                    ((fb8) this.f11785k).flush();
                } catch (IOException e) {
                    this.f11784j = true;
                    ((s11) obj).mo37c(e);
                    return;
                }
                break;
            default:
                if (!this.f11784j) {
                    ((te7) ((hl3) obj).f12968c.f25078l).flush();
                }
                break;
        }
    }

    public gt2(fb8 fb8Var, s11 s11Var) {
        this.f11785k = fb8Var;
        this.f11786l = s11Var;
    }
}
