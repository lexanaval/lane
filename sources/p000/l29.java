package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l29 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19025i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f19026j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bz0 f19027k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ qe8 f19028l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f19029m;

    public /* synthetic */ l29(ef5 ef5Var, bz0 bz0Var, qe8 qe8Var, ef5 ef5Var2, byte b) {
        this.f19025i = b;
        this.f19026j = ef5Var;
        this.f19027k = bz0Var;
        this.f19028l = qe8Var;
        this.f19029m = ef5Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f19025i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f19029m;
        qe8 qe8Var = this.f19028l;
        bz0 bz0Var = this.f19027k;
        final ef5 ef5Var2 = this.f19026j;
        final String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                final byte b2 = 1;
                s29.m9565i(bz0Var, qe8Var, ef5Var, new w73() { // from class: f29
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b3 = b2;
                        dc9 dc9Var2 = dc9.f5870a;
                        ef5 ef5Var3 = ef5Var2;
                        String str2 = str;
                        switch (b3) {
                            case 0:
                                y73 y73Var = (y73) ef5Var3.getValue();
                                if (y73Var != null) {
                                    y73Var.mo37c(str2);
                                }
                                break;
                            default:
                                y73 y73Var2 = (y73) ef5Var3.getValue();
                                if (y73Var2 != null) {
                                    y73Var2.mo37c(str2);
                                }
                                break;
                        }
                        return dc9Var2;
                    }
                });
                break;
            default:
                str.getClass();
                final byte b3 = 0;
                s29.m9565i(bz0Var, qe8Var, ef5Var, new w73() { // from class: f29
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b3;
                        dc9 dc9Var2 = dc9.f5870a;
                        ef5 ef5Var3 = ef5Var2;
                        String str2 = str;
                        switch (b4) {
                            case 0:
                                y73 y73Var = (y73) ef5Var3.getValue();
                                if (y73Var != null) {
                                    y73Var.mo37c(str2);
                                }
                                break;
                            default:
                                y73 y73Var2 = (y73) ef5Var3.getValue();
                                if (y73Var2 != null) {
                                    y73Var2.mo37c(str2);
                                }
                                break;
                        }
                        return dc9Var2;
                    }
                });
                break;
        }
        return dc9Var;
    }
}
