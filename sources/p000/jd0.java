package p000;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd0 {

    /* JADX INFO: renamed from: a */
    public static final Set f16060a;

    /* JADX INFO: renamed from: b */
    public static final LinkedHashSet f16061b;

    static {
        Set setM9108q0 = r00.m9108q0(new String[]{"INVALID_REFRESH_TOKEN", "SESSION_REVOKED", "REFRESH_TOKEN_REUSED"});
        f16060a = setM9108q0;
        f16061b = i15.m4848r(setM9108q0, r00.m9108q0(new String[]{"SESSION_REQUIRED", "INVALID_TOKEN", "USER_BLOCKED_OR_NOT_FOUND"}));
    }
}
