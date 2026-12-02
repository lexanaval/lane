package p000;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vg1 implements gb7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f37015a;

    @Override // p000.gb7
    public final Object get() {
        switch (this.f37015a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                lf4 lf4Var = ExecutorsRegistrar.f4834a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                builderDetectNetwork.detectUnbufferedIo();
                return new r32(Executors.newFixedThreadPool(4, new mu1("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f4837d.get());
            case 2:
                lf4 lf4Var2 = ExecutorsRegistrar.f4834a;
                return new r32(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new mu1("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f4837d.get());
            case 3:
                lf4 lf4Var3 = ExecutorsRegistrar.f4834a;
                return new r32(Executors.newCachedThreadPool(new mu1("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f4837d.get());
            case 4:
                lf4 lf4Var4 = ExecutorsRegistrar.f4834a;
                return Executors.newSingleThreadScheduledExecutor(new mu1("Firebase Scheduler", 0, null));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
            default:
                return null;
        }
    }
}
