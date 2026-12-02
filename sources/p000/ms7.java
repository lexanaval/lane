package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ms7 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22718m;

    /* JADX INFO: renamed from: n */
    public boolean f22719n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f22720o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f22721p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f22722q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f22723r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f22724s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean f22725t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f22726u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms7(Object obj, String str, String str2, int i, long j, long j2, boolean z, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f22718m = b;
        this.f22726u = obj;
        this.f22720o = str;
        this.f22721p = str2;
        this.f22722q = i;
        this.f22723r = j;
        this.f22724s = j2;
        this.f22725t = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f22718m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((ms7) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f22718m) {
            case 0:
                return new ms7((os7) this.f22726u, this.f22720o, this.f22721p, this.f22722q, this.f22723r, this.f22724s, this.f22725t, nn1Var, (byte) 0);
            default:
                return new ms7((qs7) this.f22726u, this.f22720o, this.f22721p, this.f22722q, this.f22723r, this.f22724s, this.f22725t, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f22718m;
        Object obj2 = this.f22726u;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f22719n;
                if (!z) {
                    yy4.m12769w(obj);
                    l26 l26Var = ((os7) obj2).f26182c;
                    this.f22719n = true;
                    cs7 cs7Var = l26Var.f19002a;
                    final byte b2 = 0;
                    final int i = this.f22722q;
                    final long j = this.f22723r;
                    final long j2 = this.f22724s;
                    final boolean z2 = this.f22725t;
                    final String str = this.f22720o;
                    final String str2 = this.f22721p;
                    Object objM2475Q = ds7.m2475Q(this, new y73() { // from class: i26
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj3) throws Exception {
                            byte b3 = b2;
                            dc9 dc9Var2 = dc9.f5870a;
                            String str3 = str2;
                            String str4 = str;
                            boolean z3 = z2;
                            long j3 = j2;
                            long j4 = j;
                            int i2 = i;
                            switch (b3) {
                                case 0:
                                    ku7 ku7Var = (ku7) obj3;
                                    ku7Var.getClass();
                                    qu7 qu7VarMo2194W = ku7Var.mo2194W("UPDATE personal_wave_session SET currentIndex = ?, positionMs = ?, durationMs = ?, ended = ? WHERE ownerKey = ? AND requestId = ?");
                                    try {
                                        qu7VarMo2194W.mo2569d(1, i2);
                                        qu7VarMo2194W.mo2569d(2, j4);
                                        qu7VarMo2194W.mo2569d(3, j3);
                                        qu7VarMo2194W.mo2569d(4, z3 ? 1L : 0L);
                                        qu7VarMo2194W.mo2572x(5, str4);
                                        qu7VarMo2194W.mo2572x(6, str3);
                                        qu7VarMo2194W.mo2568U();
                                        return dc9Var2;
                                    } finally {
                                        qu7VarMo2194W.close();
                                    }
                                default:
                                    ku7 ku7Var2 = (ku7) obj3;
                                    ku7Var2.getClass();
                                    qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("UPDATE playback_session SET currentIndex = ?, positionMs = ?, durationMs = ?, ended = ? WHERE ownerKey = ? AND queueId = ?");
                                    try {
                                        qu7VarMo2194W2.mo2569d(1, i2);
                                        qu7VarMo2194W2.mo2569d(2, j4);
                                        qu7VarMo2194W2.mo2569d(3, j3);
                                        qu7VarMo2194W2.mo2569d(4, z3 ? 1L : 0L);
                                        qu7VarMo2194W2.mo2572x(5, str4);
                                        qu7VarMo2194W2.mo2572x(6, str3);
                                        qu7VarMo2194W2.mo2568U();
                                        return dc9Var2;
                                    } finally {
                                        qu7VarMo2194W2.close();
                                    }
                            }
                        }
                    }, cs7Var, false, true);
                    if (objM2475Q != ap1Var) {
                        objM2475Q = dc9Var;
                    }
                    if (objM2475Q == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                boolean z3 = this.f22719n;
                if (!z3) {
                    yy4.m12769w(obj);
                    z96 z96Var = ((qs7) obj2).f29301b;
                    this.f22719n = true;
                    cs7 cs7Var2 = z96Var.f43047a;
                    final byte b3 = 1;
                    final int i2 = this.f22722q;
                    final long j3 = this.f22723r;
                    final long j4 = this.f22724s;
                    final boolean z4 = this.f22725t;
                    final String str3 = this.f22720o;
                    final String str4 = this.f22721p;
                    Object objM2475Q2 = ds7.m2475Q(this, new y73() { // from class: i26
                        @Override // p000.y73
                        /* JADX INFO: renamed from: c */
                        public final Object mo37c(Object obj3) throws Exception {
                            byte b4 = b3;
                            dc9 dc9Var2 = dc9.f5870a;
                            String str5 = str4;
                            String str6 = str3;
                            boolean z5 = z4;
                            long j5 = j4;
                            long j6 = j3;
                            int i3 = i2;
                            switch (b4) {
                                case 0:
                                    ku7 ku7Var = (ku7) obj3;
                                    ku7Var.getClass();
                                    qu7 qu7VarMo2194W = ku7Var.mo2194W("UPDATE personal_wave_session SET currentIndex = ?, positionMs = ?, durationMs = ?, ended = ? WHERE ownerKey = ? AND requestId = ?");
                                    try {
                                        qu7VarMo2194W.mo2569d(1, i3);
                                        qu7VarMo2194W.mo2569d(2, j6);
                                        qu7VarMo2194W.mo2569d(3, j5);
                                        qu7VarMo2194W.mo2569d(4, z5 ? 1L : 0L);
                                        qu7VarMo2194W.mo2572x(5, str6);
                                        qu7VarMo2194W.mo2572x(6, str5);
                                        qu7VarMo2194W.mo2568U();
                                        return dc9Var2;
                                    } finally {
                                        qu7VarMo2194W.close();
                                    }
                                default:
                                    ku7 ku7Var2 = (ku7) obj3;
                                    ku7Var2.getClass();
                                    qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("UPDATE playback_session SET currentIndex = ?, positionMs = ?, durationMs = ?, ended = ? WHERE ownerKey = ? AND queueId = ?");
                                    try {
                                        qu7VarMo2194W2.mo2569d(1, i3);
                                        qu7VarMo2194W2.mo2569d(2, j6);
                                        qu7VarMo2194W2.mo2569d(3, j5);
                                        qu7VarMo2194W2.mo2569d(4, z5 ? 1L : 0L);
                                        qu7VarMo2194W2.mo2572x(5, str6);
                                        qu7VarMo2194W2.mo2572x(6, str5);
                                        qu7VarMo2194W2.mo2568U();
                                        return dc9Var2;
                                    } finally {
                                        qu7VarMo2194W2.close();
                                    }
                            }
                        }
                    }, cs7Var2, false, true);
                    if (objM2475Q2 != ap1Var) {
                        objM2475Q2 = dc9Var;
                    }
                    if (objM2475Q2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
