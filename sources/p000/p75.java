package p000;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p75 extends Service {

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ int f26906t = 0;

    /* JADX INFO: renamed from: i */
    public dc1 f26907i;

    /* JADX INFO: renamed from: j */
    public final b0a f26908j = new b0a(this);

    /* JADX INFO: renamed from: k */
    public final c25 f26909k = new c25(this, "android.media.session.MediaController", -1, -1, null);

    /* JADX INFO: renamed from: l */
    public final ArrayList f26910l = new ArrayList();

    /* JADX INFO: renamed from: m */
    public final n00 f26911m = new n00(0);

    /* JADX INFO: renamed from: n */
    public c25 f26912n;

    /* JADX INFO: renamed from: o */
    public final i25 f26913o;

    /* JADX INFO: renamed from: p */
    public c65 f26914p;

    /* JADX INFO: renamed from: q */
    public final b0a f26915q;

    /* JADX INFO: renamed from: r */
    public final n65 f26916r;

    /* JADX INFO: renamed from: s */
    public final oa1 f26917s;

    public p75(n65 n65Var) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        i25 i25Var = new i25(looperMyLooper);
        i25Var.f13655b = this;
        this.f26913o = i25Var;
        this.f26915q = b0a.m791r(n65Var.f23343f);
        this.f26916r = n65Var;
        this.f26917s = new oa1(n65Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m8319a(c65 c65Var) {
        attachBaseContext(this.f26916r.f23343f);
        onCreate();
        if (c65Var == null) {
            fr2.m3618q("Session token may not be null");
            return;
        }
        if (this.f26914p != null) {
            fr2.m3619r("The session token has already been set");
            return;
        }
        this.f26914p = c65Var;
        dc1 dc1Var = this.f26907i;
        dc1Var.getClass();
        ((p75) dc1Var.f5825k).f26913o.m4861a(new a93(dc1Var, c65Var, false, (byte) 4));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        dc1 dc1Var = this.f26907i;
        dc1Var.getClass();
        d25 d25Var = (d25) dc1Var.f5823i;
        d25Var.getClass();
        return d25Var.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        dc1 dc1Var;
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            dc1Var = new e25(this);
            this.f26907i = dc1Var;
        } else {
            dc1Var = new dc1(this);
            this.f26907i = dc1Var;
        }
        d25 d25Var = new d25(dc1Var, (p75) dc1Var.f5826l);
        dc1Var.f5823i = d25Var;
        d25Var.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f26913o.f13655b = null;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
