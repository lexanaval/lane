package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p32 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26737i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r32 f26738j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Runnable f26739k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ vk1 f26740l;

    public /* synthetic */ p32(r32 r32Var, Runnable runnable, vk1 vk1Var, byte b) {
        this.f26737i = b;
        this.f26738j = r32Var;
        this.f26739k = runnable;
        this.f26740l = vk1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f26737i;
        final vk1 vk1Var = this.f26740l;
        final Runnable runnable = this.f26739k;
        r32 r32Var = this.f26738j;
        switch (b) {
            case 0:
                final byte b2 = 0;
                r32Var.f29876i.execute(new Runnable() { // from class: n32
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b3 = b2;
                        vk1 vk1Var2 = vk1Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((t32) vk1Var2.f37208i).m10001k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((t32) vk1Var2.f37208i).m10001k(e2);
                                    return;
                                }
                            default:
                                t32 t32Var = (t32) vk1Var2.f37208i;
                                try {
                                    runnable2.run();
                                    t32Var.m10000j(null);
                                    return;
                                } catch (Exception e3) {
                                    t32Var.m10001k(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                r32Var.f29876i.execute(new Runnable() { // from class: n32
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b4 = b3;
                        vk1 vk1Var2 = vk1Var;
                        Runnable runnable2 = runnable;
                        switch (b4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((t32) vk1Var2.f37208i).m10001k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((t32) vk1Var2.f37208i).m10001k(e2);
                                    return;
                                }
                            default:
                                t32 t32Var = (t32) vk1Var2.f37208i;
                                try {
                                    runnable2.run();
                                    t32Var.m10000j(null);
                                    return;
                                } catch (Exception e3) {
                                    t32Var.m10001k(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                r32Var.f29876i.execute(new Runnable() { // from class: n32
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        byte b5 = b4;
                        vk1 vk1Var2 = vk1Var;
                        Runnable runnable2 = runnable;
                        switch (b5) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    ((t32) vk1Var2.f37208i).m10001k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    ((t32) vk1Var2.f37208i).m10001k(e2);
                                    return;
                                }
                            default:
                                t32 t32Var = (t32) vk1Var2.f37208i;
                                try {
                                    runnable2.run();
                                    t32Var.m10000j(null);
                                    return;
                                } catch (Exception e3) {
                                    t32Var.m10001k(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
