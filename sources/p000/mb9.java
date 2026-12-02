package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mb9 implements Executor {

    /* JADX INFO: renamed from: i */
    public static final mb9 f21164i;

    /* JADX INFO: renamed from: j */
    public static final Handler f21165j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ mb9[] f21166k;

    static {
        mb9 mb9Var = new mb9("INSTANCE", 0);
        f21164i = mb9Var;
        f21166k = new mb9[]{mb9Var};
        f21165j = new Handler(Looper.getMainLooper());
    }

    public static mb9 valueOf(String str) {
        return (mb9) Enum.valueOf(mb9.class, str);
    }

    public static mb9[] values() {
        return (mb9[]) f21166k.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f21165j.post(runnable);
    }
}
