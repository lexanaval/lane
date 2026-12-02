package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d75 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5632i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ kh6 f5633j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f5634k;

    public /* synthetic */ d75(kh6 kh6Var, int i, byte b) {
        this.f5632i = b;
        this.f5633j = kh6Var;
        this.f5634k = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f5632i;
        int i = this.f5634k;
        kh6 kh6Var = this.f5633j;
        switch (b) {
            case 0:
                if (kh6Var.mo1079m0(25) || kh6Var.mo1079m0(33)) {
                    if (!kh6Var.mo1079m0(33)) {
                        kh6Var.mo1031J0(i);
                    } else {
                        kh6Var.mo1014B(i, 1);
                    }
                }
                break;
            default:
                if (kh6Var.mo1079m0(26) || kh6Var.mo1079m0(34)) {
                    if (i == -100) {
                        if (!kh6Var.mo1079m0(34)) {
                            kh6Var.mo1083o0(true);
                        } else {
                            kh6Var.mo1102y(1, true);
                        }
                    } else if (i == -1) {
                        if (!kh6Var.mo1079m0(34)) {
                            kh6Var.mo1012A();
                        } else {
                            kh6Var.mo1058b0(1);
                        }
                    } else if (i == 1) {
                        if (!kh6Var.mo1079m0(34)) {
                            kh6Var.mo1021E0();
                        } else {
                            kh6Var.mo1016C(1);
                        }
                    } else if (i == 100) {
                        if (!kh6Var.mo1079m0(34)) {
                            kh6Var.mo1083o0(false);
                        } else {
                            kh6Var.mo1102y(1, false);
                        }
                    } else if (i != 101) {
                        C0863x8.m11952a0("VolumeProviderCompat", "onAdjustVolume: Ignoring unknown direction: " + i);
                    } else if (!kh6Var.mo1079m0(34)) {
                        kh6Var.mo1083o0(!kh6Var.m6315f1());
                    } else {
                        kh6Var.mo1102y(1, !kh6Var.m6315f1());
                    }
                }
                break;
        }
    }
}
