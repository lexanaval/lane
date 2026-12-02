package p000;

import android.os.IBinder;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c25 implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a */
    public final String f3564a;

    /* JADX INFO: renamed from: b */
    public final int f3565b;

    /* JADX INFO: renamed from: c */
    public final int f3566c;

    /* JADX INFO: renamed from: d */
    public final i75 f3567d;

    /* JADX INFO: renamed from: e */
    public final ct7 f3568e;

    /* JADX INFO: renamed from: f */
    public final HashMap f3569f = new HashMap();

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ p75 f3570g;

    public c25(p75 p75Var, String str, int i, int i2, ct7 ct7Var) {
        this.f3570g = p75Var;
        this.f3564a = str;
        this.f3565b = i;
        this.f3566c = i2;
        this.f3567d = new i75(i, str, i2);
        this.f3568e = ct7Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f3570g.f26913o.post(new RunnableC0318ij(this, (byte) 7));
    }
}
