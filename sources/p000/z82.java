package p000;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z82 implements Executor {

    /* JADX INFO: renamed from: i */
    public static final z82 f43004i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ z82[] f43005j;

    static {
        z82 z82Var = new z82("INSTANCE", 0);
        f43004i = z82Var;
        f43005j = new z82[]{z82Var};
    }

    public static z82 valueOf(String str) {
        return (z82) Enum.valueOf(z82.class, str);
    }

    public static z82[] values() {
        return (z82[]) f43005j.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
