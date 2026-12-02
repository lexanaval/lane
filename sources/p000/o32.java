package p000;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o32 implements s32 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f24768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ r32 f24769b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Runnable f24770c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f24771d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f24772e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TimeUnit f24773f;

    public /* synthetic */ o32(r32 r32Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.f24768a = b;
        this.f24769b = r32Var;
        this.f24770c = runnable;
        this.f24771d = j;
        this.f24772e = j2;
        this.f24773f = timeUnit;
    }

    @Override // p000.s32
    /* JADX INFO: renamed from: a */
    public final ScheduledFuture mo7078a(vk1 vk1Var) {
        byte b = this.f24768a;
        Runnable runnable = this.f24770c;
        r32 r32Var = this.f24769b;
        switch (b) {
            case 0:
                return r32Var.f29877j.scheduleAtFixedRate(new p32(r32Var, runnable, vk1Var, (byte) 0), this.f24771d, this.f24772e, this.f24773f);
            default:
                return r32Var.f29877j.scheduleWithFixedDelay(new p32(r32Var, runnable, vk1Var, (byte) 2), this.f24771d, this.f24772e, this.f24773f);
        }
    }
}
