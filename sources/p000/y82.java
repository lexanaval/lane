package p000;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y82 implements Executor {

    /* JADX INFO: renamed from: i */
    public static final y82 f41511i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ y82[] f41512j;

    static {
        y82 y82Var = new y82("INSTANCE", 0);
        f41511i = y82Var;
        f41512j = new y82[]{y82Var};
    }

    public static y82 valueOf(String str) {
        return (y82) Enum.valueOf(y82.class, str);
    }

    public static y82[] values() {
        return (y82[]) f41512j.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
