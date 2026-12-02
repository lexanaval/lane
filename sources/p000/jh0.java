package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jh0 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16231b = AtomicIntegerFieldUpdater.newUpdater(jh0.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a */
    public final y22[] f16232a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public jh0(y22[] y22VarArr) {
        this.f16232a = y22VarArr;
        this.notCompletedCount$volatile = y22VarArr.length;
    }
}
