package p000;

import android.media.VolumeProvider;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e75 {

    /* JADX INFO: renamed from: a */
    public final byte f7269a;

    /* JADX INFO: renamed from: b */
    public final int f7270b;

    /* JADX INFO: renamed from: c */
    public final String f7271c;

    /* JADX INFO: renamed from: d */
    public int f7272d;

    /* JADX INFO: renamed from: e */
    public VolumeProvider f7273e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Handler f7274f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ kh6 f7275g;

    /* JADX WARN: Multi-variable type inference failed */
    public e75(int i, int i2, int i3, String str, Handler handler, kh6 kh6Var) {
        this.f7274f = handler;
        this.f7275g = kh6Var;
        this.f7269a = i;
        this.f7270b = i2;
        this.f7272d = i3;
        this.f7271c = str;
    }

    /* JADX INFO: renamed from: a */
    public final VolumeProvider m2833a() {
        e75 e75Var;
        if (this.f7273e != null) {
            e75Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            e75Var = this;
            e75Var.f7273e = new wk9(e75Var, this.f7269a, this.f7270b, this.f7272d, this.f7271c);
        } else {
            e75Var = this;
            e75Var.f7273e = new xk9(e75Var, e75Var.f7269a, e75Var.f7270b, e75Var.f7272d);
        }
        return e75Var.f7273e;
    }
}
