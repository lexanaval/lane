package p000;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gh9 {

    /* JADX INFO: renamed from: b */
    public static final Pattern f11125b = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: c */
    public static gh9 f11126c;

    /* JADX INFO: renamed from: a */
    public final de7 f11127a;

    public gh9(de7 de7Var) {
        this.f11127a = de7Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4099a(zf0 zf0Var) {
        if (TextUtils.isEmpty(zf0Var.f43271c)) {
            return true;
        }
        long j = zf0Var.f43274f + zf0Var.f43273e;
        this.f11127a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
