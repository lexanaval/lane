package p000;

import android.content.Context;
import com.skiy.lane.LaneApp;
import com.skiy.lane.MainActivity;
import java.io.File;

/* JADX INFO: renamed from: bp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0066bp {

    /* JADX INFO: renamed from: a */
    public final zo1 f3050a;

    /* JADX INFO: renamed from: b */
    public final Context f3051b;

    /* JADX INFO: renamed from: c */
    public final oa1 f3052c;

    /* JADX INFO: renamed from: d */
    public MainActivity f3053d;

    /* JADX INFO: renamed from: e */
    public vi3 f3054e;

    /* JADX INFO: renamed from: f */
    public boolean f3055f;

    /* JADX INFO: renamed from: g */
    public long f3056g;

    /* JADX INFO: renamed from: h */
    public final C0288hp f3057h;

    public C0066bp(LaneApp laneApp) {
        co8 co8VarM6133c = ka5.m6133c();
        f22 f22Var = p92.f26968a;
        q41 q41VarM5358e = iz1.m5358e(x11.m11770E(co8VarM6133c, sv4.f32931a.f10964n));
        C0431ll c0431ll = new C0431ll((byte) 15);
        this.f3050a = q41VarM5358e;
        Context applicationContext = laneApp.getApplicationContext();
        this.f3051b = applicationContext;
        File noBackupFilesDir = applicationContext.getNoBackupFilesDir();
        noBackupFilesDir.getClass();
        this.f3052c = new oa1(noBackupFilesDir);
        this.f3056g = Long.MIN_VALUE;
        this.f3057h = new C0288hp(q41VarM5358e, new ep3(applicationContext, (byte) 23), c0431ll, new C0934z5(this, null, (byte) 1), new C0029ap(this, (byte) 0), new C0029ap(this, (byte) 1), new C0029ap(this, (byte) 2), new C0308i8(2, uc7.f35427a, uc7.class, "registrationUpdated", "registrationUpdated(JLcom/skiy/lane/push/PushDeviceRegistration;)V", 0, (byte) 5));
        jo7.m5813t(applicationContext);
    }
}
