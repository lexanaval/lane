package p000;

import android.content.Context;
import android.util.AtomicFile;
import java.io.File;

/* JADX INFO: renamed from: ih */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0316ih {

    /* JADX INFO: renamed from: a */
    public final File f14567a;

    /* JADX INFO: renamed from: b */
    public final b12 f14568b;

    /* JADX INFO: renamed from: c */
    public final xf5 f14569c;

    /* JADX INFO: renamed from: d */
    public final l54 f14570d;

    /* JADX INFO: renamed from: e */
    public final AtomicFile f14571e;

    public C0316ih(Context context, b12 b12Var) {
        b12Var.getClass();
        File noBackupFilesDir = context.getNoBackupFilesDir();
        noBackupFilesDir.getClass();
        File fileM10405X = tu2.m10405X(noBackupFilesDir, "lane_auth");
        C0243gh c0243gh = C0243gh.f11095p;
        this.f14567a = fileM10405X;
        this.f14568b = b12Var;
        this.f14569c = new xf5();
        this.f14570d = yb4.m12578h(new C0856x1((byte) 23));
        this.f14571e = new AtomicFile(tu2.m10405X(fileM10405X, "credentials.v1"));
    }

    /* JADX INFO: renamed from: a */
    public final Object m5100a(nn1 nn1Var) {
        return e65.m2782O(this.f14568b, new C0594q(this, null, (byte) 9), nn1Var);
    }

    /* JADX INFO: renamed from: b */
    public final Object m5101b(rb0 rb0Var, nn1 nn1Var) {
        Object objM2782O = e65.m2782O(this.f14568b, new C0280hh(this, rb0Var, (nn1) null), nn1Var);
        return objM2782O == ap1.f1423i ? objM2782O : dc9.f5870a;
    }
}
